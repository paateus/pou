package com.unity3d.ads.core.domain;

import defpackage.es2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CommonGetFileExtensionFromUrl implements GetFileExtensionFromUrl {
    private final RemoveUrlQuery removeUrlQuery;

    public CommonGetFileExtensionFromUrl(RemoveUrlQuery removeUrlQuery) {
        removeUrlQuery.getClass();
        this.removeUrlQuery = removeUrlQuery;
    }

    public final RemoveUrlQuery getRemoveUrlQuery() {
        return this.removeUrlQuery;
    }

    @Override // com.unity3d.ads.core.domain.GetFileExtensionFromUrl
    public String invoke(String str) {
        str.getClass();
        String strInvoke = this.removeUrlQuery.invoke(str);
        if (strInvoke == null) {
            return null;
        }
        String strR0 = es2.R0(strInvoke, '/', null, 2, null);
        if (!es2.Q(strR0, '.', false, 2, null)) {
            return null;
        }
        String strR02 = es2.R0(strR0, '.', null, 2, null);
        if (strR02.length() == 0) {
            return null;
        }
        return strR02;
    }
}
