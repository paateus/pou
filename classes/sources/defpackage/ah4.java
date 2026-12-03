package defpackage;

import android.text.TextUtils;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.a;
import com.android.billingclient.api.m;
import com.android.billingclient.api.zzek;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzca;
import com.google.android.gms.internal.play_billing.zzjs;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ah4 implements Callable {
    public final /* synthetic */ PurchasesResponseListener a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ a d;

    public ah4(a aVar, PurchasesResponseListener purchasesResponseListener, String str, boolean z) {
        this.a = purchasesResponseListener;
        this.b = str;
        this.c = z;
        Objects.requireNonNull(aVar);
        this.d = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        a aVar = this.d;
        if (!aVar.l1(ph4.b())) {
            zzjs zzjsVar = zzjs.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = m.j;
            aVar.I0(zzjsVar, 9, billingResult);
            this.a.onQueryPurchasesResponse(billingResult, zzca.q());
            return null;
        }
        String str = this.b;
        if (TextUtils.isEmpty(str)) {
            zzc.n("BillingClient", "Please provide a valid product type.");
            zzjs zzjsVar2 = zzjs.EMPTY_PRODUCT_TYPE;
            BillingResult billingResult2 = m.e;
            aVar.I0(zzjsVar2, 9, billingResult2);
            this.a.onQueryPurchasesResponse(billingResult2, zzca.q());
            return null;
        }
        zzek zzekVarG0 = aVar.G0(str, this.c, 9);
        List listZzb = zzekVarG0.zzb();
        PurchasesResponseListener purchasesResponseListener = this.a;
        if (listZzb != null) {
            purchasesResponseListener.onQueryPurchasesResponse(zzekVarG0.zza(), zzekVarG0.zzb());
            return null;
        }
        purchasesResponseListener.onQueryPurchasesResponse(zzekVarG0.zza(), zzca.q());
        return null;
    }
}
