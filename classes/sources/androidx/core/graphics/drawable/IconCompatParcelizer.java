package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import defpackage.d33;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(d33 d33Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = d33Var.p(iconCompat.a, 1);
        iconCompat.c = d33Var.j(iconCompat.c, 2);
        iconCompat.d = d33Var.r(iconCompat.d, 3);
        iconCompat.e = d33Var.p(iconCompat.e, 4);
        iconCompat.f = d33Var.p(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) d33Var.r(iconCompat.g, 6);
        iconCompat.i = d33Var.t(iconCompat.i, 7);
        iconCompat.j = d33Var.t(iconCompat.j, 8);
        iconCompat.h();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, d33 d33Var) {
        d33Var.x(true, true);
        iconCompat.i(d33Var.f());
        int i = iconCompat.a;
        if (-1 != i) {
            d33Var.F(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            d33Var.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            d33Var.H(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            d33Var.F(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            d33Var.F(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            d33Var.H(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            d33Var.J(str, 7);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            d33Var.J(str2, 8);
        }
    }
}
