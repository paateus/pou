package ads_mobile_sdk;

import defpackage.g74;
import defpackage.i84;
import defpackage.yd4;
import java.util.ArrayDeque;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g44 {
    public final c44 a;
    public final z34 b;
    public final u34 c;

    public g44(a34 a34Var, c44 c44Var, u34 u34Var) {
        int[] iArr = {343945053, 300943123, 276960570, 1098387973, 1376531620, 1545514151, 271059426, 857490000, 454333378};
        int i = iArr[7] % iArr[8];
        this.a = c44Var;
        this.c = u34Var;
        this.b = new z34();
    }

    public final Optional a() {
        try {
            ArrayDeque arrayDeque = this.b.a;
            if (arrayDeque.isEmpty()) {
                throw new yd4();
            }
            w34 w34Var = (w34) arrayDeque.pop();
            long j = w34Var.a;
            long j2 = w34Var.b;
            long j3 = w34Var.c;
            c44 c44Var = this.a;
            if (c44Var.b < j2) {
                return Optional.of(wu2.H);
            }
            this.c.a(j);
            if (j3 == 0) {
                while (c44Var.b > j2) {
                    c44Var.a();
                }
            }
            return Optional.empty();
        } catch (g74 e) {
            e = e;
            defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e);
            return null;
        } catch (i84 e2) {
            e = e2;
            defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e);
            return null;
        } catch (defpackage.ld3 unused) {
            return Optional.of(wu2.H);
        } catch (yd4 unused2) {
            return Optional.of(wu2.x);
        }
    }
}
