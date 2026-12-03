package com.google.android.ump;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.consent_sdk.zzbq;
import com.google.android.gms.internal.consent_sdk.zzcz;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class UserMessagingPlatform {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface OnConsentFormLoadFailureListener {
        void a(FormError formError);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface OnConsentFormLoadSuccessListener {
        void b(ConsentForm consentForm);
    }

    private UserMessagingPlatform() {
    }

    public static ConsentInformation a(Context context) {
        return com.google.android.gms.internal.consent_sdk.zza.a(context).b();
    }

    public static void b(final Activity activity, final ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        com.google.android.gms.internal.consent_sdk.zza zzaVarA = com.google.android.gms.internal.consent_sdk.zza.a(activity);
        if (zzaVarA.b().c()) {
            onConsentFormDismissedListener.a(null);
            return;
        }
        zzaVarA.d().c();
        zzbq zzbqVarC = zzaVarA.c();
        zzcz.a();
        OnConsentFormLoadSuccessListener onConsentFormLoadSuccessListener = new OnConsentFormLoadSuccessListener() { // from class: com.google.android.gms.internal.consent_sdk.zzbo
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
            public final void b(ConsentForm consentForm) {
                consentForm.a(activity, onConsentFormDismissedListener);
            }
        };
        Objects.requireNonNull(onConsentFormDismissedListener);
        zzbqVarC.b(onConsentFormLoadSuccessListener, new OnConsentFormLoadFailureListener() { // from class: com.google.android.gms.internal.consent_sdk.zzbp
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
            public final void a(FormError formError) {
                onConsentFormDismissedListener.a(formError);
            }
        }, true);
    }

    public static void c(Activity activity, ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        com.google.android.gms.internal.consent_sdk.zza.a(activity).c().e(activity, onConsentFormDismissedListener);
    }
}
