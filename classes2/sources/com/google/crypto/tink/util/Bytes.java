package com.google.crypto.tink.util;

import com.google.crypto.tink.subtle.Hex;
import com.google.errorprone.annotations.Immutable;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class Bytes {
    public final byte[] a;

    public Bytes(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.a = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
    }

    public static Bytes a(byte[] bArr) {
        if (bArr != null) {
            return b(bArr, 0, bArr.length);
        }
        vo.a("data must be non-null");
        return null;
    }

    public static Bytes b(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            vo.a("data must be non-null");
            return null;
        }
        if (i + i2 > bArr.length) {
            i2 = bArr.length - i;
        }
        return new Bytes(bArr, i, i2);
    }

    public int c() {
        return this.a.length;
    }

    public byte[] d() {
        byte[] bArr = this.a;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Bytes) {
            return Arrays.equals(((Bytes) obj).a, this.a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public String toString() {
        return "Bytes(" + Hex.b(this.a) + ")";
    }
}
