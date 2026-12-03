package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzcv {
    public static final zzdw d = zzdw.q("UMP_CoMoAdStoragePurposeConsentStatus", "UMP_CoMoAdUserDataPurposeConsentStatus", "UMP_CoMoAdPersonalizationPurposeConsentStatus", "UMP_CoMoAnalyticsStoragePurposeConsentStatus", "IABTCF_gdprApplies");
    public final Context b;
    public final Map a = new HashMap();
    public final Map c = new HashMap();

    public zzcv(Context context) {
        this.b = context;
    }

    public final Map b() {
        return this.a;
    }

    public final void c() {
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ((SharedPreferences.Editor) it.next()).commit();
        }
    }

    public final void d() {
        this.a.clear();
    }

    public final boolean e(String str, Object obj) {
        zzcu zzcuVarA = zzcw.a(this.b, str);
        if (zzcuVarA == null) {
            return false;
        }
        SharedPreferences.Editor editorF = f(zzcuVarA.a);
        if (obj instanceof Integer) {
            Integer num = (Integer) obj;
            String str2 = zzcuVarA.b;
            editorF.putInt(str2, num.intValue());
            if (!d.contains(str2)) {
                return true;
            }
            this.a.put(str2, num);
            return true;
        }
        if (obj instanceof Long) {
            editorF.putLong(zzcuVarA.b, ((Long) obj).longValue());
            return true;
        }
        if (obj instanceof Double) {
            editorF.putFloat(zzcuVarA.b, ((Double) obj).floatValue());
            return true;
        }
        if (obj instanceof Float) {
            editorF.putFloat(zzcuVarA.b, ((Float) obj).floatValue());
            return true;
        }
        if (obj instanceof Boolean) {
            editorF.putBoolean(zzcuVarA.b, ((Boolean) obj).booleanValue());
            return true;
        }
        if (!(obj instanceof String)) {
            return false;
        }
        editorF.putString(zzcuVarA.b, (String) obj);
        return true;
    }

    public final SharedPreferences.Editor f(String str) {
        Map map = this.c;
        if (!map.containsKey(str)) {
            map.put(str, this.b.getSharedPreferences(str, 0).edit());
        }
        return (SharedPreferences.Editor) map.get(str);
    }
}
