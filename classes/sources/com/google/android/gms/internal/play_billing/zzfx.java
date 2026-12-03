package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzfx extends zzfg {
    public Object a;

    public /* synthetic */ zzfx(zzfw zzfwVar) {
    }

    public static int x(zzhr zzhrVar) {
        int iP = zzhrVar.p();
        return y(iP) + iP;
    }

    public static int y(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int z(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void a() {
        if (b() > 0) {
            t72.a("Did not write as much data as expected.");
        } else {
            if (b() >= 0) {
                return;
            }
            t72.a("Wrote more data than expected.");
        }
    }

    public abstract int b();

    public abstract void c(byte b);

    public abstract void d(int i, boolean z);

    public abstract void e(byte[] bArr, int i, int i2);

    public abstract void f(int i, zzfp zzfpVar);

    public abstract void g(zzfp zzfpVar);

    public abstract void h(int i, int i2);

    public abstract void i(int i);

    public abstract void j(int i, long j);

    public abstract void k(long j);

    public abstract void l(int i, int i2);

    public abstract void m(int i);

    public abstract void n(zzhr zzhrVar);

    public abstract void o(int i, zzhr zzhrVar);

    public abstract void p(int i, zzfp zzfpVar);

    public abstract void q(int i, String str);

    public abstract void r(String str);

    public abstract void s(int i, int i2);

    public abstract void t(int i, int i2);

    public abstract void u(int i);

    public abstract void v(int i, long j);

    public abstract void w(long j);

    private zzfx() {
        throw null;
    }
}
