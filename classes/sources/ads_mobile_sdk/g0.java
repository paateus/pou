package ads_mobile_sdk;

import android.app.Application;
import android.content.Context;
import defpackage.d94;
import defpackage.pu3;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g0 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;

    public g0(vh1 vh1Var, defpackage.vl3 vl3Var, vh1 vh1Var2, ol0 ol0Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3) {
        this.a = vh1Var;
        this.b = vl3Var;
        this.c = vh1Var2;
        this.d = ol0Var;
        this.e = vl3Var2;
        this.f = vl3Var3;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new f0((Context) this.a.get(), (Application) this.b.get(), (WeakReference) this.c.get(), (o20) this.d.get(), (ex0) this.e.get(), (d94) this.f.get());
    }
}
