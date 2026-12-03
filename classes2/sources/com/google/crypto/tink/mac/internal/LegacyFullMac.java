package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Mac;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.subtle.Bytes;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LegacyFullMac implements Mac {
    public static final byte[] d = {0};
    public final Mac a;
    public final OutputPrefixType b;
    public final byte[] c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.mac.internal.LegacyFullMac$1, reason: invalid class name */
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

    public LegacyFullMac(Mac mac, OutputPrefixType outputPrefixType, byte[] bArr) {
        this.a = mac;
        this.b = outputPrefixType;
        this.c = bArr;
    }

    public static Mac c(LegacyProtoKey legacyProtoKey) throws GeneralSecurityException {
        byte[] bArrD;
        ProtoKeySerialization protoKeySerializationE = legacyProtoKey.e(InsecureSecretKeyAccess.a());
        Mac mac = (Mac) KeyManagerRegistry.d().a(protoKeySerializationE.f(), Mac.class).d(protoKeySerializationE.g());
        OutputPrefixType outputPrefixTypeE = protoKeySerializationE.e();
        int i = AnonymousClass1.a[outputPrefixTypeE.ordinal()];
        if (i == 1) {
            bArrD = OutputPrefixUtil.a.d();
        } else if (i == 2 || i == 3) {
            bArrD = OutputPrefixUtil.a(legacyProtoKey.a().intValue()).d();
        } else {
            if (i != 4) {
                av3.a("unknown output prefix type");
                return null;
            }
            bArrD = OutputPrefixUtil.b(legacyProtoKey.a().intValue()).d();
        }
        return new LegacyFullMac(mac, outputPrefixTypeE, bArrD);
    }

    @Override // com.google.crypto.tink.Mac
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 10) {
            av3.a("tag too short");
            return;
        }
        if (this.b.equals(OutputPrefixType.LEGACY)) {
            bArr2 = Bytes.a(bArr2, d);
        }
        byte[] bArr3 = new byte[0];
        if (!this.b.equals(OutputPrefixType.RAW)) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            bArr = Arrays.copyOfRange(bArr, 5, bArr.length);
            bArr3 = bArrCopyOf;
        }
        if (Arrays.equals(this.c, bArr3)) {
            this.a.a(bArr, bArr2);
        } else {
            av3.a("wrong prefix");
        }
    }

    @Override // com.google.crypto.tink.Mac
    public byte[] b(byte[] bArr) throws GeneralSecurityException {
        if (this.b.equals(OutputPrefixType.LEGACY)) {
            bArr = Bytes.a(bArr, d);
        }
        return Bytes.a(this.c, this.a.b(bArr));
    }
}
