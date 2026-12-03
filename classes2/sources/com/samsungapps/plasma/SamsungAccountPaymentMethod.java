package com.samsungapps.plasma;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.samsungapps.plasma.i;
import com.vungle.ads.internal.protos.Sdk;

/* loaded from: /content/classes2.dex */
abstract class SamsungAccountPaymentMethod extends g {
    protected static final int R = 9211;
    protected static final int S = 9212;
    protected Dialog m = null;
    protected String n = null;
    protected String Q = null;

    private boolean x() throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = this.p.getPackageManager().getPackageInfo("com.osp.app.signin", 0);
            if (packageInfo != null) {
                if (packageInfo.versionCode >= 12001) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            a.a(e);
            return false;
        }
    }

    @Override // com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i, int i2, int i3, String str) {
        if (i3 == 9211 || i3 == S) {
            this.o.a(i3, c.p, (DialogInterface.OnDismissListener) null).show();
        } else {
            super.a(i, i2, i3, str);
        }
    }

    public abstract void a(String str, String str2);

    @Override // com.samsungapps.plasma.g
    public String a_() {
        return c.o;
    }

    public abstract View b();

    @Override // com.samsungapps.plasma.g
    public boolean b_() {
        return true;
    }

    public void c() {
        Dialog dialog = this.m;
        if (dialog != null) {
            dialog.cancel();
            return;
        }
        d dVar = this.o;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // com.samsungapps.plasma.g
    public View e() {
        int iA = i.a(this.p, 6.0f);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, 0, iA);
        LinearLayout linearLayoutA = l.a(this.p);
        linearLayoutA.addView(l.a(this.p, a_(), new View.OnClickListener() { // from class: com.samsungapps.plasma.SamsungAccountPaymentMethod.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d dVar = SamsungAccountPaymentMethod.this.o;
                if (dVar != null) {
                    dVar.a();
                }
            }
        }));
        ScrollView scrollView = new ScrollView(this.p);
        linearLayoutA.addView(scrollView, new LinearLayout.LayoutParams(-1, -1, 1.0f));
        LinearLayout linearLayout = new LinearLayout(this.p);
        linearLayout.setOrientation(1);
        int iA2 = i.a(this.p, 7.0f);
        linearLayout.setPadding(iA2, iA2, iA2, iA2);
        scrollView.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(this.p);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout.addView(linearLayout2, layoutParams);
        TextView textView = new TextView(this.p);
        i.e.a(this.p, textView, 107);
        String str = c.Q;
        textView.setText(str);
        linearLayout2.addView(textView, layoutParams);
        final EditText editText = new EditText(this.p);
        i.e.a(this.p, editText, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText.setHint(str);
        editText.setInputType(33);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        linearLayout2.addView(editText, layoutParams2);
        LinearLayout linearLayout3 = new LinearLayout(this.p);
        linearLayout3.setOrientation(1);
        linearLayout3.setGravity(17);
        linearLayout.addView(linearLayout3, layoutParams);
        TextView textView2 = new TextView(this.p);
        i.e.a(this.p, textView2, 107);
        String str2 = c.R;
        textView2.setText(str2);
        linearLayout3.addView(textView2, layoutParams);
        final EditText editText2 = new EditText(this.p);
        i.e.a(this.p, editText2, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText2.setHint(str2);
        editText2.setInputType(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
        editText2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        linearLayout3.addView(editText2, layoutParams2);
        final h hVar = new h(this.p, true);
        hVar.a(false);
        hVar.a(new View.OnClickListener() { // from class: com.samsungapps.plasma.SamsungAccountPaymentMethod.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SamsungAccountPaymentMethod.this.n = editText.getText().toString();
                SamsungAccountPaymentMethod.this.Q = editText2.getText().toString();
                SamsungAccountPaymentMethod samsungAccountPaymentMethod = SamsungAccountPaymentMethod.this;
                samsungAccountPaymentMethod.a(samsungAccountPaymentMethod.n, samsungAccountPaymentMethod.Q);
            }
        });
        hVar.b(new View.OnClickListener() { // from class: com.samsungapps.plasma.SamsungAccountPaymentMethod.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d dVar = SamsungAccountPaymentMethod.this.o;
                if (dVar != null) {
                    dVar.a();
                }
            }
        });
        linearLayoutA.addView(hVar);
        TextWatcher textWatcher = new TextWatcher() { // from class: com.samsungapps.plasma.SamsungAccountPaymentMethod.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                hVar.a(editText.length() > 0 && editText2.length() > 0);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        };
        editText.addTextChangedListener(textWatcher);
        editText2.addTextChangedListener(textWatcher);
        String strW = w();
        if (!TextUtils.isEmpty(strW)) {
            editText.setText(strW);
            editText2.requestFocusFromTouch();
            editText.setEnabled(false);
        }
        return linearLayoutA;
    }

    public void f() {
        Dialog dialogA = this.o.a(b());
        this.m = dialogA;
        dialogA.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.samsungapps.plasma.SamsungAccountPaymentMethod.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                Dialog dialog = SamsungAccountPaymentMethod.this.m;
                if (dialog != null) {
                    dialog.dismiss();
                }
                d dVar = SamsungAccountPaymentMethod.this.o;
                if (dVar != null) {
                    dVar.a();
                }
            }
        });
        this.m.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.samsungapps.plasma.SamsungAccountPaymentMethod.6
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                SamsungAccountPaymentMethod.this.m = null;
            }
        });
        this.m.show();
    }

    public String w() {
        try {
            if (x()) {
                Account[] accountsByType = AccountManager.get(this.p).getAccountsByType("com.osp.app.signin");
                if (accountsByType.length > 0) {
                    return accountsByType[0].name;
                }
            }
            return null;
        } catch (Exception e) {
            a.a(e);
            return null;
        }
    }
}
