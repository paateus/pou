package com.fyber.inneractive.sdk.util;

import android.net.Uri;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n1 implements Comparable {
    public final m1 a;
    public final Uri b;
    public final List c;

    public n1(m1 m1Var, Uri uri, List list) {
        this.a = m1Var;
        this.b = uri;
        this.c = list;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.mPriority.compareTo(((n1) obj).a.mPriority);
    }
}
