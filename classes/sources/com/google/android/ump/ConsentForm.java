package com.google.android.ump;

import android.app.Activity;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface ConsentForm {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface OnConsentFormDismissedListener {
        void a(FormError formError);
    }

    void a(Activity activity, OnConsentFormDismissedListener onConsentFormDismissedListener);
}
