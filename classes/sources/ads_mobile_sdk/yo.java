package ads_mobile_sdk;

import defpackage.p24;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yo extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ zo b;
    public final /* synthetic */ h41 c;
    public final /* synthetic */ p24 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo(zo zoVar, h41 h41Var, p24 p24Var, r10 r10Var) {
        super(2, r10Var);
        this.b = zoVar;
        this.c = h41Var;
        this.d = p24Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new yo(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            zo zoVar = this.b;
            h41 h41Var = this.c;
            i2 i2Var = zoVar.f;
            tk0 tk0Var = (tk0) ((be0) this.d).X.get();
            this.a = 1;
            if (defpackage.ge3.a(zoVar, h41Var, i2Var, tk0Var, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
