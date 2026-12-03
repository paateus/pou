package ads_mobile_sdk;

import ads_mobile_sdk.dy;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.R;
import defpackage.hg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dy extends FrameLayout {
    public lm0 a;
    public final ImageButton b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dy(Context context, String str, ey eyVar) throws Resources.NotFoundException {
        Drawable drawable;
        super(context);
        context.getClass();
        str.getClass();
        eyVar.getClass();
        this.b = new ImageButton(context);
        Resources resources = context.getResources();
        Drawable drawable2 = null;
        if (!vz0.a(str, "white")) {
            drawable = vz0.a(str, "black") ? resources.getDrawable(R.drawable.a, null) : drawable;
            ImageButton imageButton = this.b;
            if (drawable2 != null) {
                imageButton.setImageResource(android.R.drawable.btn_dialog);
            } else {
                imageButton.setImageDrawable(drawable2);
                this.b.setScaleType(ImageView.ScaleType.CENTER);
            }
            this.b.setBackgroundColor(0);
            this.b.setPadding(hg4.a(context, eyVar.a), hg4.a(context, 0), hg4.a(context, eyVar.b), hg4.a(context, eyVar.c));
            this.b.setContentDescription("Fullscreen ad close button");
            setOnClickListener(new View.OnClickListener() { // from class: wl3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    dy.a(this.a, view);
                }
            });
            this.b.setOnClickListener(new View.OnClickListener() { // from class: xl3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    dy.b(this.a, view);
                }
            });
            addView(this.b, new FrameLayout.LayoutParams(hg4.a(context, eyVar.a + 50 + eyVar.b), hg4.a(context, eyVar.c + 50)));
        }
        drawable = resources.getDrawable(R.drawable.b, null);
        drawable2 = drawable;
        ImageButton imageButton2 = this.b;
        if (drawable2 != null) {
        }
        this.b.setBackgroundColor(0);
        this.b.setPadding(hg4.a(context, eyVar.a), hg4.a(context, 0), hg4.a(context, eyVar.b), hg4.a(context, eyVar.c));
        this.b.setContentDescription("Fullscreen ad close button");
        setOnClickListener(new View.OnClickListener() { // from class: wl3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dy.a(this.a, view);
            }
        });
        this.b.setOnClickListener(new View.OnClickListener() { // from class: xl3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dy.b(this.a, view);
            }
        });
        addView(this.b, new FrameLayout.LayoutParams(hg4.a(context, eyVar.a + 50 + eyVar.b), hg4.a(context, eyVar.c + 50)));
    }

    public static final void a(dy dyVar, View view) {
        dyVar.getClass();
        lm0 lm0Var = dyVar.a;
        if (lm0Var != null) {
            lm0Var.invoke();
        }
    }

    public static final void b(dy dyVar, View view) {
        dyVar.getClass();
        lm0 lm0Var = dyVar.a;
        if (lm0Var != null) {
            lm0Var.invoke();
        }
    }
}
