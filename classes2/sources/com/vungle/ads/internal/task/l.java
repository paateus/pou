package com.vungle.ads.internal.task;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.internal.util.PathProvider;
import defpackage.i81;
import defpackage.k81;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l implements c {
    public final Context a;

    public l(Context context, PathProvider pathProvider) {
        context.getClass();
        pathProvider.getClass();
        this.a = context;
    }

    @Override // com.vungle.ads.internal.task.c
    public final int a(Bundle bundle, g gVar) {
        bundle.getClass();
        gVar.getClass();
        ((com.vungle.ads.internal.network.r) i81.b(k81.a, new k(this.a)).getValue()).b();
        return 0;
    }
}
