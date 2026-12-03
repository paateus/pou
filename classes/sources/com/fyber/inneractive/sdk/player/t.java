package com.fyber.inneractive.sdk.player;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.external.InneractiveVideoError;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.model.vast.x;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.player.enums.VideoClickOrigin;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t implements q {
    public final b a;
    public final InneractiveAdRequest b;
    public final com.fyber.inneractive.sdk.response.g c;
    public final s d;
    public com.fyber.inneractive.sdk.model.vast.r e;
    public a f;
    public boolean g = false;
    public final com.fyber.inneractive.sdk.config.global.r h;

    public t(com.fyber.inneractive.sdk.response.g gVar, InneractiveAdRequest inneractiveAdRequest, v0 v0Var, s sVar) {
        this.b = inneractiveAdRequest;
        this.c = gVar;
        this.d = sVar;
        this.h = v0Var.c;
        this.a = new b(v0Var);
    }

    public final void a(InneractiveVideoError inneractiveVideoError, JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2;
        InneractiveErrorCode inneractiveErrorCode;
        com.fyber.inneractive.sdk.network.t tVar;
        com.fyber.inneractive.sdk.model.vast.b bVar;
        com.fyber.inneractive.sdk.network.t tVar2;
        if (jSONObject != null || inneractiveVideoError == null || this.f == null) {
            jSONObject2 = jSONObject;
        } else {
            jSONObject2 = new JSONObject();
            ((n) this.f).b(inneractiveVideoError, jSONObject2);
        }
        com.fyber.inneractive.sdk.flow.k kVar = com.fyber.inneractive.sdk.flow.k.UNSPECIFIED;
        if (inneractiveVideoError != null) {
            InneractiveVideoError.Error playerError = inneractiveVideoError.getPlayerError();
            int i = r.a[playerError.ordinal()];
            if (i == 1) {
                tVar2 = com.fyber.inneractive.sdk.network.t.VAST_ERROR_NO_MEDIA_FILES;
            } else if (i == 2) {
                tVar2 = com.fyber.inneractive.sdk.network.t.VAST_ERROR_FAILED_PLAYING_MEDIA_FILE;
            } else if (i == 3) {
                tVar2 = com.fyber.inneractive.sdk.network.t.VAST_ERROR_FAILED_PLAYING_ALL_MEDIA_FILES;
            } else if (i == 4) {
                tVar2 = com.fyber.inneractive.sdk.network.t.VAST_ERROR_PRE_BUFFER_TIMEOUT;
            } else if (i != 5) {
                IAlog.a("IAReportError, Does not know player error " + playerError.getErrorString(), new Object[0]);
                tVar2 = com.fyber.inneractive.sdk.network.t.VAST_UNKNOWN_PLAYER_ERROR;
            } else {
                tVar2 = com.fyber.inneractive.sdk.network.t.VAST_ERROR_BUFFER_TIMEOUT;
            }
            InneractiveAdRequest inneractiveAdRequest = this.b;
            com.fyber.inneractive.sdk.response.g gVar = this.c;
            JSONArray jSONArrayB = this.h.b();
            w wVar = new w(gVar);
            wVar.b = tVar2;
            wVar.a = inneractiveAdRequest;
            wVar.d = jSONArrayB;
            if (jSONObject2 != null) {
                try {
                    wVar.f.put(new JSONObject(jSONObject2.toString()));
                } catch (Exception unused) {
                }
            }
            wVar.a((String) null);
        }
        if (InneractiveErrorCode.NON_SECURE_CONTENT_DETECTED == null) {
            com.fyber.inneractive.sdk.network.t tVar3 = com.fyber.inneractive.sdk.network.t.VPAID_ERROR_UNSECURE_CONTENT;
            InneractiveAdRequest inneractiveAdRequest2 = this.b;
            com.fyber.inneractive.sdk.response.g gVar2 = this.c;
            JSONArray jSONArrayB2 = this.h.b();
            w wVar2 = new w(gVar2);
            wVar2.b = tVar3;
            wVar2.a = inneractiveAdRequest2;
            wVar2.d = jSONArrayB2;
            wVar2.a((String) null);
        }
        if (inneractiveVideoError != null) {
            IAlog.a("got onMediaPlayerLoadError with: " + inneractiveVideoError.getPlayerError(), new Object[0]);
            if (z) {
                inneractiveErrorCode = InneractiveErrorCode.LOAD_TIMEOUT;
                kVar = com.fyber.inneractive.sdk.flow.k.VIDEO_AD_LOAD_TIMEOUT;
            } else {
                inneractiveErrorCode = null;
            }
            IAlog.a("got onMediaPlayerLoadError with: " + inneractiveVideoError.description(), new Object[0]);
            if (inneractiveVideoError.getPlayerError().isFatal()) {
                inneractiveErrorCode = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
                kVar = com.fyber.inneractive.sdk.flow.k.VIDEO_FATAL_ERROR;
            }
            if (inneractiveErrorCode == null) {
                inneractiveErrorCode = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
                kVar = com.fyber.inneractive.sdk.flow.k.VIDEO_ERROR_UNSPECIFIED;
            }
        } else {
            inneractiveErrorCode = null;
        }
        if (z) {
            return;
        }
        this.e = null;
        com.fyber.inneractive.sdk.response.g gVar3 = this.c;
        if (gVar3 != null && (bVar = gVar3.N) != null) {
            this.e = (com.fyber.inneractive.sdk.model.vast.r) bVar.d.poll();
        }
        if (this.e != null) {
            if (this.g) {
                return;
            }
            try {
                this.f = this.a.a();
            } catch (Throwable th) {
                this.d.a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.k.COULD_NOT_CREATE_FLOW_MANAGER, th));
            }
            a();
            return;
        }
        InneractiveVideoError.Error playerError2 = new InneractiveVideoError(InneractiveVideoError.Error.ERROR_FAILED_PLAYING_ALL_MEDIA_FILES).getPlayerError();
        int i2 = r.a[playerError2.ordinal()];
        if (i2 == 1) {
            tVar = com.fyber.inneractive.sdk.network.t.VAST_ERROR_NO_MEDIA_FILES;
        } else if (i2 == 2) {
            tVar = com.fyber.inneractive.sdk.network.t.VAST_ERROR_FAILED_PLAYING_MEDIA_FILE;
        } else if (i2 == 3) {
            tVar = com.fyber.inneractive.sdk.network.t.VAST_ERROR_FAILED_PLAYING_ALL_MEDIA_FILES;
        } else if (i2 == 4) {
            tVar = com.fyber.inneractive.sdk.network.t.VAST_ERROR_PRE_BUFFER_TIMEOUT;
        } else if (i2 != 5) {
            IAlog.a("IAReportError, Does not know player error " + playerError2.getErrorString(), new Object[0]);
            tVar = com.fyber.inneractive.sdk.network.t.VAST_UNKNOWN_PLAYER_ERROR;
        } else {
            tVar = com.fyber.inneractive.sdk.network.t.VAST_ERROR_BUFFER_TIMEOUT;
        }
        InneractiveAdRequest inneractiveAdRequest3 = this.b;
        com.fyber.inneractive.sdk.response.g gVar4 = this.c;
        JSONArray jSONArrayB3 = this.h.b();
        w wVar3 = new w(gVar4);
        wVar3.b = tVar;
        wVar3.a = inneractiveAdRequest3;
        wVar3.d = jSONArrayB3;
        wVar3.a((String) null);
        s sVar = this.d;
        if (sVar != null) {
            if (inneractiveVideoError != null) {
                sVar.a(new InneractiveInfrastructureError(inneractiveErrorCode, kVar, inneractiveVideoError.getCause()));
            } else {
                sVar.a(new InneractiveInfrastructureError(inneractiveErrorCode, com.fyber.inneractive.sdk.flow.k.VIDEO_ERROR_NULL));
            }
        }
    }

    public final void a() {
        a aVar = this.f;
        if (aVar != null) {
            com.fyber.inneractive.sdk.model.vast.r rVar = this.e;
            n nVar = (n) aVar;
            nVar.l = this;
            if (rVar != null) {
                String str = rVar.g;
                nVar.o = rVar;
                nVar.k++;
                nVar.h = false;
                nVar.j = false;
                IAlog.a("IAMediaPlayerFlowManager: playNextMediaFile - loading video url: %s", str);
                IAlog.a("IAMediaPlayerFlowManager: start - start fetching video frame", new Object[0]);
                if (nVar.i) {
                    return;
                }
                nVar.a.a(str, nVar.m);
                return;
            }
            return;
        }
        this.d.a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.k.COULD_NOT_LOAD_USING_FLOW_MANAGER, new Exception("loadNextMediaFile flowManager is null")));
    }

    public final void a(String str, String... strArr) {
        a aVar = this.f;
        if (aVar != null) {
            n nVar = (n) aVar;
            if ("TRACKING_COMPLETED".equalsIgnoreCase(str)) {
                nVar.s = true;
                return;
            }
            if ("EVENT_TRACKING".equalsIgnoreCase(str)) {
                for (String str2 : strArr) {
                    nVar.a(nVar.q, VideoClickOrigin.InvalidOrigin, x.a(str2));
                }
            }
        }
    }
}
