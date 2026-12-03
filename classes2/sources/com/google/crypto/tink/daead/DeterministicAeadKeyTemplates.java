package com.google.crypto.tink.daead;

import com.google.crypto.tink.proto.AesSivKeyFormat;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Deprecated
/* loaded from: /content/classes2.dex */
public final class DeterministicAeadKeyTemplates {
    public static final KeyTemplate a = a(64);

    private DeterministicAeadKeyTemplates() {
    }

    public static KeyTemplate a(int i) {
        return (KeyTemplate) KeyTemplate.b0().D(((AesSivKeyFormat) AesSivKeyFormat.X().B(i).build()).toByteString()).C(AesSivKeyManager.d()).B(OutputPrefixType.TINK).build();
    }
}
