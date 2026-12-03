package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tb3 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ ub3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb3(ub3 ub3Var, r10 r10Var) {
        super(2, r10Var);
        this.b = ub3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new tb3(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new tb3(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f A[PHI: r6
      0x002f: PHI (r6v2 java.lang.Object) = (r6v7 java.lang.Object), (r6v0 java.lang.Object) binds: [B:15:0x002c, B:12:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0037 -> B:14:0x0022). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x003a -> B:14:0x0022). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        nm0 nm0Var;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
        } else {
            if (i == 1) {
                n32.b(obj);
                nm0Var = (nm0) obj;
                this.a = 2;
                if (nm0Var.invoke(this) != objF) {
                }
                return objF;
            }
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                n32.b(obj);
            } catch (Throwable th) {
                ((as3) this.b.a).a("Exception caught executing serial event queue task", th);
            }
        }
        zr zrVar = this.b.b;
        this.a = 1;
        obj = zrVar.o(this);
        if (obj != objF) {
            nm0Var = (nm0) obj;
            this.a = 2;
            if (nm0Var.invoke(this) != objF) {
                zr zrVar2 = this.b.b;
                this.a = 1;
                obj = zrVar2.o(this);
                if (obj != objF) {
                }
            }
        }
        return objF;
    }
}
