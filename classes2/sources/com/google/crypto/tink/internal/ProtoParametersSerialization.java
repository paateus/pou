package com.google.crypto.tink.internal;

import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class ProtoParametersSerialization implements Serialization {
    public final Bytes a;
    public final KeyTemplate b;

    public ProtoParametersSerialization(KeyTemplate keyTemplate, Bytes bytes) {
        this.b = keyTemplate;
        this.a = bytes;
    }

    public static ProtoParametersSerialization b(KeyTemplate keyTemplate) {
        return new ProtoParametersSerialization(keyTemplate, Util.b(keyTemplate.Z()));
    }

    public static ProtoParametersSerialization c(KeyTemplate keyTemplate) {
        return new ProtoParametersSerialization(keyTemplate, Util.i(keyTemplate.Z()));
    }

    @Override // com.google.crypto.tink.internal.Serialization
    public Bytes a() {
        return this.a;
    }

    public KeyTemplate d() {
        return this.b;
    }
}
