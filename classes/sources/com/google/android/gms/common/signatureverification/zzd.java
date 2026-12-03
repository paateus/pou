package com.google.android.gms.common.signatureverification;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzd {
    public static SignatureVerificationConfiguration a;

    public static synchronized void a(SignatureVerificationConfiguration signatureVerificationConfiguration) {
        if (a != null) {
            throw new IllegalStateException("Redundantly setting SignatureVerificationConfiguration");
        }
        a = signatureVerificationConfiguration;
    }

    public static synchronized SignatureVerificationConfiguration c() {
        try {
            if (a == null) {
                a(new zzb());
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
