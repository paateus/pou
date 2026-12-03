package com.iab.omid.library.vungle.utils;

import android.text.TextUtils;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class g {
    public static void a(Owner owner, CreativeType creativeType, ImpressionType impressionType) {
        if (owner == Owner.NONE) {
            kn.a("Impression owner is none");
            return;
        }
        if (creativeType == CreativeType.DEFINED_BY_JAVASCRIPT && owner == Owner.NATIVE) {
            kn.a("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        } else if (impressionType == ImpressionType.DEFINED_BY_JAVASCRIPT && owner == Owner.NATIVE) {
            kn.a("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
    }

    public static void b(com.iab.omid.library.vungle.adsession.a aVar) {
        if (aVar.i()) {
            t72.a("AdSession is finished");
        }
    }

    public static void c(com.iab.omid.library.vungle.adsession.a aVar) {
        if (aVar.l()) {
            t72.a("AdSession is started");
        }
    }

    private static void d(com.iab.omid.library.vungle.adsession.a aVar) {
        if (aVar.l()) {
            return;
        }
        t72.a("AdSession is not started");
    }

    public static void e(com.iab.omid.library.vungle.adsession.a aVar) {
        if (aVar.j()) {
            return;
        }
        t72.a("Impression event is not expected from the Native AdSession");
    }

    public static void f(com.iab.omid.library.vungle.adsession.a aVar) {
        if (aVar.k()) {
            return;
        }
        t72.a("Cannot create MediaEvents for JavaScript AdSession");
    }

    public static void g(com.iab.omid.library.vungle.adsession.a aVar) {
        if (aVar.d().c() == null) {
            return;
        }
        t72.a("AdEvents already exists for AdSession");
    }

    public static void h(com.iab.omid.library.vungle.adsession.a aVar) {
        if (aVar.d().d() == null) {
            return;
        }
        t72.a("MediaEvents already exists for AdSession");
    }

    public static void a() {
        if (Omid.isActive()) {
            return;
        }
        t72.a("Method called before OM SDK activation");
    }

    public static void a(com.iab.omid.library.vungle.adsession.a aVar) {
        d(aVar);
        b(aVar);
    }

    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        kn.a(str);
    }

    public static void a(String str, int i, String str2) {
        if (str.length() <= i) {
            return;
        }
        kn.a(str2);
    }

    public static void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            kn.a(str2);
        }
    }
}
