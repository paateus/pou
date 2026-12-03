package com.samsungapps.plasma;

import android.app.Dialog;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.telephony.SmsManager;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.samsungapps.plasma.i;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /content/classes2.dex */
final class PSMSPaymentMethod extends SamsungAccountPaymentMethod {
    protected static final int a = 6017;
    protected static final int b = 6018;
    protected static final int c = 6019;
    protected static final String d = "IAPPSMSBilling";
    protected static final String e = "IAPPSMSMODeliveryResult";
    protected static final String f = "IAPPSMSConfirmSMSPurchaseNS";
    private a h;
    private BroadcastReceiver g = new BroadcastReceiver() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (PSMSPaymentMethod.this.i != null) {
                PSMSPaymentMethod.this.i.dismiss();
                PSMSPaymentMethod.this.i = null;
            }
            PSMSPaymentMethod pSMSPaymentMethod = PSMSPaymentMethod.this;
            pSMSPaymentMethod.p.unregisterReceiver(pSMSPaymentMethod.g);
            int resultCode = getResultCode();
            if (resultCode == -1) {
                com.samsungapps.plasma.a.a("SMS message sent");
                PSMSPaymentMethod.this.x();
                return;
            }
            com.samsungapps.plasma.a.a("SMS send failed code = " + resultCode);
            PSMSPaymentMethod.this.a(c.ERROR);
            PSMSPaymentMethod.this.o.a(Plasma.STATUS_CODE_PROCESSERROR, com.samsungapps.plasma.c.G, new DialogInterface.OnDismissListener() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.2.1
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    PSMSPaymentMethod.this.A();
                }
            }).show();
        }
    };
    private ProgressDialog i = null;
    private c j = c.ERROR;
    private b k = b.NORMAL;
    private final String l = "ACTION_MSG_SENT";

    /* renamed from: com.samsungapps.plasma.PSMSPaymentMethod$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b.values().length];
            b = iArr;
            try {
                iArr[b.AGREE_TNC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b.CONFIRM_PAYMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[c.values().length];
            a = iArr2;
            try {
                iArr2[c.WAIT_CONFIRM_RANDOMKEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[c.WAIT_CONFIRM_TNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[c.WAIT_CONFIRM_PAYMENTINFORMATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[c.INIT_PURCHASE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[c.SEND_SMS.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[c.CHECK_MO_DELIVERY.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[c.CONFIRM_PURCHASE.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[c.COMPLETED.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[c.ERROR.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public enum b {
        NORMAL,
        AGREE_TNC,
        CONFIRM_PAYMENT
    }

    public enum c {
        ERROR,
        INIT_PURCHASE,
        WAIT_CONFIRM_TNC,
        WAIT_CONFIRM_PAYMENTINFORMATION,
        WAIT_CONFIRM_RANDOMKEY,
        SEND_SMS,
        CHECK_MO_DELIVERY,
        CONFIRM_PURCHASE,
        COMPLETED
    }

    public PSMSPaymentMethod() {
        this.I = b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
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

    private View B() {
        int iA = i.a(this.p, 6.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, 0, iA);
        LinearLayout linearLayoutA = l.a(this.p);
        Context context = this.p;
        String str = com.samsungapps.plasma.c.ai;
        linearLayoutA.addView(l.a(context, str, new View.OnClickListener() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PSMSPaymentMethod.this.A();
            }
        }));
        ScrollView scrollView = new ScrollView(this.p);
        linearLayoutA.addView(scrollView, new LinearLayout.LayoutParams(-1, -1, 1.0f));
        LinearLayout linearLayout = new LinearLayout(this.p);
        linearLayout.setOrientation(1);
        int iA2 = i.a(this.p, 7.0f);
        linearLayout.setPadding(iA2, iA2, iA2, iA2);
        scrollView.addView(linearLayout);
        final EditText editText = new EditText(this.p);
        i.e.a(this.p, editText, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        editText.setHint(str);
        editText.setInputType(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
        editText.setKeyListener(new DigitsKeyListener(true, true));
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
        linearLayout.addView(editText, layoutParams2);
        TextView textView = new TextView(this.p);
        i.e.a(this.p, textView, 101);
        textView.setText(this.h.h);
        linearLayout.addView(textView, layoutParams2);
        String str2 = String.format(this.v ? "%.2f" : "%.0f", Double.valueOf(this.t));
        TextView textView2 = new TextView(this.p);
        i.e.a(this.p, textView2, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE);
        textView2.setText(com.samsungapps.plasma.c.aj);
        linearLayout.addView(textView2, layoutParams);
        TextView textView3 = new TextView(this.p);
        i.e.a(this.p, textView2, 108);
        textView3.setText(String.format(com.samsungapps.plasma.c.ak, this.s, str2));
        linearLayout.addView(textView3, layoutParams2);
        TextView textView4 = new TextView(this.p);
        i.e.a(this.p, textView2, Sdk.SDKError.Reason.TEMPLATE_UNZIP_ERROR_VALUE);
        textView4.setText(com.samsungapps.plasma.c.al);
        linearLayout.addView(textView4, layoutParams2);
        final h hVar = new h(this.p, true);
        hVar.a(false);
        hVar.a(new View.OnClickListener() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                boolean zEquals = PSMSPaymentMethod.this.h.h.equals(editText.getText().toString());
                PSMSPaymentMethod pSMSPaymentMethod = PSMSPaymentMethod.this;
                if (!zEquals) {
                    pSMSPaymentMethod.o.a(999, com.samsungapps.plasma.c.H, (DialogInterface.OnDismissListener) null).show();
                    return;
                }
                Dialog dialog = pSMSPaymentMethod.m;
                if (dialog != null) {
                    dialog.dismiss();
                }
                PSMSPaymentMethod.this.a(c.SEND_SMS);
                PSMSPaymentMethod.this.x();
            }
        });
        hVar.b(new View.OnClickListener() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PSMSPaymentMethod.this.A();
            }
        });
        linearLayoutA.addView(hVar);
        editText.addTextChangedListener(new TextWatcher() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.11
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                hVar.a(editText.length() > 0);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        return linearLayoutA;
    }

    private boolean C() {
        com.samsungapps.plasma.a.a("Send to SMS...");
        if (this.h.k || this.o.c()) {
            return true;
        }
        int i = this.k == b.CONFIRM_PAYMENT ? 1 : 0;
        try {
            String str = (String) this.h.f.get(i);
            String str2 = (String) this.h.g.get(i);
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(str2);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.p, 0, new Intent("ACTION_MSG_SENT"), 1073741824);
            ArrayList<PendingIntent> arrayList2 = new ArrayList<>();
            arrayList2.add(broadcast);
            SmsManager smsManager = SmsManager.getDefault();
            this.p.registerReceiver(this.g, new IntentFilter("ACTION_MSG_SENT"));
            ProgressDialog progressDialog = this.i;
            if (progressDialog != null) {
                progressDialog.dismiss();
                this.i = null;
            }
            this.i = ProgressDialog.show(this.p, "", com.samsungapps.plasma.c.L, false);
            smsManager.sendMultipartTextMessage(str, null, arrayList, arrayList2, null);
            return true;
        } catch (IllegalArgumentException e2) {
            e = e2;
            com.samsungapps.plasma.a.a(e);
            return false;
        } catch (IndexOutOfBoundsException e3) {
            e = e3;
            com.samsungapps.plasma.a.a(e);
            return false;
        } catch (Exception e4) {
            e = e4;
            com.samsungapps.plasma.a.a(e);
            return false;
        }
    }

    private View a(String str, String str2, String str3) {
        int iA = i.a(this.p, 6.0f);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, 0, iA);
        LinearLayout linearLayoutA = l.a(this.p);
        linearLayoutA.addView(l.a(this.p, str, new View.OnClickListener() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PSMSPaymentMethod.this.A();
            }
        }));
        LinearLayout linearLayout = new LinearLayout(this.p);
        linearLayout.setOrientation(1);
        int iA2 = i.a(this.p, 6.0f);
        linearLayout.setPadding(iA2, iA2, iA2, iA2);
        linearLayoutA.addView(linearLayout, layoutParams);
        TextView textView = new TextView(this.p);
        i.e.a(this.p, textView, 101);
        textView.setText(this.s);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        TextView textView2 = new TextView(this.p);
        i.e.a(this.p, textView2, Sdk.SDKError.Reason.API_RESPONSE_DATA_ERROR_VALUE);
        textView2.setText(k.a(this.t, this.u, this.v, this.w, this.x));
        linearLayout.addView(textView2, layoutParams2);
        ScrollView scrollView = new ScrollView(this.p);
        linearLayoutA.addView(scrollView, new LinearLayout.LayoutParams(-1, -1, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(this.p);
        linearLayout2.setOrientation(1);
        int iA3 = i.a(this.p, 7.0f);
        linearLayout2.setPadding(iA3, iA3, iA3, iA3);
        scrollView.addView(linearLayout2);
        TextView textView3 = new TextView(this.p);
        i.e.a(this.p, textView3, Sdk.SDKError.Reason.TEMPLATE_UNZIP_ERROR_VALUE);
        textView3.setLineSpacing(2.0f, 1.0f);
        textView3.setText(str2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams3.setMargins(7, 7, 7, 7);
        linearLayout2.addView(textView3, layoutParams3);
        h hVar = new h(this.p, true);
        hVar.a(str3);
        hVar.a(new View.OnClickListener() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Dialog dialog = PSMSPaymentMethod.this.m;
                if (dialog != null) {
                    dialog.dismiss();
                }
                PSMSPaymentMethod.this.a(c.SEND_SMS);
                PSMSPaymentMethod.this.x();
            }
        });
        hVar.b(new View.OnClickListener() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PSMSPaymentMethod.this.A();
            }
        });
        linearLayoutA.addView(hVar);
        return linearLayoutA;
    }

    private boolean b(String str, String str2) {
        com.samsungapps.plasma.b bVarE = this.o.e();
        v();
        o oVar = new o();
        oVar.a(true);
        oVar.b(a);
        oVar.a(d);
        HashMap<String, String> map = new HashMap<>();
        map.put("itemID", this.C);
        map.put("itemGroupID", this.E);
        map.put("imei", bVarE.a());
        map.put("mcc", String.valueOf(bVarE.b()));
        map.put("mnc", String.valueOf(bVarE.c()));
        map.put("reserved01", "");
        map.put("reserved02", "");
        map.put("reserved03", "");
        map.put("reserved04", "");
        map.put("reserved05", "");
        map.put("loginID", str);
        map.put("password", str2);
        map.put("transID", this.H);
        map.put("mode", String.valueOf(this.o.b()));
        oVar.a(map);
        return this.o.a(this.B, oVar, (j) this, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        switch (AnonymousClass3.a[this.j.ordinal()]) {
            case 1:
                f();
                break;
            case 2:
                f();
                break;
            case 3:
                f();
                break;
            case 4:
                if (!b(this.n, this.Q)) {
                    a(c.ERROR);
                    break;
                } else {
                    a(c.SEND_SMS);
                    break;
                }
            case 5:
                if (!C()) {
                    a(c.ERROR);
                    this.o.a(Plasma.STATUS_CODE_PROCESSERROR, com.samsungapps.plasma.c.G, new DialogInterface.OnDismissListener() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.4
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface dialogInterface) {
                            PSMSPaymentMethod.this.A();
                        }
                    }).show();
                    break;
                } else {
                    if (AnonymousClass3.b[this.k.ordinal()] != 1) {
                        a(c.CHECK_MO_DELIVERY);
                    } else {
                        a(c.WAIT_CONFIRM_PAYMENTINFORMATION);
                        this.k = b.CONFIRM_PAYMENT;
                    }
                    if (this.o.c()) {
                        com.samsungapps.plasma.a.a("Send fake message on developer mode.");
                        ProgressDialog progressDialog = this.i;
                        if (progressDialog != null) {
                            progressDialog.dismiss();
                            this.i = null;
                        }
                        this.i = ProgressDialog.show(this.p, "", com.samsungapps.plasma.c.L, false);
                        new Handler() { // from class: com.samsungapps.plasma.PSMSPaymentMethod.1
                            @Override // android.os.Handler
                            public void handleMessage(Message message) {
                                if (PSMSPaymentMethod.this.i != null) {
                                    PSMSPaymentMethod.this.i.dismiss();
                                    PSMSPaymentMethod.this.i = null;
                                }
                                if (message.what == 0) {
                                    PSMSPaymentMethod.this.x();
                                }
                            }
                        }.sendEmptyMessageDelayed(0, 3000L);
                        break;
                    }
                }
                break;
            case 6:
                if (!y()) {
                    a(c.ERROR);
                    break;
                } else {
                    a(c.CONFIRM_PURCHASE);
                    break;
                }
            case 7:
                z();
                a(c.COMPLETED);
                break;
            case 8:
                com.samsungapps.plasma.a.a("PSMS doNextState() is Completed.");
                break;
            default:
                com.samsungapps.plasma.a.a("PSMS doNextState() is Error.");
                break;
        }
    }

    private boolean y() {
        o oVar = new o();
        oVar.a(true);
        oVar.b(b);
        oVar.a(e);
        HashMap<String, String> map = new HashMap<>();
        map.put("paymentID", this.h.d);
        map.put("result", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        oVar.a(map);
        return this.o.a(this.B, oVar, (j) this, false);
    }

    private boolean z() {
        a.g(this.h);
        com.samsungapps.plasma.a.a("Retry count left " + this.h.l);
        o oVar = new o();
        oVar.a(true);
        oVar.b(c);
        oVar.a(f);
        HashMap<String, String> map = new HashMap<>();
        map.put("orderID", this.h.e);
        map.put("paymentID", this.h.d);
        map.put("lastReqYn", this.h.l <= 0 ? "Y" : "N");
        oVar.a(map);
        return this.o.a(this.B, oVar, (j) this, false, this.h.m * UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT);
    }

    @Override // com.samsungapps.plasma.SamsungAccountPaymentMethod
    public void c() {
        a(c.ERROR);
        this.k = b.NORMAL;
        super.c();
    }

    @Override // com.samsungapps.plasma.g
    public boolean d() {
        a(c.INIT_PURCHASE);
        x();
        return this.j != c.ERROR;
    }

    public final class a {
        static final int a = 5;
        static final int b = 5;
        private String d;
        private String e;
        private ArrayList<String> f;
        private ArrayList<String> g;
        private String h;
        private String i;
        private String j;
        private boolean k;
        private int l;
        private int m;

        private a() {
            this.l = 5;
            this.m = 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(HashMap<String, String> map, boolean z) {
            String str = map.get("paymentID");
            this.d = str;
            if (!a(str)) {
                return false;
            }
            String str2 = map.get("orderID");
            this.e = str2;
            if (!a(str2)) {
                return false;
            }
            String str3 = map.get("shortCode");
            String str4 = map.get("message");
            this.f = k.a(str3, ";");
            this.g = k.a(str4, ";");
            if (!z && (this.f.isEmpty() || this.g.isEmpty())) {
                return false;
            }
            this.h = map.get("randomKey");
            this.i = map.get("confirmMsg");
            this.j = map.get("tncMsg");
            if (k.c(map.get("sendSMS")) == 0) {
                this.k = true;
            }
            int iC = k.c(map.get("retryCount"));
            this.l = iC;
            if (iC < 0) {
                this.l = 5;
            }
            int iC2 = k.c(map.get("responseTime"));
            this.m = iC2;
            if (iC2 < 0) {
                this.m = 5;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b() {
            String str = this.j;
            return str != null && str.length() > 0;
        }

        public static /* synthetic */ int g(a aVar) {
            int i = aVar.l;
            aVar.l = i - 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a() {
            String str = this.h;
            return str != null && str.length() > 0;
        }

        private boolean a(String str) {
            return str != null && str.length() > 0;
        }
    }

    @Override // com.samsungapps.plasma.SamsungAccountPaymentMethod
    public View b() {
        String str;
        String str2;
        String str3;
        int i = AnonymousClass3.a[this.j.ordinal()];
        if (i == 1) {
            return B();
        }
        if (i == 2) {
            str = com.samsungapps.plasma.c.n;
            str2 = this.h.j;
            str3 = com.samsungapps.plasma.c.g;
        } else {
            if (i != 3) {
                return null;
            }
            str = com.samsungapps.plasma.c.q;
            str2 = this.h.i;
            str3 = com.samsungapps.plasma.c.f;
        }
        return a(str, str2, str3);
    }

    @Override // com.samsungapps.plasma.g
    public String a() {
        return com.samsungapps.plasma.c.l;
    }

    @Override // com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i, int i2) {
        if (i2 == c) {
            x();
        } else {
            a(c.ERROR);
            super.a(i, i2);
        }
    }

    @Override // com.samsungapps.plasma.SamsungAccountPaymentMethod, com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i, int i2, int i3, String str) {
        super.a(i, i2, i3, str);
    }

    @Override // com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i, p pVar) {
        if (pVar != null) {
            switch (pVar.c()) {
                case a /* 6017 */:
                    if (a(pVar)) {
                        if (this.h.b()) {
                            a(c.WAIT_CONFIRM_TNC);
                            this.k = b.AGREE_TNC;
                        } else if (this.h.a()) {
                            a(c.WAIT_CONFIRM_RANDOMKEY);
                        }
                        x();
                        break;
                    } else {
                        com.samsungapps.plasma.a.a("PSMS cannot initialize.");
                        a(c.ERROR);
                        this.o.a(Plasma.STATUS_CODE_PROCESSERROR, (String) null, (DialogInterface.OnDismissListener) null);
                        break;
                    }
                case b /* 6018 */:
                    x();
                    break;
                case c /* 6019 */:
                    String str = pVar.d().get(0).get("successYn");
                    boolean z = (str != null && str.equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION)) || this.h.l <= 0;
                    com.samsungapps.plasma.a.a("isSuccessPurchase = " + z);
                    if (!z) {
                        a(c.CONFIRM_PURCHASE);
                        x();
                        break;
                    } else {
                        this.o.b(i, pVar);
                        break;
                    }
                default:
                    a(c.ERROR);
                    super.a(i, pVar);
                    break;
            }
        }
        a(c.ERROR);
        this.o.a(Plasma.STATUS_CODE_PROCESSERROR, (String) null, (DialogInterface.OnDismissListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c cVar) {
        com.samsungapps.plasma.a.a("State changed from " + this.j + " to " + cVar);
        this.j = cVar;
    }

    @Override // com.samsungapps.plasma.SamsungAccountPaymentMethod
    public void a(String str, String str2) {
        u();
    }

    private boolean a(p pVar) {
        HashMap<String, String> map;
        ArrayList<HashMap<String, String>> arrayListD = pVar.d();
        if (arrayListD == null || (map = arrayListD.get(0)) == null) {
            return false;
        }
        a aVar = new a();
        this.h = aVar;
        return aVar.a(map, this.o.c());
    }
}
