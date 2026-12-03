package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import defpackage.hq3;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class iu2 {
    public static final pt1 c = new pt1("PrewarmService");
    public static final Intent d = new Intent("com.google.android.play.core.prewarm.BIND_PREWARM_SERVICE").setPackage("com.android.vending");
    public final lc3 a;
    public final String b;

    public iu2(Context context) {
        if (in2.a(context)) {
            this.a = new lc3(context.getApplicationContext(), c, d, new hq3() { // from class: dt3
                @Override // defpackage.hq3
                public final Object a(IBinder iBinder) {
                    return ub4.x0(iBinder);
                }
            });
        } else {
            this.a = null;
        }
        this.b = context.getPackageName();
    }

    public static ArrayList a(mq2 mq2Var) {
        ArrayList arrayList = new ArrayList();
        mq2Var.getClass();
        ArrayList arrayList2 = new ArrayList(mq2Var.a);
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Bundle bundle = new Bundle();
            bundle.putString("url", (String) obj);
            arrayList.add(bundle);
        }
        return arrayList;
    }
}
