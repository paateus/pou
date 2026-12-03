package com.google.crypto.tink.integration.android;

import com.google.crypto.tink.Aead;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.av3;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidKeystore {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AeadImpl implements Aead {
        public final SecretKey a;

        public AeadImpl(String str, KeyStore keyStore) throws InvalidKeyException {
            SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
            this.a = secretKey;
            if (secretKey != null) {
                return;
            }
            throw new InvalidKeyException("Keystore cannot load the key with ID: " + str);
        }

        @Override // com.google.crypto.tink.Aead
        public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 2147483619) {
                av3.a("plaintext too long");
                return null;
            }
            byte[] bArr3 = new byte[bArr.length + 28];
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, this.a);
            cipher.updateAAD(bArr2);
            if (cipher.doFinal(bArr, 0, bArr.length, bArr3, 12) != bArr.length + 16) {
                av3.a("encryption failed: bytesWritten is wrong");
                return null;
            }
            byte[] iv = cipher.getIV();
            if (iv.length == 12) {
                System.arraycopy(iv, 0, bArr3, 0, 12);
                return bArr3;
            }
            av3.a("IV has unexpected length");
            return null;
        }

        @Override // com.google.crypto.tink.Aead
        public byte[] b(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
            if (bArr.length < 28) {
                throw new BadPaddingException("ciphertext too short");
            }
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, bArr, 0, 12);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, this.a, gCMParameterSpec);
            cipher.updateAAD(bArr2);
            return cipher.doFinal(bArr, 12, bArr.length - 12);
        }
    }

    private AndroidKeystore() {
    }

    public static Aead a(String str) {
        return new AeadImpl(str, b());
    }

    public static KeyStore b() throws GeneralSecurityException, IOException {
        if (!c()) {
            t72.a("Need Android Keystore on Android M or newer");
            return null;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore;
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }

    public static boolean c() {
        return true;
    }
}
