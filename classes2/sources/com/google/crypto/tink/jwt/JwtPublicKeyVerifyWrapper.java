package com.google.crypto.tink.jwt;

import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MonitoringClient;
import com.google.crypto.tink.internal.MonitoringUtil;
import com.google.crypto.tink.internal.MutableMonitoringRegistry;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class JwtPublicKeyVerifyWrapper implements PrimitiveWrapper<JwtPublicKeyVerify, JwtPublicKeyVerify> {
    public static final JwtPublicKeyVerifyWrapper a = new JwtPublicKeyVerifyWrapper();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class JwtPublicKeyVerifyWithId {
        public final JwtPublicKeyVerify a;
        public final int b;

        public JwtPublicKeyVerifyWithId(JwtPublicKeyVerify jwtPublicKeyVerify, int i) {
            this.a = jwtPublicKeyVerify;
            this.b = i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static class WrappedJwtPublicKeyVerify implements JwtPublicKeyVerify {
        public final MonitoringClient.Logger a;
        public final List b;

        public WrappedJwtPublicKeyVerify(MonitoringClient.Logger logger, List list) {
            this.a = logger;
            this.b = list;
        }
    }

    public static void d(PrimitiveRegistry.Builder builder) throws GeneralSecurityException {
        builder.g(a);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return JwtPublicKeyVerify.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return JwtPublicKeyVerify.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public JwtPublicKeyVerify c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) {
        ArrayList arrayList = new ArrayList(keysetHandleInterface.size());
        for (int i = 0; i < keysetHandleInterface.size(); i++) {
            KeysetHandleInterface.Entry entryA = keysetHandleInterface.a(i);
            if (entryA.c().equals(KeyStatus.b)) {
                arrayList.add(new JwtPublicKeyVerifyWithId((JwtPublicKeyVerify) primitiveFactory.a(entryA), entryA.getId()));
            }
        }
        return new WrappedJwtPublicKeyVerify(!monitoringAnnotations.a() ? MutableMonitoringRegistry.b().a().a(keysetHandleInterface, monitoringAnnotations, "jwtverify", "verify") : MonitoringUtil.a, arrayList);
    }
}
