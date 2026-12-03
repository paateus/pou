package defpackage;

import com.android.billingclient.api.l;
import com.android.billingclient.api.m;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzdd;
import com.google.android.gms.internal.play_billing.zzjs;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ih4 implements zzdd {
    public final /* synthetic */ k00 a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ l c;
    public final /* synthetic */ int d;

    public ih4(l lVar, int i, k00 k00Var, Runnable runnable) {
        this.d = i;
        this.a = k00Var;
        this.b = runnable;
        Objects.requireNonNull(lVar);
        this.c = lVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdd
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        l lVar = this.c;
        if (!l.d2(iIntValue)) {
            this.b.run();
        } else {
            this.a.accept(lVar.e2(this.d, num.intValue()));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzdd
    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        l lVar = this.c;
        if (z) {
            lVar.g2(zzjs.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, m.F);
            zzc.o("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            lVar.g2(zzjs.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, m.F);
            zzc.o("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.b.run();
    }
}
