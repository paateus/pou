package ads_mobile_sdk;

import android.content.Context;
import java.io.IOException;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class bi2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final x41 f;
    public final w41 g;

    static {
        new UUID(0L, 0L).toString();
    }

    public bi2(Context context, String str, String str2, String str3) {
        this.f = x41.a(context);
        this.g = w41.a(context);
        this.a = str;
        this.b = str.concat("_3p");
        this.c = str2;
        this.d = str2.concat("_3p");
        this.e = str3;
    }

    public final u41 a(long j) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            defpackage.kg3.a(this.e, ": Invalid negative current timestamp. Updating PAID failed");
            return null;
        }
        x41 x41Var = this.f;
        long j2 = x41Var.b.getLong(this.c, -1L);
        if (j2 != -1) {
            if (jCurrentTimeMillis < j2) {
                this.f.a(Long.valueOf(jCurrentTimeMillis), this.c);
            } else if (jCurrentTimeMillis >= j2 + j) {
                return a(UUID.randomUUID().toString(), false);
            }
        }
        x41 x41Var2 = this.f;
        String string = x41Var2.b.getString(this.a, null);
        if (string == null) {
            return a(UUID.randomUUID().toString(), false);
        }
        x41 x41Var3 = this.f;
        return new u41(x41Var3.b.getLong(this.c, -1L), string);
    }

    public final u41 a(String str, boolean z) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis >= 0) {
            this.f.a(Long.valueOf(jCurrentTimeMillis), z ? this.d : this.c);
            this.f.a(str, z ? this.b : this.a);
            return new u41(jCurrentTimeMillis, str);
        }
        defpackage.kg3.a(this.e, ": Invalid negative current timestamp. Updating PAID failed");
        return null;
    }
}
