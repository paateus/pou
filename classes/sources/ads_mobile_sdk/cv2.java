package ads_mobile_sdk;

import android.content.Context;
import defpackage.pu3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cv2 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;

    public cv2(vh1 vh1Var, vh1 vh1Var2, vh1 vh1Var3, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3) {
        this.a = vh1Var;
        this.b = vh1Var2;
        this.c = vh1Var3;
        this.d = vl3Var;
        this.e = vl3Var2;
        this.f = vl3Var3;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new bv2((Context) this.a.get(), (ExecutorService) this.b.get(), (na) this.c.get(), (defpackage.b04) this.d.get(), (ts3) this.e.get(), (pv2) this.f.get());
    }
}
