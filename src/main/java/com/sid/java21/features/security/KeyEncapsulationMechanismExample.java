package com.sid.java21.features.security;

import javax.crypto.KEM;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Arrays;

/**
 * Java 21: Key Encapsulation Mechanism API (JEP 452), using the JDK DHKEM implementation.
 */
public class KeyEncapsulationMechanismExample {
    public static void main(String[] args) throws Exception {
        KeyPair keyPair = KeyPairGenerator.getInstance("X25519").generateKeyPair();
        KEM kem = KEM.getInstance("DHKEM");
        KEM.Encapsulated encapsulated = kem.newEncapsulator(keyPair.getPublic()).encapsulate();
        var senderKey = encapsulated.key();
        var receiverKey = kem.newDecapsulator(keyPair.getPrivate()).decapsulate(encapsulated.encapsulation());
        System.out.println("Algorithm: " + kem.getAlgorithm());
        System.out.println("Shared secrets match: " + Arrays.equals(senderKey.getEncoded(), receiverKey.getEncoded()));
        System.out.println("Secret length: " + senderKey.getEncoded().length + " bytes");
    }
}