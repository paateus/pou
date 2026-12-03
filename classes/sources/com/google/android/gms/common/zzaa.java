package com.google.android.gms.common;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.common.zzah;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzaa {
    public String a = null;
    public long b = -1;
    public zzah c = zzah.q();
    public zzah d = zzah.q();

    public final zzaa a(String str) {
        this.a = str;
        return this;
    }

    public final zzaa b(long j) {
        this.b = j;
        return this;
    }

    public final zzaa c(List list) {
        Preconditions.i(list);
        this.c = zzah.x(list);
        return this;
    }

    public final zzaa d(List list) {
        Preconditions.i(list);
        this.d = zzah.x(list);
        return this;
    }

    public final zzab e() {
        if (this.a == null) {
            t72.a("packageName must be defined");
            return null;
        }
        if (this.b < 0) {
            t72.a("minimumStampedVersionNumber must be greater than or equal to 0");
            return null;
        }
        if (!this.c.isEmpty() || !this.d.isEmpty()) {
            return new zzab(this.a, this.b, this.c, this.d, null);
        }
        t72.a("Either orderedTestCerts or orderedProdCerts must have at least one cert");
        return null;
    }
}
