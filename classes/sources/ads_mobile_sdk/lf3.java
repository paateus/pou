package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.jx3;
import defpackage.rz3;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lf3 {
    public final defpackage.ft3 a;
    public final long b;
    public final long c;
    public final String d;

    public lf3(defpackage.ft3 ft3Var, long j, long j2, String str) {
        this.a = ft3Var;
        this.b = j;
        this.c = j2;
        this.d = str;
    }

    public static lf3 a(defpackage.ft3 ft3Var, byte[] bArr, boolean z) throws jx3, rz3 {
        byte[] bArr2;
        z24 z24Var = (z24) ft3Var;
        z24Var.a();
        g44 g44Var = z24Var.a;
        int length = bArr.length;
        if (length == 0) {
            bArr2 = new byte[0];
        } else {
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, 0, bArr3, 0, length);
            bArr2 = bArr3;
        }
        g44Var.c.b = new p34(bArr2);
        List list = (List) z24Var.a(Optional.empty());
        long jLongValue = ((Long) list.get(0)).longValue();
        long jLongValue2 = ((Long) list.get(1)).longValue();
        long jLongValue3 = ((Long) list.get(2)).longValue();
        z24Var.a(jLongValue, Optional.empty());
        StringBuilder sb = new StringBuilder("3.975916745.");
        sb.append(defpackage.mq3.a(false).h(defpackage.ft3.b()));
        sb.append(z ? "-s" : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        return new lf3(z24Var, jLongValue2, jLongValue3, sb.toString());
    }

    public final void b(HashMap map) throws jx3, rz3 {
        ((z24) this.a).a(this.c, Optional.of(map));
    }

    public final String a(HashMap map) {
        return defpackage.mq3.a(true).h((byte[]) ((z24) this.a).a(this.b, Optional.of(map)));
    }
}
