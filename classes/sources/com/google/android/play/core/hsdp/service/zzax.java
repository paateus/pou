package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.play.core.hsdp.R;
import defpackage.ei;
import defpackage.j80;
import defpackage.m10;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzax {
    public final Activity a;
    public final WindowManager b;
    public View c = null;

    public zzax(Activity activity) {
        this.a = activity;
        this.b = (WindowManager) activity.getSystemService("window");
    }

    public static /* synthetic */ void a(zzax zzaxVar, View view) {
        Log.i("HsdpLoadingPanel", "hideLoading");
        try {
            if (view.getParent() != null) {
                zzaxVar.b.removeView(view);
            }
        } catch (RuntimeException e) {
            Log.e("HsdpLoadingPanel", "Error removing view from WindowManager", e);
        }
        zzaxVar.c = null;
    }

    public final void b() {
        Log.i("HsdpLoadingPanel", "try to hideLoading");
        final View view = this.c;
        if (view == null) {
            return;
        }
        this.a.runOnUiThread(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzau
            @Override // java.lang.Runnable
            public final void run() {
                zzax.a(this.a, view);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        Resources resourcesForApplication;
        int identifier;
        Drawable drawable;
        boolean z;
        int identifier2;
        Log.i("HsdpLoadingPanel", "try to showLoading");
        if (this.c != null) {
            return;
        }
        Log.i("HsdpLoadingPanel", "showLoading");
        Activity activity = this.a;
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.b, (ViewGroup) null);
        if (viewInflate == null) {
            Log.e("HsdpLoadingPanel", "Failed to inflate loading panel layout.");
            return;
        }
        this.c = viewInflate;
        ((HsdpLoadingPanelContainer) viewInflate).setOnConfigurationChangedListener(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzav
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d();
            }
        });
        View viewFindViewById = viewInflate.findViewById(R.id.b);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        try {
            resourcesForApplication = activity.getPackageManager().getResourcesForApplication("com.android.vending");
        } catch (Exception e) {
            Log.e("HsdpLoadingPanel", "Error getting resources for com.android.vending", e);
            resourcesForApplication = null;
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.d);
        if (imageView != null) {
            if (resourcesForApplication != null) {
                try {
                    identifier2 = resourcesForApplication.getIdentifier("product_logo_play_prism_color_24", "drawable", "com.android.vending");
                } catch (RuntimeException e2) {
                    Log.e("HsdpLoadingPanel", "Error loading Play Prism icon from com.android.vending.", e2);
                }
                if (identifier2 != 0) {
                    imageView.setImageDrawable(resourcesForApplication.getDrawable(identifier2, this.a.getTheme()));
                    Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon as drawable from com.android.vending.");
                } else {
                    try {
                        imageView.setImageResource(R.drawable.a);
                        Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon from local resources.");
                    } catch (RuntimeException e3) {
                        Log.e("HsdpLoadingPanel", "Error loading Play Prism icon from local resources.", e3);
                        Log.e("HsdpLoadingPanel", "Failed to load Play Prism icon.");
                        this.c = null;
                        return;
                    }
                }
            }
        }
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.e);
        if (imageButton != null) {
            Activity activity2 = this.a;
            int iC = m10.c(activity2, e() ? R.color.c : R.color.d);
            if (resourcesForApplication != null) {
                try {
                    int identifier3 = resourcesForApplication.getIdentifier(e() ? "grey_500" : "grey_700", "color", "com.android.vending");
                    if (identifier3 != 0) {
                        iC = resourcesForApplication.getColor(identifier3, activity2.getTheme());
                    } else {
                        Log.w("HsdpLoadingPanel", "Could not load grey_500/grey_700 color from com.android.vending, falling back to local resources.");
                    }
                    identifier = resourcesForApplication.getIdentifier("gs_close_rond100_vd_theme_24", "drawable", "com.android.vending");
                } catch (RuntimeException e4) {
                    Log.e("HsdpLoadingPanel", "Error loading dismiss icon from com.android.vending.", e4);
                }
                if (identifier != 0) {
                    drawable = resourcesForApplication.getDrawable(identifier, activity2.getTheme());
                    z = true;
                    if (drawable == null) {
                        drawable = ei.b(this.a, android.R.drawable.ic_menu_close_clear_cancel);
                        z = false;
                    }
                    if (drawable == null) {
                        Log.e("HsdpLoadingPanel", "Failed to load dismiss button.");
                        this.c = null;
                        return;
                    } else {
                        Drawable drawableJ = j80.j(drawable);
                        j80.f(drawableJ, iC);
                        imageButton.setImageDrawable(drawableJ);
                        imageButton.setOnClickListener(new zzaw(this));
                        Log.i("HsdpLoadingPanel", "Successfully loaded and tinted dismiss icon from ".concat(true != z ? "local resources." : "com.android.vending."));
                    }
                } else {
                    Log.w("HsdpLoadingPanel", "Drawable resource 'gs_close_rond100_vd_theme_24' not found in com.android.vending");
                    z = false;
                    drawable = null;
                    if (drawable == null) {
                    }
                    if (drawable == null) {
                    }
                }
            } else {
                z = false;
                drawable = null;
                if (drawable == null) {
                }
                if (drawable == null) {
                }
            }
        }
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.a);
        if (frameLayout == null) {
            Log.e("HsdpLoadingPanel", "content_frame not found in the layout.");
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            Activity activity3 = this.a;
            gradientDrawable.setCornerRadii(new float[]{zza.a(activity3, 28), zza.a(activity3, 28), zza.a(activity3, 28), zza.a(activity3, 28), 0.0f, 0.0f, 0.0f, 0.0f});
            gradientDrawable.setColor(m10.c(activity3, e() ? R.color.a : R.color.b));
            frameLayout.setBackground(gradientDrawable);
            frameLayout.setClipToOutline(true);
        }
        View viewFindViewById2 = viewInflate.findViewById(R.id.c);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        try {
            Activity activity4 = this.a;
            int iB = zza.b(activity4);
            int dimensionPixelSize = activity4.getResources().getDimensionPixelSize(R.dimen.a);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2, 40, -3);
            layoutParams.height = Math.min(activity4.getResources().getDimensionPixelSize(R.dimen.a), (int) (zza.b(activity4) * 0.6f));
            if (activity4.getResources().getConfiguration().screenWidthDp > 640) {
                layoutParams.width = zza.a(activity4, 640);
            }
            layoutParams.gravity = 81;
            Log.i("HsdpLoadingPanel", "screenHeight: " + iB + ", loadingUiHeight: " + dimensionPixelSize + ", wmParams.y: " + layoutParams.y);
            this.b.addView(viewInflate, layoutParams);
            Log.i("HsdpLoadingPanel", "Successfully added view to WindowManager. loadingView size: " + viewInflate.getWidth() + "x" + viewInflate.getHeight());
            FrameLayout frameLayout2 = (FrameLayout) viewInflate.findViewById(R.id.a);
            if (frameLayout2 != null) {
                Log.i("HsdpLoadingPanel", "contentFrame size: " + frameLayout2.getWidth() + "x" + frameLayout2.getHeight());
            }
        } catch (RuntimeException e5) {
            Log.e("HsdpLoadingPanel", "Error adding view to WindowManager", e5);
            this.c = null;
        }
    }

    public final void d() {
        View view = this.c;
        if (view == null) {
            return;
        }
        if (this.a.isInPictureInPictureMode()) {
            b();
            return;
        }
        try {
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
            if (layoutParams != null) {
                Activity activity = this.a;
                layoutParams.height = Math.min(activity.getResources().getDimensionPixelSize(R.dimen.a), (int) (zza.b(activity) * 0.6f));
                if (activity.getResources().getConfiguration().screenWidthDp > 640) {
                    layoutParams.width = zza.a(activity, 640);
                } else {
                    layoutParams.width = -1;
                }
                this.b.updateViewLayout(view, layoutParams);
                Log.i("HsdpLoadingPanel", "updateLoadingView: updated window size.");
            }
        } catch (RuntimeException e) {
            Log.e("HsdpLoadingPanel", "updateLoadingView: error updating window size.", e);
        }
    }

    public final boolean e() {
        return (this.a.getResources().getConfiguration().uiMode & 48) == 32;
    }
}
