package org.example.fitness.service.impl;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.example.fitness.exception.LoyaltyNotFoundException;
import org.example.fitness.mapper.ClientLoyaltyEntityMapper;
import org.example.fitness.model.Client;
import org.example.fitness.model.ClientLoyalty;
import org.example.fitness.model.entity.ClientLoyaltyEntity;
import org.example.fitness.repository.ClientLoyaltyRepository;
import org.example.fitness.service.ClientLoyaltyService;
import org.example.fitness.service.ClientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.example.fitness.utils.Constants.ACTIVE;
import static org.example.fitness.utils.Constants.DISCOUNT_STEP;
import static org.example.fitness.utils.Constants.MONTHS_STEP;

@Service
@RequiredArgsConstructor
public class ClientLoyaltyServiceImpl implements ClientLoyaltyService {
    private static final Logger logger = LoggerFactory.getLogger(ClientLoyaltyServiceImpl.class);
    private final ClientLoyaltyEntityMapper clientLoyaltyEntityMapper;
    private final ClientService clientService;
    private final ClientLoyaltyRepository clientLoyaltyRepository;

    @Override
    public ClientLoyalty refreshClientLoyalty(Long loyaltyId) {
        RefreshResult result = refreshClientLoyaltyInternal(loyaltyId);
        return result.getClientLoyalty();
    }

    // Внутренний метод, который возвращает полный результат
    private RefreshResult refreshClientLoyaltyInternal(Long loyaltyId) {
        ClientLoyaltyEntity clientLoyaltyEntity = clientLoyaltyRepository.findById(loyaltyId)
                .orElseThrow(() -> new LoyaltyNotFoundException("Client Loyalty Not Found"));

        clientLoyaltyEntity.setMonthsActive(clientLoyaltyEntity.getMonthsActive() + 1);
        int oldDiscount = clientLoyaltyEntity.getDiscount();
        int monthsActive = clientLoyaltyEntity.getMonthsActive();
        boolean discountIncreased = false;

        if (oldDiscount == monthsActive + MONTHS_STEP) {
            int newDiscount = oldDiscount + DISCOUNT_STEP;
            clientLoyaltyEntity.setDiscount(newDiscount);
            discountIncreased = true;
        }
        ClientLoyaltyEntity savedEntity = clientLoyaltyRepository.save(clientLoyaltyEntity);

        return new RefreshResult(
                clientLoyaltyEntityMapper.map(savedEntity),
                discountIncreased,
                oldDiscount,
                clientLoyaltyEntity.getDiscount());
    }

    @Override
    @Scheduled(cron = "0 0 0 1 * *")
    public void refreshClientLoyalties() {
        List<Client> clients = clientService.findByActivity(ACTIVE);
        List<Long> loyaltyIds = clients.stream().map(client -> client.getLoyalty().getId())
                .toList();

        List<RefreshResult> refreshResults = loyaltyIds.stream()
                .map(this::refreshClientLoyaltyInternal).toList();

        List<RefreshResult> increasedAccounts = refreshResults.stream()
                .filter(RefreshResult::isDiscountIncreased).toList();

        if (!increasedAccounts.isEmpty()) {
            logger.info("Clients with increased discount ({})", increasedAccounts.size());
            increasedAccounts.forEach(refreshResult -> {
                logger.info("Client loyalty ID: {}, Old discount: {}%, New discount: {}%",
                        refreshResult.getClientLoyalty().getId(),
                        refreshResult.getOldDiscount(),
                        refreshResult.getNewDiscount());
            });
        } else {
            logger.info("There are no clients with increased discount in this month");
        }

//        loyaltyIds.forEach(this::refreshClientLoyalty);
//        List<ClientLoyaltyEntity> clientLoyalties = clientLoyaltyRepository.findAllById(loyaltyIds);
//        logger.info("Client Loyalty List: {}", clientLoyalties);
    }


    // Внутренний private класс для результата
    @Data
    private static class RefreshResult {
        private final ClientLoyalty clientLoyalty;
        private final boolean discountIncreased;
        private final int oldDiscount;
        private final int newDiscount;

        public RefreshResult(ClientLoyalty clientLoyalty,
                             boolean discountIncreased,
                             int oldDiscount,
                             int newDiscount) {
            this.clientLoyalty = clientLoyalty;
            this.discountIncreased = discountIncreased;
            this.oldDiscount = oldDiscount;
            this.newDiscount = newDiscount;
        }
    }
}


