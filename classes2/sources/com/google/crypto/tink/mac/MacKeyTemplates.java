package com.google.crypto.tink.mac;

import com.google.crypto.tink.proto.AesCmacKeyFormat;
import com.google.crypto.tink.proto.AesCmacParams;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.HmacKeyFormat;
import com.google.crypto.tink.proto.HmacParams;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Deprecated
/* loaded from: /content/classes2.dex */
public final class MacKeyTemplates {
    public static final KeyTemplate a;
    public static final KeyTemplate b;
    public static final KeyTemplate c;
    public static final KeyTemplate d;
    public static final KeyTemplate e;

    static {
        HashType hashType = HashType.SHA256;
        a = a(32, 16, hashType);
        b = a(32, 32, hashType);
        HashType hashType2 = HashType.SHA512;
        c = a(64, 32, hashType2);
        d = a(64, 64, hashType2);
        e = (KeyTemplate) KeyTemplate.b0().D(((AesCmacKeyFormat) AesCmacKeyFormat.Y().B(32).C((AesCmacParams) AesCmacParams.X().B(16).build()).build()).toByteString()).C("type.googleapis.com/google.crypto.tink.AesCmacKey").B(OutputPrefixType.TINK).build();
    }

    private MacKeyTemplates() {
    }

    public static KeyTemplate a(int i, int i2, HashType hashType) {
        return (KeyTemplate) KeyTemplate.b0().D(((HmacKeyFormat) HmacKeyFormat.a0().C((HmacParams) HmacParams.Z().B(hashType).C(i2).build()).B(i).build()).toByteString()).C(HmacKeyManager.c()).B(OutputPrefixType.TINK).build();
    }
}
