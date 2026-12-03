package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s implements com.fyber.inneractive.sdk.player.controller.a0 {
    public final /* synthetic */ t a;

    public s(t tVar) {
        this.a = tVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    @Override // com.fyber.inneractive.sdk.player.controller.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final com.fyber.inneractive.sdk.util.e0 a(String str, h1 h1Var, boolean z) {
        String str2;
        i0 i0Var;
        com.fyber.inneractive.sdk.flow.z zVar;
        com.fyber.inneractive.sdk.model.vast.b bVar;
        if (TextUtils.isEmpty(str) && (zVar = this.a.b) != null) {
            com.fyber.inneractive.sdk.response.e eVar = ((v0) zVar).b;
            str = (eVar == null || (bVar = ((com.fyber.inneractive.sdk.response.g) eVar).N) == null) ? null : bVar.b;
        }
        t tVar = this.a;
        com.fyber.inneractive.sdk.ui.controller.b bVar2 = (com.fyber.inneractive.sdk.player.controller.b) tVar.k;
        if (bVar2 == null && (i0Var = tVar.q) != null) {
            bVar2 = i0Var.a;
        }
        com.fyber.inneractive.sdk.flow.endcard.k kVarJ = bVar2 != null ? ((com.fyber.inneractive.sdk.player.controller.z) bVar2).j() : null;
        com.fyber.inneractive.sdk.flow.endcard.b bVarA = kVarJ != null ? kVarJ.b.a() : null;
        if (bVarA instanceof com.fyber.inneractive.sdk.flow.endcard.c) {
            String str3 = ((com.fyber.inneractive.sdk.flow.endcard.c) bVarA).g.g;
            str2 = !TextUtils.isEmpty(str3) ? str3 : str;
        }
        t tVar2 = this.a;
        return tVar2.a(tVar2.c((View) tVar2.p), str2, h1Var, z ? com.fyber.inneractive.sdk.util.g.DEFAULT_ENDCARD : com.fyber.inneractive.sdk.util.g.VAST_ENDCARD, false, null);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void h() {
        this.a.a(new WebViewRendererProcessHasGoneError());
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void j() {
        this.a.I();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final com.fyber.inneractive.sdk.ignite.r o() {
        return com.fyber.inneractive.sdk.ignite.r.NONE;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void onPlayerError() {
        com.fyber.inneractive.sdk.player.ui.m mVar;
        t tVar = this.a;
        VideoContentListener videoContentListener = tVar.n;
        if (videoContentListener == null || (mVar = tVar.m) == null || !((com.fyber.inneractive.sdk.player.ui.e) mVar).e) {
            return;
        }
        videoContentListener.onPlayerError();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void onProgress(int i, int i2) {
        com.fyber.inneractive.sdk.player.ui.m mVar;
        t tVar = this.a;
        VideoContentListener videoContentListener = tVar.n;
        if (videoContentListener == null || (mVar = tVar.m) == null || !((com.fyber.inneractive.sdk.player.ui.e) mVar).e) {
            return;
        }
        videoContentListener.onProgress(i, i2);
    }

    @Override // com.fyber.inneractive.sdk.ui.controller.c
    public final void t() {
        this.a.I();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void c() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void e() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void f() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void g() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void i() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(boolean z, Orientation orientation) {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(String str, String str2) throws JSONException {
        t tVar = this.a;
        tVar.getClass();
        IAlog.a("%s ad view video ad renderer callback: onSuspiciousNoUserWebActionDetected", IAlog.a(tVar));
        ViewGroup viewGroup = this.a.p;
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        t tVar2 = this.a;
        if (!tVar2.u) {
            com.fyber.inneractive.sdk.network.b0.a(tVar2.p.getContext(), str, str2, this.a.b);
            t tVar3 = this.a;
            tVar3.u = true;
            IAlog.a("%s reporting auto redirect", IAlog.a(tVar3));
            return;
        }
        IAlog.a("%s redirect already reported for this ad", IAlog.a(tVar2));
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(View view, String str) {
        if (view != null) {
            InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(this.a.c(view), str);
            this.a.c(false);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final com.fyber.inneractive.sdk.util.e0 a(h1 h1Var, com.fyber.inneractive.sdk.util.g gVar) {
        Context context;
        com.fyber.inneractive.sdk.response.e eVar;
        com.fyber.inneractive.sdk.model.vast.b bVar;
        t tVar = this.a;
        if (tVar.m.getContext() == null) {
            context = com.fyber.inneractive.sdk.util.o.a;
        } else {
            context = this.a.m.getContext();
        }
        com.fyber.inneractive.sdk.flow.z zVar = this.a.b;
        return tVar.a(context, (zVar == null || (eVar = ((v0) zVar).b) == null || (bVar = ((com.fyber.inneractive.sdk.response.g) eVar).N) == null) ? null : bVar.b, h1Var, gVar, false, null);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(boolean z) {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(int i, boolean z) {
        com.fyber.inneractive.sdk.player.ui.m mVar;
        t tVar = this.a;
        VideoContentListener videoContentListener = tVar.n;
        if (videoContentListener == null || (mVar = tVar.m) == null || !((com.fyber.inneractive.sdk.player.ui.e) mVar).e) {
            return;
        }
        videoContentListener.onCompleted();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(View view) {
        t tVar = this.a;
        if (tVar.c != null) {
            tVar.c(view);
            tVar.c(false);
        }
    }
}
