package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import defpackage.d50;
import defpackage.i81;
import defpackage.l32;
import defpackage.lm0;
import defpackage.n32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGoogleAppIdDataSource implements GoogleAppIdDataSource {
    public static final Companion Companion = new Companion(null);
    public static final String GOOGLE_APP_ID_RESOURCE_NAME = "google_app_id";
    private final Context context;
    private final g81 googleAppId$delegate;

    public AndroidGoogleAppIdDataSource(Context context) {
        context.getClass();
        this.context = context;
        this.googleAppId$delegate = i81.a(new lm0() { // from class: h8
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidGoogleAppIdDataSource.a(this.a);
            }
        });
    }

    public static String a(AndroidGoogleAppIdDataSource androidGoogleAppIdDataSource) {
        Object objB;
        try {
            l32.a aVar = l32.b;
            objB = l32.b(Integer.valueOf(androidGoogleAppIdDataSource.context.getResources().getIdentifier(GOOGLE_APP_ID_RESOURCE_NAME, "string", androidGoogleAppIdDataSource.context.getPackageName())));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.g(objB)) {
            objB = null;
        }
        Integer num = (Integer) objB;
        if (num == null) {
            return null;
        }
        if (num.intValue() == 0) {
            num = null;
        }
        if (num == null) {
            return null;
        }
        return androidGoogleAppIdDataSource.context.getString(num.intValue());
    }

    @Override // com.unity3d.ads.core.data.datasource.GoogleAppIdDataSource
    public String getGoogleAppId() {
        return (String) this.googleAppId$delegate.getValue();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }
}
