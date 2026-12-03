package com.google.crypto.tink.mac;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrefixMap;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ChunkedMacWrapper implements PrimitiveWrapper<ChunkedMac, ChunkedMac> {
    public static final ChunkedMacWrapper a = new ChunkedMacWrapper();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static class WrappedChunkedMac implements ChunkedMac {
        public final PrefixMap a;
        public final ChunkedMac b;

        public WrappedChunkedMac(PrefixMap prefixMap, ChunkedMac chunkedMac) {
            this.a = prefixMap;
            this.b = chunkedMac;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class WrappedChunkedMacVerification implements ChunkedMacVerification {
    }

    private ChunkedMacWrapper() {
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
    }

    public static void f(PrimitiveRegistry.Builder builder) throws GeneralSecurityException {
        builder.g(a);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return ChunkedMac.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return ChunkedMac.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public ChunkedMac c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) throws GeneralSecurityException {
        KeysetHandleInterface.Entry entryB = keysetHandleInterface.b();
        if (entryB == null) {
            av3.a("no primary in primitive set");
            return null;
        }
        PrefixMap.Builder builder = new PrefixMap.Builder();
        for (int i = 0; i < keysetHandleInterface.size(); i++) {
            KeysetHandleInterface.Entry entryA = keysetHandleInterface.a(i);
            if (entryA.c().equals(KeyStatus.b)) {
                builder.b(d(entryA.getKey()), (ChunkedMac) primitiveFactory.a(entryA));
            }
        }
        return new WrappedChunkedMac(builder.a(), (ChunkedMac) primitiveFactory.a(entryB));
    }
}
