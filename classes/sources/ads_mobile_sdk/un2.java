package ads_mobile_sdk;

import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdPosition;
import defpackage.hg4;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class un2 extends lt2 implements bn0 {
    public int a;
    public int b;
    public final /* synthetic */ do2 c;
    public final /* synthetic */ ao2 d;
    public final /* synthetic */ PictureInPictureAdPosition e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un2(do2 do2Var, ao2 ao2Var, PictureInPictureAdPosition pictureInPictureAdPosition, r10 r10Var) {
        super(2, r10Var);
        this.c = do2Var;
        this.d = ao2Var;
        this.e = pictureInPictureAdPosition;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new un2(this.c, this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        int i;
        Object objF = xz0.f();
        int i2 = this.b;
        if (i2 == 0) {
            n32.b(obj);
            i = 0;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.a;
            n32.b(obj);
        }
        while (this.c.b()) {
            if (i >= this.d.h.c()) {
                ((as3) this.d.d).a("PipPresenter.applySnapTrajectory", (Throwable) new IllegalStateException("PiP Container failed to obtain valid size for snapping after multiple retries."));
                return j03.a;
            }
            i++;
            this.a = i;
            this.b = 1;
            if (t50.a(16L, this) == objF) {
                return objF;
            }
        }
        Object parent = this.c.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            ((as3) this.d.d).a("PipPresenter.applySnapTrajectory", (Throwable) new IllegalStateException("PiP Container parent is null or not a View."));
            return j03.a;
        }
        float width = view.getWidth();
        float height = view.getHeight();
        float width2 = this.c.getWidth();
        float height2 = this.c.getHeight();
        this.c.getContext().getClass();
        defpackage.lo1 lo1VarA = ao2.a(this.d, view, this.e, width, height, width2, height2, hg4.a(r14, this.d.h.d()));
        float fFloatValue = ((Number) lo1VarA.a()).floatValue();
        float fFloatValue2 = ((Number) lo1VarA.b()).floatValue();
        g83 g83Var = this.d.e;
        s11 s11Var = s11.CUI_NAME_MOVE_PIP_AD;
        List listO = tv.o(new String[]{"current_position:" + this.c.a(), "target_position:" + this.e});
        ks3 ks3Var = this.d.f;
        do2 do2Var = this.c;
        ao2 ao2Var = this.d;
        PictureInPictureAdPosition pictureInPictureAdPosition = this.e;
        if (hs3.c() == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listO, ks3Var);
            try {
                do2Var.animate().x(fFloatValue).y(fFloatValue2).setDuration(s80.y(ao2Var.h.a())).start();
                do2Var.a(pictureInPictureAdPosition);
                j03 j03Var = j03.a;
                fu.a(tu2VarA, (Throwable) null);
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
                do2Var.animate().x(fFloatValue).y(fFloatValue2).setDuration(s80.y(ao2Var.h.a())).start();
                do2Var.a(pictureInPictureAdPosition);
                j03 j03Var2 = j03.a;
                fu.a(rr3VarA, (Throwable) null);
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
        return j03.a;
    }
}
