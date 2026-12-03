package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dl1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ fl1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl1(fl1 fl1Var, r10 r10Var) {
        super(2, r10Var);
        this.b = fl1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new dl1(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new dl1(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            r31 r31Var = this.b.a;
            if (r31Var != null) {
                this.a = 1;
                if (r31Var.a((r10) this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        if (this.b.e.O()) {
            this.b.a = null;
            f01.b("WebView deallocated.", null);
        }
        return j03.a;
    }
}
