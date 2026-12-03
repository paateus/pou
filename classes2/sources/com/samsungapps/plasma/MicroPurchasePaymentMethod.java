package com.samsungapps.plasma;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.samsungapps.plasma.i;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;

@Deprecated
/* loaded from: /content/classes2.dex */
final class MicroPurchasePaymentMethod extends g {
    protected static final String a = "+82";
    protected static final String b = "SKT";
    protected static final String c = "LGT";
    protected static final String d = "KT";
    protected static final int e = 26209;
    protected static final int f = 26210;
    protected static final int g = 6012;
    protected static final int h = 6013;
    protected static final int i = 5800;
    protected static final int j = 5801;
    protected static final int k = 5802;
    protected static final int l = 5803;
    protected static final int m = 5804;
    protected static final int n = 5805;
    private String Q = null;
    private String R = null;
    private String S = null;
    private String T = null;
    private boolean U = false;
    private boolean V = false;

    public MicroPurchasePaymentMethod() {
        this.I = g;
    }

    public boolean a(int i2, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        String str6;
        String str7;
        int i3;
        String str8 = z2 ? "U" : "K";
        if (z) {
            i3 = g;
            str6 = "microPurchase";
            str7 = str8;
        } else {
            str6 = "microPurchaseAuthCode";
            str7 = "A";
            i3 = h;
        }
        b bVarE = this.o.e();
        v();
        o oVar = new o();
        oVar.a(true);
        oVar.b(i3);
        oVar.a(str6);
        HashMap<String, String> map = new HashMap<>();
        map.put("itemID", str);
        map.put("itemGroupID", this.E);
        map.put("imei", bVarE.a());
        map.put("mcc", String.valueOf(bVarE.b()));
        map.put("mnc", String.valueOf(bVarE.c()));
        map.put("authNID", str4);
        map.put("authPNum", str3);
        map.put("usimCD", str8);
        map.put("agreeCD", "01");
        map.put("carrier", str2);
        map.put("typeCD", str7);
        map.put("otp", str5);
        map.put("udid", bVarE.a());
        map.put("transID", this.H);
        map.put("mode", String.valueOf(this.o.b()));
        oVar.a(map);
        return this.o.a(i2, oVar, (j) this, false);
    }

    @Override // com.samsungapps.plasma.g
    public String a_() {
        return c.l;
    }

    @Override // com.samsungapps.plasma.g
    public boolean b_() {
        return true;
    }

    @Override // com.samsungapps.plasma.g
    public boolean d() {
        return a(this.B, this.C, this.Q, this.R, this.S, this.T, this.U, this.V);
    }

