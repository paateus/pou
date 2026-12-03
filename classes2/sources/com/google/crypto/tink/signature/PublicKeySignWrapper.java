package com.google.crypto.tink.signature;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.PublicKeySign;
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
import com.google.crypto.tink.signature.internal.LegacyFullSign;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class PublicKeySignWrapper implements PrimitiveWrapper<PublicKeySign, PublicKeySign> {
    public static final PublicKeySignWrapper a = new PublicKeySignWrapper();
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: qy1
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return LegacyFullSign.b((LegacyProtoKey) key);
        }
    }, LegacyProtoKey.class, PublicKeySign.class);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class PublicKeySignWithId {
        public final PublicKeySign a;
        public final int b;

        public PublicKeySignWithId(PublicKeySign publicKeySign, int i) {
            this.a = publicKeySign;
            this.b = i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class WrappedPublicKeySign implements PublicKeySign {
        public final PublicKeySignWithId a;
        public final MonitoringClient.Logger b;

        public WrappedPublicKeySign(PublicKeySignWithId publicKeySignWithId, MonitoringClient.Logger logger) {
            this.a = publicKeySignWithId;
            this.b = logger;
        }

        @Override // com.google.crypto.tink.PublicKeySign
        public byte[] a(byte[] bArr) throws GeneralSecurityException {
            try {
                byte[] bArrA = this.a.a.a(bArr);
                this.b.c(this.a.b, bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e) {
                this.b.b();
                throw e;
            }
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
        return PublicKeySign.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return PublicKeySign.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public PublicKeySign c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) {
        return new WrappedPublicKeySign(new PublicKeySignWithId((PublicKeySign) primitiveFactory.a(keysetHandleInterface.b()), keysetHandleInterface.b().getId()), !monitoringAnnotations.a() ? MutableMonitoringRegistry.b().a().a(keysetHandleInterface, monitoringAnnotations, "public_key_sign", "sign") : MonitoringUtil.a);
    }
}
