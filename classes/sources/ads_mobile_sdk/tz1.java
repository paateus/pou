package ads_mobile_sdk;

import android.graphics.Rect;
import defpackage.cn1;
import defpackage.ng1;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tz1 implements defpackage.nf3 {
    public final ix1 a;
    public final Optional b;
    public final o20 c;
    public final ng1 d;
    public Rect e;

    public tz1(ix1 ix1Var, Optional optional, o20 o20Var) {
        ix1Var.getClass();
        optional.getClass();
        o20Var.getClass();
        this.a = ix1Var;
        this.b = optional;
        this.c = o20Var;
        this.d = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(tz1 tz1Var, ey3 ey3Var, r10 r10Var) {
        rz1 rz1Var;
        ng1 ng1Var;
        if (r10Var instanceof rz1) {
            rz1Var = (rz1) r10Var;
            int i = rz1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                rz1Var.f = i - Integer.MIN_VALUE;
            } else {
                rz1Var = new rz1(tz1Var, r10Var);
            }
        }
        Object obj = rz1Var.d;
        Object objF = xz0.f();
        int i2 = rz1Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = tz1Var.d;
            rz1Var.a = tz1Var;
            rz1Var.b = ey3Var;
            rz1Var.c = ng1Var;
            rz1Var.f = 1;
            if (ng1Var.c(null, rz1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = rz1Var.c;
            ey3Var = rz1Var.b;
            tz1 tz1Var2 = rz1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            tz1Var = tz1Var2;
        }
        try {
            r31 r31Var = (r31) cn1.b(tz1Var.b);
            if (r31Var != null) {
                Rect rect = ey3Var.d;
                if (!vz0.a(rect, tz1Var.e)) {
                    tz1Var.e = rect;
                    zn.d(tz1Var.c, (a20) null, (s20) null, new sz1(tz1Var, r31Var, rect, null), 3, (Object) null);
                }
            }
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    @Override // defpackage.nf3
    public final Object b(ey3 ey3Var, r10 r10Var) {
        return a(this, ey3Var, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(tz1 tz1Var, r10 r10Var) {
        qz1 qz1Var;
        ng1 ng1Var;
        if (r10Var instanceof qz1) {
            qz1Var = (qz1) r10Var;
            int i = qz1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                qz1Var.e = i - Integer.MIN_VALUE;
            } else {
                qz1Var = new qz1(tz1Var, r10Var);
            }
        }
        Object obj = qz1Var.c;
        Object objF = xz0.f();
        int i2 = qz1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = tz1Var.d;
            qz1Var.a = tz1Var;
            qz1Var.b = ng1Var;
            qz1Var.e = 1;
            if (ng1Var.c(null, qz1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = qz1Var.b;
            tz1 tz1Var2 = qz1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            tz1Var = tz1Var2;
        }
        try {
            return tz1Var.e;
        } finally {
            ng1Var.b(null);
        }
    }
}
