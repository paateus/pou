package com.unity3d.ads.core.data.model;

import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class GatewayUrl {
    private final String url;

    private /* synthetic */ GatewayUrl(String str) {
        this.url = str;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ GatewayUrl m44boximpl(String str) {
        return new GatewayUrl(str);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static String m45constructorimpl(String str) {
        str.getClass();
        return str;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m46equalsimpl(String str, Object obj) {
        return (obj instanceof GatewayUrl) && vz0.a(str, ((GatewayUrl) obj).m50unboximpl());
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m47equalsimpl0(String str, String str2) {
        return vz0.a(str, str2);
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m48hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m49toStringimpl(String str) {
        return "GatewayUrl(url=" + str + ')';
    }

    public boolean equals(Object obj) {
        return m46equalsimpl(this.url, obj);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return m48hashCodeimpl(this.url);
    }

    public String toString() {
        return m49toStringimpl(this.url);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m50unboximpl() {
        return this.url;
    }
}
