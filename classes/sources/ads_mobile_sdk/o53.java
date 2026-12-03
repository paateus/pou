package ads_mobile_sdk;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import defpackage.hg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class o53 extends FrameLayout {
    public AdSize a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o53(Context context, AdSize adSize) {
        super(context);
        adSize.getClass();
        context.getClass();
        this.a = adSize;
        setMinimumHeight(hg4.a(context, adSize.d()));
        setMinimumWidth(hg4.a(context, this.a.g()));
    }

    public final void a(AdSize adSize) {
        adSize.getClass();
        this.a = adSize;
        Context context = getContext();
        context.getClass();
        int iD = adSize.d();
        context.getClass();
        context.getClass();
        context.getResources().getDisplayMetrics().getClass();
        setMinimumHeight((int) Math.ceil(TypedValue.applyDimension(1, iD, r0)));
        Context context2 = getContext();
        context2.getClass();
        int iG = adSize.g();
        context2.getClass();
        context2.getClass();
        context2.getResources().getDisplayMetrics().getClass();
        setMinimumWidth((int) Math.ceil(TypedValue.applyDimension(1, iG, r0)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i5 = ((i3 - i) - measuredWidth) / 2;
        int i6 = ((i4 - i2) - measuredHeight) / 2;
        childAt.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iH;
        int iE;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            Context context = getContext();
            AdSize adSize = this.a;
            context.getClass();
            iH = adSize.h(context);
            iE = this.a.e(context);
        } else {
            measureChild(childAt, i, i2);
            iH = childAt.getMeasuredWidth();
            iE = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(h02.c(iH, getSuggestedMinimumWidth()), i), View.resolveSize(h02.c(iE, getSuggestedMinimumHeight()), i2));
    }
}
