package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import defpackage.c02;
import defpackage.gq0;
import defpackage.h43;
import defpackage.iw2;
import defpackage.j33;
import defpackage.v44;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class LinearLayoutCompat extends ViewGroup {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public float g;
    public boolean h;
    public int[] i;
    public int[] j;
    public Drawable k;
    public int l;
    public int m;
    public int n;
    public int o;

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = true;
        this.b = -1;
        this.c = 0;
        this.e = 8388659;
        iw2 iw2VarU = iw2.u(context, attributeSet, c02.c1, i, 0);
        j33.O(this, context, c02.c1, attributeSet, iw2VarU.q(), i, 0);
        int iJ = iw2VarU.j(c02.e1, -1);
        if (iJ >= 0) {
            setOrientation(iJ);
        }
        int iJ2 = iw2VarU.j(c02.d1, -1);
        if (iJ2 >= 0) {
            setGravity(iJ2);
        }
        boolean zA = iw2VarU.a(c02.f1, true);
        if (!zA) {
            setBaselineAligned(zA);
        }
        this.g = iw2VarU.h(c02.h1, -1.0f);
        this.b = iw2VarU.j(c02.g1, -1);
        this.h = iw2VarU.a(c02.k1, false);
        setDividerDrawable(iw2VarU.f(c02.i1));
        this.n = iw2VarU.j(c02.l1, 0);
        this.o = iw2VarU.e(c02.j1, 0);
        iw2VarU.w();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h(int i, int i2) {
        LinearLayoutCompat linearLayoutCompat;
        int i3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i4 = 0;
        while (i4 < i) {
            View viewO = this.o(i4);
            if (viewO.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).width == -1) {
                    int i5 = ((LinearLayout.LayoutParams) layoutParams).height;
                    ((LinearLayout.LayoutParams) layoutParams).height = viewO.getMeasuredHeight();
                    linearLayoutCompat = this;
                    i3 = i2;
                    linearLayoutCompat.measureChildWithMargins(viewO, iMakeMeasureSpec, 0, i3, 0);
                    ((LinearLayout.LayoutParams) layoutParams).height = i5;
                } else {
                    linearLayoutCompat = this;
                    i3 = i2;
                }
            }
            i4++;
            this = linearLayoutCompat;
            i2 = i3;
        }
    }

    private void w(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    public void c(Canvas canvas) {
        int right;
        int left;
        int i;
        int virtualChildCount = getVirtualChildCount();
        boolean zB = h43.b(this);
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View viewO = o(i2);
            if (viewO != null && viewO.getVisibility() != 8 && p(i2)) {
                LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                f(canvas, zB ? viewO.getRight() + ((LinearLayout.LayoutParams) layoutParams).rightMargin : (viewO.getLeft() - ((LinearLayout.LayoutParams) layoutParams).leftMargin) - this.l);
            }
        }
        if (p(virtualChildCount)) {
            View viewO2 = o(virtualChildCount - 1);
            if (viewO2 != null) {
                LayoutParams layoutParams2 = (LayoutParams) viewO2.getLayoutParams();
                if (zB) {
                    left = viewO2.getLeft() - ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                    i = this.l;
                    right = left - i;
                } else {
                    right = viewO2.getRight() + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.l;
                right = left - i;
            }
            f(canvas, right);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void d(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i = 0; i < virtualChildCount; i++) {
            View viewO = o(i);
            if (viewO != null && viewO.getVisibility() != 8 && p(i)) {
                e(canvas, (viewO.getTop() - ((LinearLayout.LayoutParams) ((LayoutParams) viewO.getLayoutParams())).topMargin) - this.m);
            }
        }
        if (p(virtualChildCount)) {
            View viewO2 = o(virtualChildCount - 1);
            e(canvas, viewO2 == null ? (getHeight() - getPaddingBottom()) - this.m : viewO2.getBottom() + ((LinearLayout.LayoutParams) ((LayoutParams) viewO2.getLayoutParams())).bottomMargin);
        }
    }

    public void e(Canvas canvas, int i) {
        this.k.setBounds(getPaddingLeft() + this.o, i, (getWidth() - getPaddingRight()) - this.o, this.m + i);
        this.k.draw(canvas);
    }

    public void f(Canvas canvas, int i) {
        this.k.setBounds(i, getPaddingTop() + this.o, this.l + i, (getHeight() - getPaddingBottom()) - this.o);
        this.k.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i, int i2) {
        LinearLayoutCompat linearLayoutCompat;
        int i3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i4 = 0;
        while (i4 < i) {
            View viewO = this.o(i4);
            if (viewO.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).height == -1) {
                    int i5 = ((LinearLayout.LayoutParams) layoutParams).width;
                    ((LinearLayout.LayoutParams) layoutParams).width = viewO.getMeasuredWidth();
                    linearLayoutCompat = this;
                    i3 = i2;
                    linearLayoutCompat.measureChildWithMargins(viewO, i3, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) layoutParams).width = i5;
                } else {
                    linearLayoutCompat = this;
                    i3 = i2;
                }
            }
            i4++;
            this = linearLayoutCompat;
            i2 = i3;
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.b;
        if (childCount <= i2) {
            v44.a("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
            return 0;
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.b == 0) {
                return -1;
            }
            v44.a("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            return 0;
        }
        int bottom = this.c;
        if (this.d == 1 && (i = this.e & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.b;
    }

    public Drawable getDividerDrawable() {
        return this.k;
    }

    public int getDividerPadding() {
        return this.o;
    }

    public int getDividerWidth() {
        return this.l;
    }

    public int getGravity() {
        return this.e;
    }

    public int getOrientation() {
        return this.d;
    }

    public int getShowDividers() {
        return this.n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.g;
    }

    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        int i = this.d;
        if (i == 0) {
            return new LayoutParams(-2, -2);
        }
        if (i == 1) {
            return new LayoutParams(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public int l(View view, int i) {
        return 0;
    }

    public int m(View view) {
        return 0;
    }

    public int n(View view) {
        return 0;
    }

    public View o(int i) {
        return getChildAt(i);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.k == null) {
            return;
        }
        if (this.d == 1) {
            d(canvas);
        } else {
            c(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.d == 1) {
            r(i, i2, i3, i4);
        } else {
            q(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.d == 1) {
            v(i, i2);
        } else {
            t(i, i2);
        }
    }

    public boolean p(int i) {
        if (i == 0) {
            return (this.n & 1) != 0;
        }
        int childCount = getChildCount();
        int i2 = this.n;
        if (i == childCount) {
            return (i2 & 4) != 0;
        }
        if ((i2 & 2) != 0) {
            for (int i3 = i - 1; i3 >= 0; i3--) {
                if (getChildAt(i3).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        char c;
        boolean z;
        int i7;
        int iL;
        int i8;
        int i9;
        int i10;
        int i11;
        int measuredHeight;
        boolean zB = h43.b(this);
        int paddingTop = getPaddingTop();
        int i12 = i4 - i2;
        int paddingBottom = i12 - getPaddingBottom();
        int paddingBottom2 = (i12 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i13 = this.e;
        int i14 = i13 & 112;
        boolean z2 = this.a;
        int[] iArr = this.i;
        int[] iArr2 = this.j;
        int iA = gq0.a(8388615 & i13, getLayoutDirection());
        char c2 = 2;
        boolean z3 = true;
        int paddingLeft = iA != 1 ? iA != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.f : getPaddingLeft() + (((i3 - i) - this.f) / 2);
        if (zB) {
            i5 = virtualChildCount - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int i15 = 0;
        while (i15 < virtualChildCount) {
            int i16 = i5 + (i6 * i15);
            int i17 = i15;
            View viewO = o(i16);
            if (viewO == null) {
                paddingLeft += u(i16);
                iL = i17;
                i7 = paddingTop;
                c = c2;
                z = z3;
            } else {
                c = c2;
                z = z3;
                if (viewO.getVisibility() != 8) {
                    int measuredWidth = viewO.getMeasuredWidth();
                    int measuredHeight2 = viewO.getMeasuredHeight();
                    LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                    int i18 = paddingLeft;
                    if (z2) {
                        i8 = measuredHeight2;
                        int baseline = ((LinearLayout.LayoutParams) layoutParams).height != -1 ? viewO.getBaseline() : -1;
                        i9 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                        if (i9 < 0) {
                            i9 = i14;
                        }
                        i10 = i9 & 112;
                        i7 = paddingTop;
                        if (i10 == 16) {
                            if (i10 == 48) {
                                i11 = i7 + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                                if (baseline != -1) {
                                    i11 += iArr[z ? 1 : 0] - baseline;
                                }
                            } else if (i10 != 80) {
                                i11 = i7;
                            } else {
                                i11 = (paddingBottom - i8) - ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[c] - (viewO.getMeasuredHeight() - baseline);
                                }
                            }
                            int i19 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + (p(i16) ? i18 + this.l : i18);
                            w(viewO, m(viewO) + i19, i11, measuredWidth, i8);
                            int iN = i19 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + n(viewO);
                            iL = l(viewO, i16) + i17;
                            paddingLeft = iN;
                        } else {
                            i11 = i7 + ((paddingBottom2 - i8) / 2) + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                            measuredHeight = ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        }
                        i11 -= measuredHeight;
                        int i192 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + (p(i16) ? i18 + this.l : i18);
                        w(viewO, m(viewO) + i192, i11, measuredWidth, i8);
                        int iN2 = i192 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + n(viewO);
                        iL = l(viewO, i16) + i17;
                        paddingLeft = iN2;
                    } else {
                        i8 = measuredHeight2;
                    }
                    i9 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i9 < 0) {
                    }
                    i10 = i9 & 112;
                    i7 = paddingTop;
                    if (i10 == 16) {
                    }
                    i11 -= measuredHeight;
                    int i1922 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + (p(i16) ? i18 + this.l : i18);
                    w(viewO, m(viewO) + i1922, i11, measuredWidth, i8);
                    int iN22 = i1922 + ((LinearLayout.LayoutParams) layoutParams).rightMargin + measuredWidth + n(viewO);
                    iL = l(viewO, i16) + i17;
                    paddingLeft = iN22;
                } else {
                    i7 = paddingTop;
                    iL = i17;
                }
            }
            i15 = iL + 1;
            c2 = c;
            z3 = z;
            paddingTop = i7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void r(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        LinearLayoutCompat linearLayoutCompat;
        int paddingLeft = getPaddingLeft();
        int i8 = i3 - i;
        int paddingRight = i8 - getPaddingRight();
        int paddingRight2 = (i8 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i9 = this.e;
        int i10 = i9 & 112;
        int i11 = i9 & 8388615;
        int paddingTop = i10 != 16 ? i10 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.f : getPaddingTop() + (((i4 - i2) - this.f) / 2);
        int iL = 0;
        while (iL < virtualChildCount) {
            View viewO = this.o(iL);
            if (viewO == null) {
                paddingTop += this.u(iL);
            } else {
                if (viewO.getVisibility() != 8) {
                    int measuredWidth = viewO.getMeasuredWidth();
                    int measuredHeight = viewO.getMeasuredHeight();
                    LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                    int i12 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i12 < 0) {
                        i12 = i11;
                    }
                    int iA = gq0.a(i12, this.getLayoutDirection()) & 7;
                    if (iA == 1) {
                        i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                        i6 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    } else if (iA != 5) {
                        i7 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + paddingLeft;
                        int i13 = i7;
                        if (this.p(iL)) {
                            paddingTop += this.m;
                        }
                        int i14 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        linearLayoutCompat = this;
                        linearLayoutCompat.w(viewO, i13, i14 + this.m(viewO), measuredWidth, measuredHeight);
                        paddingTop = i14 + measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + linearLayoutCompat.n(viewO);
                        iL += linearLayoutCompat.l(viewO, iL);
                    } else {
                        i5 = paddingRight - measuredWidth;
                        i6 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    }
                    i7 = i5 - i6;
                    int i132 = i7;
                    if (this.p(iL)) {
                    }
                    int i142 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    linearLayoutCompat = this;
                    linearLayoutCompat.w(viewO, i132, i142 + this.m(viewO), measuredWidth, measuredHeight);
                    paddingTop = i142 + measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + linearLayoutCompat.n(viewO);
                    iL += linearLayoutCompat.l(viewO, iL);
                }
                iL++;
                this = linearLayoutCompat;
            }
            linearLayoutCompat = this;
            iL++;
            this = linearLayoutCompat;
        }
    }

    public void s(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    public void setBaselineAligned(boolean z) {
        this.a = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.b = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.k) {
            return;
        }
        this.k = drawable;
        if (drawable != null) {
            this.l = drawable.getIntrinsicWidth();
            this.m = drawable.getIntrinsicHeight();
        } else {
            this.l = 0;
            this.m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.o = i;
    }

    public void setGravity(int i) {
        if (this.e != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.e = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.e;
        if ((8388615 & i3) != i2) {
            this.e = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.h = z;
    }

    public void setOrientation(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.n) {
            requestLayout();
        }
        this.n = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.e;
        if ((i3 & 112) != i2) {
            this.e = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.g = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0451  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(int i, int i2) {
        int i3;
        int i4;
        float f;
        int i5;
        int i6;
        int i7;
        int iMax;
        int i8;
        int i9;
        int baseline;
        int i10;
        int i11;
        float f2;
        char c;
        int i12;
        boolean z;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        boolean z2;
        int[] iArr2;
        View view;
        boolean z3;
        boolean z4;
        int baseline2;
        this.f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (this.i == null || this.j == null) {
            this.i = new int[4];
            this.j = new int[4];
        }
        int[] iArr3 = this.i;
        int[] iArr4 = this.j;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z5 = this.a;
        boolean z6 = this.h;
        int i18 = 1073741824;
        boolean z7 = mode == 1073741824;
        boolean z8 = z6;
        int iL = 0;
        int i19 = 0;
        int iMax2 = 0;
        boolean z9 = false;
        int iCombineMeasuredStates = 0;
        boolean z10 = false;
        boolean z11 = true;
        float f3 = 0.0f;
        int iMax3 = 0;
        int iMax4 = 0;
        while (true) {
            i3 = i19;
            if (iL >= virtualChildCount) {
                break;
            }
            boolean z12 = z5;
            View viewO = o(iL);
            if (viewO == null) {
                this.f += u(iL);
            } else if (viewO.getVisibility() == 8) {
                iL += l(viewO, iL);
            } else {
                if (p(iL)) {
                    this.f += this.l;
                }
                LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                float f4 = ((LinearLayout.LayoutParams) layoutParams).weight;
                float f5 = f3 + f4;
                if (mode == i18 && ((LinearLayout.LayoutParams) layoutParams).width == 0 && f4 > 0.0f) {
                    int i20 = this.f;
                    if (z7) {
                        this.f = i20 + ((LinearLayout.LayoutParams) layoutParams).leftMargin + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    } else {
                        this.f = Math.max(i20, ((LinearLayout.LayoutParams) layoutParams).leftMargin + i20 + ((LinearLayout.LayoutParams) layoutParams).rightMargin);
                    }
                    if (z12) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        viewO.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        i14 = virtualChildCount;
                        i15 = mode;
                        iArr = iArr3;
                        iArr2 = iArr4;
                    } else {
                        i14 = virtualChildCount;
                        i15 = mode;
                        iArr = iArr3;
                        iArr2 = iArr4;
                        z9 = true;
                    }
                    i16 = i3;
                    i17 = 1073741824;
                    z2 = z8;
                    view = viewO;
                } else {
                    if (((LinearLayout.LayoutParams) layoutParams).width != 0 || f4 <= 0.0f) {
                        c = '\ufffe';
                        i12 = Integer.MIN_VALUE;
                    } else {
                        c = '\ufffe';
                        ((LinearLayout.LayoutParams) layoutParams).width = -2;
                        i12 = 0;
                    }
                    if (f5 == 0.0f) {
                        z = z8;
                        i13 = this.f;
                    } else {
                        z = z8;
                        i13 = 0;
                    }
                    i14 = virtualChildCount;
                    i15 = mode;
                    iArr = iArr3;
                    i16 = i3;
                    i17 = 1073741824;
                    z2 = z;
                    iArr2 = iArr4;
                    int i21 = i12;
                    s(viewO, iL, i, i13, i2, 0);
                    view = viewO;
                    if (i21 != Integer.MIN_VALUE) {
                        ((LinearLayout.LayoutParams) layoutParams).width = i21;
                    }
                    int measuredWidth = view.getMeasuredWidth();
                    int i22 = this.f;
                    if (z7) {
                        this.f = i22 + ((LinearLayout.LayoutParams) layoutParams).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) layoutParams).rightMargin + n(view);
                    } else {
                        this.f = Math.max(i22, i22 + measuredWidth + ((LinearLayout.LayoutParams) layoutParams).leftMargin + ((LinearLayout.LayoutParams) layoutParams).rightMargin + n(view));
                    }
                    if (z2) {
                        iMax2 = Math.max(measuredWidth, iMax2);
                    }
                }
                if (mode2 == i17 || ((LinearLayout.LayoutParams) layoutParams).height != -1) {
                    z3 = false;
                } else {
                    z3 = true;
                    z10 = true;
                }
                int i23 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                int measuredHeight = view.getMeasuredHeight() + i23;
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                if (!z12 || (baseline2 = view.getBaseline()) == -1) {
                    z4 = z3;
                } else {
                    int i24 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i24 < 0) {
                        i24 = this.e;
                    }
                    int i25 = (((i24 & 112) >> 4) & (-2)) >> 1;
                    z4 = z3;
                    iArr[i25] = Math.max(iArr[i25], baseline2);
                    iArr2[i25] = Math.max(iArr2[i25], measuredHeight - baseline2);
                }
                int iMax5 = Math.max(i16, measuredHeight);
                z11 = z11 && ((LinearLayout.LayoutParams) layoutParams).height == -1;
                if (((LinearLayout.LayoutParams) layoutParams).weight > 0.0f) {
                    if (!z4) {
                        i23 = measuredHeight;
                    }
                    iMax4 = Math.max(iMax4, i23);
                } else {
                    if (!z4) {
                        i23 = measuredHeight;
                    }
                    iMax3 = Math.max(iMax3, i23);
                }
                iL += l(view, iL);
                i19 = iMax5;
                f3 = f5;
                iL++;
                z8 = z2;
                iArr4 = iArr2;
                z5 = z12;
                mode = i15;
                iArr3 = iArr;
                virtualChildCount = i14;
                i18 = 1073741824;
            }
            i14 = virtualChildCount;
            i15 = mode;
            iArr = iArr3;
            iArr2 = iArr4;
            i19 = i3;
            z2 = z8;
            iL++;
            z8 = z2;
            iArr4 = iArr2;
            z5 = z12;
            mode = i15;
            iArr3 = iArr;
            virtualChildCount = i14;
            i18 = 1073741824;
        }
        boolean z13 = z5;
        int i26 = virtualChildCount;
        int i27 = mode;
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        int iCombineMeasuredStates2 = iCombineMeasuredStates;
        boolean z14 = z8;
        if (this.f > 0) {
            i4 = i26;
            if (p(i4)) {
                this.f += this.l;
            }
        } else {
            i4 = i26;
        }
        int i28 = iArr5[1];
        int iMax6 = (i28 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) ? i3 : Math.max(i3, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i28, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
        if (z14) {
            i5 = i27;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                this.f = 0;
                int iL2 = 0;
                while (iL2 < i4) {
                    View viewO2 = o(iL2);
                    if (viewO2 == null) {
                        this.f += u(iL2);
                    } else if (viewO2.getVisibility() == 8) {
                        iL2 += l(viewO2, iL2);
                    } else {
                        LayoutParams layoutParams2 = (LayoutParams) viewO2.getLayoutParams();
                        int i29 = this.f;
                        if (z7) {
                            f2 = f3;
                            this.f = i29 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + iMax2 + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + n(viewO2);
                        } else {
                            f2 = f3;
                            this.f = Math.max(i29, i29 + iMax2 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + n(viewO2));
                        }
                        iL2++;
                        f3 = f2;
                    }
                    f2 = f3;
                    iL2++;
                    f3 = f2;
                }
            }
            f = f3;
        } else {
            f = f3;
            i5 = i27;
        }
        int paddingLeft = this.f + getPaddingLeft() + getPaddingRight();
        this.f = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, 0);
        int i30 = (16777215 & iResolveSizeAndState) - this.f;
        if (z9 || (i30 != 0 && f > 0.0f)) {
            float f6 = this.g;
            if (f6 > 0.0f) {
                f = f6;
            }
            iArr5[3] = -1;
            iArr5[2] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[2] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            this.f = 0;
            iMax6 = -1;
            int i31 = 0;
            while (i31 < i4) {
                View viewO3 = o(i31);
                if (viewO3 == null || viewO3.getVisibility() == 8) {
                    i8 = iResolveSizeAndState;
                } else {
                    LayoutParams layoutParams3 = (LayoutParams) viewO3.getLayoutParams();
                    float f7 = ((LinearLayout.LayoutParams) layoutParams3).weight;
                    if (f7 > 0.0f) {
                        int i32 = (int) ((i30 * f7) / f);
                        f -= f7;
                        i30 -= i32;
                        i8 = iResolveSizeAndState;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin, ((LinearLayout.LayoutParams) layoutParams3).height);
                        if (((LinearLayout.LayoutParams) layoutParams3).width == 0) {
                            i11 = 1073741824;
                            if (i5 == 1073741824) {
                                if (i32 <= 0) {
                                    i32 = 0;
                                }
                                viewO3.measure(View.MeasureSpec.makeMeasureSpec(i32, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewO3.getMeasuredState() & (-16777216));
                        } else {
                            i11 = 1073741824;
                        }
                        int measuredWidth2 = viewO3.getMeasuredWidth() + i32;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewO3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i11), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewO3.getMeasuredState() & (-16777216));
                    } else {
                        i8 = iResolveSizeAndState;
                    }
                    int i33 = this.f;
                    if (z7) {
                        this.f = i33 + viewO3.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + n(viewO3);
                    } else {
                        this.f = Math.max(i33, viewO3.getMeasuredWidth() + i33 + ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + n(viewO3));
                    }
                    boolean z15 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) layoutParams3).height == -1;
                    int i34 = ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin;
                    int measuredHeight2 = viewO3.getMeasuredHeight() + i34;
                    iMax6 = Math.max(iMax6, measuredHeight2);
                    if (!z15) {
                        i34 = measuredHeight2;
                    }
                    int iMax7 = Math.max(iMax3, i34);
                    if (z11) {
                        i9 = -1;
                        boolean z16 = ((LinearLayout.LayoutParams) layoutParams3).height == -1;
                        if (z13 && (baseline = viewO3.getBaseline()) != i9) {
                            i10 = ((LinearLayout.LayoutParams) layoutParams3).gravity;
                            if (i10 < 0) {
                                i10 = this.e;
                            }
                            int i35 = (((i10 & 112) >> 4) & (-2)) >> 1;
                            iArr5[i35] = Math.max(iArr5[i35], baseline);
                            iArr6[i35] = Math.max(iArr6[i35], measuredHeight2 - baseline);
                        }
                        iMax3 = iMax7;
                        z11 = z16;
                    } else {
                        i9 = -1;
                    }
                    if (z13) {
                        i10 = ((LinearLayout.LayoutParams) layoutParams3).gravity;
                        if (i10 < 0) {
                        }
                        int i352 = (((i10 & 112) >> 4) & (-2)) >> 1;
                        iArr5[i352] = Math.max(iArr5[i352], baseline);
                        iArr6[i352] = Math.max(iArr6[i352], measuredHeight2 - baseline);
                    }
                    iMax3 = iMax7;
                    z11 = z16;
                }
                i31++;
                iResolveSizeAndState = i8;
            }
            i6 = iResolveSizeAndState;
            i7 = -16777216;
            this.f += getPaddingLeft() + getPaddingRight();
            int i36 = iArr5[1];
            if (i36 != -1 || iArr5[0] != -1 || iArr5[2] != -1 || iArr5[3] != -1) {
                iMax6 = Math.max(iMax6, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i36, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
            }
            iMax = iMax3;
        } else {
            iMax = Math.max(iMax3, iMax4);
            if (z14 && i5 != 1073741824) {
                for (int i37 = 0; i37 < i4; i37++) {
                    View viewO4 = o(i37);
                    if (viewO4 != null && viewO4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) viewO4.getLayoutParams())).weight > 0.0f) {
                        viewO4.measure(View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824), View.MeasureSpec.makeMeasureSpec(viewO4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i6 = iResolveSizeAndState;
            i7 = -16777216;
        }
        int i38 = iCombineMeasuredStates2;
        if (!z11 && mode2 != 1073741824) {
            iMax6 = iMax;
        }
        setMeasuredDimension(i6 | (i38 & i7), View.resolveSizeAndState(Math.max(iMax6 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, i38 << 16));
        if (z10) {
            g(i4, i);
        }
    }

    public int u(int i) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void v(int i, int i2) {
        int i3;
        int iMax;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        View view;
        boolean z;
        int iMax2;
        boolean z2;
        int iMax3;
        int i15;
        this.f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i16 = this.b;
        boolean z3 = this.h;
        int iL = 0;
        int i17 = 0;
        int iMax4 = 0;
        int i18 = 0;
        int i19 = 0;
        int iMax5 = 0;
        boolean z4 = false;
        boolean z5 = false;
        float f = 0.0f;
        boolean z6 = true;
        while (true) {
            int i20 = 8;
            if (iL >= virtualChildCount) {
                float f2 = f;
                int i21 = i17;
                int i22 = virtualChildCount;
                int i23 = mode2;
                boolean z7 = z3;
                int i24 = iMax4;
                int iMax6 = i18;
                int iCombineMeasuredStates = i19;
                if (this.f > 0) {
                    i3 = i22;
                    if (p(i3)) {
                        this.f += this.m;
                    }
                } else {
                    i3 = i22;
                }
                int i25 = i23;
                if (z7 && (i25 == Integer.MIN_VALUE || i25 == 0)) {
                    this.f = 0;
                    int iL2 = 0;
                    while (iL2 < i3) {
                        View viewO = o(iL2);
                        if (viewO == null) {
                            this.f += u(iL2);
                        } else if (viewO.getVisibility() == i20) {
                            iL2 += l(viewO, iL2);
                        } else {
                            LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                            int i26 = this.f;
                            this.f = Math.max(i26, i26 + i24 + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + n(viewO));
                        }
                        iL2++;
                        i20 = 8;
                    }
                }
                int paddingTop = this.f + getPaddingTop() + getPaddingBottom();
                this.f = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, 0);
                int i27 = (16777215 & iResolveSizeAndState) - this.f;
                if (z4 || (i27 != 0 && f2 > 0.0f)) {
                    float f3 = this.g;
                    if (f3 <= 0.0f) {
                        f3 = f2;
                    }
                    this.f = 0;
                    float f4 = f3;
                    int i28 = i27;
                    int i29 = 0;
                    while (i29 < i3) {
                        View viewO2 = o(i29);
                        if (viewO2.getVisibility() == 8) {
                            i4 = i25;
                            i5 = i29;
                        } else {
                            LayoutParams layoutParams2 = (LayoutParams) viewO2.getLayoutParams();
                            float f5 = ((LinearLayout.LayoutParams) layoutParams2).weight;
                            if (f5 > 0.0f) {
                                i5 = i29;
                                int i30 = (int) ((i28 * f5) / f4);
                                f4 -= f5;
                                i28 -= i30;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin, ((LinearLayout.LayoutParams) layoutParams2).width);
                                if (((LinearLayout.LayoutParams) layoutParams2).height == 0) {
                                    i7 = 1073741824;
                                    if (i25 == 1073741824) {
                                        i4 = i25;
                                        viewO2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i30 > 0 ? i30 : 0, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewO2.getMeasuredState() & (-256));
                                } else {
                                    i7 = 1073741824;
                                }
                                i4 = i25;
                                int measuredHeight = viewO2.getMeasuredHeight() + i30;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewO2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i7));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewO2.getMeasuredState() & (-256));
                            } else {
                                i4 = i25;
                                i5 = i29;
                            }
                            int i31 = ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                            int measuredWidth = viewO2.getMeasuredWidth() + i31;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i6 = -1;
                                if (((LinearLayout.LayoutParams) layoutParams2).width == -1) {
                                    measuredWidth = i31;
                                }
                            } else {
                                i6 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z8 = z6 && ((LinearLayout.LayoutParams) layoutParams2).width == i6;
                            int i32 = this.f;
                            this.f = Math.max(i32, i32 + viewO2.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams2).topMargin + ((LinearLayout.LayoutParams) layoutParams2).bottomMargin + n(viewO2));
                            iMax5 = iMax7;
                            z6 = z8;
                        }
                        i29 = i5 + 1;
                        i25 = i4;
                    }
                    this.f += getPaddingTop() + getPaddingBottom();
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i21);
                    if (z7 && i25 != 1073741824) {
                        for (int i33 = 0; i33 < i3; i33++) {
                            View viewO3 = o(i33);
                            if (viewO3 != null && viewO3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) viewO3.getLayoutParams())).weight > 0.0f) {
                                viewO3.measure(View.MeasureSpec.makeMeasureSpec(viewO3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i24, 1073741824));
                            }
                        }
                    }
                }
                if (!z6 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates), iResolveSizeAndState);
                if (z5) {
                    h(i3, i2);
                    return;
                }
                return;
            }
            float f6 = f;
            View viewO4 = o(iL);
            if (viewO4 == null) {
                this.f += u(iL);
            } else if (viewO4.getVisibility() == 8) {
                iL += l(viewO4, iL);
            } else {
                if (p(iL)) {
                    this.f += this.m;
                }
                LayoutParams layoutParams3 = (LayoutParams) viewO4.getLayoutParams();
                float f7 = ((LinearLayout.LayoutParams) layoutParams3).weight;
                float f8 = f6 + f7;
                if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) layoutParams3).height == 0 && f7 > 0.0f) {
                    int i34 = this.f;
                    this.f = Math.max(i34, ((LinearLayout.LayoutParams) layoutParams3).topMargin + i34 + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin);
                    iMax2 = i17;
                    i11 = virtualChildCount;
                    i12 = mode2;
                    z4 = true;
                    view = viewO4;
                    i14 = i18;
                    i13 = i19;
                    z = z3;
                } else {
                    if (((LinearLayout.LayoutParams) layoutParams3).height != 0 || f7 <= 0.0f) {
                        i8 = Integer.MIN_VALUE;
                    } else {
                        ((LinearLayout.LayoutParams) layoutParams3).height = -2;
                        i8 = 0;
                    }
                    if (f8 == 0.0f) {
                        int i35 = i19;
                        i10 = this.f;
                        i9 = i35;
                    } else {
                        i9 = i19;
                        i10 = 0;
                    }
                    int i36 = iMax4;
                    i11 = virtualChildCount;
                    i12 = mode2;
                    i13 = i9;
                    i14 = i18;
                    view = viewO4;
                    z = z3;
                    iMax2 = i17;
                    s(view, iL, i, 0, i2, i10);
                    if (i8 != Integer.MIN_VALUE) {
                        ((LinearLayout.LayoutParams) layoutParams3).height = i8;
                    }
                    int measuredHeight2 = view.getMeasuredHeight();
                    int i37 = this.f;
                    this.f = Math.max(i37, i37 + measuredHeight2 + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin + n(view));
                    iMax4 = z ? Math.max(measuredHeight2, i36) : i36;
                }
                if (i16 >= 0 && i16 == iL + 1) {
                    this.c = this.f;
                }
                if (iL < i16 && ((LinearLayout.LayoutParams) layoutParams3).weight > 0.0f) {
                    v44.a("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    return;
                }
                if (mode == 1073741824 || ((LinearLayout.LayoutParams) layoutParams3).width != -1) {
                    z2 = false;
                } else {
                    z2 = true;
                    z5 = true;
                }
                int i38 = ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin;
                int measuredWidth2 = view.getMeasuredWidth() + i38;
                iMax3 = Math.max(i14, measuredWidth2);
                int i39 = iMax4;
                int iCombineMeasuredStates2 = View.combineMeasuredStates(i13, view.getMeasuredState());
                if (z6) {
                    i15 = iCombineMeasuredStates2;
                    z6 = ((LinearLayout.LayoutParams) layoutParams3).width == -1;
                    if (((LinearLayout.LayoutParams) layoutParams3).weight <= 0.0f) {
                        if (!z2) {
                            i38 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i38);
                    } else {
                        if (!z2) {
                            i38 = measuredWidth2;
                        }
                        iMax5 = Math.max(iMax5, i38);
                    }
                    iL += l(view, iL);
                    f = f8;
                    iMax4 = i39;
                    i19 = i15;
                    iL++;
                    i18 = iMax3;
                    i17 = iMax2;
                    z3 = z;
                    mode2 = i12;
                    virtualChildCount = i11;
                } else {
                    i15 = iCombineMeasuredStates2;
                }
                if (((LinearLayout.LayoutParams) layoutParams3).weight <= 0.0f) {
                }
                iL += l(view, iL);
                f = f8;
                iMax4 = i39;
                i19 = i15;
                iL++;
                i18 = iMax3;
                i17 = iMax2;
                z3 = z;
                mode2 = i12;
                virtualChildCount = i11;
            }
            iMax2 = i17;
            i11 = virtualChildCount;
            i12 = mode2;
            z = z3;
            f = f6;
            iMax3 = i18;
            iL++;
            i18 = iMax3;
            i17 = iMax2;
            z3 = z;
            mode2 = i12;
            virtualChildCount = i11;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }
}
