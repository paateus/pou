package defpackage;

import ads_mobile_sdk.b01;
import ads_mobile_sdk.g32;
import ads_mobile_sdk.g83;
import ads_mobile_sdk.hs3;
import ads_mobile_sdk.i21;
import ads_mobile_sdk.k32;
import ads_mobile_sdk.ks3;
import ads_mobile_sdk.rr3;
import ads_mobile_sdk.s11;
import ads_mobile_sdk.tu2;
import ads_mobile_sdk.w01;
import ads_mobile_sdk.wz0;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ln3 {
    public static g32 a(g83 g83Var, ks3 ks3Var, k32 k32Var, FrameLayout frameLayout, Map map, ImageView.ScaleType scaleType) {
        g83Var.getClass();
        ks3Var.getClass();
        k32Var.getClass();
        map.getClass();
        scaleType.getClass();
        s11 s11Var = s11.CUI_NAME_NATIVE_AD_SIGNAL;
        List listL = tv.l();
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                g32 g32Var = new g32(k32Var.a(frameLayout, scaleType, map), k32Var.c(frameLayout), k32Var.b(frameLayout), k32Var.a(frameLayout), k32Var.a());
                fu.a(tu2VarA, (Throwable) null);
                return g32Var;
            } catch (Throwable th) {
                try {
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        tu2VarA.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (th instanceof w01) {
                        throw th;
                    }
                    throw new b01(th);
                } finally {
                }
            }
        } else {
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                g32 g32Var2 = new g32(k32Var.a(frameLayout, scaleType, map), k32Var.c(frameLayout), k32Var.b(frameLayout), k32Var.a(frameLayout), k32Var.a());
                fu.a(rr3VarA, (Throwable) null);
                return g32Var2;
            } catch (Throwable th2) {
                try {
                    rr3VarA.b(th2);
                    if (th2 instanceof la4) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3VarA.a(th2);
                    }
                    if (th2 instanceof dw2) {
                        throw new i21((dw2) th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new wz0(th2);
                    }
                    if (th2 instanceof w01) {
                        throw th2;
                    }
                    throw new b01(th2);
                } finally {
                }
            }
        }
    }
}
