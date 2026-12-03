package com.vungle.ads.internal.downloader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class a {
    public static boolean a(c cVar) {
        cVar.getClass();
        if (cVar.b() != 1) {
            return false;
        }
        int iC = cVar.c();
        if (iC != -1 && iC != 408 && iC != 500) {
            switch (iC) {
                case 502:
                case 503:
                case 504:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }
}
