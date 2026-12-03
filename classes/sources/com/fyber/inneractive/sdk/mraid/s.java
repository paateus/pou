package com.fyber.inneractive.sdk.mraid;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.web.h0;
import com.fyber.inneractive.sdk.web.w0;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s extends f {
    public s(LinkedHashMap linkedHashMap, h0 h0Var, h1 h1Var) {
        super(linkedHashMap, h0Var, h1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x014d  */
    @Override // com.fyber.inneractive.sdk.mraid.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        ViewGroup viewGroup;
        int iA = a("w");
        int iA2 = a("h");
        int iA3 = a("offsetX");
        int iA4 = a("offsetY");
        boolean zEquals = "true".equals(this.b.get("allowOffscreen"));
        if (iA <= 0) {
            iA = this.c.Z;
        }
        if (iA2 <= 0) {
            iA2 = this.c.a0;
        }
        h0 h0Var = this.c;
        com.fyber.inneractive.sdk.web.m mVar = h0Var.b;
        if (mVar == null) {
            return;
        }
        try {
            ViewGroup viewGroup2 = (ViewGroup) mVar.getRootView().findViewById(R.id.content);
            h0Var.R = viewGroup2;
            if (viewGroup2 == null) {
                IAlog.f("Couldn't find content in the view tree", new Object[0]);
                h0Var.a(k.RESIZE, "Ad can be resized only if it's state is default or resized.");
                return;
            }
            if (h0Var.O == com.fyber.inneractive.sdk.web.y.DISABLED) {
                return;
            }
            f0 f0Var = h0Var.N;
            if (f0Var != f0.DEFAULT && f0Var != f0.RESIZED) {
                h0Var.a(k.RESIZE, "Ad can be resized only if it's state is default or resized.");
                return;
            }
            if (iA < 0 && iA2 < 0) {
                h0Var.a(k.RESIZE, "Creative size passed to resize() was invalid.");
                return;
            }
            h0Var.X = false;
            w0 w0Var = h0Var.g;
            if (w0Var != null) {
                ((com.fyber.inneractive.sdk.web.a0) w0Var).b(false);
            }
            com.fyber.inneractive.sdk.web.c0 c0Var = h0Var.P;
            if (c0Var == com.fyber.inneractive.sdk.web.c0.ALWAYS_VISIBLE || (!h0Var.X && c0Var != com.fyber.inneractive.sdk.web.c0.ALWAYS_HIDDEN)) {
                h0Var.c(true);
            }
            h0Var.d(false);
            h0Var.e0 = com.fyber.inneractive.sdk.util.o.b(iA2);
            h0Var.d0 = com.fyber.inneractive.sdk.util.o.b(iA);
            if (!zEquals) {
                int i = (iA3 + iA) - h0Var.Z;
                if (i > 0) {
                    iA3 -= i;
                }
                if (iA3 < 0) {
                    iA3 = 0;
                }
                int i2 = (iA4 + iA2) - h0Var.a0;
                if (i2 > 0) {
                    iA4 -= i2;
                }
                if (iA4 < 0) {
                    iA4 = 0;
                }
            }
            if (h0Var.b != null) {
                int iB = com.fyber.inneractive.sdk.util.o.b(iA);
                int iB2 = com.fyber.inneractive.sdk.util.o.b(iA2);
                com.fyber.inneractive.sdk.web.m mVar2 = h0Var.b;
                ViewGroup.LayoutParams layoutParams = mVar2.getLayoutParams();
                layoutParams.width = iB;
                layoutParams.height = iB2;
                mVar2.setLayoutParams(layoutParams);
                com.fyber.inneractive.sdk.util.o.a(h0Var.b, 17);
                com.fyber.inneractive.sdk.web.m mVar3 = h0Var.b;
                ViewGroup.LayoutParams layoutParams2 = mVar3.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.leftMargin = iA3;
                    marginLayoutParams.topMargin = iA4;
                    marginLayoutParams.rightMargin = 0;
                    marginLayoutParams.bottomMargin = 0;
                    mVar3.setLayoutParams(marginLayoutParams);
                }
            }
            f0 f0Var2 = h0Var.N;
            f0 f0Var3 = f0.RESIZED;
            if (f0Var2 != f0Var3) {
                h0Var.N = f0Var3;
                h0Var.a(new d0(f0Var3));
                int i3 = h0Var.d0;
                if (i3 != -1 && h0Var.e0 != -1) {
                    h0Var.a(new x(com.fyber.inneractive.sdk.util.o.c(i3), com.fyber.inneractive.sdk.util.o.c(h0Var.e0)));
                }
            }
            h0Var.a(k.RESIZE);
            ViewGroup viewGroup3 = (ViewGroup) h0Var.b.getParent();
            if (viewGroup3 == null) {
                viewGroup = null;
            } else {
                View viewFindViewById = viewGroup3.findViewById(com.fyber.inneractive.sdk.R.id.ia_identifier_overlay);
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            }
            com.fyber.inneractive.sdk.web.m mVar4 = h0Var.b;
            if (mVar4 != null && viewGroup != null) {
                viewGroup.setLayoutParams(mVar4.getLayoutParams());
            }
            w0 w0Var2 = h0Var.g;
            if (w0Var2 != null) {
                ((com.fyber.inneractive.sdk.web.a0) w0Var2).c();
            }
        } catch (Exception unused) {
            IAlog.f("Couldn't find content in the view tree", new Object[0]);
            h0Var.a(k.RESIZE, "Ad can be resized only if it's state is default or resized.");
        }
    }

    @Override // com.fyber.inneractive.sdk.mraid.f
    public final boolean b() {
        return true;
    }
}
