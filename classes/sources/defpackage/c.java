package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class c extends ViewGroup {
    public final a a;
    public final Context b;
    public ActionMenuView c;
    public androidx.appcompat.widget.a d;
    public int e;
    public w33 f;
    public boolean g;
    public boolean h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements y33 {
        public boolean a = false;
        public int b;

        public a() {
        }

        @Override // defpackage.y33
        public void a(View view) {
            this.a = true;
        }

        @Override // defpackage.y33
        public void b(View view) {
            if (this.a) {
                return;
            }
            c cVar = c.this;
            cVar.f = null;
            c.super.setVisibility(this.b);
        }

        @Override // defpackage.y33
        public void c(View view) {
            c.super.setVisibility(0);
            this.a = false;
        }

        public a d(w33 w33Var, int i) {
            c.this.f = w33Var;
            this.b = i;
            return this;
        }
    }

    public c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(cz1.a, typedValue, true) || typedValue.resourceId == 0) {
            this.b = context;
        } else {
            this.b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public static int d(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    public int c(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    public int e(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public w33 f(int i, long j) {
        w33 w33Var = this.f;
        if (w33Var != null) {
            w33Var.c();
        }
        if (i != 0) {
            w33 w33VarB = j33.c(this).b(0.0f);
            w33VarB.e(j);
            w33VarB.g(this.a.d(w33VarB, i));
            return w33VarB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        w33 w33VarB2 = j33.c(this).b(1.0f);
        w33VarB2.e(j);
        w33VarB2.g(this.a.d(w33VarB2, i));
        return w33VarB2;
    }

    public int getAnimatedVisibility() {
        return this.f != null ? this.a.b : getVisibility();
    }

    public int getContentHeight() {
        return this.e;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, c02.a, cz1.c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(c02.j, 0));
        typedArrayObtainStyledAttributes.recycle();
        androidx.appcompat.widget.a aVar = this.d;
        if (aVar != null) {
            aVar.G(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.h = false;
        }
        if (!this.h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.g = false;
        }
        if (!this.g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.g = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            w33 w33Var = this.f;
            if (w33Var != null) {
                w33Var.c();
            }
            super.setVisibility(i);
        }
    }
}
