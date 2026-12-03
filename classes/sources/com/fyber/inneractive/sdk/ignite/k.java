package com.fyber.inneractive.sdk.ignite;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k {
    public final Context a;
    public volatile String c;
    public volatile String d;
    public volatile String e;
    public final Object b = new Object();
    public volatile boolean f = false;

    public k(Context context) {
        this.a = context.getApplicationContext();
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strA = com.fyber.inneractive.sdk.util.v.a(str);
        if (TextUtils.isEmpty(strA)) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        try {
            return new JSONObject(strA).optString(str2, null);
        } catch (JSONException e) {
            IAlog.b("%s: Unable to parse Ignite build token: %s", "IgniteBuildTokenClaimsResolver", e.getMessage());
            return null;
        }
    }

    public final void b() {
        if (this.f) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences("IgniteMetaData", 0);
            String string = sharedPreferences.getString("InstallAgent", null);
            if (string != null) {
                this.d = string;
                return;
            }
            String strA = a(a(), "dim");
            this.d = strA;
            if (this.f || TextUtils.isEmpty(strA)) {
                return;
            }
            sharedPreferences.edit().putString("InstallAgent", strA).apply();
        } catch (Exception e) {
            IAlog.b("%s: Unable to resolve Ignite install agent: %s", "IgniteBuildTokenClaimsResolver", e.getMessage());
        }
    }

    public final String a() {
        String str;
        String str2 = this.c;
        if (str2 != null) {
            return str2;
        }
        synchronized (this.b) {
            try {
                if (this.c == null && !this.f) {
                    this.c = m.a(this.a);
                }
                str = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
