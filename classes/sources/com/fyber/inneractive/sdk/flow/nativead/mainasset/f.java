package com.fyber.inneractive.sdk.flow.nativead.mainasset;

import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.flow.k;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.flow.w;
import com.fyber.inneractive.sdk.flow.z;
import com.fyber.inneractive.sdk.player.s;
import com.fyber.inneractive.sdk.response.g;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.IOException;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f implements d, s {
    public final r a;
    public final com.fyber.inneractive.sdk.response.nativead.f b;
    public g c;
    public InneractiveAdRequest d;
    public c e;
    public com.fyber.inneractive.sdk.flow.nativead.b g = com.fyber.inneractive.sdk.flow.nativead.b.UNINITIALIZED;
    public w f = new w();

    public f(com.fyber.inneractive.sdk.response.nativead.f fVar, r rVar, g gVar, InneractiveAdRequest inneractiveAdRequest, String str, com.fyber.inneractive.sdk.flow.nativead.f fVar2) {
        this.b = fVar;
        this.a = rVar;
        this.c = gVar;
        this.d = inneractiveAdRequest;
        this.e = fVar2;
    }

    @Override // com.fyber.inneractive.sdk.player.s
    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) throws JSONException {
        InneractiveInfrastructureError inneractiveInfrastructureError2 = new InneractiveInfrastructureError(inneractiveInfrastructureError.getErrorCode(), k.NATIVE_AD_VIDEO_LOAD_FAILED);
        this.g = com.fyber.inneractive.sdk.flow.nativead.b.FAILED;
        c cVar = this.e;
        if (cVar != null) {
            ((com.fyber.inneractive.sdk.flow.nativead.f) cVar).a(inneractiveInfrastructureError2, "onAdFailedToLoad");
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.c
    public final void b() throws JSONException {
        com.fyber.inneractive.sdk.response.nativead.f fVar;
        com.fyber.inneractive.sdk.response.nativead.e eVar;
        String str;
        g gVar;
        if (this.f != null && (fVar = this.b) != null && (eVar = fVar.c) != null && (str = eVar.a) != null && !str.trim().isEmpty() && (gVar = this.c) != null) {
            this.g = com.fyber.inneractive.sdk.flow.nativead.b.LOADING;
            this.f.a(this.a, gVar, this.d, this);
            return;
        }
        InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, k.VIDEO_ERROR_NULL);
        this.g = com.fyber.inneractive.sdk.flow.nativead.b.FAILED;
        c cVar = this.e;
        if (cVar != null) {
            ((com.fyber.inneractive.sdk.flow.nativead.f) cVar).a(inneractiveInfrastructureError, "mVideoContentLoader is null, can't start loading");
        }
        IAlog.b("%smVideoContentLoader is null, can't start loading", IAlog.a(this));
    }

    @Override // com.fyber.inneractive.sdk.player.s
    public final void c() throws JSONException, NumberFormatException, IOException {
        w wVar;
        this.g = com.fyber.inneractive.sdk.flow.nativead.b.LOADED;
        c cVar = this.e;
        if (cVar == null || (wVar = this.f) == null) {
            IAlog.b("%sCan't notify success, required member is null in onAdLoaded. Is null: mLoadListener: %s, mVideoContentLoader: %s", IAlog.a(this), Boolean.valueOf(this.e == null), Boolean.valueOf(this.f == null));
            return;
        }
        v0 v0Var = (v0) wVar.c;
        com.fyber.inneractive.sdk.flow.nativead.f fVar = (com.fyber.inneractive.sdk.flow.nativead.f) cVar;
        if (v0Var == null) {
            fVar.a(new InneractiveInfrastructureError(InneractiveErrorCode.NATIVE_AD_FAILED_TO_LOAD, k.NATIVE_AD_EMPTY_CONTENT), "Undetectable main media");
        } else {
            fVar.e = v0Var;
            fVar.a();
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.c
    public final void destroy() {
        w wVar = this.f;
        if (wVar != null) {
            z zVar = wVar.c;
            if (zVar != null) {
                ((v0) zVar).destroy();
            }
            w wVar2 = this.f;
            wVar2.getClass();
            IAlog.a("%s: IAAdContentLoaderImpl : cancel load ad content retry task", IAlog.a(wVar2));
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(wVar2.l);
            wVar2.k.a();
            this.f = null;
        }
        this.e = null;
        this.d = null;
        this.c = null;
        this.g = com.fyber.inneractive.sdk.flow.nativead.b.DESTROYED;
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.c
    public final boolean a() {
        return this.g == com.fyber.inneractive.sdk.flow.nativead.b.LOADING;
    }
}
