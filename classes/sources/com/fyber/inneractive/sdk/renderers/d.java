package com.fyber.inneractive.sdk.renderers;

import android.graphics.Rect;
import android.os.Handler;
import android.widget.RelativeLayout;
import com.fyber.inneractive.sdk.flow.s0;
import com.fyber.inneractive.sdk.network.z0;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d {
    public final RelativeLayout b;
    public final i i;
    public float c = 0.0f;
    public int d = 1;
    public float e = 0.0f;
    public long f = 0;
    public boolean g = false;
    public boolean h = false;
    public final b j = new b(this);
    public final com.fyber.inneractive.sdk.util.j a = new com.fyber.inneractive.sdk.util.j(4, new c());

    public d(com.fyber.inneractive.sdk.response.f fVar, RelativeLayout relativeLayout, i iVar) {
        this.b = relativeLayout;
        this.i = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z;
        String str;
        IAlog.a("IAVisibilityTracker: onCheckVisibility", new Object[0]);
        float f = this.d / 100.0f;
        com.fyber.inneractive.sdk.util.j jVar = this.a;
        Object objPoll = jVar.a.poll();
        if (objPoll == null) {
            objPoll = jVar.b.a();
        }
        Rect rect = (Rect) objPoll;
        RelativeLayout relativeLayout = this.b;
        float fWidth = (relativeLayout.getParent() != null && relativeLayout.isShown() && relativeLayout.hasWindowFocus() && relativeLayout.getGlobalVisibleRect(rect)) ? (rect.width() * rect.height()) / (relativeLayout.getWidth() * relativeLayout.getHeight()) : 0.0f;
        this.a.a.offer(rect);
        this.c = fWidth;
        if (fWidth >= f) {
            float f2 = this.e * 1000.0f;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f;
            z = f2 < ((float) (jCurrentTimeMillis - j)) && j != 0;
        }
        IAlog.a("BannerVisibilityTracker | visible = %s, minVis = %f", Boolean.valueOf(z), Float.valueOf(f));
        if (!z || !this.g) {
            if (this.g) {
                float f3 = this.c;
                if (f3 < f) {
                    this.f = 0L;
                } else if (f3 >= f && this.f == 0) {
                    this.f = System.currentTimeMillis();
                }
                Handler handler = com.fyber.inneractive.sdk.util.r.b;
                handler.removeCallbacks(this.j);
                handler.postDelayed(this.j, 50L);
                return;
            }
            return;
        }
        if (this.i == null || this.h) {
            return;
        }
        this.h = true;
        IAlog.a("BannerVisibilityTracker | firing viewable", new Object[0]);
        p pVar = this.i.a;
        pVar.getClass();
        try {
            com.fyber.inneractive.sdk.flow.z zVar = pVar.b;
            if (zVar == null || ((s0) zVar).b == null || (str = ((com.fyber.inneractive.sdk.response.f) ((s0) zVar).b).u) == null || str.trim().length() <= 0) {
                return;
            }
            IAlog.e("%sfiring banner mrc visibility impression!", IAlog.a(pVar));
            IAlog.d("MRC_VISIBILITY_IMPRESSION", new Object[0]);
            z0.b(str);
        } catch (Exception unused) {
        }
    }
}
