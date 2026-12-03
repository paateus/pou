package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzjy implements zzgs {
    public static final zzgs a = new zzjy();

    private zzjy() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzgs
    public final boolean d(int i) {
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : zzjz.PLAY_BILLING_ACTIVITY_CREATED_ACTION : zzjz.IN_APP_BILLING_RESULT_UPDATE_ACTION : zzjz.ALTERNATIVE_BILLING_ACTION : zzjz.LOCAL_PURCHASES_UPDATED_ACTION : zzjz.PURCHASES_UPDATED_ACTION : zzjz.BROADCAST_ACTION_UNSPECIFIED) != null;
    }
}
