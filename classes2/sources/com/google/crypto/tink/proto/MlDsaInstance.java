package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public enum MlDsaInstance implements Internal.EnumLite {
    ML_DSA_UNKNOWN_INSTANCE(0),
    ML_DSA_65(1),
    ML_DSA_87(2),
    UNRECOGNIZED(-1);

    public static final Internal.EnumLiteMap f = new Internal.EnumLiteMap<MlDsaInstance>() { // from class: com.google.crypto.tink.proto.MlDsaInstance.1
        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MlDsaInstance findValueByNumber(int i) {
            return MlDsaInstance.e(i);
        }
    };
    public final int a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class MlDsaInstanceVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new MlDsaInstanceVerifier();

        private MlDsaInstanceVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return MlDsaInstance.e(i) != null;
        }
    }

    MlDsaInstance(int i) {
        this.a = i;
    }

    public static MlDsaInstance e(int i) {
        if (i == 0) {
            return ML_DSA_UNKNOWN_INSTANCE;
        }
        if (i == 1) {
            return ML_DSA_65;
        }
        if (i != 2) {
            return null;
        }
        return ML_DSA_87;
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
