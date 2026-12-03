package ads_mobile_sdk;

import android.app.Application;
import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.common.AdActivity;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xz0 extends t71 implements lm0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Class c = AdActivity.class;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz0(Context context, Context context2) {
        super(0);
        this.a = context;
        this.b = context2;
    }

    public final Object invoke() {
        vh1 vh1Var = defpackage.cz3.a;
        WeakReference weakReference = new WeakReference(this.a);
        Context context = this.b;
        context.getClass();
        context.getClass();
        Context context2 = this.b;
        context2.getClass();
        Application application = (Application) context2;
        application.getClass();
        Class cls = this.c;
        cls.getClass();
        return new vf0(context, application, weakReference, cls);
    }
}
