package com.example.encryption_decryption.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.security.MessageDigest;

public class SHA256Util {

    private static final Logger logger = LoggerFactory.getLogger(SHA256Util.class);

    //Generate a sha-256 hash from the given plain text input
    public static String sha256(String plainText) {
        logger.info("Starting SHA-256 hashing process");
        try {
            //create a message digest instance for sha-356
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");

            //convert plain text to bytes and generate the hash
            byte[] hashBytes = messageDigest.digest(plainText.getBytes());
            logger.info("Hash bytes generated");

            // convert byte array to hexadecimal string
            StringBuilder hexString = new StringBuilder();
            for(byte b : hashBytes) {
                hexString.append(String.format("%02x", b));
            }

            logger.info("SHA-256 hashing process completed");
            return hexString.toString();



        } catch(Exception e) {
            logger.error("Error occurred during SHA-256 hashing", e);
            throw new RuntimeException();
        }
    }
}
