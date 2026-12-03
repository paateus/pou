package ads_mobile_sdk;

import android.content.Context;
import defpackage.c40;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ad0 extends lt2 implements bn0 {
    public final /* synthetic */ bd0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad0(bd0 bd0Var, r10 r10Var) {
        super(2, r10Var);
        this.a = bd0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ad0(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ad0(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        String strC;
        xz0.f();
        n32.b(obj);
        zc0 zc0Var = this.a.c;
        zc0Var.g.getAndSet(true);
        Context context = zc0Var.a;
        if (zc0Var.f == null && (strC = c40.c(context, null)) != null && !vz0.a(strC, context.getPackageName())) {
            c40.a(context, strC, zc0Var);
        }
        return j03.a;
    }
}
