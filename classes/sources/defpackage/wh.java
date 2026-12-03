package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import defpackage.c32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wh {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static wh c;
    public c32 a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements c32.b {
        public final int[] a = {kz1.R, kz1.P, kz1.a};
        public final int[] b = {kz1.o, kz1.B, kz1.t, kz1.p, kz1.q, kz1.s, kz1.r};
        public final int[] c = {kz1.O, kz1.Q, kz1.k, kz1.K, kz1.L, kz1.M, kz1.N};
        public final int[] d = {kz1.w, kz1.i, kz1.v};
        public final int[] e = {kz1.J, kz1.S};
        public final int[] f = {kz1.c, kz1.g, kz1.d, kz1.h};

        @Override // c32.b
        public Drawable a(c32 c32Var, Context context, int i) {
            if (i == kz1.j) {
                return new LayerDrawable(new Drawable[]{c32Var.i(context, kz1.i), c32Var.i(context, kz1.k)});
            }
            if (i == kz1.y) {
                return l(c32Var, context, hz1.i);
            }
            if (i == kz1.x) {
                return l(c32Var, context, hz1.j);
            }
            if (i == kz1.z) {
                return l(c32Var, context, hz1.k);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0060 A[RETURN] */
        @Override // c32.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean b(Context context, int i, Drawable drawable) {
            int i2;
            boolean z;
            int iRound;
            PorterDuff.Mode mode = wh.b;
            if (f(this.a, i)) {
                i2 = cz1.x;
            } else if (f(this.c, i)) {
                i2 = cz1.v;
            } else {
                if (f(this.d, i)) {
                    mode = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i == kz1.u) {
                        iRound = Math.round(40.8f);
                        i2 = 16842800;
                        z = true;
                        if (!z) {
                            return false;
                        }
                        Drawable drawableMutate = drawable.mutate();
                        drawableMutate.setColorFilter(wh.e(gv2.c(context, i2), mode));
                        if (iRound != -1) {
                            drawableMutate.setAlpha(iRound);
                        }
                        return true;
                    }
                    if (i != kz1.l) {
                        i2 = 0;
                        z = false;
                        iRound = -1;
                        if (!z) {
                        }
                    }
                }
                i2 = 16842801;
            }
            z = true;
            iRound = -1;
            if (!z) {
            }
        }

        @Override // c32.b
        public PorterDuff.Mode c(int i) {
            if (i == kz1.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // c32.b
        public ColorStateList d(Context context, int i) {
            if (i == kz1.m) {
                return ei.a(context, fz1.c);
            }
            if (i == kz1.I) {
                return ei.a(context, fz1.f);
            }
            if (i == kz1.H) {
                return k(context);
            }
            if (i == kz1.f) {
                return j(context);
            }
            if (i == kz1.b) {
                return g(context);
            }
            if (i == kz1.e) {
                return i(context);
            }
            if (i == kz1.D || i == kz1.E) {
                return ei.a(context, fz1.e);
            }
            if (f(this.b, i)) {
                return gv2.e(context, cz1.x);
            }
            if (f(this.e, i)) {
                return ei.a(context, fz1.b);
            }
            if (f(this.f, i)) {
                return ei.a(context, fz1.a);
            }
            if (i == kz1.A) {
                return ei.a(context, fz1.d);
            }
            return null;
        }

        @Override // c32.b
        public boolean e(Context context, int i, Drawable drawable) {
            if (i == kz1.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), gv2.c(context, cz1.x), wh.b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), gv2.c(context, cz1.x), wh.b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), gv2.c(context, cz1.v), wh.b);
                return true;
            }
            if (i != kz1.y && i != kz1.x && i != kz1.z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), gv2.b(context, cz1.x), wh.b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), gv2.c(context, cz1.v), wh.b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), gv2.c(context, cz1.v), wh.b);
            return true;
        }

        public final boolean f(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public final ColorStateList g(Context context) {
            return h(context, 0);
        }

        public final ColorStateList h(Context context, int i) {
            int iC = gv2.c(context, cz1.w);
            return new ColorStateList(new int[][]{gv2.b, gv2.e, gv2.c, gv2.i}, new int[]{gv2.b(context, cz1.u), lw.c(iC, i), lw.c(iC, i), i});
        }

        public final ColorStateList i(Context context) {
            return h(context, gv2.c(context, cz1.t));
        }

        public final ColorStateList j(Context context) {
            return h(context, gv2.c(context, cz1.u));
        }

        public final ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = gv2.e(context, cz1.y);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = gv2.b;
                iArr2[0] = gv2.b(context, cz1.y);
                iArr[1] = gv2.f;
                iArr2[1] = gv2.c(context, cz1.v);
                iArr[2] = gv2.i;
                iArr2[2] = gv2.c(context, cz1.y);
            } else {
                int[] iArr3 = gv2.b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = gv2.f;
                iArr2[1] = gv2.c(context, cz1.v);
                iArr[2] = gv2.i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        public final LayerDrawable l(c32 c32Var, Context context, int i) throws Resources.NotFoundException {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable drawableI = c32Var.i(context, kz1.F);
            Drawable drawableI2 = c32Var.i(context, kz1.G);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        public final void m(Drawable drawable, int i, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = wh.b;
            }
            drawableMutate.setColorFilter(wh.e(i, mode));
        }
    }

    public static synchronized wh b() {
        try {
            if (c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        return c32.k(i, mode);
    }

    public static synchronized void h() {
        if (c == null) {
            wh whVar = new wh();
            c = whVar;
            whVar.a = c32.g();
            c.a.s(new a());
        }
    }

    public static void i(Drawable drawable, hw2 hw2Var, int[] iArr) {
        c32.u(drawable, hw2Var, iArr);
    }

    public synchronized Drawable c(Context context, int i) {
        return this.a.i(context, i);
    }

    public synchronized Drawable d(Context context, int i, boolean z) {
        return this.a.j(context, i, z);
    }

    public synchronized ColorStateList f(Context context, int i) {
        return this.a.l(context, i);
    }

    public synchronized void g(Context context) {
        this.a.r(context);
    }
}
