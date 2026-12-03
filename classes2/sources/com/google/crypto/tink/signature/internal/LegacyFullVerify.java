package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.subtle.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class LegacyFullVerify implements PublicKeyVerify {
    public final PublicKeyVerify a;
    public final byte[] b;
    public final byte[] c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.signature.internal.LegacyFullVerify$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            a = iArr;
            try {
                iArr[OutputPrefixType.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[OutputPrefixType.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public LegacyFullVerify(PublicKeyVerify publicKeyVerify, byte[] bArr, byte[] bArr2) {
        this.a = publicKeyVerify;
        this.b = bArr;
        this.c = bArr2;
    }

    public static PublicKeyVerify b(LegacyProtoKey legacyProtoKey) throws GeneralSecurityException {
        ProtoKeySerialization protoKeySerializationE = legacyProtoKey.e(InsecureSecretKeyAccess.a());
        return new LegacyFullVerify((PublicKeyVerify) KeyManagerRegistry.d().a(protoKeySerializationE.f(), PublicKeyVerify.class).d(protoKeySerializationE.g()), d(protoKeySerializationE), c(protoKeySerializationE));
    }

    public static byte[] c(ProtoKeySerialization protoKeySerialization) {
        return protoKeySerialization.e().equals(OutputPrefixType.LEGACY) ? new byte[]{0} : new byte[0];
    }

    public static byte[] d(ProtoKeySerialization protoKeySerialization) throws GeneralSecurityException {
        int i = AnonymousClass1.a[protoKeySerialization.e().ordinal()];
        if (i == 1 || i == 2) {
            return OutputPrefixUtil.a(protoKeySerialization.c().intValue()).d();
        }
        if (i == 3) {
            return OutputPrefixUtil.b(protoKeySerialization.c().intValue()).d();
        }
        if (i == 4) {
            return OutputPrefixUtil.a.d();
        }
        av3.a("unknown output prefix type");
        return null;
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.b;
        if (bArr3.length == 0 && this.c.length == 0) {
            this.a.a(bArr, bArr2);
            return;
        }
        if (!Util.e(bArr3, bArr)) {
            av3.a("Invalid signature (output prefix mismatch)");
            return;
        }
        byte[] bArr4 = this.c;
        if (bArr4.length != 0) {
            bArr2 = Bytes.a(bArr2, bArr4);
        }
        this.a.a(Arrays.copyOfRange(bArr, this.b.length, bArr.length), bArr2);
    }
}
