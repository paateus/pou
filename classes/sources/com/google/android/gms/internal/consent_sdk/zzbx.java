package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;
import android.webkit.WebView;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbx extends WebView {
    public final Handler a;
    public final zzcd b;
    public boolean c;

    public zzbx(zzbz zzbzVar, Handler handler, zzcd zzcdVar) {
        super(zzbzVar);
        this.c = false;
        this.a = handler;
        this.b = zzcdVar;
    }

    public static /* bridge */ /* synthetic */ boolean f(zzbx zzbxVar, String str) {
        return str != null && str.startsWith("consent://");
    }

    public final void c() {
        final zzcd zzcdVar = this.b;
        Objects.requireNonNull(zzcdVar);
        this.a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbu
            @Override // java.lang.Runnable
            public final void run() {
                zzcdVar.c();
            }
        });
    }

    public final void d(String str, String str2) {
        final String str3 = str + "(" + str2 + ");";
        this.a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbt
            @Override // java.lang.Runnable
            public final void run() {
                zzda.a(this.a, str3);
            }
        });
    }
}
