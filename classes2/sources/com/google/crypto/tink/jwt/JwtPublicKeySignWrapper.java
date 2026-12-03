package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MonitoringClient;
import com.google.crypto.tink.internal.MonitoringUtil;
import com.google.crypto.tink.internal.MutableMonitoringRegistry;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class JwtPublicKeySignWrapper implements PrimitiveWrapper<JwtPublicKeySign, JwtPublicKeySign> {
    public static final JwtPublicKeySignWrapper a = new JwtPublicKeySignWrapper();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static class WrappedJwtPublicKeySign implements JwtPublicKeySign {
        public final JwtPublicKeySign a;
        public final int b;
        public final MonitoringClient.Logger c;

        public WrappedJwtPublicKeySign(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) {
            this.a = (JwtPublicKeySign) primitiveFactory.a(keysetHandleInterface.b());
            this.b = keysetHandleInterface.b().getId();
            if (monitoringAnnotations.a()) {
                this.c = MonitoringUtil.a;
            } else {
                this.c = MutableMonitoringRegistry.b().a().a(keysetHandleInterface, monitoringAnnotations, "jwtsign", "sign");
            }
        }
    }

    public static void d(PrimitiveRegistry.Builder builder) throws GeneralSecurityException {
        builder.g(a);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return JwtPublicKeySign.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return JwtPublicKeySign.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public JwtPublicKeySign c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) {
        return new WrappedJwtPublicKeySign(keysetHandleInterface, monitoringAnnotations, primitiveFactory);
    }
}
