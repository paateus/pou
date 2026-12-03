package me.pou.app;

import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.QueryProductDetailsResult;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class App$u implements ProductDetailsResponseListener {
    public final /* synthetic */ App a;
    public final /* synthetic */ App b;

    public App$u(App app, App app2) {
        this.a = app2;
        this.b = app;
    }

    @Override // com.android.billingclient.api.ProductDetailsResponseListener
    public void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
        this.b.l4(false);
        List<ProductDetails> productDetailsList = queryProductDetailsResult.getProductDetailsList();
        if (billingResult.getResponseCode() != 0 || productDetailsList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetailsList.get(0)).build());
        App.o0(this.b).launchBillingFlow(this.a, BillingFlowParams.newBuilder().setProductDetailsParamsList(arrayList).build());
    }
}
