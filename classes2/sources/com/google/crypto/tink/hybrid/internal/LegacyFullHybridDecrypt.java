package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.errorprone.annotations.Immutable;
import defpackage.i71;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class LegacyFullHybridDecrypt implements HybridDecrypt {
    public final HybridDecrypt a;
    public final byte[] b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.hybrid.internal.LegacyFullHybridDecrypt$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            a = iArr;
            try {
                iArr[OutputPrefixType.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[OutputPrefixType.CRUNCHY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[OutputPrefixType.TINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public LegacyFullHybridDecrypt(HybridDecrypt hybridDecrypt, byte[] bArr) {
        this.a = hybridDecrypt;
        this.b = bArr;
    }

    public static HybridDecrypt a(LegacyProtoKey legacyProtoKey) throws GeneralSecurityException {
        byte[] bArrD;
        ProtoKeySerialization protoKeySerializationE = legacyProtoKey.e(InsecureSecretKeyAccess.a());
        HybridDecrypt hybridDecrypt = (HybridDecrypt) KeyManagerRegistry.d().a(protoKeySerializationE.f(), HybridDecrypt.class).d(protoKeySerializationE.g());
        OutputPrefixType outputPrefixTypeE = protoKeySerializationE.e();
        int i = AnonymousClass1.a[outputPrefixTypeE.ordinal()];
        if (i == 1) {
            bArrD = OutputPrefixUtil.a.d();
        } else if (i == 2 || i == 3) {
            bArrD = OutputPrefixUtil.a(legacyProtoKey.a().intValue()).d();
        } else {
            if (i != 4) {
                i71.a("unknown output prefix type ", outputPrefixTypeE);
                return null;
            }
            bArrD = OutputPrefixUtil.b(legacyProtoKey.a().intValue()).d();
        }
        return new LegacyFullHybridDecrypt(hybridDecrypt, bArrD);
    }
}
