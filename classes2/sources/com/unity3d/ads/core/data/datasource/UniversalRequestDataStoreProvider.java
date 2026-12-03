package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataStoreProvider;
import com.unity3d.ads.core.data.model.UniversalRequestStoreSerializer;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.at2;
import defpackage.h20;
import defpackage.lm0;
import defpackage.nm0;
import defpackage.p20;
import defpackage.u20;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class UniversalRequestDataStoreProvider {
    private n40 cachedDataStore;
    private final Context context;
    private final h20 dispatcher;

    public UniversalRequestDataStoreProvider(Context context, h20 h20Var) {
        context.getClass();
        h20Var.getClass();
        this.context = context;
        this.dispatcher = h20Var;
    }

    public static File a(UniversalRequestDataStoreProvider universalRequestDataStoreProvider) {
        return ContextExtensionsKt.unityAdsDataStoreFile(universalRequestDataStoreProvider.context, ServiceProvider.DATA_STORE_UNIVERSAL_REQUEST);
    }

    public static UniversalRequestStoreOuterClass.UniversalRequestStore b(u20 u20Var) {
        u20Var.getClass();
        return new UniversalRequestStoreSerializer().m58getDefaultValue();
    }

    private final n40 createDataStore() {
        return o40.b(o40.a, new UniversalRequestStoreSerializer(), new r22(new nm0() { // from class: y03
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return UniversalRequestDataStoreProvider.b((u20) obj);
            }
        }), (List) null, p20.a(this.dispatcher.plus(at2.b(null, 1, null))), new lm0() { // from class: z03
            @Override // defpackage.lm0
            public final Object invoke() {
                return UniversalRequestDataStoreProvider.a(this.a);
            }
        }, 4, (Object) null);
    }

    public final Context getContext() {
        return this.context;
    }

    public final h20 getDispatcher() {
        return this.dispatcher;
    }

    public final n40 invoke() {
        synchronized (this) {
            n40 n40Var = this.cachedDataStore;
            if (n40Var != null) {
                return n40Var;
            }
            n40 n40VarCreateDataStore = createDataStore();
            this.cachedDataStore = n40VarCreateDataStore;
            return n40VarCreateDataStore;
        }
    }
}
