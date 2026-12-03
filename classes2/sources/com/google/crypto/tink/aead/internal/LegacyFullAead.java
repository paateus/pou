package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.util.Bytes;
import defpackage.av3;
import defpackage.i71;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class LegacyFullAead implements Aead {
    public final Aead a;
    public final byte[] b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.aead.internal.LegacyFullAead$1, reason: invalid class name */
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

    public LegacyFullAead(Aead aead, byte[] bArr) {
        this.a = aead;
        if (bArr.length == 0 || bArr.length == 5) {
            this.b = bArr;
        } else {
            kn.a("identifier has an invalid length");
            throw null;
        }
    }

    public static Aead c(Aead aead, Bytes bytes) {
        return new LegacyFullAead(aead, bytes.d());
    }

    public static Aead d(LegacyProtoKey legacyProtoKey) throws GeneralSecurityException {
        byte[] bArrD;
        ProtoKeySerialization protoKeySerializationE = legacyProtoKey.e(InsecureSecretKeyAccess.a());
        Aead aead = (Aead) KeyManagerRegistry.d().a(protoKeySerializationE.f(), Aead.class).d(protoKeySerializationE.g());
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
        return new LegacyFullAead(aead, bArrD);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.b;
        int length = bArr3.length;
        Aead aead = this.a;
        return length == 0 ? aead.a(bArr, bArr2) : com.google.crypto.tink.subtle.Bytes.a(bArr3, aead.a(bArr, bArr2));
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.b;
        if (bArr3.length == 0) {
            return this.a.b(bArr, bArr2);
        }
        if (Util.e(bArr3, bArr)) {
            return this.a.b(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        av3.a("wrong prefix");
        return null;
    }
}
