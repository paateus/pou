package com.google.crypto.tink.daead;

import com.google.crypto.tink.DeterministicAead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.daead.internal.LegacyFullDeterministicAead;
import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MonitoringClient;
import com.google.crypto.tink.internal.MonitoringUtil;
import com.google.crypto.tink.internal.MutableMonitoringRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrefixMap;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class DeterministicAeadWrapper implements PrimitiveWrapper<DeterministicAead, DeterministicAead> {
    public static final DeterministicAeadWrapper a = new DeterministicAeadWrapper();
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: c60
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return LegacyFullDeterministicAead.a((LegacyProtoKey) key);
        }
    }, LegacyProtoKey.class, DeterministicAead.class);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class DeterministicAeadWithId {
        public final DeterministicAead a;
        public final int b;

        public DeterministicAeadWithId(DeterministicAead deterministicAead, int i) {
            this.a = deterministicAead;
            this.b = i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class WrappedDeterministicAead implements DeterministicAead {
        public final DeterministicAeadWithId a;
        public final PrefixMap b;
        public final MonitoringClient.Logger c;
        public final MonitoringClient.Logger d;

        public WrappedDeterministicAead(DeterministicAeadWithId deterministicAeadWithId, PrefixMap prefixMap, MonitoringClient.Logger logger, MonitoringClient.Logger logger2) {
            this.a = deterministicAeadWithId;
            this.b = prefixMap;
            this.c = logger;
            this.d = logger2;
        }
    }

    private static Bytes d(Key key) throws GeneralSecurityException {
        if (key instanceof DeterministicAeadKey) {
            return ((DeterministicAeadKey) key).c();
        }
        if (key instanceof LegacyProtoKey) {
            return ((LegacyProtoKey) key).d();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + key.getClass().getName() + " with parameters " + key.b());
    }

    public static void e() {
        MutablePrimitiveRegistry.b().d(a);
        MutablePrimitiveRegistry.b().c(b);
    }

    public static void f(PrimitiveRegistry.Builder builder) throws GeneralSecurityException {
        builder.g(a);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return DeterministicAead.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return DeterministicAead.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public DeterministicAead c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) throws GeneralSecurityException {
        MonitoringClient.Logger loggerA;
        MonitoringClient.Logger loggerA2;
        PrefixMap.Builder builder = new PrefixMap.Builder();
        for (int i = 0; i < keysetHandleInterface.size(); i++) {
            KeysetHandleInterface.Entry entryA = keysetHandleInterface.a(i);
            if (entryA.c().equals(KeyStatus.b)) {
                builder.b(d(entryA.getKey()), new DeterministicAeadWithId((DeterministicAead) primitiveFactory.a(entryA), entryA.getId()));
            }
        }
        if (monitoringAnnotations.a()) {
            loggerA = MonitoringUtil.a;
            loggerA2 = loggerA;
        } else {
            MonitoringClient monitoringClientA = MutableMonitoringRegistry.b().a();
            loggerA = monitoringClientA.a(keysetHandleInterface, monitoringAnnotations, "daead", "encrypt");
            loggerA2 = monitoringClientA.a(keysetHandleInterface, monitoringAnnotations, "daead", "decrypt");
        }
        return new WrappedDeterministicAead(new DeterministicAeadWithId((DeterministicAead) primitiveFactory.a(keysetHandleInterface.b()), keysetHandleInterface.b().getId()), builder.a(), loggerA, loggerA2);
    }
}
