package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import defpackage.d32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class iw2 {
    public final Context a;
    public final TypedArray b;
    public TypedValue c;

    public iw2(Context context, TypedArray typedArray) {
        this.a = context;
        this.b = typedArray;
    }

    public static iw2 s(Context context, int i, int[] iArr) {
        return new iw2(context, context.obtainStyledAttributes(i, iArr));
    }

    public static iw2 t(Context context, AttributeSet attributeSet, int[] iArr) {
        return new iw2(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static iw2 u(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new iw2(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public boolean a(int i, boolean z) {
        return this.b.getBoolean(i, z);
    }

    public int b(int i, int i2) {
        return this.b.getColor(i, i2);
    }

    public ColorStateList c(int i) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0 || (colorStateListA = ei.a(this.a, resourceId)) == null) ? this.b.getColorStateList(i) : colorStateListA;
    }

    public int d(int i, int i2) {
        return this.b.getDimensionPixelOffset(i, i2);
    }

    public int e(int i, int i2) {
        return this.b.getDimensionPixelSize(i, i2);
    }

    public Drawable f(int i) {
        int resourceId;
        return (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0) ? this.b.getDrawable(i) : ei.b(this.a, resourceId);
    }

    public Drawable g(int i) {
        int resourceId;
        if (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return wh.b().d(this.a, resourceId, true);
    }

    public float h(int i, float f) {
        return this.b.getFloat(i, f);
    }

    public Typeface i(int i, int i2, d32.d dVar) {
        int resourceId = this.b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.c == null) {
            this.c = new TypedValue();
        }
        return d32.d(this.a, resourceId, this.c, i2, dVar);
    }

    public int j(int i, int i2) {
        return this.b.getInt(i, i2);
    }

    public int k(int i, int i2) {
        return this.b.getInteger(i, i2);
    }

    public int l(int i, int i2) {
        return this.b.getLayoutDimension(i, i2);
    }

    public int m(int i, int i2) {
        return this.b.getResourceId(i, i2);
    }

    public String n(int i) {
        return this.b.getString(i);
    }

    public CharSequence o(int i) {
        return this.b.getText(i);
    }

    public CharSequence[] p(int i) {
        return this.b.getTextArray(i);
    }

    public TypedArray q() {
        return this.b;
    }

    public boolean r(int i) {
        return this.b.hasValue(i);
    }

    public TypedValue v(int i) {
        return this.b.peekValue(i);
    }

    public void w() {
        this.b.recycle();
    }
}
