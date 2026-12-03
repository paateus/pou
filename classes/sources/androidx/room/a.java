package androidx.room;

import android.content.Context;
import androidx.room.g;
import defpackage.ht2;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class a {
    public final ht2.c a;
    public final Context b;
    public final String c;
    public final g.d d;
    public final List e;
    public final boolean f;
    public final g.c g;
    public final Executor h;
    public final Executor i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final Set m;
    public final String n;
    public final File o;

    public a(Context context, String str, ht2.c cVar, g.d dVar, List list, boolean z, g.c cVar2, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set set, String str2, File file) {
        this.a = cVar;
        this.b = context;
        this.c = str;
        this.d = dVar;
        this.e = list;
        this.f = z;
        this.g = cVar2;
        this.h = executor;
        this.i = executor2;
        this.j = z2;
        this.k = z3;
        this.l = z4;
        this.m = set;
        this.n = str2;
        this.o = file;
    }

    public boolean a(int i, int i2) {
        Set set;
        return (i <= i2 || !this.l) && this.k && ((set = this.m) == null || !set.contains(Integer.valueOf(i)));
    }
}
