package com.unity3d.ads.core.domain.adload;

import com.unity3d.ads.core.data.model.AdObject;
import defpackage.bn0;
import defpackage.o20;
import defpackage.r10;
import gatewayprotocol.v1.AdResponseOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface PreShowWebViewStrategy {
    Object acquireForShow(o20 o20Var, AdObject adObject, r10 r10Var);

    Object onAdExpired(AdObject adObject, r10 r10Var);

    Object onLoadSuccess(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, o20 o20Var, bn0 bn0Var, r10 r10Var);

    Object onShowComplete(AdObject adObject, r10 r10Var);
}
