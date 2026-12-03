package com.google.crypto.tink.integration.android;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.KmsClient;
import com.google.crypto.tink.subtle.Random;
import com.google.crypto.tink.subtle.Validators;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidKeystoreKmsClient implements KmsClient {
    public static final Object b = new Object();
    public final String a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public String a = null;

        public Builder() {
            if (AndroidKeystoreKmsClient.d()) {
                return;
            }
            t72.a("need Android Keystore on Android M or newer");
            throw null;
        }
    }

    public AndroidKeystoreKmsClient() {
        this(new Builder());
    }

    public static boolean d() {
        return true;
    }

    public static Aead e(Aead aead) throws KeyStoreException {
        byte[] bArrA = Random.a(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrA, aead.b(aead.a(bArrA, bArr), bArr))) {
            return aead;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    @Override // com.google.crypto.tink.KmsClient
    public boolean a(String str) {
        String str2 = this.a;
        if (str2 == null || !str2.equals(str)) {
            return this.a == null && str.toLowerCase(Locale.US).startsWith("android-keystore://");
        }
        return true;
    }

    @Override // com.google.crypto.tink.KmsClient
    public Aead b(String str) throws GeneralSecurityException {
        Aead aeadE;
        String str2 = this.a;
        if (str2 != null && !str2.equals(str)) {
            throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.a, str));
        }
        try {
            synchronized (b) {
                aeadE = e(new AndroidKeystoreAesGcm(Validators.b("android-keystore://", str)));
            }
            return aeadE;
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }

    public AndroidKeystoreKmsClient(Builder builder) {
        this.a = builder.a;
    }
}
