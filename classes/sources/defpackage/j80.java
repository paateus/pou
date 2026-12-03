package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class j80 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public static void a(Drawable drawable, float f, float f2) {
            drawable.setHotspot(f, f2);
        }

        public static void b(Drawable drawable, int i, int i2, int i3, int i4) {
            drawable.setHotspotBounds(i, i2, i3, i4);
        }

        public static void c(Drawable drawable, int i) {
            drawable.setTint(i);
        }

        public static void d(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        public static void e(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public static boolean a(Drawable drawable, int i) {
            return drawable.setLayoutDirection(i);
        }
    }

    public static boolean a(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    public static void b(Drawable drawable, boolean z) {
        drawable.setAutoMirrored(z);
    }

    public static void c(Drawable drawable, float f, float f2) {
        a.a(drawable, f, f2);
    }

    public static void d(Drawable drawable, int i, int i2, int i3, int i4) {
        a.b(drawable, i, i2, i3, i4);
    }

    public static boolean e(Drawable drawable, int i) {
        return b.a(drawable, i);
    }

    public static void f(Drawable drawable, int i) {
        a.c(drawable, i);
    }

    public static void g(Drawable drawable, ColorStateList colorStateList) {
        a.d(drawable, colorStateList);
    }

    public static void h(Drawable drawable, PorterDuff.Mode mode) {
        a.e(drawable, mode);
    }

    public static Drawable i(Drawable drawable) {
        return drawable;
    }

    public static Drawable j(Drawable drawable) {
        return drawable;
    }
}
