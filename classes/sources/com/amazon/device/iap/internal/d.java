package com.amazon.device.iap.internal;

import android.content.Context;
import android.content.Intent;
import com.amazon.device.iap.PurchasingListener;
import com.amazon.device.iap.model.FulfillmentResult;
import com.amazon.device.iap.model.RequestId;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class d {
    private static String a = "d";
    private static String b = "sku";
    private static d c = new d();
    private final c d = e.b();
    private Context e;
    private PurchasingListener f;

    private d() {
    }

    public static d d() {
        return c;
    }

    private void e() {
        if (this.f != null) {
            return;
        }
        t72.a("You must register a PurchasingListener before invoking this operation");
    }

    public RequestId a(Set<String> set) {
        com.amazon.device.iap.internal.util.d.a((Object) set, "skus");
        com.amazon.device.iap.internal.util.d.a((Collection<? extends Object>) set, "skus");
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (it.next().trim().length() == 0) {
                kn.a("Empty SKU values are not allowed");
                return null;
            }
        }
        if (set.size() <= 100) {
            e();
            RequestId requestId = new RequestId();
            this.d.a(requestId, new LinkedHashSet(set));
            return requestId;
        }
        throw new IllegalArgumentException(set.size() + " SKUs were provided, but no more than 100 SKUs are allowed");
    }

    public Context b() {
        return this.e;
    }

    public RequestId c() {
        e();
        RequestId requestId = new RequestId();
        this.d.a(requestId);
        return requestId;
    }

    public void a(Context context, PurchasingListener purchasingListener) {
        com.amazon.device.iap.internal.util.e.a(a, "PurchasingListener registered: " + purchasingListener);
        com.amazon.device.iap.internal.util.e.a(a, "PurchasingListener Context: " + context);
        if (purchasingListener != null && context != null) {
            this.e = context.getApplicationContext();
            this.f = purchasingListener;
        } else {
            kn.a("Neither PurchasingListener or its Context can be null");
        }
    }

    public RequestId a(String str) {
        com.amazon.device.iap.internal.util.d.a((Object) str, b);
        e();
        RequestId requestId = new RequestId();
        this.d.a(requestId, str);
        return requestId;
    }

    public PurchasingListener a() {
        return this.f;
    }

    public RequestId a(boolean z) {
        e();
        RequestId requestId = new RequestId();
        this.d.a(requestId, z);
        return requestId;
    }

    public void a(String str, FulfillmentResult fulfillmentResult) {
        if (!com.amazon.device.iap.internal.util.d.a(str)) {
            com.amazon.device.iap.internal.util.d.a(fulfillmentResult, "fulfillmentResult");
            e();
            this.d.a(new RequestId(), str, fulfillmentResult);
            return;
        }
        kn.a("Empty receiptId is not allowed");
    }

    public void a(Context context, Intent intent) {
        try {
            this.d.a(context, intent);
        } catch (Exception e) {
            com.amazon.device.iap.internal.util.e.b(a, "Error in onReceive: " + e);
        }
    }
}
