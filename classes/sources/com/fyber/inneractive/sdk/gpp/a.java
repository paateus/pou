package com.fyber.inneractive.sdk.gpp;

import android.content.SharedPreferences;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.v;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a {
    public String b;
    public String d;
    public Boolean e;
    public final AtomicReference a = new AtomicReference();
    public final com.fyber.inneractive.sdk.tcf.a c = new com.fyber.inneractive.sdk.tcf.a();

    public final boolean a() {
        Boolean bool = this.e;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = this.b;
        if (str == null || str.isEmpty()) {
            this.e = Boolean.FALSE;
            return false;
        }
        for (String str2 : this.b.split("_")) {
            try {
            } catch (NumberFormatException e) {
                IAlog.a("%s Error parsing section ID: %s", e, "GppManager", str2);
            }
            if (Integer.parseInt(str2.trim()) == 2) {
                this.e = Boolean.TRUE;
                return true;
            }
            continue;
        }
        this.e = Boolean.FALSE;
        return false;
    }

    public final void b() {
        String string = null;
        this.e = null;
        if (this.a.get() != null) {
            try {
                this.d = ((SharedPreferences) this.a.get()).getString("IABGPP_HDR_GppString", null);
            } catch (Throwable th) {
                IAlog.a("%s Error on getGppString", th, "GppManager");
            }
        }
        if (this.a.get() != null) {
            try {
                this.b = ((SharedPreferences) this.a.get()).getString("IABGPP_GppSID", null);
            } catch (Throwable th2) {
                IAlog.a("%s Error on computeAvailableSections", th2, "GppManager");
            }
        }
        com.fyber.inneractive.sdk.tcf.a aVar = this.c;
        aVar.b = null;
        aVar.c = false;
        if (this.a.get() != null) {
            try {
                string = ((SharedPreferences) this.a.get()).getString("IABGPP_2_String", null);
            } catch (Throwable th3) {
                IAlog.a("%s Error on getSectionGppString", th3, "GppManager");
            }
        }
        if (string == null) {
            IAlog.a("%s decodeTcf - gppTcfString is null, not decoding TCF", "GppManager");
            return;
        }
        com.fyber.inneractive.sdk.tcf.a aVar2 = this.c;
        aVar2.b = string;
        String[] strArrSplit = string.split("\\.");
        if (strArrSplit.length == 0 || !v.b(strArrSplit[0])) {
            IAlog.a("%s empty string", "GppTcf");
            return;
        }
        try {
            aVar2.a.a(strArrSplit[0]);
            aVar2.a();
            aVar2.c = true;
            IAlog.a(" %s parsed object: %s", "GppTcf", aVar2.toString());
        } catch (Exception unused) {
            IAlog.b("%s invalid TC string: %s", "GppTcf", aVar2.b);
        }
    }
}
