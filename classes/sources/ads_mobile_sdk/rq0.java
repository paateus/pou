package ads_mobile_sdk;

import defpackage.hc4;
import defpackage.vg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rq0 extends b43 {
    public final ja1 k;
    public long l;
    public long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq0(defpackage.vl3 vl3Var, defpackage.dm3 dm3Var, ex0 ex0Var, vg4 vg4Var, ja1 ja1Var) {
        super(vl3Var, dm3Var, ex0Var, vg4Var);
        vl3Var.getClass();
        dm3Var.getClass();
        ex0Var.getClass();
        vg4Var.getClass();
        ja1Var.getClass();
        this.k = ja1Var;
    }

    @Override // ads_mobile_sdk.b43
    public final boolean a() {
        boolean z;
        synchronized (this) {
            int size = this.j.size();
            ex0 ex0Var = this.c;
            ex0Var.getClass();
            z = size >= ((Number) ex0Var.a("gads:exception_buffer_size", 1000, yr.f)).intValue();
        }
        return z;
    }

    @Override // ads_mobile_sdk.b43
    public final long b() {
        ex0 ex0Var = this.c;
        ex0Var.getClass();
        a aVar = s80.b;
        return ((s80) ex0Var.a("gads:exception_monitoring_interval_ms", hc4.a(5, defpackage.w80.f, "gads:exception_monitoring_interval_ms", "key"), yr.j)).W();
    }

    @Override // ads_mobile_sdk.b43
    public final Object a(r10 r10Var) {
        Object objE = p20.e(new qq0(this, null), r10Var);
        return objE == xz0.f() ? objE : j03.a;
    }
}
