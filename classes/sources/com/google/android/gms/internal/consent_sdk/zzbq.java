package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.util.Log;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation$PrivacyOptionsRequirementStatus;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbq {
    public final zztm a;
    public final Executor b;
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference d = new AtomicReference();

    public zzbq(zztm zztmVar, Executor executor) {
        this.a = zztmVar;
        this.b = executor;
    }

    public static /* synthetic */ void a(zzbq zzbqVar, zzbe zzbeVar) {
        final AtomicReference atomicReference = zzbqVar.d;
        Objects.requireNonNull(atomicReference);
        zzbeVar.g(new UserMessagingPlatform.OnConsentFormLoadSuccessListener() { // from class: com.google.android.gms.internal.consent_sdk.zzbh
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
            public final void b(ConsentForm consentForm) {
                atomicReference.set(consentForm);
            }
        }, new UserMessagingPlatform.OnConsentFormLoadFailureListener() { // from class: com.google.android.gms.internal.consent_sdk.zzbi
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
            public final void a(FormError formError) {
                Log.e("UserMessagingPlatform", "Failed to load and cache a form, error=".concat(String.valueOf(formError.a())));
            }
        });
    }

    public final void b(UserMessagingPlatform.OnConsentFormLoadSuccessListener onConsentFormLoadSuccessListener, UserMessagingPlatform.OnConsentFormLoadFailureListener onConsentFormLoadFailureListener, boolean z) {
        zzcz.a();
        zzbs zzbsVar = (zzbs) this.c.get();
        if (zzbsVar == null) {
            onConsentFormLoadFailureListener.a(new zzg(3, "No available form can be built.").a());
            return;
        }
        zzbe zzbeVarZza = ((zzay) this.a.l()).a(zzbsVar).l().zza();
        zzbeVarZza.n = z;
        zzbeVarZza.g(onConsentFormLoadSuccessListener, onConsentFormLoadFailureListener);
    }

    public final void c() {
        zzbs zzbsVar = (zzbs) this.c.get();
        if (zzbsVar == null) {
            Log.e("UserMessagingPlatform", "Failed to load and cache a form due to null consent form resources.");
            return;
        }
        final zzbe zzbeVarZza = ((zzay) this.a.l()).a(zzbsVar).l().zza();
        zzbeVarZza.m = true;
        zzcz.a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbg
            @Override // java.lang.Runnable
            public final void run() {
                zzbq.a(this.a, zzbeVarZza);
            }
        });
    }

    public final void d(zzbs zzbsVar) {
        this.c.set(zzbsVar);
    }

    public final void e(Activity activity, final ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        zzcz.a();
        zzj zzjVarB = zza.a(activity).b();
        if (zzjVarB == null) {
            zzcz.a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbj
                @Override // java.lang.Runnable
                public final void run() {
                    onConsentFormDismissedListener.a(new zzg(1, "No consentInformation.").a());
                }
            });
            return;
        }
        if (!zzjVarB.d() && zzjVarB.b() != ConsentInformation$PrivacyOptionsRequirementStatus.NOT_REQUIRED) {
            zzcz.a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbk
                @Override // java.lang.Runnable
                public final void run() {
                    onConsentFormDismissedListener.a(new zzg(3, "No valid response received yet.").a());
                }
            });
            zzjVarB.e(activity);
        } else {
            if (zzjVarB.b() == ConsentInformation$PrivacyOptionsRequirementStatus.NOT_REQUIRED) {
                zzcz.a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbl
                    @Override // java.lang.Runnable
                    public final void run() {
                        onConsentFormDismissedListener.a(new zzg(3, "Privacy options form is not required.").a());
                    }
                });
                return;
            }
            ConsentForm consentForm = (ConsentForm) this.d.get();
            if (consentForm == null) {
                zzcz.a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbm
                    @Override // java.lang.Runnable
                    public final void run() {
                        onConsentFormDismissedListener.a(new zzg(3, "Privacy options form is being loading. Please try again later.").a());
                    }
                });
            } else {
                consentForm.a(activity, onConsentFormDismissedListener);
                this.b.execute(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbn
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.c();
                    }
                });
            }
        }
    }

    public final boolean f() {
        return this.c.get() != null;
    }
}
