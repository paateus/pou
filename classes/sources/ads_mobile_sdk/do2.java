package ads_mobile_sdk;

import ads_mobile_sdk.do2;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.libraries.ads.mobile.sdk.R;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdPosition;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class do2 extends o53 {
    public final qn2 b;
    public final nm0 c;
    public PictureInPictureAdPosition d;
    public float e;
    public float f;
    public float g;
    public float h;
    public sn2 i;
    public sn2 j;
    public TextView k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do2(AdSize adSize, Context context, qn2 qn2Var, xz2 xz2Var) {
        super(context, adSize);
        adSize.getClass();
        context.getClass();
        qn2Var.getClass();
        xz2Var.getClass();
        this.b = qn2Var;
        this.c = xz2Var;
        this.d = PictureInPictureAdPosition.a;
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(a(qn2Var.e()));
        gradientDrawable.setColor(Color.rgb(115, 115, 115));
        setBackground(gradientDrawable);
        setPadding(a(qn2Var.f()), a(qn2Var.f()), a(qn2Var.f()), a(qn2Var.b()));
        setClipChildren(false);
        setClipToPadding(false);
        setVisibility(8);
    }

    public final sn2 a(View view) {
        Context context = getContext();
        context.getClass();
        sn2 sn2Var = new sn2(context);
        sn2Var.setElevation(a(10));
        sn2Var.addView(view, new FrameLayout.LayoutParams(-2, -2, 8388691));
        view.setTranslationX(a(this.b.f()));
        int iB = this.b.b();
        ex0 ex0Var = this.b.a;
        view.setTranslationY(-a((iB - ((Number) ex0Var.a("gads:picture_in_picture:close_button_icon_size_dp", defpackage.hh3.a(ex0Var, "gads:picture_in_picture:close_button_icon_size_dp", "key", 20), yr.f)).intValue()) / 2));
        addView(sn2Var, new FrameLayout.LayoutParams(-2, -2, 8388691));
        sn2Var.bringToFront();
        return sn2Var;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view == null || (view instanceof sn2)) {
            super.addView(view, i, layoutParams);
            return;
        }
        AdSize adSize = this.a;
        Context context = getContext();
        context.getClass();
        int iH = adSize.h(context);
        AdSize adSize2 = this.a;
        Context context2 = getContext();
        context2.getClass();
        int iE = adSize2.e(context2);
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iH, iE);
        }
        layoutParams2.width = iH;
        layoutParams2.height = iE;
        super.addView(view, i, layoutParams2);
    }

    public final void b(int i) {
        if (this.j == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(1000.0f);
            gradientDrawable.setColor(Color.argb(204, 255, 255, 255));
            frameLayout.setBackground(gradientDrawable);
            TextView textView = new TextView(getContext());
            textView.setTextColor(-16777216);
            textView.setIncludeFontPadding(false);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setGravity(17);
            frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
            this.j = a(frameLayout);
            this.k = textView;
            requestLayout();
        }
        TextView textView2 = this.k;
        if (textView2 == null) {
            return;
        }
        jr2 jr2Var = jr2.a;
        textView2.setText(String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                return false;
            }
            return Math.abs(rawX - this.e) > 50.0f || Math.abs(rawY - this.f) > 50.0f;
        }
        this.e = rawX;
        this.f = rawY;
        this.g = getX() - this.e;
        this.h = getY() - this.f;
        return false;
    }

    @Override // ads_mobile_sdk.o53, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount) {
                childAt = null;
                break;
            }
            childAt = getChildAt(i5);
            if (!(childAt instanceof sn2)) {
                break;
            } else {
                i5++;
            }
        }
        if (childAt != null && childAt.getVisibility() != 8) {
            AdSize adSize = this.a;
            Context context = getContext();
            context.getClass();
            int iH = adSize.h(context);
            AdSize adSize2 = this.a;
            Context context2 = getContext();
            context2.getClass();
            int iE = adSize2.e(context2);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            ex0 ex0Var = this.b.a;
            childAt.setOutlineProvider(new co2(iH, iE, a(((Number) ex0Var.a("gads:picture_in_picture:inner_clipping_radius_dp", defpackage.hh3.a(ex0Var, "gads:picture_in_picture:inner_clipping_radius_dp", "key", 8), yr.f)).intValue())));
            childAt.setClipToOutline(true);
            childAt.layout(paddingLeft, paddingTop, iH + paddingLeft, iE + paddingTop);
        }
        sn2 sn2Var = this.i;
        if (sn2Var != null && sn2Var.getVisibility() != 8) {
            int measuredWidth = sn2Var.getMeasuredWidth();
            int measuredHeight = sn2Var.getMeasuredHeight();
            int paddingLeft2 = getPaddingLeft();
            int i6 = (i4 - i2) - measuredHeight;
            sn2Var.layout(paddingLeft2, i6, measuredWidth + paddingLeft2, measuredHeight + i6);
        }
        sn2 sn2Var2 = this.j;
        if (sn2Var2 == null || sn2Var2.getVisibility() == 8) {
            return;
        }
        int measuredWidth2 = sn2Var2.getMeasuredWidth();
        int measuredHeight2 = sn2Var2.getMeasuredHeight();
        int paddingLeft3 = getPaddingLeft();
        int i7 = (i4 - i2) - measuredHeight2;
        sn2Var2.layout(paddingLeft3, i7, measuredWidth2 + paddingLeft3, measuredHeight2 + i7);
    }

    @Override // ads_mobile_sdk.o53, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View childAt;
        int childCount = getChildCount();
        int i3 = 0;
        while (true) {
            if (i3 >= childCount) {
                childAt = null;
                break;
            }
            childAt = getChildAt(i3);
            if (!(childAt instanceof sn2)) {
                break;
            } else {
                i3++;
            }
        }
        AdSize adSize = this.a;
        Context context = getContext();
        context.getClass();
        int iH = adSize.h(context);
        AdSize adSize2 = this.a;
        Context context2 = getContext();
        context2.getClass();
        int iE = adSize2.e(context2);
        if (childAt != null && childAt.getVisibility() != 8) {
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null && (layoutParams2.width != iH || layoutParams2.height != iE)) {
                layoutParams2.width = iH;
                layoutParams2.height = iE;
                childAt.setLayoutParams(layoutParams2);
            }
            measureChild(childAt, i, i2);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft() + iH;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iE;
        ex0 ex0Var = this.b.a;
        Integer numA = defpackage.hh3.a(ex0Var, "gads:picture_in_picture:close_button_container_size_dp", "key", 48);
        nr nrVar = yr.f;
        int iA = a(((Number) ex0Var.a("gads:picture_in_picture:close_button_container_size_dp", numA, nrVar)).intValue());
        ex0 ex0Var2 = this.b.a;
        int iA2 = a(((Number) ex0Var2.a("gads:picture_in_picture:close_button_icon_size_dp", defpackage.hh3.a(ex0Var2, "gads:picture_in_picture:close_button_icon_size_dp", "key", 20), nrVar)).intValue());
        sn2 sn2Var = this.i;
        if (sn2Var != null) {
            a(sn2Var, iA, iA2, i, i2);
        }
        sn2 sn2Var2 = this.j;
        if (sn2Var2 != null) {
            a(sn2Var2, iA, iA2, i, i2);
        }
        setMeasuredDimension(View.resolveSize(h02.c(paddingRight, getSuggestedMinimumWidth()), i), View.resolveSize(h02.c(paddingBottom, getSuggestedMinimumHeight()), i2));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        Object parent = getParent();
        if ((parent instanceof View ? (View) parent : null) == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                return false;
            }
            float rawX = motionEvent.getRawX() + this.g;
            float rawY = motionEvent.getRawY() + this.h;
            float fB = h02.b(r0.getWidth() - getWidth(), 0.0f);
            float fB2 = h02.b(r0.getHeight() - getHeight(), 0.0f);
            setX(h02.h(rawX, 0.0f, fB));
            setY(h02.h(rawY, 0.0f, fB2));
            return true;
        }
        float fMax = Math.max(Math.abs(motionEvent.getRawX() - this.e), Math.abs(motionEvent.getRawY() - this.f));
        ex0 ex0Var = this.b.a;
        if (fMax > ((Number) ex0Var.a("gads:picture_in_picture:drag_threshold_px", defpackage.hh3.a(ex0Var, "gads:picture_in_picture:drag_threshold_px", "key", 10), yr.f)).intValue()) {
            Object parent2 = getParent();
            View view = parent2 instanceof View ? (View) parent2 : null;
            if (view != null) {
                float width = (getWidth() / 2.0f) + getX();
                this.c.invoke(((double) ((((float) getHeight()) / 2.0f) + getY())) < ((double) view.getHeight()) / 2.0d ? ((double) width) < ((double) view.getWidth()) / 2.0d ? PictureInPictureAdPosition.d : PictureInPictureAdPosition.e : ((double) width) < ((double) view.getWidth()) / 2.0d ? PictureInPictureAdPosition.c : PictureInPictureAdPosition.b);
            }
        } else {
            super.performClick();
        }
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (!(childAt instanceof sn2)) {
                childAt.getClass();
                arrayList.add(childAt);
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            removeView((View) obj);
        }
    }

    public final PictureInPictureAdPosition a() {
        return this.d;
    }

    public final void a(sn2 sn2Var, int i, int i2, int i3, int i4) {
        if (sn2Var.getVisibility() == 8) {
            return;
        }
        View childAt = sn2Var.getChildAt(0);
        if (childAt != null) {
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null && (layoutParams2.width != i2 || layoutParams2.height != i2)) {
                layoutParams2.width = i2;
                layoutParams2.height = i2;
                childAt.setLayoutParams(layoutParams2);
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
            childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            if (childAt instanceof FrameLayout) {
                View childAt2 = ((FrameLayout) childAt).getChildAt(0);
                TextView textView = childAt2 instanceof TextView ? (TextView) childAt2 : null;
                if (textView != null) {
                    textView.setTextSize(0, i2 * 0.6f);
                    measureChild(textView, i3, i4);
                }
            }
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        sn2Var.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
    }

    public final void a(PictureInPictureAdPosition pictureInPictureAdPosition) {
        pictureInPictureAdPosition.getClass();
        this.d = pictureInPictureAdPosition;
    }

    public final void a(final xn2 xn2Var) {
        xn2Var.getClass();
        View view = this.j;
        if (view != null) {
            removeView(view);
            this.j = null;
            this.k = null;
        }
        if (this.i != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.b);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        sn2 sn2VarA = a(imageView);
        sn2VarA.setOnClickListener(new View.OnClickListener() { // from class: dl3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                do2.a(xn2Var, view2);
            }
        });
        this.i = sn2VarA;
    }

    public final boolean b() {
        return getWidth() == 0 || getHeight() == 0 || !isLaidOut();
    }

    public static final void a(lm0 lm0Var, View view) {
        lm0Var.getClass();
        lm0Var.invoke();
    }

    public final void a(float f, float f2, float f3) {
        setY(f3);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(s80.y(this.b.a()));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: el3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                do2.a(this.a, valueAnimator);
            }
        });
        setVisibility(0);
        valueAnimatorOfFloat.start();
    }

    public static final void a(do2 do2Var, ValueAnimator valueAnimator) {
        do2Var.getClass();
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        do2Var.setX(((Float) animatedValue).floatValue());
        do2Var.requestLayout();
    }

    public final int a(int i) {
        Context context = getContext();
        context.getClass();
        context.getClass();
        context.getClass();
        context.getResources().getDisplayMetrics().getClass();
        return (int) Math.ceil(TypedValue.applyDimension(1, i, r1));
    }
}
