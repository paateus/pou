package com.samsungapps.plasma;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.animation.RotateAnimation;
import com.samsungapps.plasma.i;

/* loaded from: /content/classes.dex */
public final class i$a {
    public static final Drawable a(Context context) {
        AnimationDrawable animationDrawable = new AnimationDrawable();
        animationDrawable.setOneShot(false);
        Drawable drawableAg = i.d.ag(context);
        new RotateAnimation(0.0f, 30.0f, 0.5f, 0.5f).setRepeatCount(1);
        animationDrawable.addFrame(drawableAg, 70);
        return animationDrawable;
    }
}
