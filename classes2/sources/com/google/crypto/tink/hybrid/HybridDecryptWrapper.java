package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.hybrid.internal.LegacyFullHybridDecrypt;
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
public class HybridDecryptWrapper implements PrimitiveWrapper<HybridDecrypt, HybridDecrypt> {
    public static final HybridDecryptWrapper a = new HybridDecryptWrapper();
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: jx0
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return LegacyFullHybridDecrypt.a((LegacyProtoKey) key);
        }
    }, LegacyProtoKey.class, HybridDecrypt.class);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class HybridDecryptWithId {
        public final HybridDecrypt a;
        public final int b;

        public HybridDecryptWithId(HybridDecrypt hybridDecrypt, int i) {
            this.a = hybridDecrypt;
            this.b = i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class WrappedHybridDecrypt implements HybridDecrypt {
        public final PrefixMap a;
        public final MonitoringClient.Logger b;

        public WrappedHybridDecrypt(PrefixMap prefixMap, MonitoringClient.Logger logger) {
            this.a = prefixMap;
            this.b = logger;
        }
    }

    private static Bytes d(Key key) throws GeneralSecurityException {
        if (key instanceof HybridPrivateKey) {
            return ((HybridPrivateKey) key).c();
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
        return HybridDecrypt.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return HybridDecrypt.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public HybridDecrypt c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) throws GeneralSecurityException {
        PrefixMap.Builder builder = new PrefixMap.Builder();
        for (int i = 0; i < keysetHandleInterface.size(); i++) {
            KeysetHandleInterface.Entry entryA = keysetHandleInterface.a(i);
            if (entryA.c().equals(KeyStatus.b)) {
                builder.b(d(entryA.getKey()), new HybridDecryptWithId((HybridDecrypt) primitiveFactory.a(entryA), entryA.getId()));
            }
        }
        return new WrappedHybridDecrypt(builder.a(), !monitoringAnnotations.a() ? MutableMonitoringRegistry.b().a().a(keysetHandleInterface, monitoringAnnotations, "hybrid_decrypt", "decrypt") : MonitoringUtil.a);
    }
}
