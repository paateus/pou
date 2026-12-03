package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.keyderivation.KeysetDeriver;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class KeysetDeriverWrapper implements PrimitiveWrapper<KeyDeriver, KeysetDeriver> {
    public static final KeysetDeriverWrapper a = new KeysetDeriverWrapper();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class DeriverWithId {
        public final KeyDeriver a;
        public final int b;
        public final boolean c;

        public DeriverWithId(KeyDeriver keyDeriver, int i, boolean z) {
            this.a = keyDeriver;
            this.b = i;
            this.c = z;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static class WrappedKeysetDeriver implements KeysetDeriver {
        public final List a;

        public WrappedKeysetDeriver(List list) {
            this.a = list;
        }
    }

    public static void d(PrimitiveRegistry.Builder builder) throws GeneralSecurityException {
        builder.g(a);
    }

    private static void e(KeysetHandleInterface keysetHandleInterface) throws GeneralSecurityException {
        if (keysetHandleInterface.b() != null) {
            return;
        }
        av3.a("Primitive set has no primary.");
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return KeysetDeriver.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class b() {
        return KeyDeriver.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public KeysetDeriver c(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) throws GeneralSecurityException {
        e(keysetHandleInterface);
        ArrayList arrayList = new ArrayList(keysetHandleInterface.size());
        for (int i = 0; i < keysetHandleInterface.size(); i++) {
            KeysetHandleInterface.Entry entryA = keysetHandleInterface.a(i);
            if (entryA.c().equals(KeyStatus.b)) {
                arrayList.add(new DeriverWithId((KeyDeriver) primitiveFactory.a(entryA), entryA.getId(), entryA.a()));
            }
        }
        return new WrappedKeysetDeriver(arrayList);
    }
}
