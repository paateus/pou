package com.google.crypto.tink.jwt;

import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MonitoringClient;
import com.google.crypto.tink.internal.MonitoringUtil;
import com.google.crypto.tink.internal.MutableMonitoringRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class JwtMacWrapper implements PrimitiveWrapper<JwtMac, JwtMac> {
    public static final JwtMacWrapper a = new JwtMacWrapper();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class JwtMacWithId {
        public final JwtMac a;
        public final int b;

        public JwtMacWithId(JwtMac jwtMac, int i) {
            this.a = jwtMac;
            this.b = i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static class WrappedJwtMac implements JwtMac {
        public final JwtMacWithId a;
        public final List b;
        public final MonitoringClient.Logger c;
        public final MonitoringClient.Logger d;

        public WrappedJwtMac(JwtMacWithId jwtMacWithId, List list, MonitoringClient.Logger logger, MonitoringClient.Logger logger2) {
            this.a = jwtMacWithId;
            this.b = list;
            this.c = logger;
            this.d = logger2;
        }
    }

    public static void d(KeysetHandleInterface keysetHandleInterface) throws GeneralSecurityException {
        if (keysetHandleInterface.b() != null) {
            return;
        }
        av3.a("Primitive set has no primary.");
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return JwtMac.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return JwtMac.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public JwtMac c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) throws GeneralSecurityException {
        MonitoringClient.Logger logger;
        MonitoringClient.Logger loggerA;
        d(keysetHandleInterface);
        ArrayList arrayList = new ArrayList(keysetHandleInterface.size());
        for (int i = 0; i < keysetHandleInterface.size(); i++) {
            KeysetHandleInterface.Entry entryA = keysetHandleInterface.a(i);
            if (entryA.c().equals(KeyStatus.b)) {
                arrayList.add(new JwtMacWithId((JwtMac) primitiveFactory.a(entryA), entryA.getId()));
            }
        }
        if (monitoringAnnotations.a()) {
            logger = MonitoringUtil.a;
            loggerA = logger;
        } else {
            MonitoringClient monitoringClientA = MutableMonitoringRegistry.b().a();
            MonitoringClient.Logger loggerA2 = monitoringClientA.a(keysetHandleInterface, monitoringAnnotations, "jwtmac", "compute");
            loggerA = monitoringClientA.a(keysetHandleInterface, monitoringAnnotations, "jwtmac", "verify");
            logger = loggerA2;
        }
        return new WrappedJwtMac(new JwtMacWithId((JwtMac) primitiveFactory.a(keysetHandleInterface.b()), keysetHandleInterface.b().getId()), arrayList, logger, loggerA);
    }
}
