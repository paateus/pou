package com.google.crypto.tink;

import defpackage.av3;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class TinkJsonProtoKeysetFormat {
    private TinkJsonProtoKeysetFormat() {
    }

    public static KeysetHandle a(String str) throws GeneralSecurityException {
        try {
            return KeysetHandle.A(JsonKeysetReader.h(str));
        } catch (IOException unused) {
            av3.a("Parse keyset failed");
            return null;
        }
    }
}
