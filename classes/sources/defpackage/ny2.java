package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import defpackage.d32;
import defpackage.yi0;
import defpackage.zi0;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ny2 {
    public static final ty2 a;
    public static final jb1 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a extends zi0.c {
        public d32.d a;

        public a(d32.d dVar) {
            this.a = dVar;
        }

        @Override // zi0.c
        public void a(int i) {
            d32.d dVar = this.a;
            if (dVar != null) {
                dVar.f(i);
            }
        }

        @Override // zi0.c
        public void b(Typeface typeface) {
            d32.d dVar = this.a;
            if (dVar != null) {
                dVar.g(typeface);
            }
        }
    }

    static {
        xw2.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new sy2();
        } else if (i >= 28) {
            a = new ry2();
        } else if (i >= 26) {
            a = new qy2();
        } else if (py2.k()) {
            a = new py2();
        } else {
            a = new oy2();
        }
        b = new jb1(16);
        xw2.b();
    }

    public static Typeface a(Context context, Typeface typeface, int i) {
        if (context != null) {
            return Typeface.create(typeface, i);
        }
        kn.a("Context cannot be null");
        return null;
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, zi0.b[] bVarArr, int i) {
        xw2.a("TypefaceCompat.createFromFontInfo");
        try {
            return a.b(context, cancellationSignal, bVarArr, i);
        } finally {
            xw2.b();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i) {
        xw2.a("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return a.c(context, cancellationSignal, list, i);
        } finally {
            xw2.b();
        }
    }

    public static Typeface d(Context context, yi0.b bVar, Resources resources, int i, String str, int i2, int i3, d32.d dVar, Handler handler, boolean z) {
        Typeface typefaceA;
        if (bVar instanceof yi0.e) {
            yi0.e eVar = (yi0.e) bVar;
            Typeface typefaceH = h(eVar.d());
            if (typefaceH != null) {
                if (dVar != null) {
                    dVar.d(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceA = zi0.c(context, eVar.a() != null ? my2.a(new Object[]{eVar.c(), eVar.a()}) : my2.a(new Object[]{eVar.c()}), i3, !z ? dVar != null : eVar.b() != 0, z ? eVar.e() : -1, d32.d.e(handler), new a(dVar));
        } else {
            typefaceA = a.a(context, (yi0.c) bVar, resources, i3);
            if (dVar != null) {
                if (typefaceA != null) {
                    dVar.d(typefaceA, handler);
                } else {
                    dVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            b.d(f(resources, i, str, i2, i3), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface e(Context context, Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceE = a.e(context, resources, i, str, i3);
        if (typefaceE != null) {
            b.d(f(resources, i, str, i2, i3), typefaceE);
        }
        return typefaceE;
    }

    public static String f(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface g(Resources resources, int i, String str, int i2, int i3) {
        return (Typeface) b.c(f(resources, i, str, i2, i3));
    }

    public static Typeface h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
