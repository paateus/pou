package defpackage;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: /content/classes2.dex */
public abstract class jk3 {
    public static void a(String str) {
        if (!mc3.a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    public static void b(String str, Exception exc) {
        if ((!mc3.a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
