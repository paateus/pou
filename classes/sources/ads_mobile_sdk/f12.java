package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f12 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ q41 b;
    public final /* synthetic */ s02 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f12(q41 q41Var, s02 s02Var, r10 r10Var) {
        super(2, r10Var);
        this.b = q41Var;
        this.c = s02Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new f12(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new f12(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            q41 q41Var = this.b;
            this.a = 1;
            obj = q41Var.e.G(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        String str = (String) obj;
        if (str == null) {
            throw new w01(new m01("Immersive video media data does not exist.", kk1.a));
        }
        this.c.r.putString("mediaUrl", str);
        return j03.a;
    }
}
