package com.example.encryption_decryption.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import java.security.spec.KeySpec;
import java.util.Base64;

public class PBEWithMD5AndDESUtil {

    private static final Logger logger = LoggerFactory.getLogger(PBEWithMD5AndDESUtil.class);

    //Encryption and Decryption using PBEWithMD5AndDES algorithm
    private static final String ALGORITHM = "PBEWithMD5AndDES";

    //Salt value and iteration count(for key strengthening) for key generation
    private static final String SALT = "12345678";
    private static final int ITERATION_COUNT = 19;

    //Encrypt the given plain text using the Password-based encryption
    public static String encrypt(String plainText, String password) throws Exception {
        logger.info("Starting encryption process");

        //Generate key specification from password
        KeySpec keySpec = new PBEKeySpec(password.toCharArray());
        SecretKey key = SecretKeyFactory.getInstance(ALGORITHM).generateSecret(keySpec);
        logger.info("Secret key generated");

        //Initializing cipher for encryption mode with parameters
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, key, new PBEParameterSpec(SALT.getBytes(), ITERATION_COUNT));
        logger.info("cipher initialized for encryption");

        //Perform encryption and encode the result to base 64 string
        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
        logger.info("encrypiton process completed");
        return Base64.getEncoder().encodeToString(encryptedBytes);

    }

    //Decrypt the given encrypted text using the Password Based Encryption
    public static String decrypt (String encryptedText, String password) throws Exception {
        logger.info("Starting decryption process");

        //Genertate key specification from password
        KeySpec keySpec = new PBEKeySpec(password.toCharArray());
        SecretKey key = SecretKeyFactory.getInstance(ALGORITHM).generateSecret(keySpec);
        logger.info("Secret key generated");

        //intializing cipher for decryption mode wiht parameter
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, key, new PBEParameterSpec(SALT.getBytes(), ITERATION_COUNT));
        logger.info("cipher initialized for decryption");

        //perform decryption
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
        logger.info("Decryption process completed successfully");
        return new String (decryptedBytes);
    }
}
