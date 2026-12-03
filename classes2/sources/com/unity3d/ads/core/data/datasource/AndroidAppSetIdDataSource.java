package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.unity3d.ads.core.data.datasource.AndroidAppSetIdDataSource;
import defpackage.dq2;
import defpackage.j03;
import defpackage.mg1;
import defpackage.nm0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidAppSetIdDataSource {
    private final mg1 _appSetIdFlow;
    private final Context applicationContext;
    private final mg1 isCollecting;

    public AndroidAppSetIdDataSource(Context context) {
        context.getClass();
        this.applicationContext = context;
        this.isCollecting = dq2.a(Boolean.FALSE);
        this._appSetIdFlow = dq2.a(null);
    }

    public static void a(nm0 nm0Var, Object obj) {
        nm0Var.invoke(obj);
    }

    public static j03 b(AndroidAppSetIdDataSource androidAppSetIdDataSource, AppSetIdInfo appSetIdInfo) {
        String strA = appSetIdInfo.a();
        strA.getClass();
        androidAppSetIdDataSource._appSetIdFlow.setValue(strA);
        return j03.a;
    }

    public final String getAppSetId() {
        return (String) this._appSetIdFlow.getValue();
    }

    public final void invoke() {
        Object value;
        Boolean bool;
        mg1 mg1Var = this.isCollecting;
        do {
            value = mg1Var.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!mg1Var.a(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        try {
            Task taskA = AppSet.a(this.applicationContext).a();
            final nm0 nm0Var = new nm0() { // from class: x6
                @Override // defpackage.nm0
                public final Object invoke(Object obj) {
                    return AndroidAppSetIdDataSource.b(this.a, (AppSetIdInfo) obj);
                }
            };
            taskA.f(new OnSuccessListener() { // from class: y6
                public final void onSuccess(Object obj) {
                    AndroidAppSetIdDataSource.a(nm0Var, obj);
                }
            }).getClass();
        } catch (Throwable unused) {
        }
    }
}
