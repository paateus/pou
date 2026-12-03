package ads_mobile_sdk;

import defpackage.ab4;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s71 implements defpackage.dm3 {
    public final a81 a;
    public uv b;
    public ab4 c;
    public final defpackage.g81 d;

    public s71(ex0 ex0Var, a81 a81Var) {
        ex0Var.getClass();
        a81Var.getClass();
        this.a = a81Var;
        this.d = i81.a(new r71(this));
    }

    @Override // defpackage.dm3
    public final void a(uv uvVar) {
        uvVar.getClass();
        this.b = uvVar;
        if (this.d.isInitialized()) {
            defpackage.dm3 dm3Var = (defpackage.dm3) this.d.getValue();
            uv uvVar2 = this.b;
            uvVar2.getClass();
            dm3Var.a(uvVar2);
        }
    }

    @Override // defpackage.dm3
    public final Object a(int i, long j, m8 m8Var) {
        Object objA = ((defpackage.dm3) this.d.getValue()).a(i, j, m8Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.dm3
    public final Object a(String str, Map map, r10 r10Var) {
        Object objA = ((defpackage.dm3) this.d.getValue()).a(str, map, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.dm3
    public final Object a(f81 f81Var, s80 s80Var, ja2 ja2Var) {
        return ((defpackage.dm3) this.d.getValue()).a(f81Var, s80Var, ja2Var);
    }

    @Override // defpackage.dm3
    public final Object a(URL url, ss0 ss0Var, r10 r10Var) {
        return ((defpackage.dm3) this.d.getValue()).a(url, ss0Var, r10Var);
    }

    @Override // defpackage.dm3
    public final Object a(URL url, r10 r10Var) {
        return ((defpackage.dm3) this.d.getValue()).a(url, r10Var);
    }

    @Override // defpackage.dm3
    public final Object a(f81 f81Var, s80 s80Var, Map map, boolean z, boolean z2, r10 r10Var) {
        return ((defpackage.dm3) this.d.getValue()).a(f81Var, s80Var, map, z, z2, r10Var);
    }

    @Override // defpackage.dm3
    public final Object a(URL url, s80 s80Var, Map map, boolean z, boolean z2, r10 r10Var) {
        return ((defpackage.dm3) this.d.getValue()).a(url, s80Var, map, z, z2, r10Var);
    }

    @Override // defpackage.dm3
    public final Object a(sl1 sl1Var) {
        Object objA = ((defpackage.dm3) this.d.getValue()).a(sl1Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.dm3
    public final void a(ab4 ab4Var) {
        ab4Var.getClass();
        this.c = ab4Var;
        if (this.d.isInitialized()) {
            defpackage.dm3 dm3Var = (defpackage.dm3) this.d.getValue();
            ab4 ab4Var2 = this.c;
            ab4Var2.getClass();
            dm3Var.a(ab4Var2);
        }
    }
}
