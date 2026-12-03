package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.vungle.ads.internal.n1;
import com.vungle.ads.nativead.NativeVideoListener;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class e extends RelativeLayout {
    public final n1 a;
    public ImageView b;
    public NativeVideoListener c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, n1 n1Var) {
        super(context);
        context.getClass();
        n1Var.getClass();
        this.a = n1Var;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        imageView.setLayoutParams(layoutParams);
        imageView.setAdjustViewBounds(true);
        addView(imageView);
    }

    public void a() {
        removeAllViews();
        try {
            l32.a aVar = l32.b;
            ImageView imageView = this.b;
            Drawable drawable = imageView != null ? imageView.getDrawable() : null;
            if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
        }
    }

    public final ImageView getImageView$vungle_ads_release() {
        return this.b;
    }

    public final n1 getInternal() {
        return this.a;
    }

    public final NativeVideoListener getNativeVideoListener() {
        return this.c;
    }

    public final void setImageView$vungle_ads_release(ImageView imageView) {
        this.b = imageView;
    }

    public final void setNativeVideoListener(NativeVideoListener nativeVideoListener) {
        this.c = nativeVideoListener;
    }

    public void a(Context context) {
        context.getClass();
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.a.c(this.b);
        requestLayout();
    }
}
