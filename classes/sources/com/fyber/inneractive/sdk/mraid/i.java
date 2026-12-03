package com.fyber.inneractive.sdk.mraid;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.web.h0;
import com.fyber.inneractive.sdk.web.w0;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i extends e {
    public i(LinkedHashMap linkedHashMap, h0 h0Var, h1 h1Var) {
        super(linkedHashMap, h0Var, h1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8  */
    @Override // com.fyber.inneractive.sdk.mraid.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ImageView imageView;
        int iA = a("w");
        int iA2 = a("h");
        String str = (String) this.b.get("url");
        boolean zEquals = "true".equals(this.b.get("shouldUseCustomClose"));
        boolean zEquals2 = "true".equals(this.b.get("lockOrientation"));
        if (iA <= 0) {
            iA = -1;
        }
        if (iA2 <= 0) {
            iA2 = -1;
        }
        h0 h0Var = this.c;
        if (h0Var.b == null || h0Var.O == com.fyber.inneractive.sdk.web.y.DISABLED || h0Var.N != f0.DEFAULT) {
            return;
        }
        if (str != null && !URLUtil.isValidUrl(str)) {
            h0Var.a(k.EXPAND, "URL passed to expand() was invalid.");
            return;
        }
        try {
            ViewGroup viewGroup3 = (ViewGroup) h0Var.b.getRootView().findViewById(R.id.content);
            h0Var.R = viewGroup3;
            if (viewGroup3 == null) {
                IAlog.f("Couldn't find content in the view tree", new Object[0]);
                h0Var.a(k.RESIZE, "Ad can be resized only if it's state is default or resized.");
                return;
            }
            h0Var.m0.a(h0Var.b, new com.fyber.inneractive.sdk.web.r(h0Var));
            h0Var.X = zEquals;
            w0 w0Var = h0Var.g;
            if (w0Var != null) {
                ((com.fyber.inneractive.sdk.web.a0) w0Var).b(zEquals);
            }
            h0Var.d(zEquals2);
            if (h0Var.e0 >= 0) {
                h0Var.e0 = com.fyber.inneractive.sdk.util.o.b(iA2);
            }
            if (h0Var.d0 >= 0) {
                h0Var.d0 = com.fyber.inneractive.sdk.util.o.b(iA);
            }
            com.fyber.inneractive.sdk.web.m mVar = h0Var.b;
            ViewGroup viewGroup4 = (ViewGroup) mVar.getParent();
            if (viewGroup4 == null) {
                viewGroup = null;
            } else {
                View viewFindViewById = viewGroup4.findViewById(com.fyber.inneractive.sdk.R.id.ia_identifier_overlay);
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            }
            if (str != null) {
                com.fyber.inneractive.sdk.web.m mVar2 = new com.fyber.inneractive.sdk.web.m();
                h0Var.S = mVar2;
                mVar2.setId(com.fyber.inneractive.sdk.R.id.ia_inneractive_webview_mraid);
                h0Var.S.loadUrl(str);
                h0Var.S.setWebChromeClient(h0Var.c);
                h0Var.S.setWebViewClient(h0Var.d);
                mVar = h0Var.S;
                mVar.setOnKeyListener(new com.fyber.inneractive.sdk.web.s(h0Var));
            } else {
                com.fyber.inneractive.sdk.web.m mVar3 = h0Var.b;
                if (mVar3 != null && (viewGroup2 = (ViewGroup) mVar3.getParent()) != null) {
                    int childCount = viewGroup2.getChildCount();
                    int i = 0;
                    while (i < childCount && viewGroup2.getChildAt(i) != h0Var.b) {
                        i++;
                    }
                    ViewGroup viewGroup5 = (ViewGroup) viewGroup2.findViewById(com.fyber.inneractive.sdk.R.id.ia_identifier_overlay);
                    h0Var.g0 = i;
                    com.fyber.inneractive.sdk.util.v.a(viewGroup5);
                    FrameLayout frameLayout = h0Var.h0;
                    if (frameLayout != null) {
                        com.fyber.inneractive.sdk.util.v.a(frameLayout);
                        viewGroup2.addView(h0Var.h0, i);
                        FrameLayout frameLayout2 = h0Var.h0;
                        int width = h0Var.b.getWidth();
                        int height = h0Var.b.getHeight();
                        ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                        layoutParams.width = width;
                        layoutParams.height = height;
                        frameLayout2.setLayoutParams(layoutParams);
                        com.fyber.inneractive.sdk.util.o.a(h0Var.h0, 17);
                    }
                    viewGroup2.removeView(h0Var.b);
                }
            }
            float f = h0Var.Y;
            int i2 = (int) ((50.0f * f) + 0.5f);
            if (iA2 >= 0 && iA >= 0) {
                iA = (int) (iA * f);
                iA2 = (int) (iA2 * f);
                if (iA < i2) {
                    iA = i2;
                }
                if (iA2 < i2) {
                    iA2 = i2;
                }
            }
            if (h0Var.j0 != null && h0Var.i0 != null) {
                View view = new View(com.fyber.inneractive.sdk.util.o.a(h0Var.b));
                view.setBackgroundColor(com.fyber.inneractive.sdk.util.o.a(h0Var.b).getResources().getColor(com.fyber.inneractive.sdk.R.color.ia_mraid_expanded_dimmed_bk));
                view.setOnTouchListener(new com.fyber.inneractive.sdk.web.x());
                h0Var.j0.addView(view);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                view.setLayoutParams(layoutParams2);
                com.fyber.inneractive.sdk.util.v.a(mVar);
                h0Var.i0.addView(mVar);
                ViewGroup.LayoutParams layoutParams3 = mVar.getLayoutParams();
                layoutParams3.width = -1;
                layoutParams3.height = -1;
                mVar.setLayoutParams(layoutParams3);
                com.fyber.inneractive.sdk.util.v.a(h0Var.i0);
                h0Var.j0.addView(h0Var.i0);
                FrameLayout frameLayout3 = h0Var.i0;
                ViewGroup.LayoutParams layoutParams4 = frameLayout3.getLayoutParams();
                layoutParams4.width = iA;
                layoutParams4.height = iA2;
                frameLayout3.setLayoutParams(layoutParams4);
                com.fyber.inneractive.sdk.util.o.a(h0Var.i0, 17);
            }
            FrameLayout frameLayout4 = h0Var.j0;
            if (frameLayout4 != null) {
                com.fyber.inneractive.sdk.util.v.a(frameLayout4);
                com.fyber.inneractive.sdk.rtb.watermark.b bVar = h0Var.o0;
                if (bVar != null && (imageView = bVar.a) != null) {
                    com.fyber.inneractive.sdk.util.v.a(imageView);
                    ImageView imageView2 = h0Var.o0.a;
                    ViewGroup.LayoutParams layoutParams5 = imageView2.getLayoutParams();
                    layoutParams5.width = -1;
                    layoutParams5.height = -1;
                    imageView2.setLayoutParams(layoutParams5);
                    h0Var.j0.addView(h0Var.o0.a);
                }
                h0Var.R.addView(h0Var.j0);
                FrameLayout frameLayout5 = h0Var.j0;
                ViewGroup.LayoutParams layoutParams6 = frameLayout5.getLayoutParams();
                layoutParams6.width = -1;
                layoutParams6.height = -1;
                frameLayout5.setLayoutParams(layoutParams6);
            }
            if (!mVar.hasFocus()) {
                mVar.requestFocus();
            }
            com.fyber.inneractive.sdk.web.c0 c0Var = h0Var.P;
            if (c0Var == com.fyber.inneractive.sdk.web.c0.ALWAYS_VISIBLE || (!h0Var.X && c0Var != com.fyber.inneractive.sdk.web.c0.ALWAYS_HIDDEN)) {
                h0Var.c(true);
            }
            f0 f0Var = f0.EXPANDED;
            h0Var.N = f0Var;
            h0Var.a(new d0(f0Var));
            int i3 = h0Var.d0;
            if (i3 != -1 && h0Var.e0 != -1) {
                h0Var.a(new x(com.fyber.inneractive.sdk.util.o.c(i3), com.fyber.inneractive.sdk.util.o.c(h0Var.e0)));
            }
            h0Var.a(k.EXPAND);
            if (viewGroup != null) {
                int dimension = (int) viewGroup.getContext().getResources().getDimension(com.fyber.inneractive.sdk.R.dimen.ia_identifier_padding);
                viewGroup.setPadding(dimension, 0, 0, dimension);
                viewGroup.setLayoutParams(h0Var.R.getLayoutParams());
                h0Var.R.addView(viewGroup);
            }
            w0 w0Var2 = h0Var.g;
            if (w0Var2 != null) {
                ((com.fyber.inneractive.sdk.web.a0) w0Var2).d();
            }
        } catch (Exception unused) {
            IAlog.f("Couldn't find content in the view tree", new Object[0]);
            h0Var.a(k.RESIZE, "Ad can be resized only if it's state is default or resized.");
        }
    }

    @Override // com.fyber.inneractive.sdk.mraid.e
    public final String c() {
        return (String) this.b.get("url");
    }
}
