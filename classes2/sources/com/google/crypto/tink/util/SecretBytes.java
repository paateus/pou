package com.google.crypto.tink.util;

import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.subtle.Random;
import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class SecretBytes {
    public final Bytes a;

    public SecretBytes(Bytes bytes) {
        this.a = bytes;
    }

    public static SecretBytes a(byte[] bArr, SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess != null) {
            return new SecretBytes(Bytes.a(bArr));
        }
        vo.a("SecretKeyAccess required");
        return null;
    }

    public static SecretBytes b(int i) {
        return new SecretBytes(Bytes.a(Random.a(i)));
    }

    public int c() {
        return this.a.c();
    }

    public byte[] d(SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess != null) {
            return this.a.d();
        }
        vo.a("SecretKeyAccess required");
        return null;
    }
}
