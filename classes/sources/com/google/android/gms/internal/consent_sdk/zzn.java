package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentRequestParameters;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzn {
    public final Application a;
    public final zzaq b;

    public zzn(Application application, zzaq zzaqVar) {
        this.a = application;
        this.b = zzaqVar;
    }

    public final zzcl c(Activity activity, ConsentRequestParameters consentRequestParameters) {
        ConsentDebugSettings consentDebugSettingsA = consentRequestParameters.a();
        if (consentDebugSettingsA == null) {
            consentDebugSettingsA = new ConsentDebugSettings.Builder(this.a).a();
        }
        return zzp.a(new zzp(this, activity, consentDebugSettingsA, consentRequestParameters, null));
    }
}
