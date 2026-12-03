package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Deprecated
/* loaded from: /content/classes.dex */
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface Types {
    }

    public abstract long f();

    public abstract int g();

    public abstract String h();

    public final String toString() {
        long jF = f();
        int iG = g();
        String strH = h();
        int length = String.valueOf(jF).length();
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(iG).length() + 3 + strH.length());
        sb.append(jF);
        sb.append("\t");
        sb.append(iG);
        sb.append("\t-1");
        sb.append(strH);
        return sb.toString();
    }
}
