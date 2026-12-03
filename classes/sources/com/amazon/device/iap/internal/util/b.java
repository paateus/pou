package com.amazon.device.iap.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.ads.mediation.vungle.VungleConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class b {
    private static final String a = b.class.getName().concat("_PREFS");

    public static void a(String str, String str2) {
        d.a((Object) str, VungleConstants.KEY_USER_ID);
        Context contextB = com.amazon.device.iap.internal.d.d().b();
        d.a(contextB, "context");
        SharedPreferences.Editor editorEdit = contextB.getSharedPreferences(a, 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    public static String a(String str) {
        d.a((Object) str, VungleConstants.KEY_USER_ID);
        Context contextB = com.amazon.device.iap.internal.d.d().b();
        d.a(contextB, "context");
        return contextB.getSharedPreferences(a, 0).getString(str, null);
    }
}
