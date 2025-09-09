package com.example.encryption_decryption.service;

import com.example.encryption_decryption.utils.PBEWithMD5AndDESUtil;
import com.example.encryption_decryption.utils.SHA256Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EncryptionDecryptionService {
    private static final Logger logger = LoggerFactory.getLogger(EncryptionDecryptionService.class);

    // static password for PBEWithMD5AndDES encryption/decryption
    private static final String PASSWORD = "odutmvkservs";

    //encrypts the give plain text using PBEWithMD5AndDES algorithm
    public String encryptData(String plainText) {
        logger.info("calling encrypt method");
        try {
            return PBEWithMD5AndDESUtil.encrypt(plainText, PASSWORD);

        }catch (Exception e){
            logger.error("Error occurred during encryption", e);
            throw new RuntimeException(e);
        }
    }
    // decrypt the encrypted text to plain text using PBEWithMD5AndDES algorithm
    public String decryptData(String encryptedText) {
        logger.info("calling decrypt method");
        try{
            return PBEWithMD5AndDESUtil.decrypt(encryptedText, PASSWORD);
        } catch (Exception e) {
            logger.error("Error occurred during decryption", e);
            throw new RuntimeException(e);
        }
    }
    //haash the given plain text using SHA-256 algorithm
    public String hashData(String plainText) {
        return SHA256Util.sha256(plainText);
    }
}
