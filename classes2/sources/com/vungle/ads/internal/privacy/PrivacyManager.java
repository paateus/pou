package com.vungle.ads.internal.privacy;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.ServiceLocator;
import com.vungle.ads.internal.model.o2;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.u;
import com.vungle.ads.internal.util.t;
import defpackage.l32;
import defpackage.n32;
import defpackage.vz0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PrivacyManager {
    public static final PrivacyManager INSTANCE = new PrivacyManager();
    public static final AtomicReference a = new AtomicReference();
    public static final AtomicReference b = new AtomicReference();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static String d;
    public static String e;
    public static String f;
    public static Long g;
    public static PrivacyConsent h;
    public static FilePreferences i;
    public static SharedPreferences j;

    public static String b() {
        String str = d;
        return str == null ? "unknown" : str;
    }

    public static COPPA c() {
        AtomicReference atomicReference = b;
        return atomicReference.get() == null ? COPPA.COPPA_NOTSET : vz0.a(atomicReference.get(), Boolean.TRUE) ? COPPA.COPPA_ENABLED : vz0.a(atomicReference.get(), Boolean.FALSE) ? COPPA.COPPA_DISABLED : COPPA.COPPA_NOTSET;
    }

    public static Boolean d() {
        Object objB;
        String string;
        try {
            l32.a aVar = l32.b;
            SharedPreferences sharedPreferences = j;
            objB = l32.b(sharedPreferences != null ? Integer.valueOf(sharedPreferences.getInt("IABTCF_gdprApplies", -1)) : null);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.e(objB) != null) {
            try {
                SharedPreferences sharedPreferences2 = j;
                objB = l32.b((sharedPreferences2 == null || (string = sharedPreferences2.getString("IABTCF_gdprApplies", "-1")) == null) ? null : Integer.valueOf(Integer.parseInt(string)));
            } catch (Throwable th2) {
                l32.a aVar3 = l32.b;
                objB = l32.b(n32.a(th2));
            }
        }
        if (l32.g(objB)) {
            objB = null;
        }
        Integer num = (Integer) objB;
        if (num != null && num.intValue() == 1) {
            return Boolean.TRUE;
        }
        if (num != null && num.intValue() == 0) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static boolean e() {
        Boolean bool;
        int iA = u.a(a());
        if (iA == 0) {
            bool = (Boolean) a.get();
            if (bool == null && !bool.booleanValue()) {
                return true;
            }
        } else if (iA != 1) {
            if (iA != 2) {
                iq3.a();
                return false;
            }
            bool = (Boolean) a.get();
            if (bool == null) {
            }
        }
        return false;
    }

    public static boolean f() {
        FilePreferences filePreferences;
        if (vz0.a(d(), Boolean.TRUE)) {
            ConfigManager.INSTANCE.getClass();
            o2 o2VarP = ConfigManager.p();
            int i2 = o2VarP == null ? -1 : a.a[o2VarP.ordinal()];
            if (i2 != -1) {
                if (i2 != 1 && i2 != 2) {
                    if (i2 != 3) {
                        iq3.a();
                        return false;
                    }
                }
                return true;
            }
            SharedPreferences sharedPreferences = j;
            String string = sharedPreferences != null ? sharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "") : null;
            String str = string != null ? string : "";
            FilePreferences filePreferences2 = i;
            if (!vz0.a(filePreferences2 != null ? filePreferences2.c() : null, str)) {
                if (str.length() != 0 && (filePreferences = i) != null) {
                    filePreferences.a("previous_tcf_token", str).b();
                }
                return true;
            }
        }
        return false;
    }

    public final synchronized void a(Context context) {
        context.getClass();
        AtomicBoolean atomicBoolean = c;
        if (atomicBoolean.get()) {
            boolean z = com.vungle.ads.internal.util.u.a;
            t.c("PrivacyManager", "PrivacyManager already initialized");
            return;
        }
        j = PreferenceManager.getDefaultSharedPreferences(context);
        FilePreferences filePreferences = (FilePreferences) ServiceLocator.d.a(context).getService(FilePreferences.class);
        i = filePreferences;
        AtomicReference atomicReference = a;
        Boolean bool = (Boolean) atomicReference.get();
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            FilePreferences filePreferences2 = i;
            if (filePreferences2 != null) {
                filePreferences2.a(zBooleanValue, "disable_ad_id").b();
            }
        } else {
            Boolean boolA = filePreferences.a("disable_ad_id");
            if (boolA != null) {
                atomicReference.set(boolA);
            }
        }
        String str = d;
        if (str != null) {
            String str2 = e;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = f;
            if (str3 == null) {
                str3 = "";
            }
            Long l = g;
            long jLongValue = l != null ? l.longValue() : 0L;
            FilePreferences filePreferences3 = i;
            if (filePreferences3 != null) {
                filePreferences3.a("gdpr_status", str).a("gdpr_source", str2).a("gdpr_message_version", str3).b("gdpr_timestamp", jLongValue).b();
            }
        } else {
            String string = filePreferences.getString("gdpr_status");
            PrivacyConsent privacyConsent = PrivacyConsent.OPT_IN;
            if (vz0.a(string, privacyConsent.getValue())) {
                string = privacyConsent.getValue();
            } else {
                PrivacyConsent privacyConsent2 = PrivacyConsent.OPT_OUT;
                if (vz0.a(string, privacyConsent2.getValue())) {
                    string = privacyConsent2.getValue();
                }
            }
            d = string;
            e = filePreferences.getString("gdpr_source");
            f = filePreferences.getString("gdpr_message_version");
            g = Long.valueOf(filePreferences.a("gdpr_timestamp", 0L));
        }
        PrivacyConsent privacyConsent3 = h;
        if (privacyConsent3 != null) {
            FilePreferences filePreferences4 = i;
            if (filePreferences4 != null) {
                filePreferences4.a("ccpa_status", privacyConsent3.getValue()).b();
            }
        } else {
            String string2 = filePreferences.getString("ccpa_status");
            PrivacyConsent privacyConsent4 = PrivacyConsent.OPT_OUT;
            if (!vz0.a(privacyConsent4.getValue(), string2)) {
                privacyConsent4 = PrivacyConsent.OPT_IN;
            }
            h = privacyConsent4;
        }
        AtomicReference atomicReference2 = b;
        Boolean bool2 = (Boolean) atomicReference2.get();
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            FilePreferences filePreferences5 = i;
            if (filePreferences5 != null) {
                filePreferences5.a(zBooleanValue2, "is_coppa").b();
            }
        } else {
            Boolean boolA2 = filePreferences.a("is_coppa");
            if (boolA2 != null) {
                atomicReference2.set(boolA2);
            }
        }
        atomicBoolean.set(true);
    }

    public final void updateCcpaConsent(PrivacyConsent privacyConsent) {
        privacyConsent.getClass();
        h = privacyConsent;
        FilePreferences filePreferences = i;
        if (filePreferences != null) {
            filePreferences.a("ccpa_status", privacyConsent.getValue()).b();
        }
    }

    public static void a(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        d = str;
        e = str2;
        f = str3;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        g = Long.valueOf(jCurrentTimeMillis);
        String str4 = f;
        if (str4 == null) {
            str4 = "";
        }
        FilePreferences filePreferences = i;
        if (filePreferences != null) {
            filePreferences.a("gdpr_status", str).a("gdpr_source", str2).a("gdpr_message_version", str4).b("gdpr_timestamp", jCurrentTimeMillis).b();
        }
    }

    public static void a(boolean z) {
        a.set(Boolean.valueOf(z));
        FilePreferences filePreferences = i;
        if (filePreferences != null) {
            filePreferences.a(z, "disable_ad_id").b();
        }
    }

    public static int a() {
        Boolean boolD = d();
        if (!vz0.a(boolD, Boolean.TRUE)) {
            return boolD == null ? 3 : 1;
        }
        ConfigManager.INSTANCE.getClass();
        o2 o2VarP = ConfigManager.p();
        int i2 = o2VarP == null ? -1 : a.a[o2VarP.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                return 2;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    iq3.a();
                    return 0;
                }
            }
        }
    }
}
