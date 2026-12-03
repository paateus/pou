package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import com.google.android.gms.common.util.DeviceProperties;
import defpackage.j80;
import defpackage.nb4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zaaa extends Button {
    public zaaa(Context context, AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    public static final int b(int i, int i2, int i3, int i4) {
        if (i == 0) {
            return i2;
        }
        if (i == 1) {
            return i3;
        }
        if (i == 2) {
            return i4;
        }
        nb4.a("Unknown color scheme: ", i);
        return 0;
    }

    public final void a(Resources resources, int i, int i2) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i3 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i3);
        setMinWidth(i3);
        int i4 = com.google.android.gms.base.R.drawable.b;
        int i5 = com.google.android.gms.base.R.drawable.c;
        int iB = b(i2, i4, i5, i5);
        int i6 = com.google.android.gms.base.R.drawable.d;
        int i7 = com.google.android.gms.base.R.drawable.e;
        int iB2 = b(i2, i6, i7, i7);
        if (i == 0 || i == 1) {
            iB = iB2;
        } else if (i != 2) {
            nb4.a("Unknown button size: ", i);
            return;
        }
        Drawable drawableJ = j80.j(resources.getDrawable(iB));
        j80.g(drawableJ, resources.getColorStateList(com.google.android.gms.base.R.color.c));
        j80.h(drawableJ, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(drawableJ);
        int i8 = com.google.android.gms.base.R.color.a;
        int i9 = com.google.android.gms.base.R.color.b;
        setTextColor((ColorStateList) Preconditions.i(resources.getColorStateList(b(i2, i8, i9, i9))));
        if (i == 0) {
            setText(resources.getString(com.google.android.gms.base.R.string.p));
        } else if (i == 1) {
            setText(resources.getString(com.google.android.gms.base.R.string.q));
        } else {
            if (i != 2) {
                nb4.a("Unknown button size: ", i);
                return;
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (DeviceProperties.b(getContext())) {
            setGravity(19);
        }
    }
}
