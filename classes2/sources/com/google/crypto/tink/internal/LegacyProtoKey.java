package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class LegacyProtoKey extends Key {
    public final ProtoKeySerialization a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.internal.LegacyProtoKey$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[KeyData.KeyMaterialType.values().length];
            b = iArr;
            try {
                iArr[KeyData.KeyMaterialType.SYMMETRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[OutputPrefixType.values().length];
            a = iArr2;
            try {
                iArr2[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[OutputPrefixType.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[OutputPrefixType.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public LegacyProtoKey(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        f(protoKeySerialization, secretKeyAccess);
        this.a = protoKeySerialization;
    }

    public static Bytes c(ProtoKeySerialization protoKeySerialization) throws GeneralSecurityException {
        if (protoKeySerialization.e().equals(OutputPrefixType.RAW)) {
            return Bytes.a(new byte[0]);
        }
        if (protoKeySerialization.e().equals(OutputPrefixType.TINK)) {
            return OutputPrefixUtil.b(protoKeySerialization.c().intValue());
        }
        if (protoKeySerialization.e().equals(OutputPrefixType.LEGACY) || protoKeySerialization.e().equals(OutputPrefixType.CRUNCHY)) {
            return OutputPrefixUtil.a(protoKeySerialization.c().intValue());
        }
        av3.a("Unknown output prefix type");
        return null;
    }

    public static void f(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        int i = AnonymousClass1.b[protoKeySerialization.d().ordinal()];
        if (i == 1 || i == 2) {
            SecretKeyAccess.b(secretKeyAccess);
        }
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.a.c();
    }

    @Override // com.google.crypto.tink.Key
    public Parameters b() {
        return new LegacyProtoParametersNotForCreation(this.a.f(), this.a.e(), null);
    }

    public Bytes d() {
        return c(this.a);
    }

    public ProtoKeySerialization e(SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        f(this.a, secretKeyAccess);
        return this.a;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static class LegacyProtoParametersNotForCreation extends Parameters {
        public final String a;
        public final OutputPrefixType b;

        public LegacyProtoParametersNotForCreation(String str, OutputPrefixType outputPrefixType) {
            this.a = str;
            this.b = outputPrefixType;
        }

        public static String b(OutputPrefixType outputPrefixType) {
            int i = AnonymousClass1.a[outputPrefixType.ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK";
        }

        @Override // com.google.crypto.tink.Parameters
        public boolean a() {
            return this.b != OutputPrefixType.RAW;
        }

        public String toString() {
            return String.format("(typeUrl=%s, outputPrefixType=%s)", this.a, b(this.b));
        }

        public /* synthetic */ LegacyProtoParametersNotForCreation(String str, OutputPrefixType outputPrefixType, AnonymousClass1 anonymousClass1) {
            this(str, outputPrefixType);
        }
    }
}
