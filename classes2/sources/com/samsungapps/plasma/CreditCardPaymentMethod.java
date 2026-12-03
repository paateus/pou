package com.samsungapps.plasma;

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.samsungapps.plasma.i;
import com.samsungapps.plasma.l;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

/* loaded from: /content/classes2.dex */
final class CreditCardPaymentMethod extends SamsungAccountPaymentMethod {
    protected static final int c = 26225;
    protected static final int d = 26226;
    protected static final int e = 2230;
    protected static final int f = 6001;
    protected static final int g = 6014;
    protected static final int h = 9112;
    protected static final int i = 9113;
    protected static final int j = 9204;
    protected static final int k = 9205;
    protected static final int l = 9210;
    protected ArrayAdapter<CreditCardType> a = null;
    protected Dialog b = null;
    private String T = null;
    private String U = null;
    private String V = null;

    public class CreditCardType {
        protected String a = null;
        protected String b = null;

        public CreditCardType() {
        }

        public String getCardName() {
            return this.a;
        }

        public String getCardType() {
            return this.b;
        }

        public void setCardName(String str) {
            this.a = str;
        }

        public void setCardType(String str) {
            this.b = str;
        }

        public String toString() {
            return getCardName();
        }
    }

    public CreditCardPaymentMethod() {
        this.I = f;
    }

