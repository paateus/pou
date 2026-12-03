package ads_mobile_sdk;

import android.content.Context;
import com.google.common.util.concurrent.ListeningExecutorService;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ik implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public ik(vh1 vh1Var, defpackage.vl3 vl3Var, vh1 vh1Var2, defpackage.vl3 vl3Var2) {
        this.a = vh1Var;
        this.b = vl3Var;
        this.c = vh1Var2;
        this.d = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new hk((Context) this.a.get(), (ts3) this.b.get(), (na) this.c.get(), (ListeningExecutorService) this.d.get());
    }
}
