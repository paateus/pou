package com.google.crypto.tink.integration.android;

import android.util.Log;
import com.google.crypto.tink.Aead;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import javax.crypto.BadPaddingException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidKeystoreAesGcm implements Aead {
    public static final String b = "AndroidKeystoreAesGcm";
    public final Aead a;

    public AndroidKeystoreAesGcm(String str) {
        this.a = AndroidKeystore.a(str);
    }

    public static void c() throws InterruptedException {
        try {
            Thread.sleep((int) (Math.random() * 100.0d));
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] bArr, byte[] bArr2) throws InterruptedException {
        try {
            return this.a.a(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e) {
            Log.w(b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            c();
            return this.a.a(bArr, bArr2);
        }
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] bArr, byte[] bArr2) throws BadPaddingException, InterruptedException {
        try {
            return this.a.b(bArr, bArr2);
        } catch (GeneralSecurityException e) {
            e = e;
            Log.w(b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            c();
            return this.a.b(bArr, bArr2);
        } catch (ProviderException e2) {
            e = e2;
            Log.w(b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            c();
            return this.a.b(bArr, bArr2);
        } catch (BadPaddingException e3) {
            throw e3;
        }
    }
}
