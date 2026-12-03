package com.fyber.inneractive.sdk.measurement.tracker;

import android.webkit.WebView;
import com.fyber.inneractive.sdk.web.m;
import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class e {
    public k3 a;
    public g3 b;
    public boolean c = false;
    public final to1 d;
    public WebView e;

    public e(to1 to1Var, m mVar) {
        this.d = to1Var;
        this.e = mVar;
    }

    public abstract void a();

    public void a(m mVar) {
        o3 o3VarA;
        try {
            m3 m3VarB = b();
            try {
                o3VarA = o3.a(this.d, mVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            } catch (Throwable unused) {
                o3VarA = null;
            }
            k3 k3VarB = k3.b(m3VarB, o3VarA);
            this.a = k3VarB;
            k3VarB.d(mVar);
            this.a.f();
        } catch (Throwable unused2) {
        }
    }

    public abstract m3 b();

    public abstract void c();
}
