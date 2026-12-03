package ads_mobile_sdk;

import defpackage.a64;
import defpackage.ib4;
import defpackage.pu3;
import defpackage.xw3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nf3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;
    public final defpackage.vl3 h;

    public nf3(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5, vh1 vh1Var, vh1 vh1Var2) {
        defpackage.m34 m34Var = defpackage.w14.a;
        this.a = vl3Var;
        this.b = m34Var;
        this.c = vl3Var2;
        this.d = vl3Var3;
        this.e = vl3Var4;
        this.f = vl3Var5;
        this.g = vh1Var;
        this.h = vh1Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new mf3((a64) this.a.get(), this.b, (ib4) this.c.get(), (xw3) this.d.get(), (hl3) this.e.get(), (ts3) this.f.get(), (na) this.g.get(), (ExecutorService) this.h.get());
    }
}
