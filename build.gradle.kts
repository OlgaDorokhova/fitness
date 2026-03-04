plugins {
				java
				id("org.springframework.boot") version "3.4.3"
				id("io.spring.dependency-management") version "1.1.7"
}

group = "org.example"
version = "0.0.1-SNAPSHOT"

java {
				toolchain {
								languageVersion = JavaLanguageVersion.of(17)
				}
}

configurations {
				compileOnly {
								extendsFrom(configurations.annotationProcessor.get())
				}
}

repositories {
				mavenCentral()
}

dependencies {
				implementation("org.springframework.boot:spring-boot-starter-data-jpa")
				implementation("org.springframework.boot:spring-boot-starter-web")
				implementation("org.mapstruct:mapstruct:1.5.5.Final")
				implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.6")
				implementation("org.springframework.boot:spring-boot-starter-data-redis")
				implementation("org.springframework.boot:spring-boot-starter-json")
				compileOnly("org.projectlombok:lombok")
				annotationProcessor("org.projectlombok:lombok")
				annotationProcessor("org.mapstruct:mapstruct-processor:1.5.5.Final")
				annotationProcessor("org.projectlombok:lombok-mapstruct-binding:0.2.0")
				runtimeOnly("org.postgresql:postgresql")
				testImplementation("org.springframework.boot:spring-boot-starter-test")
				testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

//tasks.withType<Test> {
//				useJUnitPlatform()
//}
