package ads_mobile_sdk;

import ads_mobile_sdk.ao2;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdOptions;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdPosition;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdPresentationScope;
import defpackage.e83;
import defpackage.hz0;
import defpackage.v84;
import defpackage.z94;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ao2 implements defpackage.f04 {
    public final f0 a;
    public final ao0 b;
    public final o20 c;
    public final z94 d;
    public final g83 e;
    public final ks3 f;
    public final j53 g;
    public final qn2 h;
    public do2 i;
    public final AtomicReference j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public b21 m;
    public final View.OnLayoutChangeListener n;
    public final AtomicInteger o;
    public final AtomicBoolean p;
    public final AtomicBoolean q;

    public ao2(f0 f0Var, ao0 ao0Var, o20 o20Var, z94 z94Var, g83 g83Var, ks3 ks3Var, j53 j53Var, qn2 qn2Var) {
        f0Var.getClass();
        ao0Var.getClass();
        o20Var.getClass();
        z94Var.getClass();
        g83Var.getClass();
        ks3Var.getClass();
        j53Var.getClass();
        qn2Var.getClass();
        this.a = f0Var;
        this.b = ao0Var;
        this.c = o20Var;
        this.d = z94Var;
        this.e = g83Var;
        this.f = ks3Var;
        this.g = j53Var;
        this.h = qn2Var;
        this.j = new AtomicReference();
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.n = new View.OnLayoutChangeListener() { // from class: ce3
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws ok1 {
                ao2.a(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
        this.o = new AtomicInteger(0);
        this.p = new AtomicBoolean(false);
        this.q = new AtomicBoolean(false);
    }

    public static final void a(ao2 ao2Var, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws ok1 {
        ao2Var.getClass();
        int i9 = i3 - i;
        boolean z = i9 != i7 - i5;
        int i10 = i4 - i2;
        boolean z2 = i10 != i8 - i6;
        if (z || z2 || i != i5 || i2 != i6) {
            view.getClass();
            do2 do2Var = ao2Var.i;
            if (do2Var != null && ao2Var.q.get() && i9 > 0 && i10 > 0 && do2Var.getWidth() != 0 && do2Var.getHeight() != 0) {
                float width = do2Var.getWidth();
                float height = do2Var.getHeight();
                Context context = do2Var.getContext();
                context.getClass();
                int iD = ao2Var.h.d();
                context.getClass();
                context.getClass();
                context.getResources().getDisplayMetrics().getClass();
                defpackage.lo1 lo1VarA = a(view, do2Var.d, i9, i10, width, height, (int) Math.ceil(TypedValue.applyDimension(1, iD, r4)));
                float fFloatValue = ((Number) lo1VarA.a()).floatValue();
                float fFloatValue2 = ((Number) lo1VarA.b()).floatValue();
                do2Var.setX(fFloatValue);
                do2Var.setY(fFloatValue2);
            }
        }
    }

    @Override // defpackage.f04
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // defpackage.f04
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        b21 b21Var = this.m;
        if (b21Var != null) {
            a.a(b21Var, (CancellationException) null, 1, (Object) null);
        }
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        do2 do2Var = this.i;
        if ((do2Var != null ? do2Var.getParent() : null) == viewGroup) {
            do2 do2Var2 = this.i;
            if (do2Var2 != null) {
                a(do2Var2);
            }
            this.q.set(false);
        }
    }

    @Override // defpackage.f04
    public final void onActivityResumed(Activity activity) {
        do2 do2Var;
        PictureInPictureAdPosition pictureInPictureAdPosition;
        activity.getClass();
        if (as2.y(activity.getClass().getName(), "AdActivity", false, 2, (Object) null) || !this.p.get() || (do2Var = this.i) == null || (pictureInPictureAdPosition = do2Var.d) == null) {
            return;
        }
        a(activity, new PictureInPictureAdOptions.Builder().c(PictureInPictureAdPresentationScope.b).b(pictureInPictureAdPosition).a(), false);
    }

    @Override // defpackage.f04
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // defpackage.f04
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }

    public static defpackage.lo1 a(View view, PictureInPictureAdPosition pictureInPictureAdPosition, float f, float f2, float f3, float f4, float f5) throws ok1 {
        float f6;
        float f7;
        defpackage.e83 e83VarW = defpackage.j33.w(view);
        hz0 hz0VarF = e83VarW != null ? e83VarW.f(e83.l.e()) : null;
        float f8 = hz0VarF != null ? hz0VarF.a : 0.0f;
        float f9 = hz0VarF != null ? hz0VarF.b : 0.0f;
        float f10 = hz0VarF != null ? hz0VarF.c : 0.0f;
        float f11 = hz0VarF != null ? hz0VarF.d : 0.0f;
        int i = v84.a[pictureInPictureAdPosition.ordinal()];
        if (i == 1) {
            f6 = f8 + f5;
        } else {
            if (i != 2) {
                if (i == 3) {
                    f6 = f8 + f5;
                } else {
                    if (i != 4 && i != 5) {
                        defpackage.iq3.a();
                        return null;
                    }
                    f6 = ((f - f3) - f10) - f5;
                }
                f7 = ((f2 - f4) - f11) - f5;
                return xx2.a(Float.valueOf(f6), Float.valueOf(f7));
            }
            f6 = ((f - f3) - f10) - f5;
        }
        f7 = f9 + f5;
        return xx2.a(Float.valueOf(f6), Float.valueOf(f7));
    }

    public final void a() {
        b21 b21Var = this.m;
        if (b21Var != null) {
            a.a(b21Var, (CancellationException) null, 1, (Object) null);
        }
        this.p.set(false);
        this.q.set(false);
        o20 o20Var = this.c;
        wn2 wn2Var = new wn2(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(wn2Var, null), 2, (Object) null);
    }

    public static final /* synthetic */ defpackage.lo1 a(ao2 ao2Var, View view, PictureInPictureAdPosition pictureInPictureAdPosition, float f, float f2, float f3, float f4, float f5) {
        ao2Var.getClass();
        return a(view, pictureInPictureAdPosition, f, f2, f3, f4, f5);
    }

    public final void a(do2 do2Var) {
        ViewParent parent = do2Var.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeOnLayoutChangeListener(this.n);
        }
        if (viewGroup != null) {
            viewGroup.removeView(do2Var);
        }
    }

    public final void a(Activity activity, PictureInPictureAdOptions pictureInPictureAdOptions, boolean z) {
        PictureInPictureAdPosition pictureInPictureAdPositionA;
        activity.getClass();
        pictureInPictureAdOptions.getClass();
        if (as2.y(activity.getClass().getName(), "AdActivity", false, 2, (Object) null)) {
            return;
        }
        PictureInPictureAdPresentationScope pictureInPictureAdPresentationScopeB = pictureInPictureAdOptions.b();
        PictureInPictureAdPresentationScope pictureInPictureAdPresentationScope = PictureInPictureAdPresentationScope.b;
        AtomicBoolean atomicBoolean = this.l;
        if (pictureInPictureAdPresentationScopeB == pictureInPictureAdPresentationScope) {
            if (atomicBoolean.compareAndSet(false, true)) {
                this.a.a(this);
            }
        } else if (atomicBoolean.compareAndSet(true, false)) {
            this.a.b(this);
        }
        do2 do2Var = this.i;
        if (do2Var == null) {
            return;
        }
        PictureInPictureAdPosition pictureInPictureAdPositionA2 = pictureInPictureAdOptions.a();
        PictureInPictureAdPosition pictureInPictureAdPosition = PictureInPictureAdPosition.a;
        if (pictureInPictureAdPositionA2 == pictureInPictureAdPosition) {
            pictureInPictureAdPositionA = do2Var.d;
            if (pictureInPictureAdPositionA == pictureInPictureAdPosition) {
                pictureInPictureAdPositionA = PictureInPictureAdPosition.b;
            }
        } else {
            pictureInPictureAdPositionA = pictureInPictureAdOptions.a();
        }
        PictureInPictureAdPosition pictureInPictureAdPosition2 = pictureInPictureAdPositionA;
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        if (this.q.get() && do2Var.d == pictureInPictureAdPosition2 && do2Var.getParent() == viewGroup) {
            return;
        }
        int iIncrementAndGet = this.o.incrementAndGet();
        this.p.set(true);
        o20 o20Var = this.c;
        zn2 zn2Var = new zn2(this, iIncrementAndGet, activity, pictureInPictureAdPosition2, z, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(zn2Var, null), 2, (Object) null);
    }
}
