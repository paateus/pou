package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b13 extends h20 {
    public static final b13 c = new b13();

    @Override // defpackage.h20
    public void j(a20 a20Var, Runnable runnable) {
        l50.i.j0(runnable, true, false);
    }

    @Override // defpackage.h20
    public void m(a20 a20Var, Runnable runnable) {
        l50.i.j0(runnable, true, true);
    }

    @Override // defpackage.h20
    public h20 o(int i, String str) {
        k91.a(i);
        return i >= wu2.d ? k91.b(this, str) : super.o(i, str);
    }

    @Override // defpackage.h20
    public String toString() {
        return "Dispatchers.IO";
    }
}
