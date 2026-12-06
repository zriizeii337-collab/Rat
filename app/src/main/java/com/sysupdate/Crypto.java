package com.sysupdate;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class Crypto {
    private static final byte[] KEY = {
        0x2b, 0x7e, 0x15, 0x16, (byte)0x28, (byte)0xae, (byte)0xd2, (byte)0xa6,
        (byte)0xab, (byte)0xf7, 0x15, (byte)0x88, 0x09, (byte)0xcf, 0x4f, 0x3c,
        0x76, 0x2e, 0x71, 0x60, (byte)0x85, 0x44, (byte)0x8f, 0x2c,
        0x72, (byte)0xd6, 0x3a, 0x4f, (byte)0x9a, 0x77, 0x29, 0x11
    };
    private static final int TAG_BITS = 128;
    private static final int IV_LEN = 12;

    public static String encrypt(byte[] plain) throws Exception {
        byte[] iv = new byte[IV_LEN];
        new java.security.SecureRandom().nextBytes(iv);
        Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
        c.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(KEY, "AES"),
               new GCMParameterSpec(TAG_BITS, iv));
        byte[] ct = c.doFinal(plain);
        byte[] out = new byte[IV_LEN + ct.length];
        System.arraycopy(iv, 0, out, 0, IV_LEN);
        System.arraycopy(ct, 0, out, IV_LEN, ct.length);
        return Base64.encodeToString(out, Base64.NO_WRAP);
    }

    public static byte[] decrypt(String b64) throws Exception {
        byte[] raw = Base64.decode(b64, Base64.NO_WRAP);
        if (raw.length <= IV_LEN) throw new IllegalArgumentException("short ciphertext");
        byte[] iv = new byte[IV_LEN];
        byte[] ct = new byte[raw.length - IV_LEN];
        System.arraycopy(raw, 0, iv, 0, IV_LEN);
        System.arraycopy(raw, IV_LEN, ct, 0, ct.length);
        Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
        c.init(Cipher.DECRYPT_MODE, new SecretKeySpec(KEY, "AES"),
               new GCMParameterSpec(TAG_BITS, iv));
        return c.doFinal(ct);
    }
}
