package com.google.android.gms.internal.consent_sdk;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.UserMessagingPlatform;
import defpackage.z73;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbe implements ConsentForm {
    public final Application a;
    public final zzbz b;
    public final zzaq c;
    public final zzbs d;
    public final zztm e;
    public final zzcr f;
    public Dialog g;
    public zzbx h;
    public final AtomicBoolean i = new AtomicBoolean();
    public final AtomicReference j = new AtomicReference();
    public final AtomicReference k = new AtomicReference();
    public final AtomicReference l = new AtomicReference();
    public boolean m = false;
    public boolean n = false;

    public zzbe(Application application, zzad zzadVar, zzbz zzbzVar, zzaq zzaqVar, zzbs zzbsVar, zztm zztmVar, zzcr zzcrVar) {
        this.a = application;
        this.b = zzbzVar;
        this.c = zzaqVar;
        this.d = zzbsVar;
        this.e = zztmVar;
        this.f = zzcrVar;
    }

    @Override // com.google.android.ump.ConsentForm
    public final void a(Activity activity, ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        zzcz.a();
        this.f.f();
        if (!this.i.compareAndSet(false, true)) {
            zzg zzgVar = new zzg(3, true != this.m ? "ConsentForm#show can only be invoked once." : "Privacy options form is being loading. Please try again later.");
            m(zzgVar);
            onConsentFormDismissedListener.a(zzgVar.a());
            return;
        }
        this.h.c();
        zzbb zzbbVar = new zzbb(this, activity);
        this.a.registerActivityLifecycleCallbacks(zzbbVar);
        this.l.set(zzbbVar);
        this.b.a(activity);
        Dialog dialog = new Dialog(activity, R.style.Theme.Translucent.NoTitleBar);
        dialog.setContentView(this.h);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window == null) {
            zzg zzgVar2 = new zzg(3, "Activity with null windows is passed in.");
            m(zzgVar2);
            onConsentFormDismissedListener.a(zzgVar2.a());
            return;
        }
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setFlags(16777216, 16777216);
        z73.b(window, false);
        this.k.set(onConsentFormDismissedListener);
        dialog.show();
        this.g = dialog;
        this.h.d("UMP_messagePresented", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        m(null);
    }

    public final zzbx d() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(UserMessagingPlatform.OnConsentFormLoadSuccessListener onConsentFormLoadSuccessListener, UserMessagingPlatform.OnConsentFormLoadFailureListener onConsentFormLoadFailureListener) {
        this.h = ((zzby) this.e).l();
        if (!this.m) {
            this.f.i();
        }
        zzbx zzbxVar = this.h;
        zzbxVar.setBackgroundColor(0);
        zzbxVar.getSettings().setJavaScriptEnabled(true);
        zzbxVar.getSettings().setAllowFileAccess(false);
        zzbxVar.getSettings().setAllowContentAccess(false);
        Object[] objArr = 0;
        zzbxVar.setWebViewClient(new zzbv(zzbxVar, null));
        if (!this.m) {
            this.f.j();
        }
        this.j.set(new zzbc(onConsentFormLoadSuccessListener, onConsentFormLoadFailureListener, objArr == true ? 1 : 0));
        zzbx zzbxVar2 = this.h;
        zzbs zzbsVar = this.d;
        zzbxVar2.loadDataWithBaseURL(zzbsVar.a(), zzbsVar.b(), "text/html", "UTF-8", null);
        zzcz.a.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzba
            @Override // java.lang.Runnable
            public final void run() {
                this.a.k(new zzg(4, "Web view timed out."));
            }
        }, 10000L);
    }

    public final void h(int i) {
        l();
        ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener = (ConsentForm.OnConsentFormDismissedListener) this.k.getAndSet(null);
        if (onConsentFormDismissedListener == null) {
            return;
        }
        this.c.g(i);
        onConsentFormDismissedListener.a(null);
    }

    public final void i(zzg zzgVar) {
        l();
        ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener = (ConsentForm.OnConsentFormDismissedListener) this.k.getAndSet(null);
        if (onConsentFormDismissedListener == null) {
            return;
        }
        m(zzgVar);
        onConsentFormDismissedListener.a(zzgVar.a());
    }

    public final void j() {
        zzbc zzbcVar = (zzbc) this.j.getAndSet(null);
        if (zzbcVar == null) {
            return;
        }
        if (!this.m && !this.n) {
            this.f.d(null);
        }
        zzbcVar.b(this);
    }

    public final void k(zzg zzgVar) {
        zzbc zzbcVar = (zzbc) this.j.getAndSet(null);
        if (zzbcVar == null) {
            return;
        }
        if (!this.m) {
            String message = zzgVar.getMessage();
            boolean z = this.n;
            zzcr zzcrVar = this.f;
            if (z) {
                zzcrVar.b(message);
            } else {
                zzcrVar.d(message);
            }
        }
        zzbcVar.a(zzgVar.a());
    }

    public final void l() {
        Dialog dialog = this.g;
        if (dialog != null) {
            dialog.dismiss();
            this.g = null;
        }
        this.b.a(null);
        zzbb zzbbVar = (zzbb) this.l.getAndSet(null);
        if (zzbbVar != null) {
            zzbbVar.b();
        }
    }

    public final void m(zzg zzgVar) {
        if (this.m) {
            return;
        }
        String message = zzgVar == null ? null : zzgVar.getMessage();
        boolean z = this.n;
        zzcr zzcrVar = this.f;
        if (z) {
            zzcrVar.b(message);
        } else {
            zzcrVar.e(message);
        }
    }
}
