package ads_mobile_sdk;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.common.base.Splitter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vy2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ ck1 b;
    public final /* synthetic */ wy2 c;
    public final /* synthetic */ ck1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy2(ck1 ck1Var, wy2 wy2Var, ck1 ck1Var2, r10 r10Var) {
        super(2, r10Var);
        this.b = ck1Var;
        this.c = wy2Var;
        this.d = ck1Var2;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new vy2(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        defpackage.xo3 xo3VarN;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ck1 ck1Var = this.b;
            if (ck1Var != null && (xo3VarN = ck1Var.n()) != null) {
                xo3VarN.f();
            }
            wy2 wy2Var = this.c;
            this.a = 1;
            obj = wy2Var.d(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        o53 o53Var = (o53) obj;
        o53Var.removeAllViews();
        o53Var.a(this.d.m());
        View viewO = this.d.o();
        ViewParent parent = viewO.getParent();
        if (parent instanceof ViewGroup) {
            String strB = ((ck1) this.c.e().a()).getResponseInfo().b();
            Splitter splitter = f01.a;
            f01.c("Banner view provided from " + strB + " already has a parent view. Removing its old parent.", null);
            ((ViewGroup) parent).removeView(viewO);
        }
        o53Var.addView(viewO);
        return j03.a;
    }
}
