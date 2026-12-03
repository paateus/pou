package com.unity3d.ads.core.domain;

import android.net.Uri;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidRemoveUrlQuery implements RemoveUrlQuery {
    @Override // com.unity3d.ads.core.domain.RemoveUrlQuery
    public String invoke(String str) {
        str.getClass();
        String string = Uri.parse(str).buildUpon().clearQuery().build().toString();
        string.getClass();
        return string;
    }
}
