package org.example.fitness;

import org.example.fitness.model.Client;
import org.example.fitness.repository.ClientRepository;
import org.example.fitness.service.impl.ClientServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
public class ClientServiceImplTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientServiceImpl clientService;

@Test
    @DisplayName("Correct find client by id")
    void getClientById_CorrectId() {
    Long client_id = 1L;
    int difficulty = 1;
    Client mockClient = new Client();
    mockClient.setId(client_id);
    mockClient.setDifficulty(difficulty);

    //    when(clientRepository.findById(client_id)).thenReturn(mockClient);

}
}
