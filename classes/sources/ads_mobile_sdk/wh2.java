package ads_mobile_sdk;

import android.content.Context;
import com.google.gson.Gson;
import defpackage.pu3;
import defpackage.vf4;
import defpackage.z94;
import defpackage.zd4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wh2 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;

    public wh2(defpackage.vl3 vl3Var, ol0 ol0Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, vh1 vh1Var) {
        vf4 vf4Var = zd4.a;
        this.a = vl3Var;
        this.b = ol0Var;
        this.c = vl3Var2;
        this.d = vf4Var;
        this.e = vl3Var3;
        this.f = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new vh2((sh2) this.a.get(), (z94) this.b.get(), (ex0) this.c.get(), (Gson) this.d.get(), (k32) this.e.get(), (Context) this.f.get());
    }
}
