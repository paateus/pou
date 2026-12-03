package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.model.WebViewEvent;
import defpackage.fk2;
import defpackage.lm0;
import defpackage.r10;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface WebViewBridge {
    Map<String, lm0> getExposedFunctions();

    fk2 getOnInvocation();

    void handleCallback(String str, String str2, String str3);

    void handleInvocation(String str);

    Object request(String str, String str2, Object[] objArr, r10 r10Var);

    Object sendEvent(WebViewEvent webViewEvent, r10 r10Var);

    void setExposedFunctions(Map<String, ? extends lm0> map);
}
