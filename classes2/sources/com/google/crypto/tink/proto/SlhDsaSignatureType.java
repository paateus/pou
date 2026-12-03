package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public enum SlhDsaSignatureType implements Internal.EnumLite {
    SLH_DSA_SIGNATURE_TYPE_UNSPECIFIED(0),
    FAST_SIGNING(1),
    SMALL_SIGNATURE(2),
    UNRECOGNIZED(-1);

    public static final Internal.EnumLiteMap f = new Internal.EnumLiteMap<SlhDsaSignatureType>() { // from class: com.google.crypto.tink.proto.SlhDsaSignatureType.1
        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SlhDsaSignatureType findValueByNumber(int i) {
            return SlhDsaSignatureType.e(i);
        }
    };
    public final int a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SlhDsaSignatureTypeVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new SlhDsaSignatureTypeVerifier();

        private SlhDsaSignatureTypeVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return SlhDsaSignatureType.e(i) != null;
        }
    }

    SlhDsaSignatureType(int i) {
        this.a = i;
    }

    public static SlhDsaSignatureType e(int i) {
        if (i == 0) {
            return SLH_DSA_SIGNATURE_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return FAST_SIGNING;
        }
        if (i != 2) {
            return null;
        }
        return SMALL_SIGNATURE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.a;
        }
        kn.a("Can't get the number of an unknown enum value.");
        return 0;
    }
}
