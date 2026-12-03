package com.fyber.inneractive.sdk.renderers;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.fyber.inneractive.sdk.external.MediaView;
import com.fyber.inneractive.sdk.flow.y0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.util.m0;
import com.fyber.inneractive.sdk.util.n0;
import com.fyber.inneractive.sdk.util.o0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f0 extends e implements b0, n0 {
    public ViewGroup l;
    public com.fyber.inneractive.sdk.flow.nativead.trackers.a n;
    public ImageView o;
    public boolean m = false;
    public final d0 p = new d0(this);

    static {
        IAlog.a(f0.class);
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final boolean C() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.k
    public final void a(String str, boolean z, com.fyber.inneractive.sdk.util.g gVar, com.fyber.inneractive.sdk.click.o oVar) {
        if (!this.m) {
            com.fyber.inneractive.sdk.util.r.b.post(new e0(this));
            com.fyber.inneractive.sdk.ui.controller.b bVar = this.k;
            if (bVar instanceof com.fyber.inneractive.sdk.ui.controller.a) {
                ((com.fyber.inneractive.sdk.ui.controller.a) bVar).b.set(true);
            }
        }
        com.fyber.inneractive.sdk.util.r.b.post(new com.fyber.inneractive.sdk.flow.a0(this, com.fyber.inneractive.sdk.util.o.a(x()), str, new h1(), gVar, z, oVar));
    }

    @Override // com.fyber.inneractive.sdk.renderers.b0
    public final void b(ViewGroup viewGroup) {
        if (this.a == null) {
            IAlog.f("%sYou must set the spot to render before calling renderAd", IAlog.a(this));
            return;
        }
        this.l = viewGroup;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ImageView imageView = new ImageView(this.l.getContext());
        this.o = imageView;
        imageView.setImageURI(((y0) this.b).n);
        this.o.getViewTreeObserver().addOnWindowFocusChangeListener(this);
        this.l.addView(this.o, layoutParams);
        com.fyber.inneractive.sdk.ui.controller.a aVar = new com.fyber.inneractive.sdk.ui.controller.a();
        this.k = aVar;
        aVar.a = this.p;
        o0 o0Var = m0.a;
        ViewGroup viewGroup2 = this.l;
        o0Var.getClass();
        o0Var.a(viewGroup2.getContext(), viewGroup2, this);
        c(this.l);
    }

    @Override // com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final void destroy() {
        com.fyber.inneractive.sdk.flow.nativead.trackers.a aVar = this.n;
        if (aVar != null) {
            aVar.a();
            this.n = null;
        }
        ImageView imageView = this.o;
        if (imageView != null) {
            imageView.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
            this.o = null;
        }
        m0.a.a(this.l);
        com.fyber.inneractive.sdk.util.v.a(this.l);
        this.l = null;
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.k;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.ui.controller.a) bVar).a = null;
        }
        super.destroy();
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        m0.a.b(com.fyber.inneractive.sdk.util.o.a(x()).getApplicationContext());
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final View x() {
        MediaView mediaView;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        return (zVar == null || (mediaView = ((y0) zVar).o) == null) ? this.l : mediaView;
    }

    @Override // com.fyber.inneractive.sdk.util.n0
    public final void a(float f, Rect rect) {
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.k;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.ui.controller.a) bVar).a(f);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.trackers.c
    public final void b() {
        com.fyber.inneractive.sdk.flow.nativead.trackers.a aVar = this.n;
        if (aVar != null) {
            aVar.a();
        }
    }
}
