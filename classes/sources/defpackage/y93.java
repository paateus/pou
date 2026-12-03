package defpackage;

import android.content.Context;
import androidx.work.a;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class y93 {
    public static y93 d(Context context) {
        return z93.k(context);
    }

    public static void e(Context context, a aVar) {
        z93.e(context, aVar);
    }

    public abstract zm1 a(String str);

    public final zm1 b(ja3 ja3Var) {
        return c(Collections.singletonList(ja3Var));
    }

    public abstract zm1 c(List list);
}
