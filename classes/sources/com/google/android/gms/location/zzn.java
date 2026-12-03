package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Comparator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzn implements Comparator<ActivityTransition> {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(ActivityTransition activityTransition, ActivityTransition activityTransition2) {
        ActivityTransition activityTransition3 = activityTransition;
        ActivityTransition activityTransition4 = activityTransition2;
        Preconditions.i(activityTransition3);
        Preconditions.i(activityTransition4);
        int iF = activityTransition3.f();
        int iF2 = activityTransition4.f();
        if (iF != iF2) {
            return iF >= iF2 ? 1 : -1;
        }
        int iG = activityTransition3.g();
        int iG2 = activityTransition4.g();
        if (iG == iG2) {
            return 0;
        }
        return iG < iG2 ? -1 : 1;
    }
}
