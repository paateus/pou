package ads_mobile_sdk;

import defpackage.me3;
import defpackage.ng1;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class il0 implements o54 {
    public int b;
    public final ng1 a = tg1.b(false, 1, (Object) null);
    public final u11 c = u11.GMSG_DELAY_PAGE_CLOSED;
    public final boolean d = true;

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r7.a(r4, r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) throws Throwable {
        hl0 hl0Var;
        ng1 ng1Var;
        Throwable th;
        ng1 ng1Var2;
        if (r10Var instanceof hl0) {
            hl0Var = (hl0) r10Var;
            int i = hl0Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                hl0Var.g = i - Integer.MIN_VALUE;
            } else {
                hl0Var = new hl0(this, r10Var);
            }
        }
        Object obj = hl0Var.e;
        Object objF = xz0.f();
        int i2 = hl0Var.g;
        boolean z = true;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.a;
                hl0Var.a = this;
                hl0Var.b = r31Var;
                hl0Var.c = map;
                hl0Var.d = ng1Var;
                hl0Var.g = 1;
                if (ng1Var.c(null, hl0Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) hl0Var.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = hl0Var.d;
            map = hl0Var.c;
            r31Var = hl0Var.b;
            il0 il0Var = (il0) hl0Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = il0Var;
            if (map.containsKey("start")) {
                this.b++;
            } else if (map.containsKey("stop")) {
                this.b--;
            }
            me3 me3Var = r31Var.p;
            if (me3Var != null) {
                if (this.b <= 0) {
                    z = false;
                }
                hl0Var.a = ng1Var;
                hl0Var.b = null;
                hl0Var.c = null;
                hl0Var.d = null;
                hl0Var.g = 2;
            }
            ng1Var2 = ng1Var;
            j03 j03Var2 = j03.a;
            ng1Var2.b(null);
            return j03Var2;
        } catch (Throwable th3) {
            th = th3;
            ng1Var.b(null);
            throw th;
        }
    }

    @Override // defpackage.o54
    public final u11 g() {
        return this.c;
    }

    @Override // defpackage.o54
    public final boolean i() {
        return this.d;
    }
}
