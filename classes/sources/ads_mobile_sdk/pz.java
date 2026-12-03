package ads_mobile_sdk;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pz {
    public static final pz a = new pz();

    public final uq0 a(int i, long j, String str) {
        str.getClass();
        fr3 fr3Var = new fr3(str, null);
        int i2 = sz.k;
        return new uq0(new ThreadPoolExecutor(i, i, s80.A(j), TimeUnit.SECONDS, new LinkedBlockingQueue(), fr3Var), fr3Var);
    }
}
