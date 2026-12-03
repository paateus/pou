package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ab2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ ac3 b;
    public final /* synthetic */ bb2 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab2(ac3 ac3Var, bb2 bb2Var, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.b = ac3Var;
        this.c = bb2Var;
        this.d = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ab2(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (ads_mobile_sdk.b53.d(r1, r9, r2, r8) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a5, code lost:
    
        if (ads_mobile_sdk.b53.c(r1, r9, r3, r8) == r0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            JsonObject jsonObject = this.b.b.t;
            if (jsonObject != null) {
                bb2 bb2Var = this.c;
                b53 b53Var = bb2Var.j;
                String strS = bb2Var.d.s();
                j53 j53Var = bb2Var.e;
                this.a = 1;
                b53Var.getClass();
                if (b53.a(b53Var, jsonObject, strS, j53Var, this) != objF) {
                }
                return objF;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 || i == 4) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                zr0 zr0Var = (zr0) obj;
                if (this.d) {
                    if (zr0Var != zr0.c) {
                        bb2 bb2Var2 = this.c;
                        b53 b53Var2 = bb2Var2.j;
                        String strS2 = bb2Var2.d.s();
                        j53 j53Var2 = this.c.e;
                        this.a = 3;
                        b53Var2.getClass();
                    }
                    return j03.a;
                }
                if (zr0Var == zr0.d) {
                    bb2 bb2Var3 = this.c;
                    b53 b53Var3 = bb2Var3.j;
                    String strS3 = bb2Var3.d.s();
                    j53 j53Var3 = this.c.e;
                    this.a = 4;
                    b53Var3.getClass();
                }
                return j03.a;
            }
            n32.b(obj);
        }
        bb2 bb2Var4 = this.c;
        b53 b53Var4 = bb2Var4.j;
        String strS4 = bb2Var4.d.s();
        j53 j53Var4 = this.c.e;
        this.a = 2;
        b53Var4.getClass();
        obj = b53.a(b53Var4, strS4, j53Var4, this);
        if (obj != objF) {
            zr0 zr0Var2 = (zr0) obj;
            if (this.d) {
            }
        }
        return objF;
    }
}
