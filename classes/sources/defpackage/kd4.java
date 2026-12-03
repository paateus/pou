package defpackage;

import ads_mobile_sdk.ey3;
import ads_mobile_sdk.kq0;
import ads_mobile_sdk.ub3;
import ads_mobile_sdk.uu1;
import ads_mobile_sdk.vu1;
import ads_mobile_sdk.ws3;
import ads_mobile_sdk.wu1;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kd4 extends kq0 implements uw3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd4(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.uw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ey3 ey3Var, r10 r10Var) {
        wu1 wu1Var;
        if (r10Var instanceof wu1) {
            wu1Var = (wu1) r10Var;
            int i = wu1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wu1Var.d = i - Integer.MIN_VALUE;
            } else {
                wu1Var = new wu1(this, r10Var);
            }
        }
        Object objA = wu1Var.b;
        Object objF = xz0.f();
        int i2 = wu1Var.d;
        if (i2 == 0) {
            n32.b(objA);
            wu1Var.a = this;
            wu1Var.d = 1;
            int iWidth = ey3Var.d.width();
            int iHeight = ey3Var.d.height();
            objA = fn.a((ey3Var.h && ey3Var.g.height() == iHeight && ey3Var.g.width() == iWidth) && (ey3Var.j && ey3Var.i.height() == iHeight && ey3Var.i.width() == iWidth));
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = wu1Var.a;
            n32.b(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            lo1 lo1Var = new lo1(dc1.i(), this.b);
            Map map = (Map) lo1Var.a();
            Map map2 = (Map) lo1Var.b();
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    kz3 kz3Var = (kz3) entry.getValue();
                    ub3 ub3Var = this.c;
                    uu1 uu1Var = new uu1("onMediaViewFullyVisible", str, kz3Var, null);
                    ub3Var.getClass();
                    ub3Var.b.u(uu1Var);
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                String str2 = (String) entry2.getKey();
                kz3 kz3Var2 = (kz3) entry2.getValue();
                o20 o20Var = this.a;
                vu1 vu1Var = new vu1("onMediaViewFullyVisible", str2, kz3Var2, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(vu1Var, null), 2, (Object) null);
            }
        }
        return j03.a;
    }
}
