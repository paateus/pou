package ads_mobile_sdk;

import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class os3 {
    public final UUID a;
    public final uj2[] b;

    public os3(UUID uuid, uj2[] uj2VarArr) {
        uuid.getClass();
        uj2VarArr.getClass();
        this.a = uuid;
        this.b = uj2VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof os3)) {
            return false;
        }
        os3 os3Var = (os3) obj;
        return vz0.a(this.a, os3Var.a) && vz0.a(this.b, os3Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TraceSnapshot(rootTraceId=" + this.a + ", perTraceMeta=" + Arrays.toString(this.b) + ")";
    }
}
