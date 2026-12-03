package com.unity3d.ads.core.domain.billing;

import com.unity3d.ads.core.domain.billing.ProductDetailsResult;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientAdapter;
import com.unity3d.services.store.gpbl.listeners.ProductDetailsListener;
import defpackage.l32;
import defpackage.r10;
import defpackage.t40;
import defpackage.wz0;
import defpackage.xp;
import defpackage.xz0;
import defpackage.zp;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CommonProductDetailsFetcher implements ProductDetailsFetcher {
    private final BillingClientAdapter billingClientAdapter;
    private final String productType;

    public CommonProductDetailsFetcher(BillingClientAdapter billingClientAdapter, String str) {
        str.getClass();
        this.billingClientAdapter = billingClientAdapter;
        this.productType = str;
    }

    @Override // com.unity3d.ads.core.domain.billing.ProductDetailsFetcher
    public Object fetchProductDetails(String str, r10 r10Var) {
        final zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        ProductDetailsListener productDetailsListener = new ProductDetailsListener() { // from class: com.unity3d.ads.core.domain.billing.CommonProductDetailsFetcher$fetchProductDetails$2$listener$1
            @Override // com.unity3d.services.store.gpbl.listeners.ProductDetailsListener
            public final void onProductDetailsResponse(BillingResultBridge billingResultBridge, String str2) {
                billingResultBridge.getClass();
                if (str2 != null && billingResultBridge.getResponseCode() == BillingResultResponseCode.OK) {
                    xp xpVar = zpVar;
                    l32.a aVar = l32.b;
                    xpVar.resumeWith(l32.b(new ProductDetailsResult.Success(str2)));
                    return;
                }
                BillingResultResponseCode responseCode = billingResultBridge.getResponseCode();
                BillingResultResponseCode billingResultResponseCode = BillingResultResponseCode.OK;
                xp xpVar2 = zpVar;
                if (responseCode == billingResultResponseCode) {
                    l32.a aVar2 = l32.b;
                    xpVar2.resumeWith(l32.b(ProductDetailsResult.NotFound.INSTANCE));
                } else {
                    l32.a aVar3 = l32.b;
                    xpVar2.resumeWith(l32.b(new ProductDetailsResult.Failure(billingResultBridge)));
                }
            }
        };
        BillingClientAdapter billingClientAdapter = this.billingClientAdapter;
        if (billingClientAdapter != null) {
            billingClientAdapter.queryProductDetailsAsync(str, this.productType, productDetailsListener);
        }
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA;
    }
}