    @Override // com.samsungapps.plasma.g
    public View e() {
        String str;
        final String str2;
        final String strG;
        int iA = i.a(this.p, 6.0f);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, 0, iA);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        LinearLayout linearLayoutA = l.a(this.p);
        linearLayoutA.addView(l.a(this.p, a_(), new View.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d dVar = MicroPurchasePaymentMethod.this.o;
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
        i.e.a(this.p, textView, Sdk.SDKError.Reason.TEMPLATE_UNZIP_ERROR_VALUE);
        textView.setText(c.aa);
        linearLayout.addView(textView, layoutParams2);
        TextView textView2 = new TextView(this.p);
        String str3 = c.ab;
        textView2.setText(str3);
        i.e.a(this.p, textView2, 107);
        linearLayout.addView(textView2, layoutParams);
        FrameLayout frameLayout = new FrameLayout(this.p);
        linearLayout.addView(frameLayout, layoutParams2);
        final LinearLayout linearLayout2 = new LinearLayout(this.p);
        frameLayout.addView(linearLayout2, layoutParams);
        final Spinner spinner = new Spinner(this.p);
        i.e.a(this.p, spinner, 901);
        spinner.setPrompt(c.z);
        spinner.setAdapter((SpinnerAdapter) i.a(this.p, new String[]{b, d, c}));
        linearLayout2.addView(spinner, new LinearLayout.LayoutParams(-1, -2, 2.0f));
        final EditText editText = new EditText(this.p);
        i.e.a(this.p, editText, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText.setInputType(3);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(15)});
        editText.setHint(c.ac);
        linearLayout2.addView(editText, new LinearLayout.LayoutParams(-1, -2, 1.0f));
        editText.setNextFocusDownId(e);
        final Button button = new Button(this.p);
        i.e.a(this.p, button, Sdk.SDKError.Reason.AD_CONSUMED_VALUE);
        button.setSingleLine(true);
        button.setText(str3);
        frameLayout.addView(button, new LinearLayout.LayoutParams(-1, i.a(this.p, 39.0f)));
        TextView textView3 = new TextView(this.p);
        i.e.a(this.p, textView3, 107);
        textView3.setText(c.ad);
        linearLayout.addView(textView3, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(this.p);
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, layoutParams2);
        final EditText editText2 = new EditText(this.p);
        i.e.a(this.p, editText2, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText2.setInputType(2);
        editText2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
        linearLayout3.addView(editText2, layoutParams3);
        editText2.setId(e);
        editText2.setNextFocusDownId(f);
        View view = new View(this.p);
        int i2 = i.b.a;
        view.setBackgroundColor(i2);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i.a(this.p, 10.0f), i.a(this.p, 1.5f));
        int iA3 = i.a(this.p, 2.0f);
        layoutParams4.setMargins(iA3, 0, iA3, i.a(this.p, 2.0f));
        layoutParams4.gravity = 17;
        linearLayout3.addView(view, layoutParams4);
        final EditText editText3 = new EditText(this.p);
        i.e.a(this.p, editText3, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText3.setInputType(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
        editText3.setFilters(new InputFilter[]{new InputFilter.LengthFilter(7)});
        editText3.setKeyListener(new DigitsKeyListener(true, true));
        linearLayout3.addView(editText3, layoutParams3);
        editText3.setId(f);
        final TextView textView4 = new TextView(this.p);
        i.e.a(this.p, textView4, 107);
        textView4.setText(c.ae);
        linearLayout.addView(textView4, layoutParams);
        final LinearLayout linearLayout4 = new LinearLayout(this.p);
        linearLayout4.setOrientation(0);
        linearLayout.addView(linearLayout4, layoutParams2);
        final Button button2 = new Button(this.p);
        i.e.a(this.p, button2, Sdk.SDKError.Reason.AD_CONSUMED_VALUE);
        button2.setSingleLine(true);
        button2.setText(c.af);
        button2.setEnabled(false);
        linearLayout4.addView(button2, new LinearLayout.LayoutParams(-1, i.a(this.p, 39.0f), 1.0f));
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String str4 = (String) spinner.getSelectedItem();
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append((CharSequence) editText2.getText());
                stringBuffer.append((CharSequence) editText3.getText());
                MicroPurchasePaymentMethod.this.Q = str4;
                MicroPurchasePaymentMethod.this.R = editText.getText().toString();
                MicroPurchasePaymentMethod.this.S = stringBuffer.toString();
                MicroPurchasePaymentMethod.this.T = null;
                MicroPurchasePaymentMethod.this.U = false;
                MicroPurchasePaymentMethod.this.V = false;
                MicroPurchasePaymentMethod.this.u();
            }
        });
        final EditText editText4 = new EditText(this.p);
        i.e.a(this.p, editText4, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText4.setInputType(2);
        editText4.setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
        linearLayout4.addView(editText4, layoutParams3);
        Button button3 = new Button(this.p);
        i.e.a(this.p, button3, Sdk.SDKError.Reason.AD_CONSUMED_VALUE);
        button3.setText(c.n);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, i.a(this.p, 39.0f));
        layoutParams5.setMargins(0, i.a(this.p, 7.0f), 0, 0);
        linearLayout.addView(button3, layoutParams5);
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                MicroPurchasePaymentMethod.this.p.startActivity(new Intent("android.intent.action.VIEW", k.j));
            }
        });
        LinearLayout linearLayout5 = new LinearLayout(this.p);
        linearLayout5.setGravity(19);
        linearLayout.addView(linearLayout5, layoutParams2);
        final CheckBox checkBox = new CheckBox(this.p);
        checkBox.setSingleLine(false);
        checkBox.setTextColor(i2);
        checkBox.setTextSize(1, 16.0f);
        checkBox.setButtonDrawable(i.d.aq(this.p));
        checkBox.setText(c.ag);
        linearLayout5.addView(checkBox, layoutParams);
        b bVarE = this.o.e();
        if (bVarE != null) {
            strG = bVarE.g();
            if (strG.startsWith(a)) {
                strG = strG.replace(a, "0");
            }
            int iC = bVarE.c();
            if (iC == 5) {
                str2 = b;
            } else if (iC == 6) {
                str2 = c;
            } else if (iC != 8) {
                str = "";
            } else {
                str2 = d;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(strG);
            stringBuffer.append(" (");
            stringBuffer.append(str2);
            stringBuffer.append(")");
            button.setText(stringBuffer.toString());
            button.setOnClickListener(new View.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(MicroPurchasePaymentMethod.this.p);
                    builder.setMessage(c.A);
                    builder.setCancelable(false);
                    builder.setPositiveButton(c.a, new DialogInterface.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.4.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            editText.setText("");
                        }
                    });
                    builder.setNegativeButton(c.b, new DialogInterface.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.4.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            dialogInterface.cancel();
                        }
                    });
                    builder.show();
                }
            });
            final h hVar = new h(this.p, true);
            hVar.a(c.f);
            hVar.a(false);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    String str4 = strG;
                    boolean z = str4 != null && str4.length() > 0 && strG.equals(editText.getText().toString());
                    String str5 = z ? str2 : (String) spinner.getSelectedItem();
                    String string = editText.getText().toString();
                    String string2 = editText2.getText().toString();
                    String string3 = editText3.getText().toString();
                    String string4 = editText4.getText().toString();
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(string2);
                    stringBuffer2.append(string3);
                    MicroPurchasePaymentMethod.this.Q = str5;
                    MicroPurchasePaymentMethod.this.R = string;
                    MicroPurchasePaymentMethod.this.S = stringBuffer2.toString();
                    MicroPurchasePaymentMethod.this.T = string4;
                    MicroPurchasePaymentMethod.this.U = true;
                    MicroPurchasePaymentMethod.this.V = z;
                    MicroPurchasePaymentMethod.this.u();
                }
            };
            final String str4 = strG;
            hVar.a(onClickListener);
            hVar.b(new View.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    d dVar = MicroPurchasePaymentMethod.this.o;
                    if (dVar != null) {
                        dVar.a();
                    }
                }
            });
            linearLayoutA.addView(hVar);
            TextWatcher textWatcher = new TextWatcher() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.7
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    String str5 = str4;
                    boolean z = str5 != null && str5.length() > 0 && str4.equals(editText.getText().toString());
                    hVar.a(editText.length() > 0 && editText2.length() > 0 && editText3.length() > 0 && (z || editText4.length() > 0) && checkBox.isChecked());
                    button2.setEnabled(editText.length() > 0 && editText2.length() > 0 && editText3.length() > 0);
                    if (editable == editText.getEditableText()) {
                        Button button4 = button;
                        if (z) {
                            button4.setVisibility(0);
                            linearLayout2.setVisibility(8);
                            spinner.setVisibility(8);
                            textView4.setVisibility(8);
                            linearLayout4.setVisibility(8);
                            return;
                        }
                        button4.setVisibility(8);
                        linearLayout2.setVisibility(0);
                        spinner.setVisibility(0);
                        textView4.setVisibility(0);
                        linearLayout4.setVisibility(0);
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                }
            };
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.8
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    String str5 = str4;
                    hVar.a(editText.length() > 0 && editText2.length() > 0 && editText3.length() > 0 && ((str5 != null && str5.equals(editText.getText().toString())) || editText4.length() > 0) && checkBox.isChecked());
                }
            });
            editText.addTextChangedListener(textWatcher);
            editText2.addTextChangedListener(textWatcher);
            editText3.addTextChangedListener(textWatcher);
            editText4.addTextChangedListener(textWatcher);
            editText.setText(str4);
            return linearLayoutA;
        }
        str = null;
        strG = str;
        str2 = strG;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(strG);
        stringBuffer2.append(" (");
        stringBuffer2.append(str2);
        stringBuffer2.append(")");
        button.setText(stringBuffer2.toString());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MicroPurchasePaymentMethod.this.p);
                builder.setMessage(c.A);
                builder.setCancelable(false);
                builder.setPositiveButton(c.a, new DialogInterface.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.4.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        editText.setText("");
                    }
                });
                builder.setNegativeButton(c.b, new DialogInterface.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.4.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        dialogInterface.cancel();
                    }
                });
                builder.show();
            }
        });
        final h hVar2 = new h(this.p, true);
        hVar2.a(c.f);
        hVar2.a(false);
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String str42 = strG;
                boolean z = str42 != null && str42.length() > 0 && strG.equals(editText.getText().toString());
                String str5 = z ? str2 : (String) spinner.getSelectedItem();
                String string = editText.getText().toString();
                String string2 = editText2.getText().toString();
                String string3 = editText3.getText().toString();
                String string4 = editText4.getText().toString();
                StringBuffer stringBuffer22 = new StringBuffer();
                stringBuffer22.append(string2);
                stringBuffer22.append(string3);
                MicroPurchasePaymentMethod.this.Q = str5;
                MicroPurchasePaymentMethod.this.R = string;
                MicroPurchasePaymentMethod.this.S = stringBuffer22.toString();
                MicroPurchasePaymentMethod.this.T = string4;
                MicroPurchasePaymentMethod.this.U = true;
                MicroPurchasePaymentMethod.this.V = z;
                MicroPurchasePaymentMethod.this.u();
            }
        };
        final String str42 = strG;
        hVar2.a(onClickListener2);
        hVar2.b(new View.OnClickListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                d dVar = MicroPurchasePaymentMethod.this.o;
                if (dVar != null) {
                    dVar.a();
                }
            }
        });
        linearLayoutA.addView(hVar2);
        TextWatcher textWatcher2 = new TextWatcher() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.7
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String str5 = str42;
                boolean z = str5 != null && str5.length() > 0 && str42.equals(editText.getText().toString());
                hVar2.a(editText.length() > 0 && editText2.length() > 0 && editText3.length() > 0 && (z || editText4.length() > 0) && checkBox.isChecked());
                button2.setEnabled(editText.length() > 0 && editText2.length() > 0 && editText3.length() > 0);
                if (editable == editText.getEditableText()) {
                    Button button4 = button;
                    if (z) {
                        button4.setVisibility(0);
                        linearLayout2.setVisibility(8);
                        spinner.setVisibility(8);
                        textView4.setVisibility(8);
                        linearLayout4.setVisibility(8);
                        return;
                    }
                    button4.setVisibility(8);
                    linearLayout2.setVisibility(0);
                    spinner.setVisibility(0);
                    textView4.setVisibility(0);
                    linearLayout4.setVisibility(0);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }
        };
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.samsungapps.plasma.MicroPurchasePaymentMethod.8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                String str5 = str42;
                hVar2.a(editText.length() > 0 && editText2.length() > 0 && editText3.length() > 0 && ((str5 != null && str5.equals(editText.getText().toString())) || editText4.length() > 0) && checkBox.isChecked());
            }
        });
        editText.addTextChangedListener(textWatcher2);
        editText2.addTextChangedListener(textWatcher2);
        editText3.addTextChangedListener(textWatcher2);
        editText4.addTextChangedListener(textWatcher2);
        editText.setText(str42);
        return linearLayoutA;
    }

    @Override // com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i2, int i3, int i4, String str) {
        Dialog dialogA;
        d dVar;
        String str2;
        switch (i4) {
            case i /* 5800 */:
                dialogA = this.o.a(i4, str, (DialogInterface.OnDismissListener) null);
                dialogA.show();
                break;
            case j /* 5801 */:
                dVar = this.o;
                str2 = c.C;
                dialogA = dVar.a(i4, str2, (DialogInterface.OnDismissListener) null);
                dialogA.show();
                break;
            case k /* 5802 */:
                dVar = this.o;
                str2 = c.D;
                dialogA = dVar.a(i4, str2, (DialogInterface.OnDismissListener) null);
                dialogA.show();
                break;
            case l /* 5803 */:
                dVar = this.o;
                str2 = c.E;
                dialogA = dVar.a(i4, str2, (DialogInterface.OnDismissListener) null);
                dialogA.show();
                break;
            case m /* 5804 */:
                dVar = this.o;
                str2 = c.F;
                dialogA = dVar.a(i4, str2, (DialogInterface.OnDismissListener) null);
                dialogA.show();
                break;
            case n /* 5805 */:
                dVar = this.o;
                str2 = String.format(c.ah, 19);
                dialogA = dVar.a(i4, str2, (DialogInterface.OnDismissListener) null);
                dialogA.show();
                break;
            default:
                super.a(i2, i3, i4, str);
                break;
        }
    }

    @Override // com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i2, p pVar) {
        if (pVar == null) {
            return;
        }
        int iC = pVar.c();
        if (iC == g) {
            this.o.b(i2, pVar);
        } else if (iC != h) {
            super.a(i2, pVar);
        } else {
            this.o.a(0, c.B, (DialogInterface.OnDismissListener) null).show();
        }
    }

    @Override // com.samsungapps.plasma.g
    public String a() {
        return c.l;
    }
}
