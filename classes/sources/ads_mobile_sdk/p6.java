package ads_mobile_sdk;

import android.app.Activity;
import android.net.Uri;
import defpackage.p54;
import defpackage.ur3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p6 implements defpackage.wd3, defpackage.f04 {
    public final p54 a;
    public final ec3 b;
    public final i2 c;
    public final j53 d;
    public final ex0 e;
    public final Class f;
    public final AtomicBoolean g;

    public p6(p54 p54Var, ec3 ec3Var, i2 i2Var, Set set, j53 j53Var, ex0 ex0Var, f0 f0Var, Class cls) {
        p54Var.getClass();
        ec3Var.getClass();
        i2Var.getClass();
        set.getClass();
        j53Var.getClass();
        ex0Var.getClass();
        f0Var.getClass();
        cls.getClass();
        this.a = p54Var;
        this.b = ec3Var;
        this.c = i2Var;
        this.d = j53Var;
        this.e = ex0Var;
        this.f = cls;
        this.g = new AtomicBoolean(false);
        f0Var.a(this);
    }

    @Override // defpackage.wd3
    public final Object h(r10 r10Var) {
        if (this.g.compareAndSet(true, false)) {
            q7 q7Var = (q7) this.a;
            ur3.a(q7Var.d, q7Var.e, new g7(q7Var, null));
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object o(r10 r10Var) {
        if (this.g.get()) {
            q7 q7Var = (q7) this.a;
            ur3.a(q7Var.d, q7Var.e, new e7(q7Var, null));
        }
        return j03.a;
    }

    @Override // defpackage.f04
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        if (this.f.isInstance(activity) && this.g.compareAndSet(true, false)) {
            q7 q7Var = (q7) this.a;
            ur3.a(q7Var.d, q7Var.e, new k7(q7Var, null));
        }
    }

    @Override // defpackage.f04
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        if (this.g.get()) {
            q7 q7Var = (q7) this.a;
            ur3.a(q7Var.d, q7Var.e, new y6(q7Var, null));
        }
    }

    @Override // defpackage.f04
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        if (this.g.get()) {
            q7 q7Var = (q7) this.a;
            ur3.a(q7Var.d, q7Var.e, new m7(q7Var, null));
        }
    }

    @Override // defpackage.wd3
    public final Object p(r10 r10Var) throws ok1 {
        ex0 ex0Var = this.e;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:ad_quality_metrics:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
            switch (this.d.ordinal()) {
                case 0:
                case 2:
                case 3:
                case 5:
                    break;
                case 1:
                case 4:
                case 6:
                case 7:
                case 8:
                    if (this.c.E.isEmpty()) {
                        return j03.a;
                    }
                    this.g.set(true);
                    p54 p54Var = this.a;
                    String str = this.b.b.b.h;
                    List list = this.c.E;
                    ArrayList arrayList = new ArrayList(uv.w(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String string = ((Uri) it.next()).toString();
                        string.getClass();
                        arrayList.add(string);
                    }
                    q7 q7Var = (q7) p54Var;
                    q7Var.getClass();
                    str.getClass();
                    ur3.a(q7Var.d, q7Var.e, new c7(q7Var, str, arrayList, null));
                    return j03.a;
                default:
                    defpackage.iq3.a();
                    return null;
            }
        }
        return j03.a;
    }
}
