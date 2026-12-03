package com.google.common.math;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class PairedStats implements Serializable {
    private static final long serialVersionUID = 0;
    public final Stats a;
    public final Stats b;
    public final double c;

    public long a() {
        return this.a.a();
    }

    public double b() {
        Preconditions.x(a() != 0);
        return this.c / a();
    }

    public boolean equals(Object obj) {
        if (obj == null || PairedStats.class != obj.getClass()) {
            return false;
        }
        PairedStats pairedStats = (PairedStats) obj;
        return this.a.equals(pairedStats.a) && this.b.equals(pairedStats.b) && Double.doubleToLongBits(this.c) == Double.doubleToLongBits(pairedStats.c);
    }

    public int hashCode() {
        return Objects.b(this.a, this.b, Double.valueOf(this.c));
    }

    public String toString() {
        return a() > 0 ? MoreObjects.c(this).d("xStats", this.a).d("yStats", this.b).a("populationCovariance", b()).toString() : MoreObjects.c(this).d("xStats", this.a).d("yStats", this.b).toString();
    }
}
