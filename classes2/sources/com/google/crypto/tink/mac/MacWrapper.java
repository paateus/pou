package com.google.crypto.tink.mac;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.Mac;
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
import com.google.crypto.tink.mac.internal.LegacyFullMac;
import com.google.crypto.tink.util.Bytes;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class MacWrapper implements PrimitiveWrapper<Mac, Mac> {
    public static final MacWrapper a = new MacWrapper();
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: lb1
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return LegacyFullMac.c((LegacyProtoKey) key);
        }
    }, LegacyProtoKey.class, Mac.class);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class MacWithId {
        public final Mac a;
        public final int b;

        public MacWithId(Mac mac, int i) {
            this.a = mac;
            this.b = i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class WrappedMac implements Mac {
        public final MacWithId a;
        public final PrefixMap b;
        public final MonitoringClient.Logger c;
        public final MonitoringClient.Logger d;

        public WrappedMac(MacWithId macWithId, PrefixMap prefixMap, MonitoringClient.Logger logger, MonitoringClient.Logger logger2) {
            this.a = macWithId;
            this.b = prefixMap;
            this.c = logger;
            this.d = logger2;
        }

        @Override // com.google.crypto.tink.Mac
        public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            for (MacWithId macWithId : this.b.a(bArr)) {
                try {
                    macWithId.a.a(bArr, bArr2);
                    this.d.c(macWithId.b, bArr2.length);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.d.b();
            av3.a("invalid MAC");
        }

        @Override // com.google.crypto.tink.Mac
        public byte[] b(byte[] bArr) throws GeneralSecurityException {
            try {
                byte[] bArrB = this.a.a.b(bArr);
                this.c.c(this.a.b, bArr.length);
                return bArrB;
            } catch (GeneralSecurityException e) {
                this.c.b();
                throw e;
            }
        }
    }

    private static Bytes d(Key key) throws GeneralSecurityException {
        if (key instanceof MacKey) {
            return ((MacKey) key).c();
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
        return Mac.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return Mac.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Mac c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) throws GeneralSecurityException {
        MonitoringClient.Logger logger;
        MonitoringClient.Logger loggerA;
        PrefixMap.Builder builder = new PrefixMap.Builder();
        for (int i = 0; i < keysetHandleInterface.size(); i++) {
            KeysetHandleInterface.Entry entryA = keysetHandleInterface.a(i);
            if (entryA.c().equals(KeyStatus.b)) {
                builder.b(d(entryA.getKey()), new MacWithId((Mac) primitiveFactory.a(entryA), entryA.getId()));
            }
        }
        if (monitoringAnnotations.a()) {
            logger = MonitoringUtil.a;
            loggerA = logger;
        } else {
            MonitoringClient monitoringClientA = MutableMonitoringRegistry.b().a();
            MonitoringClient.Logger loggerA2 = monitoringClientA.a(keysetHandleInterface, monitoringAnnotations, "mac", "compute");
            loggerA = monitoringClientA.a(keysetHandleInterface, monitoringAnnotations, "mac", "verify");
            logger = loggerA2;
        }
        return new WrappedMac(new MacWithId((Mac) primitiveFactory.a(keysetHandleInterface.b()), keysetHandleInterface.b().getId()), builder.a(), logger, loggerA);
    }
}
