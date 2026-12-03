package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.d;
import androidx.fragment.app.e;
import androidx.fragment.app.h;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class mk0 implements LayoutInflater.Factory2 {
    public final FragmentManager a;

    public mk0(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        e eVarW;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b02.a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(b02.b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(b02.c, -1);
        String string = typedArrayObtainStyledAttributes.getString(b02.d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !d.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentI0 = resourceId != -1 ? this.a.i0(resourceId) : null;
        if (fragmentI0 == null && string != null) {
            fragmentI0 = this.a.j0(string);
        }
        if (fragmentI0 == null && id != -1) {
            fragmentI0 = this.a.i0(id);
        }
        if (fragmentI0 == null) {
            fragmentI0 = this.a.t0().a(context.getClassLoader(), attributeValue);
            fragmentI0.o = true;
            fragmentI0.x = resourceId != 0 ? resourceId : id;
            fragmentI0.y = id;
            fragmentI0.z = string;
            fragmentI0.p = true;
            FragmentManager fragmentManager = this.a;
            fragmentI0.t = fragmentManager;
            fragmentI0.u = fragmentManager.v0();
            fragmentI0.D0(this.a.v0().f(), attributeSet, fragmentI0.b);
            eVarW = this.a.j(fragmentI0);
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentI0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentI0.p) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentI0.p = true;
            FragmentManager fragmentManager2 = this.a;
            fragmentI0.t = fragmentManager2;
            fragmentI0.u = fragmentManager2.v0();
            fragmentI0.D0(this.a.v0().f(), attributeSet, fragmentI0.b);
            eVarW = this.a.w(fragmentI0);
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentI0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        yk0.g(fragmentI0, viewGroup);
        fragmentI0.H = viewGroup;
        eVarW.m();
        eVarW.j();
        View view2 = fragmentI0.I;
        if (view2 == null) {
            ga1.a("Fragment ", attributeValue, " did not create a view.");
            return null;
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentI0.I.getTag() == null) {
            fragmentI0.I.setTag(string);
        }
        fragmentI0.I.addOnAttachStateChangeListener(new a(eVarW));
        return fragmentI0.I;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ e a;

        public a(e eVar) {
            this.a = eVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.a.k();
            this.a.m();
            h.o((ViewGroup) fragmentK.I.getParent(), mk0.this.a).j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