    @Override // com.samsungapps.plasma.SamsungAccountPaymentMethod
    public void a(final String str, final String str2) {
        if (!this.z.equals("UKR")) {
            this.T = str;
            this.U = str2;
            this.V = null;
            u();
            return;
        }
        LinearLayout linearLayout = new LinearLayout(this.p);
        linearLayout.setOrientation(1);
        linearLayout.setMinimumWidth(i.a(this.p, 300.0f));
        linearLayout.setBackgroundDrawable(i.d.g(this.p));
        linearLayout.addView(l.a(this.p, c.V, l.a.None));
        ScrollView scrollView = new ScrollView(this.p);
        scrollView.setVerticalFadingEdgeEnabled(true);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, -2, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(this.p);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundDrawable(i.d.h(this.p));
        scrollView.addView(linearLayout2, -1, -2);
        final EditText editText = new EditText(this.p);
        i.e.a(this.p, editText, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText.setHint(c.t);
        editText.setInputType(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
        editText.setKeyListener(new DigitsKeyListener(true, true));
        linearLayout2.addView(editText, -1, -2);
        final h hVar = new h(this.p, true);
        hVar.a(false);
        hVar.a(new View.OnClickListener() { // from class: com.samsungapps.plasma.CreditCardPaymentMethod.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Dialog dialog = CreditCardPaymentMethod.this.b;
                if (dialog != null) {
                    dialog.dismiss();
                    CreditCardPaymentMethod.this.b = null;
                }
                String string = editText.getText().toString();
                CreditCardPaymentMethod.this.T = str;
                CreditCardPaymentMethod.this.U = str2;
                CreditCardPaymentMethod.this.V = string;
                CreditCardPaymentMethod.this.u();
            }
        });
        hVar.b(new View.OnClickListener() { // from class: com.samsungapps.plasma.CreditCardPaymentMethod.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Dialog dialog = CreditCardPaymentMethod.this.b;
                if (dialog != null) {
                    dialog.dismiss();
                    CreditCardPaymentMethod.this.b = null;
                }
            }
        });
        linearLayout.addView(hVar);
        editText.addTextChangedListener(new TextWatcher() { // from class: com.samsungapps.plasma.CreditCardPaymentMethod.7
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                hVar.a(editText.length() > 0);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }
        });
        Dialog dialogA = this.o.a(linearLayout, l.b.Popup);
        this.b = dialogA;
        dialogA.show();
    }

    @Override // com.samsungapps.plasma.SamsungAccountPaymentMethod
    public View b() {
        int iA = i.a(this.p, 6.0f);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(0, 0, 0, iA);
        LinearLayout linearLayoutA = l.a(this.p);
        linearLayoutA.addView(l.a(this.p, c.k, new View.OnClickListener() { // from class: com.samsungapps.plasma.CreditCardPaymentMethod.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CreditCardPaymentMethod.this.c();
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
        String str = c.T;
        textView.setText(str);
        linearLayout.addView(textView, layoutParams);
        final Spinner spinner = new Spinner(this.p);
        i.e.a(this.p, spinner, 901);
        spinner.setPrompt(str);
        ArrayAdapter<CreditCardType> arrayAdapterA = i.a(this.p);
        TextView textView2 = new TextView(this.p);
        textView2.setText(c.L);
        textView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        textView2.setGravity(19);
        textView2.setPadding(10, 10, 10, 10);
        textView2.setTextSize(15.0f);
        linearLayout.addView(textView2, layoutParams);
        spinner.setEmptyView(textView2);
        spinner.setAdapter((SpinnerAdapter) arrayAdapterA);
        this.a = arrayAdapterA;
        linearLayout.addView(spinner, layoutParams3);
        TextView textView3 = new TextView(this.p);
        i.e.a(this.p, textView3, 107);
        String str2 = c.U;
        textView3.setText(str2);
        linearLayout.addView(textView3, layoutParams);
        final EditText editText = new EditText(this.p);
        i.e.a(this.p, editText, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText.setInputType(2);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(16)});
        editText.setHint(str2);
        linearLayout.addView(editText, layoutParams3);
        TextView textView4 = new TextView(this.p);
        i.e.a(this.p, textView4, 107);
        String str3 = c.V;
        textView4.setText(str3);
        linearLayout.addView(textView4, layoutParams);
        final EditText editText2 = new EditText(this.p);
        i.e.a(this.p, editText2, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText2.setInputType(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
        editText2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        editText2.setHint(str3);
        editText2.setKeyListener(new DigitsKeyListener(true, true));
        linearLayout.addView(editText2, layoutParams3);
        editText2.setNextFocusDownId(c);
        TextView textView5 = new TextView(this.p);
        i.e.a(this.p, textView5, 107);
        textView5.setText(c.W);
        linearLayout.addView(textView5, layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(this.p);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, layoutParams3);
        final Spinner spinner2 = new Spinner(this.p);
        i.e.a(this.p, spinner2, 901);
        spinner2.setPrompt(c.X + " (MM)");
        linearLayout2.addView(spinner2, layoutParams2);
        spinner2.setId(c);
        spinner2.setNextFocusDownId(d);
        final Spinner spinner3 = new Spinner(this.p);
        i.e.a(this.p, spinner3, 901);
        spinner3.setPrompt(c.m + " (YYYY)");
        linearLayout2.addView(spinner3, layoutParams2);
        spinner3.setId(d);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 1; i2 <= 12; i2++) {
            arrayList.add(String.valueOf(i2));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 2000; i3 <= 2100; i3++) {
            arrayList2.add(String.valueOf(i3));
        }
        spinner2.setAdapter((SpinnerAdapter) i.a(this.p, arrayList));
        spinner3.setAdapter((SpinnerAdapter) i.a(this.p, arrayList2));
        Calendar calendar = Calendar.getInstance();
        int i4 = calendar.get(2);
        int i5 = calendar.get(1);
        spinner2.setSelection(i4);
        spinner3.setSelection(i5 - 2000);
        final h hVar = new h(this.p, true);
        hVar.a(c.e);
        hVar.a(false);
        hVar.a(new View.OnClickListener() { // from class: com.samsungapps.plasma.CreditCardPaymentMethod.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CreditCardType creditCardType = (CreditCardType) spinner.getSelectedItem();
                String string = editText.getText().toString();
                String string2 = editText2.getText().toString();
                String string3 = spinner2.getSelectedItem().toString();
                String string4 = spinner3.getSelectedItem().toString();
                CreditCardPaymentMethod creditCardPaymentMethod = CreditCardPaymentMethod.this;
                creditCardPaymentMethod.a(creditCardPaymentMethod.B, creditCardPaymentMethod.n, creditCardPaymentMethod.Q, creditCardType.getCardType(), string, string3, string4, string2);
            }
        });
        hVar.b(new View.OnClickListener() { // from class: com.samsungapps.plasma.CreditCardPaymentMethod.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CreditCardPaymentMethod.this.c();
            }
        });
        linearLayoutA.addView(hVar);
        TextWatcher textWatcher = new TextWatcher() { // from class: com.samsungapps.plasma.CreditCardPaymentMethod.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                hVar.a(editText.length() > 0 && editText2.length() > 0);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            }
        };
        editText.addTextChangedListener(textWatcher);
        editText2.addTextChangedListener(textWatcher);
        return linearLayoutA;
    }

    @Override // com.samsungapps.plasma.SamsungAccountPaymentMethod
    public void c() {
        Dialog dialog = this.b;
        if (dialog != null) {
            dialog.dismiss();
            this.b = null;
        }
        this.T = null;
        this.U = null;
        this.V = null;
        super.c();
    }

    @Override // com.samsungapps.plasma.g
    public boolean d() {
        return a(this.B, this.C, this.T, this.U, this.V);
    }

    @Override // com.samsungapps.plasma.SamsungAccountPaymentMethod, com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i2, int i3, int i4, String str) {
        if (i4 == h) {
            this.o.a(i4, c.u, (DialogInterface.OnDismissListener) null).show();
            return;
        }
        if (i4 == i) {
            this.o.a(i4, c.v, (DialogInterface.OnDismissListener) null).show();
            return;
        }
        if (i4 == j || i4 == 9205 || i4 == l) {
            a(i2);
            f();
        } else if (i4 < 5000 || i4 >= 6000) {
            super.a(i2, i3, i4, str);
        } else {
            this.o.a(i4, c.y, (DialogInterface.OnDismissListener) null).show();
        }
    }

    @Override // com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i2, p pVar) {
        if (pVar == null) {
            return;
        }
        ArrayList<HashMap<String, String>> arrayListD = pVar.d();
        int iC = pVar.c();
        if (iC != e) {
            if (iC == f) {
                this.o.b(i2, pVar);
                return;
            } else if (iC != g) {
                super.a(i2, pVar);
                return;
            } else {
                Toast.makeText(this.p, c.x, 1).show();
                c();
                return;
            }
        }
        ArrayAdapter<CreditCardType> arrayAdapter = this.a;
        if (arrayAdapter != null) {
            arrayAdapter.clear();
            if (arrayListD != null) {
                for (int i3 = 0; i3 < arrayListD.size(); i3++) {
                    HashMap<String, String> map = arrayListD.get(i3);
                    if (map != null) {
                        CreditCardType creditCardType = new CreditCardType();
                        creditCardType.setCardName(map.get("cardCompany"));
                        creditCardType.setCardType(map.get("cardCompanyCode"));
                        this.a.add(creditCardType);
                    }
                }
            }
        }
    }

    @Override // com.samsungapps.plasma.g
    public String a() {
        return c.S;
    }

    public boolean a(int i2) {
        o oVar = new o();
        oVar.b(e);
        oVar.a("searchCard");
        return this.o.a(i2, oVar, (j) this, true);
    }

    public boolean a(int i2, String str, String str2, String str3, String str4) {
        b bVarE = this.o.e();
        v();
        o oVar = new o();
        oVar.a(true);
        oVar.b(f);
        oVar.a("easybuyPurchaseItem");
        HashMap<String, String> map = new HashMap<>();
        map.put("itemID", str);
        map.put("guid", this.E);
        map.put("imei", bVarE.a());
        map.put("loginID", str2);
        map.put("password", str3);
        map.put("transID", this.H);
        map.put("resultCode", String.valueOf(this.o.b()));
        if (str4 != null && str4.length() > 0) {
            map.put("cvs", str4);
        }
        oVar.a(map);
        return this.o.a(i2, oVar, (j) this, false);
    }

    public boolean a(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        o oVar = new o();
        oVar.a(true);
        oVar.b(g);
        oVar.a("registerCreditCardWithLoginInformation");
        HashMap<String, String> map = new HashMap<>();
        map.put("emailID", str);
        map.put("password", str2);
        map.put("cardType", str3);
        map.put("cardNum", str4);
        map.put("expirationYear", str6);
        map.put("expirationMonth", str5);
        map.put("cvs", str7);
        oVar.a(map);
        return this.o.a(i2, oVar, (j) this, false);
    }
}
