package com.google.android.play.core.hsdp.service;

import android.app.Activity;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zza {
    public static int a(Activity activity, int i) {
        return (int) ((i * activity.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int b(Activity activity) {
        return a(activity, activity.getResources().getConfiguration().screenHeightDp);
    }

    public static int c(Activity activity) {
        return a(activity, activity.getResources().getConfiguration().screenWidthDp);
    }
}
