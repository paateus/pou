package defpackage;

import ads_mobile_sdk.Cdo;
import ads_mobile_sdk.bo;
import ads_mobile_sdk.cs0;
import ads_mobile_sdk.ds0;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class fo3 {
    public static void a(Context context, String str, bo boVar) {
        cs0 cs0VarA;
        if (context == null || str == null) {
            return;
        }
        try {
            if (str.trim().isEmpty()) {
                return;
            }
            Cdo.a(context).getClass();
            ds0 ds0Var = (k64) Cdo.d.get(str);
            if (ds0Var == null || !ds0Var.a() || (cs0VarA = an3.a(context, str)) == null) {
                return;
            }
            cs0VarA.a(boVar);
        } catch (Exception e) {
            Log.e("OMIDLIB", "Error during attestation with mechanism: ".concat(str), e);
        }
    }
}
