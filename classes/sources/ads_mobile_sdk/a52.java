package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a52 implements o54 {
    public final v3 a;

    public a52(v3 v3Var) {
        v3Var.getClass();
        this.a = v3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (r5.f(r6) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        z42 z42Var;
        if (r10Var instanceof z42) {
            z42Var = (z42) r10Var;
            int i = z42Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                z42Var.e = i - Integer.MIN_VALUE;
            } else {
                z42Var = new z42(this, r10Var);
            }
        }
        Object obj = z42Var.c;
        Object objF = xz0.f();
        int i2 = z42Var.e;
        if (i2 == 0) {
            n32.b(obj);
            v3 v3Var = this.a;
            z42Var.a = this;
            z42Var.b = map;
            z42Var.e = 1;
            if (v3Var.o(z42Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        map = z42Var.b;
        this = z42Var.a;
        n32.b(obj);
        CharSequence charSequence = (CharSequence) map.get("sccg");
        if (charSequence == null || charSequence.length() == 0) {
            return j03.a;
        }
        v3 v3Var2 = this.a;
        z42Var.a = null;
        z42Var.b = null;
        z42Var.e = 2;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_NATIVE_CLICK_RECORDED;
    }
}
