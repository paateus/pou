package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzer;
import com.google.android.gms.internal.play_billing.zzes;
import com.google.android.gms.internal.play_billing.zzim;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class oh4 {
    public static Bundle a(zzes zzesVar, zzim zzimVar) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("REQUEST_METADATA", zzesVar.a());
        bundle.putByteArray("REQUEST_PARAMS", zzimVar.a());
        return bundle;
    }

    public static zzes b(String str, int i, Context context, String str2) {
        String strValueOf;
        zzer zzerVarE = zzes.E();
        zzerVarE.v("9.1.0");
        zzerVarE.x(24);
        zzerVarE.t(context.getPackageName());
        zzerVarE.u(str2);
        try {
            strValueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            zzc.n("DelegationApiParamsBuilder", "No version code is found!");
            strValueOf = null;
        }
        if (strValueOf != null) {
            zzerVarE.s(strValueOf);
        }
        return (zzes) zzerVarE.j();
    }
}
