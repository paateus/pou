package com.google.crypto.tink.prf;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MonitoringClient;
import com.google.crypto.tink.internal.MonitoringUtil;
import com.google.crypto.tink.internal.MutableMonitoringRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.prf.internal.LegacyFullPrf;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public class PrfSetWrapper implements PrimitiveWrapper<Prf, PrfSet> {
    public static final PrfSetWrapper a = new PrfSetWrapper();
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: ax1
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return LegacyFullPrf.b((LegacyProtoKey) key);
        }
    }, LegacyProtoKey.class, Prf.class);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class WrappedPrfSet extends PrfSet {
        public final Map a;
        public final int b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @Immutable
        public static class PrfWithMonitoring implements Prf {
            public final Prf a;
            public final int b;
            public final MonitoringClient.Logger c;

            public PrfWithMonitoring(Prf prf, int i, MonitoringClient.Logger logger) {
                this.a = prf;
                this.b = i;
                this.c = logger;
            }

            @Override // com.google.crypto.tink.prf.Prf
            public byte[] a(byte[] bArr, int i) throws GeneralSecurityException {
                try {
                    byte[] bArrA = this.a.a(bArr, i);
                    this.c.c(this.b, bArr.length);
                    return bArrA;
                } catch (GeneralSecurityException e) {
                    this.c.b();
                    throw e;
                }
            }
        }

        public WrappedPrfSet(Map map, int i) {
            this.a = map;
            this.b = i;
        }
    }

    public static void d() {
        MutablePrimitiveRegistry.b().d(a);
        MutablePrimitiveRegistry.b().c(b);
    }

    public static void e(PrimitiveRegistry.Builder builder) throws GeneralSecurityException {
        builder.g(a);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return PrfSet.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return Prf.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public PrfSet c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) throws GeneralSecurityException {
        MonitoringClient.Logger loggerA = !monitoringAnnotations.a() ? MutableMonitoringRegistry.b().a().a(keysetHandleInterface, monitoringAnnotations, "prf", "compute") : MonitoringUtil.a;
        HashMap map = new HashMap();
        int i = 0;
        while (true) {
            if (i >= keysetHandleInterface.size()) {
                return new WrappedPrfSet(map, keysetHandleInterface.b().getId());
            }
            KeysetHandleInterface.Entry entryA = keysetHandleInterface.a(i);
            if (entryA.c().equals(KeyStatus.b)) {
                if ((entryA.getKey() instanceof LegacyProtoKey) && ((LegacyProtoKey) entryA.getKey()).d().c() != 0) {
                    av3.a("Cannot build PrfSet with keys with non-empty output prefix");
                    return null;
                }
                map.put(Integer.valueOf(entryA.getId()), new WrappedPrfSet.PrfWithMonitoring((Prf) primitiveFactory.a(entryA), entryA.getId(), loggerA));
            }
            i++;
        }
    }
}
