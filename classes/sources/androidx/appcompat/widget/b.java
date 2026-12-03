package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.FontVariationAxis;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.c02;
import defpackage.d32;
import defpackage.ev2;
import defpackage.h43;
import defpackage.hw2;
import defpackage.iw2;
import defpackage.j33;
import defpackage.jb1;
import defpackage.ji;
import defpackage.jy2;
import defpackage.k00;
import defpackage.k80;
import defpackage.wh;
import defpackage.za0;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class b {
    public final TextView a;
    public hw2 b;
    public hw2 c;
    public hw2 d;
    public hw2 e;
    public hw2 f;
    public hw2 g;
    public hw2 h;
    public final ji i;
    public Typeface l;
    public boolean n;
    public int j = 0;
    public int k = -1;
    public String m = null;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: androidx.appcompat.widget.b$b, reason: collision with other inner class name */
    public class RunnableC0008b implements Runnable {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ Typeface b;
        public final /* synthetic */ int c;

        public RunnableC0008b(TextView textView, Typeface typeface, int i) {
            this.a = textView;
            this.b = typeface;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.e(this.a, this.b, this.c);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        public static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d {
        public static final jb1 a = new jb1(30);
        public static Paint b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static class a {
            public final Typeface a;
            public final String b;
            public final int c;

            public a(Typeface typeface, String str, int i) {
                this.a = typeface;
                this.b = str;
                this.c = i;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.c == aVar.c && Objects.equals(this.a, aVar.a) && Objects.equals(this.b, aVar.b);
            }

            public int hashCode() {
                return Objects.hash(this.a, this.b, Integer.valueOf(this.c));
            }
        }

        public static String a(String str, int i) {
            FontVariationAxis[] fontVariationAxisArr;
            if (i != 0) {
                if (TextUtils.isEmpty(str)) {
                    fontVariationAxisArr = new FontVariationAxis[0];
                } else {
                    FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(str);
                    if (fontVariationAxisArrFromFontVariationSettings != null) {
                        fontVariationAxisArr = fontVariationAxisArrFromFontVariationSettings;
                    }
                }
                boolean z = false;
                for (int i2 = 0; i2 < fontVariationAxisArr.length; i2++) {
                    FontVariationAxis fontVariationAxis = fontVariationAxisArr[i2];
                    if ("wght".equals(fontVariationAxis.getTag())) {
                        fontVariationAxisArr[i2] = new FontVariationAxis("wght", b(fontVariationAxis.getStyleValue() + i));
                        z = true;
                    }
                }
                if (!z) {
                    FontVariationAxis[] fontVariationAxisArr2 = new FontVariationAxis[fontVariationAxisArr.length + 1];
                    System.arraycopy(fontVariationAxisArr, 0, fontVariationAxisArr2, 0, fontVariationAxisArr.length);
                    fontVariationAxisArr2[fontVariationAxisArr.length] = new FontVariationAxis("wght", b(i + 400));
                    fontVariationAxisArr = fontVariationAxisArr2;
                }
                return FontVariationAxis.toFontVariationSettings(fontVariationAxisArr);
            }
            return str;
        }

        public static float b(float f) {
            if (f < 1.0f) {
                return 1.0f;
            }
            return Math.min(f, 1000.0f);
        }

        public static Typeface c(Typeface typeface, String str, int i) {
            a aVar = new a(typeface, str, i);
            jb1 jb1Var = a;
            Typeface typeface2 = (Typeface) jb1Var.c(aVar);
            if (typeface2 != null) {
                return typeface2;
            }
            Paint paint = b;
            if (paint == null) {
                paint = new Paint();
                b = paint;
            }
            String strA = a(str, i);
            if (Objects.equals(paint.getFontVariationSettings(), strA)) {
                paint.setFontVariationSettings(null);
            }
            paint.setTypeface(typeface);
            if (!paint.setFontVariationSettings(strA)) {
                return null;
            }
            Typeface typeface3 = paint.getTypeface();
            jb1Var.d(aVar, typeface3);
            return typeface3;
        }

        public static int d(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static String e(TextView textView) {
            return textView.getFontVariationSettings();
        }

        public static void f(TextView textView, int i, int i2, int i3, int i4) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        public static void g(TextView textView, int[] iArr, int i) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        public static boolean h(TextView textView, String str) {
            if (Objects.equals(textView.getFontVariationSettings(), str)) {
                textView.setFontVariationSettings(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            }
            return textView.setFontVariationSettings(str);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class e {
        public static Typeface a(Typeface typeface, int i, boolean z) {
            return Typeface.create(typeface, i, z);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class f {
        public final TextView a;
        public final k00 b;
        public Typeface c;
        public Typeface d;
        public String e;
        public int f = -1;

        public f(TextView textView, k00 k00Var) {
            this.a = textView;
            this.b = k00Var;
        }

        public String a() {
            return this.e;
        }

        public int b() {
            int i;
            int i2 = this.f;
            if (i2 != -1) {
                return i2;
            }
            if (Build.VERSION.SDK_INT < 31 || (i = this.a.getContext().getResources().getConfiguration().fontWeightAdjustment) == Integer.MAX_VALUE) {
                return 0;
            }
            return i;
        }

        public Typeface c() {
            return this.c;
        }

        public boolean d(String str) {
            Typeface typeface = this.c;
            TextPaint paint = this.a.getPaint();
            if (this.d != paint.getTypeface()) {
                Log.w("FontVarSettings", "getPaint().getTypeface() changed unexpectedly. App code should not modify the result of getPaint().");
                typeface = paint.getTypeface();
            }
            int iB = b();
            if (iB == Integer.MAX_VALUE) {
                iB = 0;
            }
            Typeface typefaceC = d.c(typeface, str, iB);
            if (typefaceC == null) {
                return false;
            }
            f(typefaceC);
            this.e = str;
            return true;
        }

        public void e(Typeface typeface) {
            this.c = typeface;
            f(typeface);
        }

        public final void f(Typeface typeface) {
            this.d = typeface;
            this.b.accept(typeface);
        }
    }

    public b(TextView textView) {
        this.a = textView;
        this.i = new ji(textView);
    }

    public static void e(TextView textView, Typeface typeface, int i) {
        int i2 = Build.VERSION.SDK_INT;
        String str = null;
        if (i2 >= 26) {
            String strE = d.e(textView);
            if (!TextUtils.isEmpty(strE)) {
                d.h(textView, null);
            }
            str = strE;
        }
        textView.setTypeface(typeface, i);
        if (i2 < 26 || TextUtils.isEmpty(str)) {
            return;
        }
        d.h(textView, str);
    }

    public static hw2 g(Context context, wh whVar, int i) {
        ColorStateList colorStateListF = whVar.f(context, i);
        if (colorStateListF == null) {
            return null;
        }
        hw2 hw2Var = new hw2();
        hw2Var.d = true;
        hw2Var.a = colorStateListF;
        return hw2Var;
    }

    public void A(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new hw2();
        }
        hw2 hw2Var = this.h;
        hw2Var.a = colorStateList;
        hw2Var.d = colorStateList != null;
        D();
    }

    public void B(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new hw2();
        }
        hw2 hw2Var = this.h;
        hw2Var.b = mode;
        hw2Var.c = mode != null;
        D();
    }

    public final void C(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.a.getCompoundDrawables();
        TextView textView2 = this.a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public final void D() {
        hw2 hw2Var = this.h;
        this.b = hw2Var;
        this.c = hw2Var;
        this.d = hw2Var;
        this.e = hw2Var;
        this.f = hw2Var;
        this.g = hw2Var;
    }

    public void E(int i, float f2) {
        if (h43.c || o()) {
            return;
        }
        F(i, f2);
    }

    public final void F(int i, float f2) {
        this.i.t(i, f2);
    }

    public final boolean G(Context context, iw2 iw2Var) {
        String strN;
        int i;
        Typeface typeface;
        this.j = iw2Var.j(c02.X2, this.j);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int iJ = iw2Var.j(c02.a3, -1);
            this.k = iJ;
            if (iJ != -1) {
                this.j &= 2;
            }
        }
        if (i2 >= 26 && iw2Var.r(c02.c3)) {
            this.m = iw2Var.n(c02.c3);
        }
        if (!iw2Var.r(c02.Z2) && !iw2Var.r(c02.b3)) {
            if (!iw2Var.r(c02.W2)) {
                if (i2 < 28 || (i = this.k) == -1 || (typeface = this.l) == null) {
                    return false;
                }
                this.l = e.a(typeface, i, (this.j & 2) != 0);
                return true;
            }
            this.n = false;
            int iJ2 = iw2Var.j(c02.W2, 1);
            if (iJ2 == 1) {
                this.l = Typeface.SANS_SERIF;
            } else if (iJ2 == 2) {
                this.l = Typeface.SERIF;
            } else if (iJ2 == 3) {
                this.l = Typeface.MONOSPACE;
            }
            return true;
        }
        this.l = null;
        int i3 = iw2Var.r(c02.b3) ? c02.b3 : c02.Z2;
        int i4 = this.k;
        int i5 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceI = iw2Var.i(i3, this.j, q(i4, i5));
                if (typefaceI != null) {
                    if (i2 < 28 || this.k == -1) {
                        this.l = typefaceI;
                    } else {
                        this.l = e.a(Typeface.create(typefaceI, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.n = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l == null && (strN = iw2Var.n(i3)) != null) {
            if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
                this.l = Typeface.create(strN, this.j);
            } else {
                this.l = e.a(Typeface.create(strN, 0), this.k, (this.j & 2) != 0);
            }
        }
        return true;
    }

    public final void b(Drawable drawable, hw2 hw2Var) {
        if (drawable == null || hw2Var == null) {
            return;
        }
        wh.i(drawable, hw2Var, this.a.getDrawableState());
    }

    public void c() {
        if (this.b != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            b(compoundDrawables[0], this.b);
            b(compoundDrawables[1], this.c);
            b(compoundDrawables[2], this.d);
            b(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
        b(compoundDrawablesRelative[0], this.f);
        b(compoundDrawablesRelative[2], this.g);
    }

    public final void d(boolean z) {
        Typeface typeface = this.l;
        if (typeface != null) {
            int i = this.k;
            TextView textView = this.a;
            if (i == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        } else if (z) {
            this.a.setTypeface(null);
        }
        String str = this.m;
        if (str == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        d.h(this.a, str);
    }

    public void f() {
        this.i.a();
    }

    public int h() {
        return this.i.f();
    }

    public int i() {
        return this.i.g();
    }

    public int j() {
        return this.i.h();
    }

    public int[] k() {
        return this.i.i();
    }

    public int l() {
        return this.i.j();
    }

    public ColorStateList m() {
        hw2 hw2Var = this.h;
        if (hw2Var != null) {
            return hw2Var.a;
        }
        return null;
    }

    public PorterDuff.Mode n() {
        hw2 hw2Var = this.h;
        if (hw2Var != null) {
            return hw2Var.b;
        }
        return null;
    }

    public boolean o() {
        return this.i.n();
    }

    public void p(AttributeSet attributeSet, int i) {
        boolean zA;
        boolean z;
        String strN;
        int iB;
        float fE;
        Context context = this.a.getContext();
        wh whVarB = wh.b();
        iw2 iw2VarU = iw2.u(context, attributeSet, c02.a0, i, 0);
        TextView textView = this.a;
        j33.O(textView, textView.getContext(), c02.a0, attributeSet, iw2VarU.q(), i, 0);
        int iM = iw2VarU.m(c02.b0, -1);
        if (iw2VarU.r(c02.e0)) {
            this.b = g(context, whVarB, iw2VarU.m(c02.e0, 0));
        }
        if (iw2VarU.r(c02.c0)) {
            this.c = g(context, whVarB, iw2VarU.m(c02.c0, 0));
        }
        if (iw2VarU.r(c02.f0)) {
            this.d = g(context, whVarB, iw2VarU.m(c02.f0, 0));
        }
        if (iw2VarU.r(c02.d0)) {
            this.e = g(context, whVarB, iw2VarU.m(c02.d0, 0));
        }
        if (iw2VarU.r(c02.g0)) {
            this.f = g(context, whVarB, iw2VarU.m(c02.g0, 0));
        }
        if (iw2VarU.r(c02.h0)) {
            this.g = g(context, whVarB, iw2VarU.m(c02.h0, 0));
        }
        iw2VarU.w();
        boolean z2 = this.a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z3 = true;
        if (iM != -1) {
            iw2 iw2VarS = iw2.s(context, iM, c02.U2);
            if (z2 || !iw2VarS.r(c02.d3)) {
                zA = false;
                z = false;
            } else {
                zA = iw2VarS.a(c02.d3, false);
                z = true;
            }
            G(context, iw2VarS);
            strN = iw2VarS.r(c02.e3) ? iw2VarS.n(c02.e3) : null;
            iw2VarS.w();
        } else {
            zA = false;
            z = false;
            strN = null;
        }
        iw2 iw2VarU2 = iw2.u(context, attributeSet, c02.U2, i, 0);
        if (z2 || !iw2VarU2.r(c02.d3)) {
            z3 = z;
        } else {
            zA = iw2VarU2.a(c02.d3, false);
        }
        if (iw2VarU2.r(c02.e3)) {
            strN = iw2VarU2.n(c02.e3);
        }
        if (Build.VERSION.SDK_INT >= 28 && iw2VarU2.r(c02.V2) && iw2VarU2.e(c02.V2, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        G(context, iw2VarU2);
        iw2VarU2.w();
        if (!z2 && z3) {
            w(zA);
        }
        d(false);
        if (strN != null) {
            c.b(this.a, c.a(strN));
        }
        this.i.o(attributeSet, i);
        if (h43.c && this.i.j() != 0) {
            int[] iArrI = this.i.i();
            if (iArrI.length > 0) {
                float fD = d.d(this.a);
                TextView textView2 = this.a;
                if (fD != -1.0f) {
                    d.f(textView2, this.i.g(), this.i.f(), this.i.h(), 0);
                } else {
                    d.g(textView2, iArrI, 0);
                }
            }
        }
        iw2 iw2VarT = iw2.t(context, attributeSet, c02.i0);
        int iM2 = iw2VarT.m(c02.q0, -1);
        Drawable drawableC = iM2 != -1 ? whVarB.c(context, iM2) : null;
        int iM3 = iw2VarT.m(c02.v0, -1);
        Drawable drawableC2 = iM3 != -1 ? whVarB.c(context, iM3) : null;
        int iM4 = iw2VarT.m(c02.r0, -1);
        Drawable drawableC3 = iM4 != -1 ? whVarB.c(context, iM4) : null;
        int iM5 = iw2VarT.m(c02.o0, -1);
        Drawable drawableC4 = iM5 != -1 ? whVarB.c(context, iM5) : null;
        int iM6 = iw2VarT.m(c02.s0, -1);
        Drawable drawableC5 = iM6 != -1 ? whVarB.c(context, iM6) : null;
        int iM7 = iw2VarT.m(c02.p0, -1);
        C(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iM7 != -1 ? whVarB.c(context, iM7) : null);
        if (iw2VarT.r(c02.t0)) {
            ev2.f(this.a, iw2VarT.c(c02.t0));
        }
        if (iw2VarT.r(c02.u0)) {
            ev2.g(this.a, k80.d(iw2VarT.j(c02.u0, -1), null));
        }
        int iE = iw2VarT.e(c02.x0, -1);
        int iE2 = iw2VarT.e(c02.y0, -1);
        if (iw2VarT.r(c02.z0)) {
            TypedValue typedValueV = iw2VarT.v(c02.z0);
            if (typedValueV == null || typedValueV.type != 5) {
                fE = iw2VarT.e(c02.z0, -1);
                iB = -1;
            } else {
                iB = jy2.b(typedValueV.data);
                fE = TypedValue.complexToFloat(typedValueV.data);
            }
        } else {
            iB = -1;
            fE = -1.0f;
        }
        iw2VarT.w();
        if (iE != -1) {
            ev2.h(this.a, iE);
        }
        if (iE2 != -1) {
            ev2.i(this.a, iE2);
        }
        if (fE != -1.0f) {
            TextView textView3 = this.a;
            if (iB == -1) {
                ev2.j(textView3, (int) fE);
            } else {
                ev2.k(textView3, iB, fE);
            }
        }
    }

    public final d32.d q(int i, int i2) {
        return new a(i, i2, new WeakReference(this.a));
    }

    public void r(WeakReference weakReference, Typeface typeface) {
        if (this.n) {
            this.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i = this.j;
                if (zIsAttachedToWindow) {
                    textView.post(new RunnableC0008b(textView, typeface, i));
                } else {
                    e(textView, typeface, i);
                }
            }
        }
    }

    public void s(boolean z, int i, int i2, int i3, int i4) {
        if (h43.c) {
            return;
        }
        f();
    }

    public void t() {
        c();
    }

    public void u(Context context, int i) {
        iw2 iw2VarS = iw2.s(context, i, c02.U2);
        if (iw2VarS.r(c02.d3)) {
            w(iw2VarS.a(c02.d3, false));
        }
        if (iw2VarS.r(c02.V2) && iw2VarS.e(c02.V2, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        boolean zG = G(context, iw2VarS);
        iw2VarS.w();
        d(zG);
    }

    public void v(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        za0.f(editorInfo, textView.getText());
    }

    public void w(boolean z) {
        this.a.setAllCaps(z);
    }

    public void x(int i, int i2, int i3, int i4) {
        this.i.p(i, i2, i3, i4);
    }

    public void y(int[] iArr, int i) {
        this.i.q(iArr, i);
    }

    public void z(int i) {
        this.i.r(i);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends d32.d {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ WeakReference c;

        public a(int i, int i2, WeakReference weakReference) {
            this.a = i;
            this.b = i2;
            this.c = weakReference;
        }

        @Override // d32.d
        public void g(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
                typeface = e.a(typeface, i, (this.b & 2) != 0);
            }
            b.this.r(this.c, typeface);
        }

        @Override // d32.d
        public void f(int i) {
        }
    }
}
