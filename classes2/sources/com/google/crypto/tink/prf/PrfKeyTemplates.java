package com.google.crypto.tink.prf;

import com.google.crypto.tink.proto.AesCmacPrfKeyFormat;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.HkdfPrfKeyFormat;
import com.google.crypto.tink.proto.HkdfPrfParams;
import com.google.crypto.tink.proto.HmacPrfKeyFormat;
import com.google.crypto.tink.proto.HmacPrfParams;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Deprecated
/* loaded from: /content/classes2.dex */
public final class PrfKeyTemplates {
    public static final KeyTemplate a = b();
    public static final KeyTemplate b = c(32, HashType.SHA256);
    public static final KeyTemplate c = c(64, HashType.SHA512);
    public static final KeyTemplate d = a();

    private PrfKeyTemplates() {
    }

    public static KeyTemplate a() {
        return (KeyTemplate) KeyTemplate.b0().C(AesCmacPrfKeyManager.d()).D(((AesCmacPrfKeyFormat) AesCmacPrfKeyFormat.X().B(32).build()).toByteString()).B(OutputPrefixType.RAW).build();
    }

    public static KeyTemplate b() {
        return (KeyTemplate) KeyTemplate.b0().D(((HkdfPrfKeyFormat) HkdfPrfKeyFormat.Z().B(32).C(HkdfPrfParams.Z().B(HashType.SHA256)).build()).toByteString()).C(HkdfPrfKeyManager.j()).B(OutputPrefixType.RAW).build();
    }

    public static KeyTemplate c(int i, HashType hashType) {
        return (KeyTemplate) KeyTemplate.b0().C(HmacPrfKeyManager.c()).D(((HmacPrfKeyFormat) HmacPrfKeyFormat.Z().C((HmacPrfParams) HmacPrfParams.X().B(hashType).build()).B(i).build()).toByteString()).B(OutputPrefixType.RAW).build();
    }
}
