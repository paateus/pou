package com.unity3d.services.store.gpbl.bridges.billingclient;

import android.content.Context;
import com.unity3d.services.store.gpbl.bridges.billingclient.v6.BillingClientBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.v6.BillingClientBuilderBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.v8.QueryProductDetailsResultsBridge;
import defpackage.l32;
import defpackage.n32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class BillingClientAdapterFactory {
    private final BillingClientAdapter createV6Adapter(Context context, int i) {
        Object objB;
        try {
            l32.a aVar = l32.b;
            BillingClientBuilderBridge billingClientBuilderBridgeNewBuilder = BillingClientBridge.newBuilder(context);
            billingClientBuilderBridgeNewBuilder.getClass();
            objB = l32.b(new com.unity3d.services.store.gpbl.bridges.billingclient.v6.BillingClientAdapter(billingClientBuilderBridgeNewBuilder, i));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.g(objB)) {
            objB = null;
        }
        return (BillingClientAdapter) objB;
    }

    public static /* synthetic */ BillingClientAdapter createV6Adapter$default(BillingClientAdapterFactory billingClientAdapterFactory, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 6;
        }
        return billingClientAdapterFactory.createV6Adapter(context, i);
    }

    /* renamed from: createV8Adapter-IoAF18A, reason: not valid java name */
    private final Object m68createV8AdapterIoAF18A(Context context) {
        try {
            l32.a aVar = l32.b;
            com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientAdapter billingClientAdapter = new com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientAdapter(com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientBridge.Companion.newBuilder(context));
            if (new QueryProductDetailsResultsBridge(new Object()).exists()) {
                return l32.b(billingClientAdapter);
            }
            throw new FallbackException(7);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            return l32.b(n32.a(th));
        }
    }

    public final BillingClientAdapter createBillingClientAdapter(Context context) {
        context.getClass();
        Object objM68createV8AdapterIoAF18A = m68createV8AdapterIoAF18A(context);
        Throwable thE = l32.e(objM68createV8AdapterIoAF18A);
        if (thE != null) {
            objM68createV8AdapterIoAF18A = thE instanceof FallbackException ? createV6Adapter(context, ((FallbackException) thE).getDetectedVersion()) : createV6Adapter$default(this, context, 0, 2, null);
        }
        return (BillingClientAdapter) objM68createV8AdapterIoAF18A;
    }
}
