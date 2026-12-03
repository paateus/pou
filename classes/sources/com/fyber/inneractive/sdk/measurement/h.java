package com.fyber.inneractive.sdk.measurement;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.model.vast.x;
import com.google.android.gms.ads.RequestConfiguration;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h implements com.fyber.inneractive.sdk.response.i {
    public URL a;
    public String b;
    public String d;
    public String e;
    public String f;
    public final HashMap c = new HashMap();
    public boolean g = false;

    public final String a() {
        if (!this.g) {
            return "JavaScriptResource = ";
        }
        if (TextUtils.isEmpty(this.b)) {
            return "apiFramework = ";
        }
        if (this.b.equalsIgnoreCase("omid")) {
            return "JavaScriptResource_url = " + (TextUtils.isEmpty(this.f) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : this.f);
        }
        return "apiFramework = " + this.b;
    }

    public final boolean b() {
        if (!this.g || this.a == null) {
            return false;
        }
        String str = this.b;
        if (str != null) {
            return !TextUtils.isEmpty(str) && this.b.equalsIgnoreCase("omid");
        }
        return true;
    }

    public final String toString() {
        return "Verification{mJavaScriptResource=" + this.a + ", mTrackingEvents=" + this.c + ", mVerificationParameters='" + this.d + "', mVendor='" + this.e + "'}";
    }

    @Override // com.fyber.inneractive.sdk.response.i
    public final List a(x xVar) {
        HashMap map;
        if (xVar == null || (map = this.c) == null) {
            return null;
        }
        return (List) map.get(xVar);
    }

    public final void a(x xVar, String str) {
        List arrayList = (List) this.c.get(xVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c.put(xVar, arrayList);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        arrayList.add(str);
    }
}
