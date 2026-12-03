package ads_mobile_sdk;

import android.content.Context;
import defpackage.pu3;
import defpackage.rv3;
import java.io.File;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ax1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;
    public final defpackage.vl3 h;

    public ax1(vh1 vh1Var, vh1 vh1Var2, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, vh1 vh1Var3) {
        rv3 rv3Var = defpackage.gu3.a;
        this.a = vh1Var;
        this.b = vh1Var2;
        this.c = vl3Var;
        this.d = vl3Var2;
        this.e = vl3Var3;
        this.f = vl3Var4;
        this.g = vh1Var3;
        this.h = rv3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        Context context = (Context) this.a.get();
        ExecutorService executorService = (ExecutorService) this.b.get();
        a aVar = (a) this.c.get();
        pj3 pj3Var = (pj3) this.d.get();
        File file = (File) this.e.get();
        ts3 ts3Var = (ts3) this.f.get();
        na naVar = (na) this.g.get();
        return new zw1(context, executorService, aVar, pj3Var, file, ts3Var, naVar.Q(), (Set) this.h.get());
    }
}
