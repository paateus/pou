package ads_mobile_sdk;

import android.content.Context;
import defpackage.dd4;
import defpackage.fc4;
import defpackage.pu3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class av2 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;

    public av2(vh1 vh1Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, vh1 vh1Var2, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5) {
        this.a = vh1Var;
        this.b = vl3Var;
        this.c = vl3Var2;
        this.d = vl3Var3;
        this.e = vh1Var2;
        this.f = vl3Var4;
        this.g = vl3Var5;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new zu2((Context) this.a.get(), do0.a(this.b), (fc4) this.c.get(), (ts3) this.d.get(), (ExecutorService) this.e.get(), (ov2) this.f.get(), (dd4) this.g.get());
    }
}
