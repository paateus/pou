package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.extensions.StringExtensionsKt;
import defpackage.es2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class GetAssetFileName {
    public final String invoke(String str) {
        str.getClass();
        String strP0 = es2.P0(es2.R0(es2.V0(str, '?', null, 2, null), '/', null, 2, null), '.', "");
        if (es2.f0(strP0)) {
            return StringExtensionsKt.getSHA256Hash(str);
        }
        return StringExtensionsKt.getSHA256Hash(str) + '.' + strP0;
    }
}
