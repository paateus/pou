package com.samsungapps.plasma;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.samsungapps.plasma.i;
import com.vungle.ads.internal.protos.Sdk;

/* loaded from: /content/classes2.dex */
final class l {

    /* renamed from: com.samsungapps.plasma.l$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[a.values().length];
            b = iArr;
            try {
                iArr[a.Information.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[a.Warning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[a.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            a = iArr2;
            try {
                iArr2[b.Page.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.Popup.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum a {
        None,
        Information,
        Warning
    }

    public enum b {
        Page,
        Popup
    }

    public static final LinearLayout a(Context context, String str, View.OnClickListener onClickListener) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundDrawable(i.d.e(context));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, i.a(context, 48.0f)));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClickable(true);
        linearLayout2.setFocusable(true);
        linearLayout2.setBackgroundDrawable(i.d.al(context));
        linearLayout2.setOnClickListener(onClickListener);
        linearLayout.addView(linearLayout2, -2, -1);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        imageView.setScaleType(scaleType);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setBackgroundDrawable(i.d.d(context));
        int iA = i.a(context, 16.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iA, iA);
        layoutParams.setMargins(i.a(context, 7.0f), 0, 0, 0);
        layoutParams.gravity = 16;
        linearLayout2.addView(imageView, layoutParams);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setBackgroundDrawable(i.d.a(context));
        int iA2 = i.a(context, 32.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iA2, iA2);
        layoutParams2.setMargins(i.a(context, 7.0f), 0, 0, 0);
        layoutParams2.gravity = 16;
        linearLayout2.addView(imageView2, layoutParams2);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setPadding(i.a(context, 8.0f), 0, 0, 0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.gravity = 16;
        linearLayout.addView(linearLayout3, layoutParams3);
        TextView textView = new TextView(context);
        i.e.a(context, textView, Sdk.SDKError.Reason.API_FAILED_STATUS_CODE_VALUE);
        textView.setText(str);
        linearLayout3.addView(textView, new LinearLayout.LayoutParams(-1, -1));
        return linearLayout;
    }

    public static final LinearLayout b(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(i.a(context, 15.0f), i.a(context, 15.0f), i.a(context, 15.0f), i.a(context, 15.0f));
        linearLayout.setPadding(10, 10, 10, 10);
        linearLayout.setGravity(17);
        ProgressBar progressBar = new ProgressBar(context);
        progressBar.setMinimumWidth(i.a(context, 26.0f));
        progressBar.setMinimumHeight(i.a(context, 26.0f));
        linearLayout.addView(progressBar, new ViewGroup.LayoutParams(i.a(context, 26.0f), i.a(context, 26.0f)));
        TextView textView = new TextView(context);
        i.e.a(context, textView, Sdk.SDKError.Reason.INVALID_TEMPLATE_URL_VALUE);
        textView.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(i.a(context, 10.0f), 0, 0, 0);
        linearLayout.addView(textView, layoutParams);
        return linearLayout;
    }

    public static final LinearLayout a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(i.b.e);
        linearLayout.setMinimumWidth(i.a(context, 480.0f));
        linearLayout.setMinimumHeight(i.a(context, 480.0f));
        return linearLayout;
    }

    public static final Dialog a(Context context, b bVar) {
        Dialog dialog;
        if (AnonymousClass1.a[bVar.ordinal()] != 1) {
            dialog = new Dialog(context, R.style.Theme.Dialog);
        } else {
            dialog = k.a(context) ? new Dialog(context, R.style.Theme.Dialog) : new Dialog(context, R.style.Theme.Light.NoTitleBar);
            dialog.getWindow().getAttributes().windowAnimations = R.style.Animation.Translucent;
        }
        dialog.requestWindowFeature(1);
        return dialog;
    }

    public static final LinearLayout a(Context context, String str, a aVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        int iA = i.a(context, 12.0f);
        linearLayout.setPadding(iA, 0, iA, 0);
        linearLayout.setGravity(19);
        linearLayout.setBackgroundDrawable(i.d.f(context));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, i.a(context, 48.0f)));
        ImageView imageView = new ImageView(context);
        int iA2 = i.a(context, 32.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iA2, iA2);
        layoutParams.setMargins(0, 0, i.a(context, 7.0f), 0);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        linearLayout.addView(imageView, layoutParams);
        TextView textView = new TextView(context);
        i.e.a(context, textView, Sdk.SDKError.Reason.INVALID_CTA_URL_VALUE);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(i.a(context, 5.0f), 0, 0, 0);
        linearLayout.addView(textView, layoutParams2);
        int i = AnonymousClass1.b[aVar.ordinal()];
        if (i == 1) {
            textView.setText(c.M);
            imageView.setBackgroundDrawable(i.d.c(context));
            return linearLayout;
        }
        if (i != 2) {
            textView.setText(str);
            imageView.setVisibility(8);
            return linearLayout;
        }
        textView.setText(c.N);
        imageView.setBackgroundDrawable(i.d.b(context));
        return linearLayout;
    }
}
