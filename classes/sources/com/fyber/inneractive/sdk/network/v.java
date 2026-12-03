package com.fyber.inneractive.sdk.network;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Calendar;
import java.util.HashMap;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v implements Runnable {
    public final /* synthetic */ y a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ String g;
    public final /* synthetic */ w h;

    public v(w wVar, y yVar, String str, String str2, String str3, String str4, Integer num, String str5) {
        this.h = wVar;
        this.a = yVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = num;
        this.g = str5;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String strA;
        HashMap map;
        com.fyber.inneractive.sdk.response.e eVar;
        w wVar = this.h;
        t tVar = wVar.b;
        if (tVar != null) {
            this.a.a(Integer.valueOf(tVar.val), "err");
            this.h.b.getClass();
            strA = r1.ERROR_TABLE.a();
            IAlog.a("Event dispatcher - dispatching error: %s", this.h.b);
            IAlog.d("%s %s", "DISPATCHED_SDK_ERROR", Integer.valueOf(this.h.b.val));
        } else {
            u uVar = wVar.c;
            if (uVar != null) {
                this.a.a(Integer.valueOf(uVar.val), "event");
                this.h.c.getClass();
                strA = r1.EVENT_TABLE.a();
                IAlog.a("Event dispatcher - dispatching event: %s", this.h.c);
                IAlog.d("%s %s", "DISPATCHED_SDK_EVENT", Integer.valueOf(this.h.c.val));
            } else {
                strA = null;
            }
        }
        y yVar = this.a;
        StringBuilder sb = new StringBuilder();
        sb.append(strA);
        w wVar2 = this.h;
        t tVar2 = wVar2.b;
        sb.append(tVar2 != null ? String.valueOf(tVar2.val) : String.valueOf(wVar2.c.val));
        yVar.a(sb.toString(), "table");
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        this.a.a(Long.valueOf(calendar.getTimeInMillis()), "date_created");
        if (!IAConfigManager.c()) {
            this.a.a(this.b, "contentid");
            this.a.a(this.c, "fairbidv");
            if (!TextUtils.isEmpty(this.d)) {
                this.a.a(this.d, "placement_type");
            }
            if (!TextUtils.isEmpty(this.e)) {
                this.a.a(this.e, "spot_id");
            }
            if (!InneractiveAdManager.isCurrentUserAChild()) {
                String strF = com.fyber.inneractive.sdk.util.k.f();
                if (!TextUtils.isEmpty(strF)) {
                    this.a.a(strF, "ciso");
                }
            }
            this.a.a(this.f, "ad_type");
            if (this.h.g && !TextUtils.isEmpty(this.g)) {
                this.a.c = this.g;
            }
            this.a.a(com.fyber.inneractive.sdk.util.b1.a().b(), "n");
            try {
                this.a.a(w.h.format(calendar.getTime()), "day");
            } catch (Throwable unused) {
            }
            this.a.a(Integer.valueOf(calendar.get(11)), "hour");
            JSONArray jSONArray = this.h.d;
            if (jSONArray != null && jSONArray.length() > 0) {
                this.a.a(this.h.d, "experiments");
            }
            com.fyber.inneractive.sdk.response.e eVar2 = this.h.e;
            if (eVar2 != null && eVar2.A) {
                this.a.a("1", "sdk_bidding");
            }
            if (InneractiveAdManager.isCurrentUserAChild()) {
                this.a.a("1", "child_mode");
            }
            IAConfigManager iAConfigManager = IAConfigManager.Q;
            this.a.a(iAConfigManager.F.o() && (eVar = this.h.e) != null && eVar.E != com.fyber.inneractive.sdk.ignite.r.NONE ? "1" : "0", "ignite");
            y yVar2 = this.a;
            com.fyber.inneractive.sdk.ignite.q qVar = iAConfigManager.F.p;
            yVar2.a(qVar != null ? qVar.a.d() : null, "ignitep");
            y yVar3 = this.a;
            com.fyber.inneractive.sdk.ignite.q qVar2 = iAConfigManager.F.p;
            yVar3.a(qVar2 != null ? qVar2.a.i() : null, "ignitev");
            com.fyber.inneractive.sdk.response.e eVar3 = this.h.e;
            String str = eVar3 == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : eVar3.x;
            if (!TextUtils.isEmpty(str)) {
                this.a.a(str, "store_bundle_id");
            }
            JSONArray jSONArrayB = iAConfigManager.N.b();
            if (jSONArrayB != null && jSONArrayB.length() > 0) {
                this.a.a(jSONArrayB, "s_experiments");
            }
            com.fyber.inneractive.sdk.response.e eVar4 = this.h.e;
            if (eVar4 != null && eVar4.I) {
                this.a.a("1", "dynamic_controls");
            }
        }
        JSONArray jSONArray2 = this.h.f;
        if (jSONArray2 != null && jSONArray2.length() > 0) {
            int i = 0;
            while (true) {
                if (i >= jSONArray2.length()) {
                    break;
                }
                if (jSONArray2.optJSONObject(i).length() >= 1) {
                    this.a.a(this.h.f, "extra");
                    break;
                }
                i++;
            }
        }
        y yVar4 = this.a;
        yVar4.getClass();
        if (TextUtils.isEmpty(yVar4.a) || (map = yVar4.b) == null || map.size() == 0) {
            return;
        }
        f fVar = IAConfigManager.Q.H;
        fVar.getClass();
        JSONObject jSONObject = new JSONObject();
        HashMap map2 = yVar4.b;
        for (String str2 : map2.keySet()) {
            Object obj = map2.get(str2);
            if (obj != null) {
                try {
                    jSONObject.put(str2, obj);
                } catch (JSONException unused2) {
                }
            }
        }
        String strSubstring = yVar4.c;
        if (strSubstring != null) {
            int length = strSubstring.length();
            if (length > 51200) {
                int iIndexOf = strSubstring.indexOf("iawrapper");
                if (iIndexOf == -1) {
                    iIndexOf = 0;
                }
                strSubstring = strSubstring.substring(iIndexOf, 51199);
                IAlog.a("Sdk event dispatcher: message size %d is too long! trimming message to %d Characters", Integer.valueOf(length), 51200);
            }
            try {
                jSONObject.put("ad", strSubstring);
            } catch (JSONException e) {
                IAlog.a("Failed inserting ad body to json", e, new Object[0]);
            }
        }
        if (IAlog.a == 1) {
            try {
                IAlog.d("%s, Event: %s", "SDK_EVENT", jSONObject.toString());
            } catch (Throwable unused3) {
            }
        }
        fVar.a.offer(jSONObject);
        if (fVar.a.size() > 30) {
            com.fyber.inneractive.sdk.util.e1 e1Var = fVar.d;
            if (e1Var != null && e1Var.hasMessages(12312329)) {
                fVar.d.removeMessages(12312329);
            }
            com.fyber.inneractive.sdk.util.e1 e1Var2 = fVar.d;
            if (e1Var2 != null) {
                e1Var2.post(new c(fVar, 12312329, 0L));
            }
        }
    }
}
