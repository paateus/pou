package ads_mobile_sdk;

import ads_mobile_sdk.t32;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesView;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.gson.JsonObject;
import defpackage.e44;
import defpackage.z84;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t32 {
    public static final ImageView.ScaleType i = ImageView.ScaleType.CENTER_INSIDE;
    public final o20 a;
    public final o20 b;
    public final s02 c;
    public final ex0 d;
    public final hl1 e;
    public final t22 f;
    public final BaseRequest g;
    public final JsonObject h;

    public t32(o20 o20Var, o20 o20Var2, s02 s02Var, ex0 ex0Var, hl1 hl1Var, t22 t22Var, BaseRequest baseRequest, JsonObject jsonObject) {
        o20Var.getClass();
        o20Var2.getClass();
        s02Var.getClass();
        ex0Var.getClass();
        hl1Var.getClass();
        t22Var.getClass();
        baseRequest.getClass();
        jsonObject.getClass();
        this.a = o20Var;
        this.b = o20Var2;
        this.c = s02Var;
        this.d = ex0Var;
        this.e = hl1Var;
        this.f = t22Var;
        this.g = baseRequest;
        this.h = jsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(t32 t32Var, defpackage.m14 m14Var) {
        AdChoicesView adChoicesView;
        View wc1Var;
        AdChoicesPlacement adChoicesPlacement;
        t32Var.getClass();
        ds1 ds1Var = ds1.a;
        JsonObject jsonObjectA = ds1.a(t32Var.h, "attribution", (JsonObject) null);
        if (jsonObjectA == null || !ds1.a(jsonObjectA, "allow_pub_rendering", false)) {
            adChoicesView = null;
        } else {
            View viewB = ((p32) m14Var).b("3011");
            if (viewB instanceof AdChoicesView) {
                adChoicesView = (AdChoicesView) viewB;
            }
        }
        boolean z = adChoicesView != null;
        p32 p32Var = (p32) m14Var;
        FrameLayout frameLayoutC = p32Var.c();
        Context context = frameLayoutC != null ? frameLayoutC.getContext() : null;
        if (context == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        s02 s02Var = t32Var.c;
        View view = s02Var.t;
        if (view != null) {
            if (!z && (adChoicesPlacement = s02Var.u) != null) {
                int i2 = e44.a[adChoicesPlacement.ordinal()];
                if (i2 == 1) {
                    layoutParams.addRule(10);
                    layoutParams.addRule(9);
                } else if (i2 == 2) {
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                } else if (i2 == 3) {
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                } else if (i2 == 4) {
                    layoutParams.addRule(10);
                    layoutParams.addRule(11);
                }
                view.setLayoutParams(layoutParams);
            }
            wc1Var = view;
        } else {
            ak1 ak1Var = s02Var.h;
            if (ak1Var == null) {
                wc1Var = null;
            } else {
                if (!z) {
                    int i3 = e44.a[ak1Var.g.ordinal()];
                    if (i3 == 1) {
                        layoutParams.addRule(10);
                        layoutParams.addRule(9);
                    } else if (i3 == 2) {
                        layoutParams.addRule(12);
                        layoutParams.addRule(9);
                    } else if (i3 == 3) {
                        layoutParams.addRule(12);
                        layoutParams.addRule(11);
                    } else if (i3 == 4) {
                        layoutParams.addRule(10);
                        layoutParams.addRule(11);
                    }
                }
                wc1Var = new wc1(context, ak1Var, layoutParams);
                ex0 ex0Var = t32Var.d;
                ex0Var.getClass();
                wc1Var.setContentDescription((String) ex0Var.a("gads:ad_choices_content_description", "Ad Choices Icon", yr.o));
            }
        }
        if (wc1Var == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) wc1Var.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(wc1Var);
        }
        if (z) {
            if (adChoicesView != null) {
                adChoicesView.removeAllViews();
            }
            if (adChoicesView != null) {
                adChoicesView.addView(wc1Var);
            }
        } else {
            AdChoicesView adChoicesView2 = new AdChoicesView(context);
            adChoicesView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            adChoicesView2.addView(wc1Var);
            FrameLayout frameLayoutD = p32Var.d();
            if (frameLayoutD != null) {
                frameLayoutD.addView(adChoicesView2);
            }
        }
        p32Var.a(wc1Var, "3012");
    }

    public final void a(defpackage.m14 m14Var) {
        m14Var.getClass();
        final p32 p32Var = (p32) m14Var;
        View viewB = p32Var.b("3010");
        Drawable drawable = null;
        ViewGroup viewGroup = viewB instanceof ViewGroup ? (ViewGroup) viewB : null;
        zn.d(this.b, (a20) null, (s20) null, new r32(this, viewGroup, null), 3, (Object) null);
        if (viewGroup == null) {
            return;
        }
        if (a(viewGroup)) {
            r31 r31Var = this.c.j;
            if (r31Var == null) {
                return;
            }
            r31Var.u = new z84() { // from class: h84
                @Override // defpackage.z84
                public final void a(MotionEvent motionEvent) {
                    t32.a(p32Var, motionEvent);
                }
            };
            return;
        }
        viewGroup.removeAllViews();
        FrameLayout frameLayoutC = p32Var.c();
        if (frameLayoutC == null) {
            return;
        }
        Context context = frameLayoutC.getContext();
        context.getClass();
        hl1 hl1Var = this.e;
        Drawable drawable2 = hl1Var.c;
        if (drawable2 == null) {
            km1 km1Var = hl1Var.a.f;
            if (km1Var != null) {
                drawable = km1Var.a;
            }
        } else {
            drawable = drawable2;
        }
        if (drawable == null) {
            return;
        }
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        ImageView.ScaleType scaleTypeE = p32Var.e();
        if (scaleTypeE == null) {
            scaleTypeE = i;
        }
        imageView.setScaleType(scaleTypeE);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        viewGroup.addView(imageView);
    }

    public static final void a(defpackage.m14 m14Var, MotionEvent motionEvent) {
        m14Var.getClass();
        motionEvent.getClass();
        ((p32) m14Var).onTouch(null, motionEvent);
    }

    public final boolean a(ViewGroup viewGroup) {
        r31 r31Var;
        v14 v14VarE;
        viewGroup.getClass();
        View view = this.c.k;
        if (view == null) {
            return false;
        }
        viewGroup.removeAllViews();
        ViewParent parent = view.getParent();
        u14 u14Var = null;
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
        ex0 ex0Var = this.d;
        ex0Var.getClass();
        if (!((Boolean) ex0Var.a("gads:native:disable_video_rect_for_fixed_size:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            return true;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null && layoutParams.width == -2) {
            return true;
        }
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height == -2) {
            return true;
        }
        r31 r31Var2 = this.c.j;
        if (r31Var2 != null && (v14VarE = r31Var2.e()) != null) {
            u14Var = v14VarE.a;
        }
        if (u14Var != u14.e || (r31Var = this.c.j) == null) {
            return true;
        }
        r31Var.a(new v14(u14.a, 0, 0, 14));
        return true;
    }
}
