package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ob3 extends pl3 {
    public final String d;
    public final ex0 e;
    public final Context f;
    public final o21 g;
    public final String h;
    public final ja1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob3(String str, ex0 ex0Var, Context context, o21 o21Var, String str2, ja1 ja1Var) {
        super(s11.CUI_NAME_SDKINIT_INIT_ENVIRONMENT_SIGNAL);
        str.getClass();
        ex0Var.getClass();
        context.getClass();
        o21Var.getClass();
        str2.getClass();
        ja1Var.getClass();
        this.d = str;
        this.e = ex0Var;
        this.f = context;
        this.g = o21Var;
        this.h = str2;
        this.i = ja1Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.SDK_ENV;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) throws ClassNotFoundException {
        ApplicationInfo applicationInfo = this.f.getApplicationInfo();
        int i = applicationInfo != null ? applicationInfo.targetSdkVersion : 0;
        String str = this.d;
        ex0 ex0Var = this.e;
        ex0Var.getClass();
        String str2 = (String) ex0Var.a("gads:sdk_core_constants:caps", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, yr.o);
        String str3 = this.h;
        boolean zC = this.g.c();
        this.g.getClass();
        int iMyUid = Process.myUid();
        boolean z = iMyUid == 0 || iMyUid == 1000 || iMyUid == 1001 || iMyUid == 1002 || iMyUid == 1027;
        InitializationConfig initializationConfigA = this.i.a();
        return new q01(new nb3(str, str2, i, str3, zC, z, (initializationConfigA != null ? initializationConfigA.b() : null) != null));
    }
}
