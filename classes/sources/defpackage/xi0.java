package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import defpackage.zi0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class xi0 {
    public static final jb1 a = new jb1(16);
    public static final ExecutorService b = v22.a("fonts-androidx", 10, 10000);
    public static final Object c = new Object();
    public static final gm2 d = new gm2();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ vi0 c;
        public final /* synthetic */ int d;

        public a(String str, Context context, vi0 vi0Var, int i) {
            this.a = str;
            this.b = context;
            this.c = vi0Var;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return xi0.c(this.a, this.b, my2.a(new Object[]{this.c}), this.d);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements k00 {
        public final /* synthetic */ pp a;

        public b(pp ppVar) {
            this.a = ppVar;
        }

        @Override // defpackage.k00
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.a.b(eVar);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ List c;
        public final /* synthetic */ int d;

        public c(String str, Context context, List list, int i) {
            this.a = str;
            this.b = context;
            this.c = list;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return xi0.c(this.a, this.b, this.c, this.d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements k00 {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // defpackage.k00
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (xi0.c) {
                try {
                    gm2 gm2Var = xi0.d;
                    ArrayList arrayList = (ArrayList) gm2Var.get(this.a);
                    if (arrayList == null) {
                        return;
                    }
                    gm2Var.remove(this.a);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((k00) arrayList.get(i)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static String a(List list, int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((vi0) list.get(i2)).d());
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static int b(zi0.a aVar) {
        int i = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        zi0.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i = 0;
            for (zi0.b bVar : bVarArrC) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i;
    }

    public static e c(String str, Context context, List list, int i) {
        xw2.a("getFontSync");
        try {
            jb1 jb1Var = a;
            Typeface typeface = (Typeface) jb1Var.c(str);
            if (typeface != null) {
                return new e(typeface);
            }
            zi0.a aVarE = ui0.e(context, list, null);
            int iB = b(aVarE);
            if (iB != 0) {
                return new e(iB);
            }
            Typeface typefaceB = (!aVarE.f() || Build.VERSION.SDK_INT < 29) ? ny2.b(context, null, aVarE.c(), i) : ny2.c(context, null, aVarE.d(), i);
            if (typefaceB == null) {
                return new e(-3);
            }
            jb1Var.d(str, typefaceB);
            return new e(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        } finally {
            xw2.b();
        }
    }

    public static Typeface d(Context context, List list, int i, Executor executor, pp ppVar) {
        String strA = a(list, i);
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            ppVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(ppVar);
        synchronized (c) {
            try {
                gm2 gm2Var = d;
                ArrayList arrayList = (ArrayList) gm2Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                gm2Var.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i);
                if (executor == null) {
                    executor = b;
                }
                v22.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface e(Context context, vi0 vi0Var, pp ppVar, int i, int i2) {
        String strA = a(my2.a(new Object[]{vi0Var}), i);
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            ppVar.b(new e(typeface));
            return typeface;
        }
        if (i2 == -1) {
            e eVarC = c(strA, context, my2.a(new Object[]{vi0Var}), i);
            ppVar.b(eVarC);
            return eVarC.a;
        }
        try {
            e eVar = (e) v22.d(b, new a(strA, context, vi0Var, i), i2);
            ppVar.b(eVar);
            return eVar.a;
        } catch (InterruptedException unused) {
            ppVar.b(new e(-3));
            return null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class e {
        public final Typeface a;
        public final int b;

        public e(int i) {
            this.a = null;
            this.b = i;
        }

        public boolean a() {
            return this.b == 0;
        }

        public e(Typeface typeface) {
            this.a = typeface;
            this.b = 0;
        }
    }
}
