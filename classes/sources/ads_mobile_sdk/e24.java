package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e24 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ r31 b;
    public final /* synthetic */ JsonObject c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ f24 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e24(r31 r31Var, JsonObject jsonObject, boolean z, f24 f24Var, r10 r10Var) {
        super(2, r10Var);
        this.b = r31Var;
        this.c = jsonObject;
        this.d = z;
        this.e = f24Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new e24(this.b, this.c, this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        if (r1.a(r5, (r10) r4) == r0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            r31 r31Var = this.b;
            JsonObject jsonObject = this.c;
            this.a = 1;
            if (r31Var.a(jsonObject, "onAdVisibilityChanged", this) != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        if (this.d) {
            f24 f24Var = this.e;
            if (f24Var.c.v == yy.e) {
                r31 r31Var2 = this.b;
                String str = f24Var.d;
                this.a = 2;
            }
        }
        return j03.a;
    }
}
