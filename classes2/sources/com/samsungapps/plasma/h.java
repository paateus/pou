package com.samsungapps.plasma;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.samsungapps.plasma.i;
import com.vungle.ads.internal.protos.Sdk;

/* loaded from: /content/classes2.dex */
final class h extends LinearLayout {
    private Button a;
    private Button b;

    public h(Context context, boolean z) {
        super(context);
        a(context, z);
    }

    private void a(Context context, boolean z) {
        int iA = i.a(context, 3.0f);
        int iA2 = i.a(context, 1.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, i.a(context, 43.0f), 1.0f);
        setBackgroundColor(i.b.i);
        setPadding(iA, iA2, iA, iA2);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        if (!k.b(context)) {
            if (z) {
                b(context, layoutParams);
                c(context, layoutParams);
            }
            a(context, layoutParams);
            return;
        }
        a(context, layoutParams);
        if (z) {
            c(context, layoutParams);
            b(context, layoutParams);
        }
    }

    private void b(Context context, LinearLayout.LayoutParams layoutParams) {
        Button button = new Button(context);
        this.b = button;
        i.e.a(context, button, Sdk.SDKError.Reason.AD_CONSUMED_VALUE);
        this.b.setText(c.d);
        addView(this.b, layoutParams);
    }

    private void c(Context context, LinearLayout.LayoutParams layoutParams) {
        addView(new View(context), new LinearLayout.LayoutParams(0, i.a(context, 1.0f)));
    }

    public h(Context context) {
        this(context, true);
    }

    public void b(View.OnClickListener onClickListener) {
        Button button = this.b;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    public void b(CharSequence charSequence) {
        Button button = this.b;
        if (button != null) {
            button.setText(charSequence);
        }
    }

    public void b(boolean z) {
        Button button = this.b;
        if (button != null) {
            button.setEnabled(z);
        }
    }

    private void a(Context context, LinearLayout.LayoutParams layoutParams) {
        Button button = new Button(context);
        this.a = button;
        i.e.a(context, button, Sdk.SDKError.Reason.AD_CONSUMED_VALUE);
        this.a.setText(c.c);
        addView(this.a, layoutParams);
    }

    public void a(View.OnClickListener onClickListener) {
        Button button = this.a;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    public void a(CharSequence charSequence) {
        Button button = this.a;
        if (button != null) {
            button.setText(charSequence);
        }
    }

    public void a(boolean z) {
        Button button = this.a;
        if (button != null) {
            button.setEnabled(z);
        }
    }
}
