package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.aead.internal.LegacyFullAead;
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
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class AeadWrapper implements PrimitiveWrapper<Aead, Aead> {
    public static final AeadWrapper a = new AeadWrapper();
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: c4
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return LegacyFullAead.d((LegacyProtoKey) key);
        }
    }, LegacyProtoKey.class, Aead.class);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class AeadWithId {
        public final Aead a;
        public final int b;

        public AeadWithId(Aead aead, int i) {
            this.a = aead;
            this.b = i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class WrappedAead implements Aead {
        public final AeadWithId a;
        public final PrefixMap b;
        public final MonitoringClient.Logger c;
        public final MonitoringClient.Logger d;

        public WrappedAead(AeadWithId aeadWithId, PrefixMap prefixMap, MonitoringClient.Logger logger, MonitoringClient.Logger logger2) {
            this.a = aeadWithId;
            this.b = prefixMap;
            this.c = logger;
            this.d = logger2;
        }

        @Override // com.google.crypto.tink.Aead
        public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrA = this.a.a.a(bArr, bArr2);
                this.c.c(this.a.b, bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e) {
                this.c.b();
                throw e;
            }
        }

        @Override // com.google.crypto.tink.Aead
        public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            for (AeadWithId aeadWithId : this.b.a(bArr)) {
                try {
                    byte[] bArrB = aeadWithId.a.b(bArr, bArr2);
                    this.d.c(aeadWithId.b, bArr.length);
                    return bArrB;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.d.b();
            av3.a("decryption failed");
            return null;
        }
    }

    public static Bytes d(Key key) throws GeneralSecurityException {
        if (key instanceof AeadKey) {
            return ((AeadKey) key).c();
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
        return Aead.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return Aead.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Aead c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) throws GeneralSecurityException {
        MonitoringClient.Logger logger;
        MonitoringClient.Logger loggerA;
        PrefixMap.Builder builder = new PrefixMap.Builder();
        for (int i = 0; i < keysetHandleInterface.size(); i++) {
            KeysetHandleInterface.Entry entryA = keysetHandleInterface.a(i);
            if (entryA.c().equals(KeyStatus.b)) {
                builder.b(d(entryA.getKey()), new AeadWithId((Aead) primitiveFactory.a(entryA), entryA.getId()));
            }
        }
        if (monitoringAnnotations.a()) {
            logger = MonitoringUtil.a;
            loggerA = logger;
        } else {
            MonitoringClient monitoringClientA = MutableMonitoringRegistry.b().a();
            MonitoringClient.Logger loggerA2 = monitoringClientA.a(keysetHandleInterface, monitoringAnnotations, "aead", "encrypt");
            loggerA = monitoringClientA.a(keysetHandleInterface, monitoringAnnotations, "aead", "decrypt");
            logger = loggerA2;
        }
        return new WrappedAead(new AeadWithId((Aead) primitiveFactory.a(keysetHandleInterface.b()), keysetHandleInterface.b().getId()), builder.a(), logger, loggerA);
    }
}
