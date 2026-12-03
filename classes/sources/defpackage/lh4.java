package defpackage;

import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzcd;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjx;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzld;
import com.google.android.gms.internal.play_billing.zzlg;
import com.google.android.gms.internal.play_billing.zzlk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface lh4 {
    public static final /* synthetic */ int a = 0;

    static {
        zzcd.d("com.android.vending.billing.PURCHASES_UPDATED", zzjz.PURCHASES_UPDATED_ACTION, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", zzjz.LOCAL_PURCHASES_UPDATED_ACTION, "com.android.vending.billing.ALTERNATIVE_BILLING", zzjz.ALTERNATIVE_BILLING_ACTION);
    }

    void a(zzlg zzlgVar);

    void b(zzjp zzjpVar);

    void c(zzjl zzjlVar, int i, long j);

    void d(zzjx zzjxVar);

    void e(long j);

    void f(zzld zzldVar);

    void g(zzjp zzjpVar, long j, boolean z);

    void h(zzlk zzlkVar);

    void i(BillingResult billingResult, long j);

    void j(zzjl zzjlVar, int i, long j, boolean z);

    void k(zzjl zzjlVar, int i);

    void l(zzjl zzjlVar);

    void m(zzjl zzjlVar, long j, boolean z);

    void n(zzjp zzjpVar, int i);
}
