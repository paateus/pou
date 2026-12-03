package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.hybrid.internal.LegacyFullHybridEncrypt;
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
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class HybridEncryptWrapper implements PrimitiveWrapper<HybridEncrypt, HybridEncrypt> {
    public static final HybridEncryptWrapper a = new HybridEncryptWrapper();
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: kx0
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return LegacyFullHybridEncrypt.a((LegacyProtoKey) key);
        }
    }, LegacyProtoKey.class, HybridEncrypt.class);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class HybridEncryptWithId {
        public final HybridEncrypt a;
        public final int b;

        public HybridEncryptWithId(HybridEncrypt hybridEncrypt, int i) {
            this.a = hybridEncrypt;
            this.b = i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class WrappedHybridEncrypt implements HybridEncrypt {
        public final HybridEncryptWithId a;
        public final MonitoringClient.Logger b;

        public WrappedHybridEncrypt(HybridEncryptWithId hybridEncryptWithId, MonitoringClient.Logger logger) {
            this.a = hybridEncryptWithId;
            this.b = logger;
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
        return HybridEncrypt.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return HybridEncrypt.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public HybridEncrypt c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) {
        MonitoringClient.Logger loggerA = !monitoringAnnotations.a() ? MutableMonitoringRegistry.b().a().a(keysetHandleInterface, monitoringAnnotations, "hybrid_encrypt", "encrypt") : MonitoringUtil.a;
        KeysetHandleInterface.Entry entryB = keysetHandleInterface.b();
        return new WrappedHybridEncrypt(new HybridEncryptWithId((HybridEncrypt) primitiveFactory.a(entryB), entryB.getId()), loggerA);
    }
}
