package ads_mobile_sdk;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yb2 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ ac2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb2(ac2 ac2Var, r10 r10Var) {
        super(2, r10Var);
        this.b = ac2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        yb2 yb2Var = new yb2(this.b, r10Var);
        yb2Var.a = obj;
        return yb2Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        yb2 yb2Var = new yb2(this.b, (r10) obj2);
        yb2Var.a = (SQLiteDatabase) obj;
        return yb2Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ac2.a(this.b, (SQLiteDatabase) this.a);
        return j03.a;
    }
}
