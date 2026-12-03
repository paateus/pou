package com.fyber.inneractive.sdk.click;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.flow.z;
import com.fyber.inneractive.sdk.network.h1;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.a1;
import com.fyber.inneractive.sdk.util.i0;
import com.fyber.inneractive.sdk.util.v;
import java.net.URLDecoder;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r {
    public final a1 a;
    public Context b;
    public String c;
    public final boolean d;
    public o e;
    public h1 i;
    public boolean k;
    public com.fyber.inneractive.sdk.ignite.r l;
    public volatile boolean f = false;
    public long h = 0;
    public final ArrayList j = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final boolean m = IAConfigManager.Q.u.b.a(false, "should_decode_url");

    public r(boolean z, z zVar) {
        this.d = true;
        this.d = z;
        this.a = new a1(zVar);
    }

    public final void a(Context context, String str, o oVar, boolean z, com.fyber.inneractive.sdk.ignite.r rVar, String str2) {
        Uri uri;
        this.b = context;
        this.c = str;
        this.e = oVar;
        this.k = z;
        this.h = System.currentTimeMillis();
        this.l = rVar;
        b bVarA = a(this.c);
        IAlog.d("%s EVENT_CLICK %s %s", "VAST_EVENT", bVarA, str);
        if (bVarA == null) {
            String str3 = this.c;
            try {
                try {
                    uri = this.m ? !i0.c(str3) ? Uri.parse(URLDecoder.decode(str3, "utf-8")) : Uri.parse(str3) : i0.c(str3) ? Uri.parse(URLDecoder.decode(str3, "utf-8")) : Uri.parse(str3);
                } catch (Exception unused) {
                    IAlog.a("%sgetDecodedUri: Failed parsing Uri!", "SuperClickHandler");
                    uri = null;
                }
                if (a(uri)) {
                    IAlog.a("%sfollowRedirects: Fetching uri: %s", IAlog.a(this), uri.toString());
                    String string = uri.toString();
                    h1 h1Var = new h1(new m(this, string, str2), string);
                    this.i = h1Var;
                    IAConfigManager.Q.s.a(h1Var);
                }
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    return;
                }
                IAlog.b("%sfailed followRedirects %s", IAlog.a(this), e);
                this.g.add(new j(str3, false, q.INTERNAL_REDIRECT, null));
                a(new b(str3, q.FAILED, "followRedirects", e));
            }
        }
    }

    public final b a(String str) {
        Uri uri;
        a1 a1Var;
        boolean z;
        try {
            uri = Uri.parse(str);
        } catch (Exception unused) {
            IAlog.a("IAJavaUtil: getValidUri: Invalid url %s", str);
            uri = null;
        }
        int i = 0;
        if (uri == null) {
            this.g.add(new j(str, false, null, "illegal uri"));
            return a(a(str, null, "illegal uri"));
        }
        if (this.j.isEmpty()) {
            this.g.add(new j(str, false, null, "no click handlers found"));
            return a(a(str, null, "no click handlers found"));
        }
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a aVar = (a) obj;
            if (aVar.a(uri, this)) {
                Context context = this.b;
                b bVarA = context != null ? aVar.a(context, uri, this.g) : null;
                if (bVarA != null) {
                    if (bVarA.a == q.OPEN_GOOGLE_STORE && !(z = (a1Var = this.a).c) && !z) {
                        a1Var.c = true;
                        a1Var.b = System.currentTimeMillis();
                        com.fyber.inneractive.sdk.config.e eVar = IAConfigManager.Q.x.b;
                        if (eVar != null) {
                            eVar.a.add(a1Var);
                        }
                    }
                    return a(bVarA);
                }
            }
        }
        return null;
    }

    public final boolean a(Uri uri) {
        if (uri == null) {
            IAlog.a("%s followRedirects: Got a url which is not valid: null", IAlog.a(this));
            this.g.add(new j(null, false, null, "Invalid url"));
            a(a(uri.toString(), "followRedirects", "Invalid url"));
            return false;
        }
        String scheme = uri.getScheme();
        if (scheme != null && (scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https"))) {
            return true;
        }
        IAlog.a("%scould not follow redirects for scheme: %s", IAlog.a(this), uri.getScheme());
        IAlog.a("%sfull url: %s", IAlog.a(this), uri.toString());
        this.g.add(new j(uri.toString(), false, null, "Invalid scheme: " + uri.getScheme()));
        a(a(uri.toString(), "followRedirects", "Invalid scheme: " + uri.getScheme()));
        return false;
    }

    public static void a(r rVar, String str, String str2, String str3, Exception exc) {
        if (rVar.d) {
            Intent intent = new Intent(rVar.b, (Class<?>) InneractiveInternalBrowserActivity.class);
            if (!TextUtils.isEmpty(str)) {
                InneractiveInternalBrowserActivity.setHtmlExtra(str);
            }
            intent.putExtra(InneractiveInternalBrowserActivity.URL_EXTRA, str2);
            intent.putExtra("spotId", str3);
            if (!(rVar.b instanceof Activity)) {
                intent.setFlags(268435456);
            }
            try {
                Context context = rVar.b;
                if (context != null) {
                    context.startActivity(intent);
                }
                ArrayList arrayList = rVar.g;
                boolean z = exc == null;
                q qVar = q.OPENED_IN_INTERNAL_BROWSER;
                arrayList.add(new j(str2, z, qVar, v.a(exc)));
                rVar.a(new b(str2, qVar, "followRedirects", null));
                return;
            } catch (ActivityNotFoundException unused) {
                rVar.g.add(new j(str2, false, q.OPENED_IN_INTERNAL_BROWSER, "internal browser not registered"));
                rVar.a(a(str2, "followRedirects", "internal browser not registered"));
                return;
            }
        }
        rVar.g.add(new j(str2, false, q.OPENED_IN_INTERNAL_BROWSER, "internal browser not usable"));
        rVar.a(a(str2, "followRedirects", "internal browser not usable"));
    }

    public static b a(String str, String str2, String str3) {
        return new b(str, q.FAILED, str2, new p(str3));
    }

    public final b a(b bVar) {
        ArrayList arrayList = this.g;
        bVar.f.clear();
        bVar.f.addAll(arrayList);
        bVar.e = System.currentTimeMillis() - this.h;
        IAlog.a("%s reporting result: %s", IAlog.a(this), bVar);
        com.fyber.inneractive.sdk.util.r.b.post(new n(this, bVar));
        return bVar;
    }
}
