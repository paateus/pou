package com.fyber.inneractive.sdk.config.global;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j implements d {
    public final String a;
    public final boolean b;

    public j(boolean z, String str) {
        this.a = str;
        this.b = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c3, code lost:
    
        r9 = false;
     */
    @Override // com.fyber.inneractive.sdk.config.global.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(e eVar) {
        boolean z;
        if (!TextUtils.isEmpty(this.a)) {
            String version = InneractiveAdManager.getVersion();
            IAlog.a("%s: shouldApply - running version: %s", "j", version);
            IAlog.a("%s: shouldApply - filter version: %s", "j", this.a);
            String[] strArrSplit = version.split("\\.", 4);
            String[] strArrSplit2 = this.a.split("\\.", 4);
            String str = strArrSplit2[strArrSplit2.length - 1];
            if (str.equals("*")) {
                for (int i = 0; i < strArrSplit2.length - 1; i++) {
                    if (strArrSplit.length < i) {
                        IAlog.a("%s: shouldApplyByAsterix - running version is shorter than filter. applying", "j");
                    } else if (!strArrSplit[i].equals(strArrSplit2[i])) {
                        IAlog.a("%s: shouldApplyByAsterix - running version does not comply with filter. applying", "j");
                    }
                    z = true;
                }
                IAlog.a("%s: shouldApplyByAsterix - version aligned with filter. do not apply", "j");
                z = false;
                IAlog.a("%s: shouldApply - * version match: %b", "j", Boolean.valueOf(!z));
                boolean z2 = this.b;
                return z ? z2 : !z2;
            }
            if (str.equals("+")) {
                int i2 = 0;
                while (true) {
                    if (i2 >= strArrSplit2.length - 1) {
                        IAlog.a("%s: shouldApplyByAsterix - version aligned with filter. do not apply", "j");
                        break;
                    }
                    if (strArrSplit.length < i2) {
                        IAlog.a("%s: shouldApplyByPlus - running version is shorter than filter. applying", "j");
                        break;
                    }
                    try {
                        int iIntValue = Integer.valueOf(strArrSplit2[i2]).intValue();
                        int iIntValue2 = Integer.valueOf(strArrSplit[i2]).intValue();
                        if (iIntValue2 > iIntValue) {
                            IAlog.a("%s: shouldApplyByPlus - running version is greater than the filter's version. no filter needed", "j");
                            break;
                        }
                        if (iIntValue2 < iIntValue) {
                            IAlog.a("%s: shouldApplyByPlus - running version is lower than the filter's version. applying filter ", "j");
                            break;
                        }
                        i2++;
                    } catch (NumberFormatException e) {
                        IAlog.a("%s: shouldApplyByPlus - Error in version string! Not a number. %s", "j", e.getMessage());
                    }
                }
                boolean z3 = true;
                IAlog.a("%s: shouldApply - + version match: %b", "j", Boolean.valueOf(!z3));
                boolean z4 = this.b;
                return z3 ? z4 : !z4;
            }
            boolean zEqualsIgnoreCase = this.a.equalsIgnoreCase(version);
            IAlog.a("%s: shouldApply - exact version match: %b", "j", Boolean.valueOf(zEqualsIgnoreCase));
            boolean z5 = this.b;
            if (!zEqualsIgnoreCase) {
                return z5;
            }
            if (!z5) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "sdk - " + this.a + " include: " + this.b;
    }
}
