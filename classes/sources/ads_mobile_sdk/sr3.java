package ads_mobile_sdk;

import defpackage.z94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class sr3 {
    public static z94 a;

    public static void a(String str) {
        z94 z94Var;
        str.getClass();
        f01.b(str, null);
        IllegalStateException illegalStateException = new IllegalStateException(str);
        illegalStateException.printStackTrace();
        bu buVar = au.a;
        if (buVar == bu.b || buVar == bu.c) {
            throw illegalStateException;
        }
        if (buVar != bu.a || (z94Var = a) == null) {
            return;
        }
        ((as3) z94Var).a(str, (Throwable) illegalStateException);
    }
}
