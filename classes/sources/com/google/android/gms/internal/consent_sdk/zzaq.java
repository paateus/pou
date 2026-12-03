package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.ump.ConsentInformation$PrivacyOptionsRequirementStatus;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzaq {
    public static final zzdw d = zzdw.o("IABTCF_TCString", "IABGPP_HDR_GppString", "IABGPP_GppSID", "IABUSPrivacy_String");
    public final Application a;
    public final SharedPreferences b;
    public final Set c;

    public zzaq(Application application) {
        this.a = application;
        SharedPreferences sharedPreferences = application.getSharedPreferences("__GOOGLE_FUNDING_CHOICE_SDK_INTERNAL__", 0);
        this.b = sharedPreferences;
        this.c = new HashSet(sharedPreferences.getStringSet("written_values", Collections.EMPTY_SET));
    }

    public final int a() {
        return this.b.getInt("consent_status", 0);
    }

    public final ConsentInformation$PrivacyOptionsRequirementStatus b() {
        return ConsentInformation$PrivacyOptionsRequirementStatus.valueOf(this.b.getString("privacy_options_requirement_status", ConsentInformation$PrivacyOptionsRequirementStatus.UNKNOWN.name()));
    }

    public final Map c() {
        String string;
        Set<String> stringSet = this.b.getStringSet("stored_info", zzdw.k());
        if (stringSet.isEmpty()) {
            stringSet = d;
        }
        HashMap map = new HashMap();
        for (String str : stringSet) {
            Application application = this.a;
            zzcu zzcuVarA = zzcw.a(application, str);
            if (zzcuVarA == null) {
                Log.d("UserMessagingPlatform", "Fetching request info: failed for key: ".concat(String.valueOf(str)));
            } else {
                Object obj = application.getSharedPreferences(zzcuVarA.a, 0).getAll().get(zzcuVarA.b);
                if (obj == null) {
                    Log.d("UserMessagingPlatform", "Stored info not exists: ".concat(String.valueOf(str)));
                } else {
                    if (obj instanceof Boolean) {
                        string = true != ((Boolean) obj).booleanValue() ? "0" : "1";
                    } else if (obj instanceof Number) {
                        string = obj.toString();
                    } else if (obj instanceof String) {
                        string = (String) obj;
                    } else {
                        Log.d("UserMessagingPlatform", "Failed to fetch stored info: ".concat(String.valueOf(str)));
                    }
                    map.put(str, string);
                }
            }
        }
        return map;
    }

    public final Set d() {
        return this.c;
    }

    public final void e() {
        Application application = this.a;
        Set set = this.c;
        zzcw.b(application, set);
        set.clear();
        this.b.edit().remove("stored_info").remove("consent_status").remove("consent_type").remove("privacy_options_requirement_status").remove("is_pub_misconfigured").remove("written_values").commit();
    }

    public final void f() {
        this.b.edit().putStringSet("written_values", this.c).commit();
    }

    public final void g(int i) {
        this.b.edit().putInt("consent_status", i).commit();
    }

    public final void h(boolean z) {
        this.b.edit().putBoolean("is_pub_misconfigured", z).commit();
    }

    public final void i(ConsentInformation$PrivacyOptionsRequirementStatus consentInformation$PrivacyOptionsRequirementStatus) {
        this.b.edit().putString("privacy_options_requirement_status", consentInformation$PrivacyOptionsRequirementStatus.name()).commit();
    }

    public final void j(Set set) {
        this.b.edit().putStringSet("stored_info", set).commit();
    }

    public final boolean k() {
        return this.b.getBoolean("is_pub_misconfigured", false);
    }
}
