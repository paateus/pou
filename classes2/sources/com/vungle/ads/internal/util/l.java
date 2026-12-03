package com.vungle.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.vungle.ads.LinkError;
import com.vungle.ads.internal.protos.Sdk;
import java.net.URISyntaxException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l {
    public static boolean a(String str, String str2, Context context, s sVar, com.vungle.ads.internal.ui.m mVar) {
        context.getClass();
        if ((str != null && str.length() != 0) || (str2 != null && str2.length() != 0)) {
            boolean z = !(context instanceof Activity);
            try {
                Intent intentA = a(z, str);
                Intent intentA2 = a(z, str2);
                d dVar = d.f;
                return a.a(context, intentA, intentA2, mVar);
            } catch (Exception e) {
                if (str == null || str.length() == 0) {
                    new LinkError(Sdk.SDKError.Reason.LINK_COMMAND_OPEN_FAILED, com.iab.omid.library.vungle.d.a("Fail to open ", str2)).setLogEntry$vungle_ads_release(sVar).logErrorNoReturnValue$vungle_ads_release();
                } else {
                    new LinkError(Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED, com.iab.omid.library.vungle.d.a("Fail to open ", str)).setLogEntry$vungle_ads_release(sVar).logErrorNoReturnValue$vungle_ads_release();
                }
                boolean z2 = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error while opening url");
                sbA.append(e.getLocalizedMessage());
                t.b("ExternalRouter", sbA.toString());
                t.a("ExternalRouter", "Cannot open url " + str2);
            }
        }
        return false;
    }

    public static Intent a(boolean z, String str) throws URISyntaxException {
        Intent uri = null;
        if (str != null) {
            try {
                if (str.length() != 0) {
                    uri = Intent.parseUri(str, 0);
                }
            } catch (URISyntaxException e) {
                boolean z2 = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("url format is not correct ");
                sbA.append(e.getLocalizedMessage());
                t.b("ExternalRouter", sbA.toString());
            }
        }
        if (uri != null && z) {
            uri.setFlags(268435456);
            return uri;
        }
        return uri;
    }
}
