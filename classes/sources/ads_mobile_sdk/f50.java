package ads_mobile_sdk;

import defpackage.lg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f50 implements lg4 {
    public final /* synthetic */ s24 a;

    public f50(s24 s24Var) {
        this.a = s24Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.fc3 fc3Var, r10 r10Var) {
        e50 e50Var;
        if (r10Var instanceof e50) {
            e50Var = (e50) r10Var;
            int i = e50Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                e50Var.c = i - Integer.MIN_VALUE;
            } else {
                e50Var = new e50(this, r10Var);
            }
        }
        Object obj = e50Var.a;
        Object objF = xz0.f();
        int i2 = e50Var.c;
        if (i2 == 0) {
            n32.b(obj);
            bn0 d50Var = new d50(this.a, null);
            e50Var.c = 1;
            if (fc3Var.a(d50Var, e50Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }

    @Override // defpackage.lg4
    public final /* bridge */ /* synthetic */ Object a(Object obj, or1 or1Var) {
        return a((defpackage.fc3) obj, (r10) or1Var);
    }
}
