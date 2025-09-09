package com.example.encryption_decryption;

import com.example.encryption_decryption.service.EncryptionDecryptionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class EncryptionDecryptionApplication {


    public static void main(String[] args) {

        SpringApplication.run(EncryptionDecryptionApplication.class, args);
    }

    @Component
    class InnerClass implements CommandLineRunner {

    @Autowired
    EncryptionDecryptionService encryptionDecryptionService;

    Logger logger = LoggerFactory.getLogger(InnerClass.class);

        @Override
        public void run(String... args) throws Exception {
            String plainText = "Abhinav";
            String hashedText = encryptionDecryptionService.hashData(plainText);
            String encrypetedText = encryptionDecryptionService.encryptData(plainText);
            String decryptedText = encryptionDecryptionService.decryptData(encrypetedText);

            logger.info("Plain Text: {}", plainText);
            logger.info("SHA 256 Hashed Text: {}", hashedText);
            logger.info("PBEMD5AndDES Encrypted Text: {}", encrypetedText);
            logger.info("PBEMD5AndDES Decrypted Text: {}", decryptedText);

        }

    }

}
