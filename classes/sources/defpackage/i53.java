package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class i53 {
    public final l53[] a;
    public final String b;
    public final byte[] c;
    public final int d;

    public i53(byte[] bArr, l53[] l53VarArr) {
        Objects.requireNonNull(bArr);
        this.c = bArr;
        this.b = null;
        this.a = l53VarArr;
        this.d = 1;
    }

    public final void a(int i) {
        if (i == this.d) {
            return;
        }
        h53.a("Wrong data accessor type detected. ", f(this.d), " expected, but got ", f(i));
    }

    public byte[] b() {
        a(1);
        Objects.requireNonNull(this.c);
        return this.c;
    }

    public String c() {
        a(0);
        return this.b;
    }

    public l53[] d() {
        return this.a;
    }

    public int e() {
        return this.d;
    }

    public final String f(int i) {
        return i != 0 ? i != 1 ? "Unknown" : "ArrayBuffer" : "String";
    }

    public i53(String str, l53[] l53VarArr) {
        this.b = str;
        this.c = null;
        this.a = l53VarArr;
        this.d = 0;
    }
}
