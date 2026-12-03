package com.vungle.ads.internal.task;

import android.content.Context;
import com.vungle.ads.internal.util.PathProvider;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class o implements d {
    public final Context a;
    public final PathProvider b;

    public o(Context context, PathProvider pathProvider) {
        context.getClass();
        pathProvider.getClass();
        this.a = context;
        this.b = pathProvider;
    }

    public final c a(String str) throws n {
        str.getClass();
        if (str.length() == 0) {
            throw new n("Job tag is null");
        }
        if (vz0.a(str, "CleanupJob")) {
            return new b(this.a, this.b);
        }
        if (vz0.a(str, "ResendTpatJob")) {
            return new l(this.a, this.b);
        }
        throw new n(com.iab.omid.library.vungle.d.a("Unknown Job Type ", str));
    }
}
