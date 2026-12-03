package defpackage;

import android.content.Context;
import android.content.Intent;
import defpackage.y2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z2 extends y2 {
    public static final a a = new a(null);

    @Override // defpackage.y2
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String[] strArr) {
        context.getClass();
        strArr.getClass();
        return a.a(strArr);
    }

    @Override // defpackage.y2
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public y2.a b(Context context, String[] strArr) {
        context.getClass();
        strArr.getClass();
        if (strArr.length == 0) {
            return new y2.a(dc1.i());
        }
        for (String str : strArr) {
            if (m10.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(h02.c(cc1.e(strArr.length), 16));
        for (String str2 : strArr) {
            lo1 lo1VarA = xx2.a(str2, Boolean.TRUE);
            linkedHashMap.put(lo1VarA.c(), lo1VarA.d());
        }
        return new y2.a(linkedHashMap);
    }

    @Override // defpackage.y2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map c(int i, Intent intent) {
        if (i != -1) {
            return dc1.i();
        }
        if (intent == null) {
            return dc1.i();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return dc1.i();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i2 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i2 == 0));
        }
        return dc1.t(bw.A0(oj.H(stringArrayExtra), arrayList));
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final Intent a(String[] strArr) {
            strArr.getClass();
            Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
            intentPutExtra.getClass();
            return intentPutExtra;
        }

        public a() {
        }
    }
}
