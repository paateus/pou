package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class jl2 {
    public il2 a;
    public c62 b;

    public jl2(il2 il2Var, int i) {
        this.a = il2Var;
        this.b = new c62(i);
    }

    public static int a(int i, int i2, int i3) {
        return (i2 * ((int) Math.pow(10.0d, i3))) + i;
    }

    public static int b(int i, int i2) {
        return (i2 * 1000) + i;
    }

    public static int c(int i, int i2, int i3) {
        return (i3 * 100000) + (i2 * 1000) + i;
    }

    public static int d(int i, int i2, int i3, int i4) {
        return (i4 * 10000000) + (i3 * 100000) + (i2 * 1000) + i;
    }

    public static int e(int i, int i2, int i3) {
        return (i / ((int) Math.pow(10.0d, i2))) % ((int) Math.pow(10.0d, i3));
    }

    public int f() {
        return this.b.d();
    }

    public String g() {
        return "";
    }

    public String h() {
        return "";
    }

    public String i() {
        return "";
    }

    public abstract int j();

    public abstract int k(j2 j2Var);

    public abstract int l(j2 j2Var);

    public final boolean m() {
        int iJ = j();
        return (iJ == 3 || iJ == 8 || iJ == 16) ? false : true;
    }
}
