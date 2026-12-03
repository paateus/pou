package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.mw0;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class Ed25519PublicKey extends SignaturePublicKey {
    public final Ed25519Parameters a;
    public final Bytes b;
    public final Bytes c;
    public final Integer d;

    public Ed25519PublicKey(Ed25519Parameters ed25519Parameters, Bytes bytes, Bytes bytes2, Integer num) {
        this.a = ed25519Parameters;
        this.b = bytes;
        this.c = bytes2;
        this.d = num;
    }

    public static Ed25519PublicKey e(Ed25519Parameters.Variant variant, Bytes bytes, Integer num) throws GeneralSecurityException {
        Ed25519Parameters ed25519ParametersB = Ed25519Parameters.b(variant);
        Ed25519Parameters.Variant variant2 = Ed25519Parameters.Variant.e;
        if (!variant.equals(variant2) && num == null) {
            mw0.a("For given Variant ", variant, " the value of idRequirement must be non-null");
            return null;
        }
        if (variant == variant2 && num != null) {
            av3.a("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (bytes.c() == 32) {
            return new Ed25519PublicKey(ed25519ParametersB, bytes, f(ed25519ParametersB, num), num);
        }
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + bytes.c());
    }

    public static Bytes f(Ed25519Parameters ed25519Parameters, Integer num) {
        if (ed25519Parameters.c() == Ed25519Parameters.Variant.e) {
            return OutputPrefixUtil.a;
        }
        if (ed25519Parameters.c() == Ed25519Parameters.Variant.c || ed25519Parameters.c() == Ed25519Parameters.Variant.d) {
            return OutputPrefixUtil.a(num.intValue());
        }
        if (ed25519Parameters.c() == Ed25519Parameters.Variant.b) {
            return OutputPrefixUtil.b(num.intValue());
        }
        i42.a("Unknown Variant: ", ed25519Parameters.c());
        return null;
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.d;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.c;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Ed25519Parameters b() {
        return this.a;
    }

    public Bytes h() {
        return this.b;
    }
}
