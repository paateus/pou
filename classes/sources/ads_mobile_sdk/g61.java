package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g61 extends lt2 implements bn0 {
    public final /* synthetic */ r31 a;
    public final /* synthetic */ h61 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g61(r31 r31Var, h61 h61Var, r10 r10Var) {
        super(2, r10Var);
        this.a = r31Var;
        this.b = h61Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new g61(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new g61(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        FrameLayout frameLayoutC;
        xz0.f();
        n32.b(obj);
        this.a.setVisibility(8);
        WindowManager windowManager = (WindowManager) this.b.b.a.get();
        defpackage.m14 m14Var = (defpackage.m14) ((j12) this.b.c.get()).c.get();
        Context context = (m14Var == null || (frameLayoutC = ((p32) m14Var).c()) == null) ? null : frameLayoutC.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        WindowManager windowManager2 = activity != null ? (WindowManager) activity.getSystemService(WindowManager.class) : null;
        if (this.a.getWindowToken() != null) {
            if (windowManager != null) {
                windowManager.removeView(this.a);
            }
            if (windowManager2 != null) {
                windowManager2.removeView(this.a);
            }
        } else {
            xs3.a("Failed to remove validator from WindowManager", null, 6);
        }
        return j03.a;
    }
}
