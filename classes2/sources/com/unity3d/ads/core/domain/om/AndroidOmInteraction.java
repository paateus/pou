package com.unity3d.ads.core.domain.om;

import android.webkit.WebView;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OmidOptions;
import defpackage.ao1;
import defpackage.by0;
import defpackage.c30;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class AndroidOmInteraction implements OmInteraction {
    private final c30 getCreativeType(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("creativeType");
        if (iOptInt == 1) {
            return c30.DEFINED_BY_JAVASCRIPT;
        }
        if (iOptInt == 2) {
            return c30.HTML_DISPLAY;
        }
        if (iOptInt == 3) {
            return c30.NATIVE_DISPLAY;
        }
        if (iOptInt == 4) {
            return c30.VIDEO;
        }
        if (iOptInt == 5) {
            return c30.AUDIO;
        }
        kn.a("Invalid creativeType");
        return null;
    }

    private final by0 getImpressionType(JSONObject jSONObject) {
        switch (jSONObject.optInt("impressionType")) {
            case 1:
                return by0.DEFINED_BY_JAVASCRIPT;
            case 2:
                return by0.UNSPECIFIED;
            case 3:
                return by0.LOADED;
            case 4:
                return by0.BEGIN_TO_RENDER;
            case 5:
                return by0.ONE_PIXEL;
            case 6:
                return by0.VIEWABLE;
            case 7:
                return by0.AUDIBLE;
            case 8:
                return by0.OTHER;
            default:
                kn.a("Invalid impressionType");
                return null;
        }
    }

    private final ao1 getImpressionsOwner(JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt("impressionOwner");
            if (iOptInt == 1) {
                return ao1.JAVASCRIPT;
            }
            if (iOptInt == 2) {
                return ao1.NATIVE;
            }
            if (iOptInt == 3) {
                return ao1.NONE;
            }
            throw new IllegalArgumentException("Invalid impressionOwner");
        } catch (IllegalArgumentException unused) {
            return ao1.NONE;
        }
    }

    private final ao1 getMediaEventsOwner(JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt("mediaEventsOwner");
            if (iOptInt == 1) {
                return ao1.JAVASCRIPT;
            }
            if (iOptInt == 2) {
                return ao1.NATIVE;
            }
            if (iOptInt == 3) {
                return ao1.NONE;
            }
            throw new IllegalArgumentException("Invalid mediaEventsOwner");
        } catch (IllegalArgumentException unused) {
            return ao1.NONE;
        }
    }

    private final ao1 getVideoEventsOwner(JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt("videoEventsOwner");
            if (iOptInt == 1) {
                return ao1.JAVASCRIPT;
            }
            if (iOptInt == 2) {
                return ao1.NATIVE;
            }
            if (iOptInt == 3) {
                return ao1.NONE;
            }
            throw new IllegalArgumentException("Invalid videoEventsOwner");
        } catch (IllegalArgumentException unused) {
            return ao1.NONE;
        }
    }

    @Override // com.unity3d.ads.core.domain.om.OmInteraction
    public OmidOptions getOMidOptions(JSONObject jSONObject) {
        jSONObject.getClass();
        return new OmidOptions(jSONObject.optBoolean("isolateVerificationScripts"), getImpressionsOwner(jSONObject), getVideoEventsOwner(jSONObject), jSONObject.optString("customReferenceData"), getImpressionType(jSONObject), getCreativeType(jSONObject), getMediaEventsOwner(jSONObject));
    }

    @Override // com.unity3d.ads.core.domain.om.OmInteraction
    public WebView getWebview(AdObject adObject) {
        WebViewContainer webViewContainer;
        adObject.getClass();
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (webViewContainer = adPlayer.getWebViewContainer()) == null) {
            return null;
        }
        return webViewContainer.getWebView();
    }
}
