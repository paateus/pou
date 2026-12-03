package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Comparator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzq implements Comparator<DetectedActivity> {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(DetectedActivity detectedActivity, DetectedActivity detectedActivity2) {
        DetectedActivity detectedActivity3 = detectedActivity;
        DetectedActivity detectedActivity4 = detectedActivity2;
        Preconditions.i(detectedActivity3);
        Preconditions.i(detectedActivity4);
        int iCompareTo = Integer.valueOf(detectedActivity4.f()).compareTo(Integer.valueOf(detectedActivity3.f()));
        return iCompareTo == 0 ? Integer.valueOf(detectedActivity3.g()).compareTo(Integer.valueOf(detectedActivity4.g())) : iCompareTo;
    }
}
