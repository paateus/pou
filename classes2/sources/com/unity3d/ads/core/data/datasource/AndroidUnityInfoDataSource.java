package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.preferences.AndroidPreferences;
import defpackage.es2;
import defpackage.lm0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidUnityInfoDataSource {
    private final lm0 contextProvider;

    public AndroidUnityInfoDataSource(lm0 lm0Var) {
        lm0Var.getClass();
        this.contextProvider = lm0Var;
    }

    private final String getPlayerPrefId(String str) {
        String packageName;
        String string;
        Context context = (Context) this.contextProvider.invoke();
        if (context == null || (packageName = context.getPackageName()) == null || (string = AndroidPreferences.getString(packageName.concat(".v2.playerprefs"), str)) == null || es2.f0(string)) {
            return null;
        }
        return string;
    }

    public final String getUnityInstallationId() {
        return getPlayerPrefId(UnityAdsConstants.Preferences.PREF_KEY_UNITY_INSTALLATION_ID);
    }

    public final String getUnityMegaSessionId() {
        return getPlayerPrefId(UnityAdsConstants.Preferences.PREF_KEY_UNITY_MEGA_SESSION_ID);
    }
}
