package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import defpackage.bi;
import defpackage.dh;
import defpackage.gv2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class AppCompatImageView extends ImageView {
    public final dh a;
    public final bi b;
    public boolean c;

    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = false;
        gv2.a(this, getContext());
        dh dhVar = new dh(this);
        this.a = dhVar;
        dhVar.e(attributeSet, i);
        bi biVar = new bi(this);
        this.b = biVar;
        biVar.g(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.b();
        }
        bi biVar = this.b;
        if (biVar != null) {
            biVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        dh dhVar = this.a;
        if (dhVar != null) {
            return dhVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        dh dhVar = this.a;
        if (dhVar != null) {
            return dhVar.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        bi biVar = this.b;
        if (biVar != null) {
            return biVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        bi biVar = this.b;
        if (biVar != null) {
            return biVar.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.b.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        bi biVar = this.b;
        if (biVar != null) {
            biVar.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        bi biVar = this.b;
        if (biVar != null && drawable != null && !this.c) {
            biVar.h(drawable);
        }
        super.setImageDrawable(drawable);
        bi biVar2 = this.b;
        if (biVar2 != null) {
            biVar2.c();
            if (this.c) {
                return;
            }
            this.b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        bi biVar = this.b;
        if (biVar != null) {
            biVar.i(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        bi biVar = this.b;
        if (biVar != null) {
            biVar.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        bi biVar = this.b;
        if (biVar != null) {
            biVar.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        bi biVar = this.b;
        if (biVar != null) {
            biVar.k(mode);
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context) {
        this(context, null);
    }
}
