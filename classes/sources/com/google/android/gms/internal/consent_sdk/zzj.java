package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.util.Log;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentInformation$OnConsentInfoUpdateFailureListener;
import com.google.android.ump.ConsentInformation$OnConsentInfoUpdateSuccessListener;
import com.google.android.ump.ConsentInformation$PrivacyOptionsRequirementStatus;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzj implements ConsentInformation {
    public final zzaq a;
    public final zzw b;
    public final zzbq c;
    public final zzcr f;
    public final Object d = new Object();
    public final Object e = new Object();
    public boolean g = false;
    public boolean h = false;
    public ConsentRequestParameters i = new ConsentRequestParameters.Builder().a();

    public zzj(zzaq zzaqVar, zzw zzwVar, zzbq zzbqVar, zzcr zzcrVar) {
        this.a = zzaqVar;
        this.b = zzwVar;
        this.c = zzbqVar;
        this.f = zzcrVar;
    }

    public final void a(Activity activity, ConsentRequestParameters consentRequestParameters, ConsentInformation$OnConsentInfoUpdateSuccessListener consentInformation$OnConsentInfoUpdateSuccessListener, ConsentInformation$OnConsentInfoUpdateFailureListener consentInformation$OnConsentInfoUpdateFailureListener) {
        synchronized (this.d) {
            this.g = true;
        }
        this.i = consentRequestParameters;
        this.f.h();
        this.b.c(activity, consentRequestParameters, consentInformation$OnConsentInfoUpdateSuccessListener, consentInformation$OnConsentInfoUpdateFailureListener);
    }

    public final ConsentInformation$PrivacyOptionsRequirementStatus b() {
        return !g() ? ConsentInformation$PrivacyOptionsRequirementStatus.UNKNOWN : this.a.b();
    }

    public final boolean c() {
        zzaq zzaqVar = this.a;
        if (!zzaqVar.k()) {
            int iA = !g() ? 0 : zzaqVar.a();
            if (iA != 1 && iA != 3) {
                return false;
            }
        }
        return true;
    }

    public final boolean d() {
        return this.c.f();
    }

    public final void e(Activity activity) {
        if (g() && !h()) {
            f(true);
            this.b.c(activity, this.i, new ConsentInformation$OnConsentInfoUpdateSuccessListener() { // from class: com.google.android.gms.internal.consent_sdk.zzh
                @Override // com.google.android.ump.ConsentInformation$OnConsentInfoUpdateSuccessListener
                public final void a() {
                    this.a.f(false);
                }
            }, new ConsentInformation$OnConsentInfoUpdateFailureListener() { // from class: com.google.android.gms.internal.consent_sdk.zzi
                @Override // com.google.android.ump.ConsentInformation$OnConsentInfoUpdateFailureListener
                public final void a(FormError formError) {
                    this.a.f(false);
                }
            });
            return;
        }
        Log.w("UserMessagingPlatform", "Retry request is not executed. consentInfoUpdateHasBeenCalled=" + g() + ", retryRequestIsInProgress=" + h());
    }

    public final void f(boolean z) {
        synchronized (this.e) {
            this.h = z;
        }
    }

    public final boolean g() {
        boolean z;
        synchronized (this.d) {
            z = this.g;
        }
        return z;
    }

    public final boolean h() {
        boolean z;
        synchronized (this.e) {
            z = this.h;
        }
        return z;
    }

    public final void reset() {
        this.c.d(null);
        this.a.e();
        synchronized (this.d) {
            this.g = false;
        }
    }
}
