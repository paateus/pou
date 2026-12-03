package com.samsungapps.plasma;

import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.samsungapps.plasma.i;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.StringTokenizer;

/* loaded from: /content/classes2.dex */
final class CyberCashPaymentMethod extends g {
    protected static final String b = ";";
    protected static final int c = 6006;
    protected static final int d = 9216;
    protected ArrayAdapter<CyberCashType> a = null;
    private CyberCashType e = null;
    private String f = null;
    private String g = null;

    public class CyberCashType {
        protected String a = null;
        protected String b = null;
        protected String c = null;

        public CyberCashType() {
        }

        public String getProviderName() {
            return this.a;
        }

        public String getProviderType() {
            return this.b;
        }

        public String getTermsUrl() {
            return this.c;
        }

        public void setProviderName(String str) {
            this.a = str;
        }

        public void setProviderType(String str) {
            this.b = str;
        }

        public void setTermsUrl(String str) {
            this.c = str;
        }

        public String toString() {
            return getProviderName();
        }
    }

    public CyberCashPaymentMethod() {
        this.I = c;
    }

    public boolean a(int i, String str, String str2, String str3, double d2, String str4, String str5) {
        b bVarE = this.o.e();
        v();
        o oVar = new o();
        oVar.a(true);
        oVar.b(c);
        oVar.a("appItemPurchaseCyberCash");
        HashMap<String, String> map = new HashMap<>();
        map.put("itemID", str);
        map.put("itemGroupID", this.E);
        map.put("imei", bVarE.a());
        map.put("itemPrice", String.valueOf(d2));
        map.put("paymentTypeId", str4);
        map.put("Company", str5);
        map.put("loginID", str2);
        map.put("password", str3);
        map.put("transID", this.H);
        map.put("resultCode", String.valueOf(this.o.b()));
        oVar.a(map);
        return this.o.a(i, oVar, (j) this, false);
    }

    @Override // com.samsungapps.plasma.g
    public String a_() {
        return c.i;
    }

    @Override // com.samsungapps.plasma.g
    public boolean b_() {
        return true;
    }

    @Override // com.samsungapps.plasma.g
    public boolean d() {
        return a(this.B, this.C, this.f, this.g, this.t, this.e.getProviderType(), this.e.getProviderName());
    }

    @Override // com.samsungapps.plasma.g
    public View e() {
        int iA = i.a(this.p, 6.0f);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, 0, iA);
        LinearLayout linearLayoutA = l.a(this.p);
        linearLayoutA.addView(l.a(this.p, a_(), new View.OnClickListener() { // from class: com.samsungapps.plasma.CyberCashPaymentMethod.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d dVar = CyberCashPaymentMethod.this.o;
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
        TextView textView = new TextView(this.p);
        i.e.a(this.p, textView, 107);
        String str = c.Y;
        textView.setText(str);
        linearLayout.addView(textView, layoutParams);
        final Spinner spinner = new Spinner(this.p);
        i.e.a(this.p, spinner, 901);
        spinner.setPrompt(str);
        ArrayAdapter<CyberCashType> arrayAdapterA = i.a(this.p);
        spinner.setAdapter((SpinnerAdapter) arrayAdapterA);
        linearLayout.addView(spinner, layoutParams2);
        this.a = arrayAdapterA;
        StringTokenizer stringTokenizer = new StringTokenizer(this.A, b);
        while (stringTokenizer.hasMoreTokens()) {
            CyberCashType cyberCashType = new CyberCashType();
            StringTokenizer stringTokenizer2 = new StringTokenizer(stringTokenizer.nextToken(), "@");
            if (stringTokenizer2.hasMoreTokens()) {
                cyberCashType.setProviderName(stringTokenizer2.nextToken());
            }
            if (stringTokenizer2.hasMoreTokens()) {
                cyberCashType.setProviderType(stringTokenizer2.nextToken());
            }
            if (stringTokenizer2.hasMoreTokens()) {
                cyberCashType.setTermsUrl(stringTokenizer2.nextToken());
            }
            this.a.add(cyberCashType);
        }
        TextView textView2 = new TextView(this.p);
        i.e.a(this.p, textView2, 107);
        String str2 = c.P;
        textView2.setText(str2);
        linearLayout.addView(textView2, layoutParams);
        final EditText editText = new EditText(this.p);
        i.e.a(this.p, editText, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText.setHint(str2);
        editText.setInputType(33);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        linearLayout.addView(editText, layoutParams2);
        TextView textView3 = new TextView(this.p);
        i.e.a(this.p, textView3, 107);
        String str3 = c.R;
        textView3.setText(str3);
        linearLayout.addView(textView3, layoutParams);
        final EditText editText2 = new EditText(this.p);
        i.e.a(this.p, editText2, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText2.setHint(str3);
        editText2.setInputType(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
        editText2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        linearLayout.addView(editText2, layoutParams2);
        final h hVar = new h(this.p, true);
        hVar.a(c.f);
        hVar.a(false);
        hVar.a(new View.OnClickListener() { // from class: com.samsungapps.plasma.CyberCashPaymentMethod.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CyberCashType cyberCashType2 = (CyberCashType) spinner.getSelectedItem();
                CyberCashPaymentMethod.this.f = editText.getText().toString();
                CyberCashPaymentMethod.this.g = editText2.getText().toString();
                CyberCashPaymentMethod.this.e = cyberCashType2;
                CyberCashPaymentMethod.this.u();
            }
        });
        hVar.b(new View.OnClickListener() { // from class: com.samsungapps.plasma.CyberCashPaymentMethod.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d dVar = CyberCashPaymentMethod.this.o;
                if (dVar != null) {
                    dVar.a();
                }
            }
        });
        linearLayoutA.addView(hVar);
        TextWatcher textWatcher = new TextWatcher() { // from class: com.samsungapps.plasma.CyberCashPaymentMethod.4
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
        return linearLayoutA;
    }

    @Override // com.samsungapps.plasma.g
    public String a() {
        return c.i;
    }

    @Override // com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i, int i2, int i3, String str) {
        if (i3 != d) {
            super.a(i, i2, i3, str);
        } else {
            this.o.a(i3, c.w, (DialogInterface.OnDismissListener) null).show();
        }
    }

    @Override // com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i, p pVar) {
        if (pVar == null) {
            return;
        }
        if (pVar.c() != c) {
            super.a(i, pVar);
        } else {
            this.o.b(i, pVar);
        }
    }
}
