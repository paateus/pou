package com.google.crypto.tink.prf;

import com.google.crypto.tink.config.TinkFips;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PrfConfig {
    public static final String a = HkdfPrfKeyManager.f();
    public static final String b = HmacPrfKeyManager.c();

    private PrfConfig() {
    }

    public static void a() throws GeneralSecurityException {
        PrfSetWrapper.d();
        HmacPrfKeyManager.f(true);
        if (TinkFips.a()) {
            return;
        }
        AesCmacPrfKeyManager.g(true);
        HkdfPrfKeyManager.i(true);
    }
}
