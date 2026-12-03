package com.google.crypto.tink.internal;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class ProtoKeySerialization implements Serialization {
    public final String a;
    public final Bytes b;
    public final ByteString c;
    public final KeyData.KeyMaterialType d;
    public final OutputPrefixType e;
    public final Integer f;

    public ProtoKeySerialization(String str, Bytes bytes, ByteString byteString, KeyData.KeyMaterialType keyMaterialType, OutputPrefixType outputPrefixType, Integer num) {
        this.a = str;
        this.b = bytes;
        this.c = byteString;
        this.d = keyMaterialType;
        this.e = outputPrefixType;
        this.f = num;
    }

    public static ProtoKeySerialization b(String str, ByteString byteString, KeyData.KeyMaterialType keyMaterialType, OutputPrefixType outputPrefixType, Integer num) throws GeneralSecurityException {
        if (outputPrefixType == OutputPrefixType.RAW) {
            if (num != null) {
                av3.a("Keys with output prefix type raw should not have an id requirement.");
                return null;
            }
        } else if (num == null) {
            av3.a("Keys with output prefix type different from raw should have an id requirement.");
            return null;
        }
        return new ProtoKeySerialization(str, Util.b(str), byteString, keyMaterialType, outputPrefixType, num);
    }

    @Override // com.google.crypto.tink.internal.Serialization
    public Bytes a() {
        return this.b;
    }

    public Integer c() {
        return this.f;
    }

    public KeyData.KeyMaterialType d() {
        return this.d;
    }

    public OutputPrefixType e() {
        return this.e;
    }

    public String f() {
        return this.a;
    }

    public ByteString g() {
        return this.c;
    }
}
