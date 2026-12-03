package ads_mobile_sdk;

import defpackage.f54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sz {
    public static final long j;
    public static final /* synthetic */ int k = 0;
    public final ja1 a;
    public final uq0 b;
    public final rz c;
    public final rz d;
    public final uq0 e;
    public final rz f;
    public final uq0 g;
    public final rz h;
    public final rz i;

    static {
        a aVar = s80.b;
        j = u80.s(10, defpackage.w80.e);
    }

    public sz(ja1 ja1Var) {
        ja1Var.getClass();
        this.a = ja1Var;
        pz pzVar = pz.a;
        int iMax = Math.max(2, Math.min(10, Runtime.getRuntime().availableProcessors()));
        long j2 = j;
        uq0 uq0VarA = pzVar.a(iMax, j2, "BG");
        this.b = uq0VarA;
        rz rzVarA = f54.a(uq0VarA.a());
        this.c = rzVarA;
        this.d = rzVarA;
        uq0 uq0VarA2 = pzVar.a(Math.max(2, Math.min(5, Runtime.getRuntime().availableProcessors())), j2, "Load");
        this.e = uq0VarA2;
        this.f = f54.a(uq0VarA2.a());
        uq0 uq0VarA3 = pzVar.a(Math.max(2, Math.min(5, Runtime.getRuntime().availableProcessors())), j2, "WebViewInit");
        this.g = uq0VarA3;
        rz rzVarA2 = f54.a(uq0VarA3.a());
        this.h = rzVarA2;
        this.i = rzVarA2;
    }

    public final rz a() {
        return this.d;
    }
}
