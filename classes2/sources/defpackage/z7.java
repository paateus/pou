package defpackage;

import android.os.Looper;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class z7 implements nb1 {
    @Override // defpackage.nb1
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // defpackage.nb1
    public mb1 b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new et0(gt0.a(mainLooper, true), null, 2, null);
        }
        t72.a("The main looper is not available");
        return null;
    }

    @Override // defpackage.nb1
    public int c() {
        return 1073741823;
    }
}
