package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.Validators;
import com.vungle.ads.internal.protos.Sdk;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesGcmJceUtil {
    public static final ThreadLocal a = new ThreadLocal<Cipher>() { // from class: com.google.crypto.tink.aead.internal.AesGcmJceUtil.1
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) EngineFactory.b.a("AES/GCM/NoPadding");
            } catch (GeneralSecurityException e) {
                jr3.a(e);
                return null;
            }
        }
    };

    private AesGcmJceUtil() {
    }

    public static AlgorithmParameterSpec a(byte[] bArr) {
        return b(bArr, 0, bArr.length);
    }

    public static AlgorithmParameterSpec b(byte[] bArr, int i, int i2) {
        Integer numC = Util.c();
        return (numC == null || numC.intValue() > 19) ? new GCMParameterSpec(Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, bArr, i, i2) : new IvParameterSpec(bArr, i, i2);
    }

    public static SecretKey c(byte[] bArr) throws InvalidAlgorithmParameterException {
        Validators.a(bArr.length);
        return new SecretKeySpec(bArr, "AES");
    }

    public static Cipher d() {
        return (Cipher) a.get();
    }
}
