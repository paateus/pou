package ads_mobile_sdk;

import androidx.webkit.Profile;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h14 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ r14 b;
    public final /* synthetic */ Profile c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h14(Profile profile, r14 r14Var, r10 r10Var) {
        super(2, r10Var);
        this.b = r14Var;
        this.c = profile;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new h14(this.c, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        r14 r14Var = this.b;
        return new h14(this.c, r14Var, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            r14 r14Var = this.b;
            Profile profile = this.c;
            this.a = 1;
            if (r14Var.a(profile, (r10) this) == objF) {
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
