package ads_mobile_sdk;

import com.google.common.util.concurrent.ListeningExecutorService;
import defpackage.pu3;
import defpackage.re4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mh3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;
    public final defpackage.vl3 h;
    public final defpackage.vl3 i;
    public final defpackage.vl3 j;

    public mh3(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, vh1 vh1Var, vh1 vh1Var2, vh1 vh1Var3, sc3 sc3Var, sc3 sc3Var2, sc3 sc3Var3, defpackage.vl3 vl3Var4) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
        this.d = vh1Var;
        this.e = vh1Var2;
        this.f = vh1Var3;
        this.g = sc3Var;
        this.h = sc3Var2;
        this.i = sc3Var3;
        this.j = vl3Var4;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new lh3((ListeningExecutorService) this.a.get(), (a) this.b.get(), (re4) this.c.get(), (fl3) this.d.get(), (String) this.e.get(), (zs) this.f.get(), this.g, this.h, this.i, (ts3) this.j.get());
    }
}
