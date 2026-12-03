package com.samsungapps.plasma;

import android.R;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.samsungapps.plasma.i;
import com.samsungapps.plasma.l;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Properties;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /content/classes2.dex */
final class d extends j {
    private static boolean V = false;
    private static final int W = 1;
    private static final int X = 15;
    private static final String Y = "http://hub-odc.samsungapps.com/ods.as";
    private static final int Z = 100;
    static boolean a = false;
    private static final int aa = 101;
    private static final int ab = 102;
    private static final int ac = 103;
    private static final String ad = "LastCountryUrl";
    private static final String ae = "LastCountryCode";
    private static final String af = "LastMcc";
    private static final String ag = "LastMnc";
    private static final String ah = "LastCsc";
    private static final String ai = "LastQa";
    private static final String aj = "LastCurrencyUnitPrecedes";
    private static final String ak = "LastCurrencyUnitHasPenny";
    private static final String al = "LastCurrencyUnitDivision";
    static boolean b = false;
    static boolean c = false;
    static int d = 0;
    static String e = null;
    static boolean f = false;
    static boolean g = false;
    static String h = null;
    static String i = null;
    protected static final int j = 2300;
    protected static final int k = 6003;
    protected static final int l = 6005;
    protected static final int m = 6007;
    protected static final String n = "countrySearchEx";
    protected static final String o = "getItemsInbox";
    protected static final String p = "getItemList";
    protected static final String q = "getPaymentMethodSearch";
    private HashMap<Integer, Integer> A;
    private HashMap<Integer, Integer> B;
    private HashMap<Integer, String> C;
    private HashMap<Integer, ProgressDialog> D;
    private SharedPreferences N;
    private Context r;
    private b s;
    private e v;
    private String w;
    private HashMap<Integer, Integer> y;
    private HashMap<Integer, j> z;
    private String t = null;
    private o u = null;
    private int x = 0;
    private ListView E = null;
    private LinearLayout F = null;
    private ArrayAdapter<ItemInformation> G = null;
    private ArrayList<ItemInformation> H = null;
    private boolean I = true;
    private boolean J = false;
    private Dialog K = null;
    private Dialog L = null;
    private Dialog M = null;
    private boolean O = true;
    private int P = 0;
    private boolean Q = true;
    private boolean R = true;
    private boolean S = true;
    private String T = null;
    private g U = null;

    public d(e eVar, String str, Context context) throws Throwable {
        this.r = null;
        this.s = null;
        this.v = null;
        this.w = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.N = null;
        a.a("Motor is starting up.");
        this.v = eVar;
        this.w = str;
        this.r = context;
        this.s = new b(context);
        this.N = PreferenceManager.getDefaultSharedPreferences(this.r);
        i();
        h();
        this.y = new HashMap<>();
        this.z = new HashMap<>();
        this.A = new HashMap<>();
        this.B = new HashMap<>();
        this.C = new HashMap<>();
        this.D = new HashMap<>();
    }

    private Dialog a(final int i2, ArrayList<ItemInformation> arrayList) {
        Dialog dialog = this.K;
        if (dialog != null) {
            dialog.dismiss();
            this.K = null;
        }
        Dialog dialog2 = this.L;
        if (dialog2 != null) {
            dialog2.dismiss();
            this.L = null;
        }
        Dialog dialogA = l.a(this.r, l.b.Page);
        dialogA.getWindow().getAttributes().windowAnimations = R.style.Animation.Dialog;
        dialogA.setCancelable(true);
        LinearLayout linearLayoutA = l.a(this.r);
        dialogA.setContentView(linearLayoutA);
        linearLayoutA.addView(l.a(this.r, c.h, new View.OnClickListener() { // from class: com.samsungapps.plasma.d.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.this.K != null) {
                    d.this.K.cancel();
                }
            }
        }));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        ListView listView = new ListView(this.r);
        this.E = listView;
        i.e.a(this.r, listView, 801);
        this.E.setChoiceMode(1);
        linearLayoutA.addView(this.E, layoutParams);
        TextView textView = new TextView(this.r);
        i.e.a(this.r, textView, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        linearLayoutA.addView(textView, layoutParams);
        this.E.setEmptyView(textView);
        int i3 = 0;
        final int iA = !arrayList.isEmpty() ? arrayList.get(0).a() : 0;
        LinearLayout linearLayoutB = l.b(this.r);
        this.F = linearLayoutB;
        this.E.addFooterView(linearLayoutB);
        ArrayAdapter<ItemInformation> arrayAdapter = new ArrayAdapter<ItemInformation>(this.r, i3, arrayList) { // from class: com.samsungapps.plasma.d.9
            private View a(Context context) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, i.c.b(context)));
                int iA2 = i.a(context, 6.0f);
                int iA3 = i.a(context, 12.0f);
                linearLayout.setPadding(iA3, iA2, iA3, iA2);
                ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1, 1.0f);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout.addView(linearLayout2, layoutParams2);
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout.addView(linearLayout3, layoutParams2);
                TextView textView2 = new TextView(context);
                textView2.setGravity(19);
                i.e.a(d.this.r, textView2, 103);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-1, -1, 1.0f));
                TextView textView3 = new TextView(context);
                textView3.setGravity(21);
                i.e.a(d.this.r, textView3, 102);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -1);
                layoutParams3.setMargins(i.a(d.this.r, 10.0f), 0, 0, 0);
                linearLayout2.addView(textView3, layoutParams3);
                TextView textView4 = new TextView(context);
                textView4.setGravity(19);
                i.e.a(d.this.r, textView4, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);
                linearLayout3.addView(textView4, new LinearLayout.LayoutParams(-1, -1));
                a aVar = new a();
                aVar.b = textView2;
                aVar.c = textView3;
                aVar.d = textView4;
                linearLayout.setTag(aVar);
                return linearLayout;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i4, View view, ViewGroup viewGroup) {
                ItemInformation itemInformation;
                if (view == null) {
                    view = a(viewGroup.getContext());
                }
                a aVar = (a) view.getTag();
                if (aVar == null || (itemInformation = (ItemInformation) getItem(i4)) == null) {
                    return view;
                }
                aVar.b.setText(itemInformation.getItemName());
                aVar.c.setText(itemInformation.getItemPriceString());
                aVar.d.setText(itemInformation.getItemDescription());
                return view;
            }

            /* renamed from: com.samsungapps.plasma.d$9$a */
            public class a {
                private TextView b = null;
                private TextView c = null;
                private TextView d = null;

                public a() {
                }
            }
        };
        this.G = arrayAdapter;
        this.E.setAdapter((ListAdapter) arrayAdapter);
        this.E.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.samsungapps.plasma.d.10
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i4, long j2) {
                if (d.f()) {
                    return;
                }
                ItemInformation itemInformation = (ItemInformation) adapterView.getAdapter().getItem(i4);
                if (itemInformation == null) {
                    a.a("Selected item is null.");
                    return;
                }
                String itemId = itemInformation.getItemId();
                d.this.C.put(Integer.valueOf(i2), itemId);
                d.this.b(i2, itemId);
            }
        });
        this.E.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.samsungapps.plasma.d.11
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i4, int i5, int i6) {
                if (absListView.isShown() && !d.this.J) {
                    int footerViewsCount = d.this.E.getFooterViewsCount();
                    int i7 = i5 - footerViewsCount;
                    int i8 = i6 - footerViewsCount;
                    if (i8 >= iA) {
                        if (d.this.E.getFooterViewsCount() <= 0) {
                            return;
                        }
                    } else {
                        if (i4 < (i8 - i7) - (i7 / 4)) {
                            return;
                        }
                        d.this.J = true;
                        if (d.this.E.getFooterViewsCount() < 1) {
                            d.this.E.addFooterView(d.this.F);
                        }
                        if (d.this.a(i2, i8 + 1, i8 + 15, true)) {
                            return;
                        } else {
                            d.this.J = false;
                        }
                    }
                    d.this.E.removeFooterView(d.this.F);
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i4) {
            }
        });
        dialogA.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.samsungapps.plasma.d.12
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                d.this.b(i2, 100);
            }
        });
        dialogA.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.samsungapps.plasma.d.13
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (d.this.J) {
                    d.this.J = false;
                    if (d.this.E != null && d.this.F != null) {
                        d.this.E.removeFooterView(d.this.F);
                    }
                }
                d.this.F = null;
                d.this.E = null;
                d.this.G = null;
                d.this.K = null;
                d.this.H = null;
            }
        });
        dialogA.show();
        return dialogA;
    }

    private Dialog b(final int i2, final ArrayList<g> arrayList) {
        g gVar;
        Dialog dialog = this.L;
        if (dialog != null) {
            dialog.dismiss();
            this.L = null;
        }
        Dialog dialogA = l.a(this.r, l.b.Page);
        dialogA.getWindow().getAttributes().windowAnimations = R.style.Animation.Dialog;
        dialogA.setCancelable(true);
        LinearLayout linearLayoutA = l.a(this.r);
        dialogA.setContentView(linearLayoutA);
        linearLayoutA.addView(l.a(this.r, c.q, new View.OnClickListener() { // from class: com.samsungapps.plasma.d.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.this.L != null) {
                    d.this.L.cancel();
                }
            }
        }));
        LinearLayout linearLayout = new LinearLayout(this.r);
        linearLayout.setOrientation(1);
        linearLayoutA.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(this.r);
        linearLayout2.setBackgroundDrawable(i.d.j(this.r));
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, -1, -2);
        LinearLayout linearLayout3 = new LinearLayout(this.r);
        linearLayout3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(i.a(this.r, 4.0f), i.a(this.r, 10.0f), i.a(this.r, 10.0f), i.a(this.r, 1.0f));
        linearLayout2.addView(linearLayout3, layoutParams);
        LinearLayout linearLayout4 = new LinearLayout(this.r);
        linearLayout4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(i.a(this.r, 5.0f), 0, 0, 0);
        linearLayout3.addView(linearLayout4, layoutParams2);
        TextView textView = new TextView(this.r);
        i.e.a(this.r, textView, 101);
        linearLayout4.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        final TextView textView2 = new TextView(this.r);
        i.e.a(this.r, textView2, 102);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        linearLayout4.addView(textView2, layoutParams3);
        if (!arrayList.isEmpty() && (gVar = arrayList.get(0)) != null) {
            textView.setText(gVar.i());
            textView2.setText(k.a(gVar.j(), gVar.k(), this.R, this.Q, this.S));
        }
        final Button button = new Button(this.r);
        button.setText(c.f);
        i.e.a(this.r, button, 201);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, i.c.c(this.r));
        layoutParams4.setMargins(i.a(this.r, 7.0f), i.a(this.r, 1.0f), i.a(this.r, 7.0f), i.a(this.r, 4.0f));
        layoutParams4.weight = 1.0f;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.samsungapps.plasma.d.15
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.f()) {
                    return;
                }
                if (d.this.U == null) {
                    button.setEnabled(false);
                    return;
                }
                if (!d.this.U.b_()) {
                    button.setEnabled(false);
                    return;
                }
                if (d.this.M != null) {
                    d.this.M.dismiss();
                    d.this.M = null;
                }
                d dVar = d.this;
                dVar.M = dVar.a(dVar.U.e());
                d.this.M.show();
            }
        });
        linearLayout4.addView(button, layoutParams4);
        if (arrayList.isEmpty()) {
            button.setEnabled(false);
        }
        LinearLayout linearLayout5 = new LinearLayout(this.r);
        linearLayout.addView(linearLayout5, -1, -2);
        LinearLayout linearLayout6 = new LinearLayout(this.r);
        linearLayout6.setGravity(16);
        linearLayout6.setBackgroundDrawable(i.d.k(this.r));
        linearLayout5.addView(linearLayout6, -1, i.a(this.r, 28.0f));
        TextView textView3 = new TextView(this.r);
        textView3.setText(c.Y);
        i.e.a(this.r, textView3, Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams5.setMargins(i.a(this.r, 13.0f), 0, i.a(this.r, 4.0f), 0);
        linearLayout6.addView(textView3, layoutParams5);
        final ListView listView = new ListView(this.r);
        i.e.a(this.r, listView, 801);
        listView.setChoiceMode(1);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.samsungapps.plasma.d.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j2) {
                d.this.U = (g) arrayList.get(i3);
                if (d.this.U == null) {
                    button.setEnabled(false);
                }
                textView2.setText(k.a(d.this.U.j(), d.this.U.k(), d.this.R, d.this.Q, d.this.S));
            }
        });
        ViewGroup.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        linearLayout.addView(listView, layoutParams6);
        View linearLayout7 = new LinearLayout(this.r);
        linearLayout7.setBackgroundDrawable(i.d.l(this.r));
        linearLayout.addView(linearLayout7, new LinearLayout.LayoutParams(-1, -2));
        TextView textView4 = new TextView(this.r);
        i.e.a(this.r, textView4, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        linearLayout.addView(textView4, layoutParams6);
        listView.setEmptyView(textView4);
        listView.setAdapter((ListAdapter) new ArrayAdapter<g>(this.r, R.layout.simple_list_item_single_choice, arrayList) { // from class: com.samsungapps.plasma.d.3
            private boolean c = false;

            /* renamed from: com.samsungapps.plasma.d$3$a */
            public class a extends LinearLayout implements Checkable {
                private Checkable b;

                public a(Context context, Checkable checkable) {
                    super(context);
                    this.b = checkable;
                }

                @Override // android.widget.Checkable
                public boolean isChecked() {
                    Checkable checkable = this.b;
                    if (checkable == null) {
                        return false;
                    }
                    return checkable.isChecked();
                }

                @Override // android.widget.Checkable
                public void setChecked(boolean z) {
                    Checkable checkable = this.b;
                    if (checkable == null) {
                        return;
                    }
                    checkable.setChecked(z);
                }

                @Override // android.widget.Checkable
                public void toggle() {
                    Checkable checkable = this.b;
                    if (checkable == null) {
                        return;
                    }
                    checkable.toggle();
                }
            }

            private View a(Context context) {
                CheckedTextView checkedTextView = new CheckedTextView(context);
                a aVar = new a(context, checkedTextView);
                aVar.setOrientation(0);
                aVar.setLayoutParams(new AbsListView.LayoutParams(-1, i.c.a(context)));
                int iA = i.a(context, 6.0f);
                aVar.setPadding(iA, iA, iA, iA);
                TextView textView5 = new TextView(context);
                textView5.setPadding(i.a(context, 6.0f), 0, 0, 0);
                textView5.setGravity(16);
                i.e.a(context, textView5, 103);
                aVar.addView(textView5, new LinearLayout.LayoutParams(0, -1, 1.0f));
                checkedTextView.setGravity(21);
                checkedTextView.setCheckMarkDrawable(i.d.am(context));
                aVar.addView(checkedTextView, -2, -2);
                b bVar = new b();
                bVar.b = textView5;
                aVar.setTag(bVar);
                return aVar;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i3, View view, ViewGroup viewGroup) {
                if (view == null) {
                    view = a(viewGroup.getContext());
                }
                b bVar = (b) view.getTag();
                if (bVar != null) {
                    g gVar2 = (g) getItem(i3);
                    if (gVar2 != null) {
                        bVar.b.setText(gVar2.a());
                    }
                    if (!this.c && i3 == 0) {
                        listView.setItemChecked(i3, true);
                        this.c = true;
                        d.this.U = gVar2;
                    }
                }
                return view;
            }

            /* renamed from: com.samsungapps.plasma.d$3$b */
            public class b {
                private TextView b = null;

                public b() {
                }
            }
        });
        dialogA.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.samsungapps.plasma.d.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                int iIntValue = ((Integer) d.this.B.get(Integer.valueOf(i2))).intValue();
                d dVar = d.this;
                if (iIntValue != 103) {
                    dVar.b(i2, 100);
                } else if (dVar.C.containsKey(Integer.valueOf(i2))) {
                    d.this.C.remove(Integer.valueOf(i2));
                }
            }
        });
        dialogA.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.samsungapps.plasma.d.5
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                d.this.L = null;
            }
        });
        dialogA.show();
        return dialogA;
    }

    private void c(int i2, p pVar) {
        if (pVar == null) {
            return;
        }
        ArrayList<HashMap<String, String>> arrayListD = pVar.d();
        if (arrayListD != null) {
            for (int i3 = 0; i3 < arrayListD.size() && i3 <= 0; i3++) {
                HashMap<String, String> map = arrayListD.get(i3);
                if (map != null) {
                    this.t = g ? h : map.get("countryURL");
                    this.T = map.get("countryCode");
                    this.Q = k.c(map.get("currencyUnitPrecedes")) == 1;
                    this.R = k.c(map.get("currencyUnitHasPenny")) == 1;
                    this.S = k.c(map.get("currencyUnitDivision")) == 1;
                }
            }
        }
        g();
        o oVar = this.u;
        if (oVar != null) {
            a(i2, oVar, (j) this, false);
            this.u = null;
        }
    }

    private void d(int i2, p pVar) {
        if (pVar == null) {
            return;
        }
        if (!this.B.containsKey(Integer.valueOf(i2))) {
            a.a("transactionId not found in API funtion map.");
            return;
        }
        ArrayList<ItemInformation> arrayList = new ArrayList<>();
        ArrayList<HashMap<String, String>> arrayListD = pVar.d();
        if (arrayListD != null) {
            for (int i3 = 0; i3 < arrayListD.size(); i3++) {
                HashMap<String, String> map = arrayListD.get(i3);
                if (map != null) {
                    ItemInformation itemInformation = new ItemInformation();
                    String str = map.get("currencyUnit");
                    itemInformation.setCurrencyUnit(str);
                    itemInformation.setCurrencyUnitPrecedes(this.Q);
                    itemInformation.setCurrencyUnitHasPenny(this.R);
                    itemInformation.setItemDescription(map.get("itemDesc"));
                    itemInformation.setItemId(map.get("itemID"));
                    itemInformation.setItemName(map.get("itemName"));
                    double dB = k.b(map.get("itemPrice"));
                    itemInformation.setItemPrice(dB);
                    itemInformation.a(k.a(dB, str, this.R, this.Q, this.S));
                    itemInformation.setItemDownloadUrl(k.d(map.get("itemDownloadUrl")));
                    itemInformation.setItemImageUrl(k.d(map.get("itemImageUrl")));
                    itemInformation.setReserved1(map.get("reserved1"));
                    itemInformation.setReserved2(map.get("reserved2"));
                    itemInformation.a(pVar.e());
                    arrayList.add(itemInformation);
                }
            }
        }
        if (this.B.get(Integer.valueOf(i2)).intValue() != 103) {
            this.B.remove(Integer.valueOf(i2));
            e eVar = this.v;
            if (eVar != null) {
                eVar.a(i2, 0, arrayList);
                return;
            }
            return;
        }
        if (this.I) {
            this.I = false;
            this.H = arrayList;
            this.K = a(i2, arrayList);
        } else if (this.E != null) {
            try {
                this.H.addAll(arrayList);
                this.G.notifyDataSetChanged();
                if (this.E.getFooterViewsCount() > 0) {
                    this.E.removeFooterView(this.F);
                }
                this.J = false;
            } catch (Exception e2) {
                a.a(e2);
            }
        }
    }

    private void e(int i2, p pVar) {
        if (pVar == null) {
            return;
        }
        ArrayList<HashMap<String, String>> arrayListD = pVar.d();
        ArrayList<PurchasedItemInformation> arrayList = new ArrayList<>();
        if (arrayListD != null) {
            for (int i3 = 0; i3 < arrayListD.size(); i3++) {
                HashMap<String, String> map = arrayListD.get(i3);
                if (map != null) {
                    PurchasedItemInformation purchasedItemInformation = new PurchasedItemInformation();
                    String str = map.get("currencyUnit");
                    purchasedItemInformation.setCurrencyUnit(str);
                    purchasedItemInformation.setCurrencyUnitPrecedes(this.Q);
                    purchasedItemInformation.setCurrencyUnitHasPenny(this.R);
                    purchasedItemInformation.setItemDescription(map.get("itemDesc"));
                    purchasedItemInformation.setItemId(map.get("itemID"));
                    purchasedItemInformation.setItemName(map.get("itemName"));
                    double dB = k.b(map.get("itemPrice"));
                    purchasedItemInformation.setItemPrice(dB);
                    purchasedItemInformation.a(k.a(dB, str, this.R, this.Q, this.S));
                    purchasedItemInformation.setItemDownloadUrl(k.d(map.get("itemDownloadUrl")));
                    purchasedItemInformation.setItemImageUrl(k.d(map.get("itemImageUrl")));
                    purchasedItemInformation.setReserved1(map.get("reserved1"));
                    purchasedItemInformation.setReserved2(map.get("reserved2"));
                    purchasedItemInformation.setPurchaseDate(k.e(map.get("purchaseDate")));
                    purchasedItemInformation.setPaymentId(map.get("paymentID"));
                    arrayList.add(purchasedItemInformation);
                }
            }
        }
        this.B.remove(Integer.valueOf(i2));
        e eVar = this.v;
        if (eVar != null) {
            eVar.b(i2, 0, arrayList);
        }
    }

    private void f(int i2, p pVar) {
        g gVar;
        if (pVar == null) {
            return;
        }
        ArrayList<HashMap<String, String>> arrayListD = pVar.d();
        ArrayList<g> arrayList = new ArrayList<>();
        if (arrayListD == null || arrayListD.size() <= 0) {
            b(i2, Plasma.STATUS_CODE_PAYMENTMETHODNOTFOUND);
            return;
        }
        for (int i3 = 0; i3 < arrayListD.size(); i3++) {
            HashMap<String, String> map = arrayListD.get(i3);
            if (map != null) {
                String str = map.get("paymentMethod");
                String name = d.class.getPackage().getName();
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(name);
                stringBuffer.append(".");
                stringBuffer.append(str);
                stringBuffer.append("PaymentMethod");
                try {
                    gVar = (g) Class.forName(stringBuffer.toString()).newInstance();
                } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
                    a.a(e2);
                    gVar = null;
                }
                if (gVar != null) {
                    gVar.a(this);
                    gVar.a(this.r);
                    gVar.b(str);
                    gVar.j(d());
                    gVar.b(i2);
                    gVar.i(this.C.get(Integer.valueOf(i2)));
                    gVar.c(map.get("Company"));
                    gVar.g(this.T);
                    gVar.d(map.get("itemName"));
                    gVar.a(k.b(map.get("itemPrice")));
                    gVar.e(map.get("currencyUnit"));
                    gVar.a(this.R);
                    gVar.b(this.Q);
                    gVar.c(this.S);
                    gVar.f(map.get("paymentTypeId"));
                    gVar.h(map.get("list"));
                    arrayList.add(gVar);
                }
            }
        }
        this.L = b(i2, arrayList);
    }

    private void g() {
        b bVar;
        if (this.N == null || (bVar = this.s) == null) {
            return;
        }
        int iB = bVar.b();
        int iC = this.s.c();
        String strE = this.s.e();
        SharedPreferences.Editor editorEdit = this.N.edit();
        editorEdit.putInt(af, iB);
        editorEdit.putInt(ag, iC);
        editorEdit.putString(ah, strE);
        editorEdit.putString(ad, this.t);
        editorEdit.putString(ae, this.T);
        editorEdit.putBoolean(ai, b);
        editorEdit.putBoolean(aj, this.Q);
        editorEdit.putBoolean(ak, this.R);
        editorEdit.putBoolean(al, this.S);
        editorEdit.commit();
    }

    private void h() {
        SharedPreferences sharedPreferences = this.N;
        if (sharedPreferences == null || this.s == null) {
            return;
        }
        int i2 = sharedPreferences.getInt(af, 0);
        int i3 = this.N.getInt(ag, 0);
        String string = this.N.getString(ah, "");
        boolean z = this.N.getBoolean(ai, false);
        this.T = this.N.getString(ae, null);
        int iB = this.s.b();
        int iC = this.s.c();
        String strE = this.s.e();
        if (i2 != iB || i3 != iC || !string.equals(strE) || z != b || this.T == null || g) {
            SharedPreferences.Editor editorEdit = this.N.edit();
            editorEdit.remove(ad);
            editorEdit.commit();
        }
        this.t = this.N.getString(ad, null);
        this.Q = this.N.getBoolean(aj, true);
        this.R = this.N.getBoolean(ak, true);
        this.S = this.N.getBoolean(al, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0142, code lost:
    
        if (r2 == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0144, code lost:
    
        r2.close();
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x014b, code lost:
    
        if (r2 == null) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void i() throws Throwable {
        FileInputStream fileInputStream;
        if (this.s == null) {
            return;
        }
        boolean z = true;
        if (new File("/sdcard/go_to_andromeda.test").exists()) {
            b = true;
        }
        File file = new File("/sdcard/saconfig.ini");
        if (!file.exists()) {
            return;
        }
        FileInputStream fileInputStream2 = null;
        fileInputStream2 = null;
        fileInputStream2 = null;
        try {
            try {
                try {
                    FileInputStream fileInputStream3 = new FileInputStream(file);
                    try {
                        try {
                            Properties properties = new Properties();
                            properties.load(fileInputStream3);
                            a = k.c(properties.getProperty("C32")) > 0;
                            f = k.c(properties.getProperty("C50")) > 0;
                            boolean z2 = k.c(properties.getProperty("C46")) > 0;
                            c = z2;
                            if (z2) {
                                try {
                                    d = k.c(properties.getProperty("C47"));
                                    e = properties.getProperty("C48").trim();
                                } catch (Exception e2) {
                                    a.a(e2);
                                    a.a("Can't initialize forced mode. Config value is wrong.");
                                    c = false;
                                }
                            }
                            int iC = k.c(properties.getProperty("C1"));
                            if (iC <= 0) {
                                z = false;
                            }
                            g = z;
                            if (z) {
                                try {
                                    h = properties.getProperty("C4").trim();
                                    i = properties.getProperty("C16").trim();
                                } catch (Exception e3) {
                                    a.a(e3);
                                    a.a("Can't initialize staging mode. Config value is wrong.");
                                    g = false;
                                }
                            }
                            String property = properties.getProperty("C9");
                            FileInputStream fileInputStream4 = iC;
                            if (property != null) {
                                String strTrim = property.trim();
                                int length = strTrim.length();
                                fileInputStream4 = length;
                                if (length > 0) {
                                    b bVar = this.s;
                                    bVar.a(strTrim);
                                    fileInputStream4 = bVar;
                                }
                            }
                            int iC2 = k.c(properties.getProperty("C10"));
                            FileInputStream fileInputStream5 = fileInputStream4;
                            if (iC2 >= 0) {
                                b bVar2 = this.s;
                                bVar2.a(iC2);
                                fileInputStream5 = bVar2;
                            }
                            int iC3 = k.c(properties.getProperty("C11"));
                            FileInputStream fileInputStream6 = fileInputStream5;
                            if (iC3 >= 0) {
                                b bVar3 = this.s;
                                bVar3.b(iC3);
                                fileInputStream6 = bVar3;
                            }
                            String property2 = properties.getProperty("C13");
                            FileInputStream fileInputStream7 = fileInputStream6;
                            if (property2 != null) {
                                String strTrim2 = property2.trim();
                                int length2 = strTrim2.length();
                                fileInputStream7 = length2;
                                if (length2 > 0) {
                                    b bVar4 = this.s;
                                    bVar4.c(strTrim2);
                                    fileInputStream7 = bVar4;
                                }
                            }
                            String property3 = properties.getProperty("C12");
                            if (property3 != null) {
                                String strTrim3 = property3.trim();
                                if (strTrim3.length() > 0) {
                                    this.s.d(strTrim3);
                                }
                            }
                            fileInputStream3.close();
                            fileInputStream2 = fileInputStream7;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream2 = fileInputStream3;
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException e4) {
                        e = e4;
                        fileInputStream2 = fileInputStream3;
                        a.a(e);
                        fileInputStream = fileInputStream2;
                    } catch (IOException e5) {
                        e = e5;
                        fileInputStream2 = fileInputStream3;
                        a.a(e);
                        fileInputStream = fileInputStream2;
                    }
                } catch (IOException unused2) {
                }
            } catch (FileNotFoundException e6) {
                e = e6;
            } catch (IOException e7) {
                e = e7;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean c() {
        return b() != 0;
    }

    private boolean c(int i2) {
        o oVar = new o();
        oVar.b(j);
        oVar.a(n);
        HashMap<String, String> map = new HashMap<>();
        String str = String.format("%d", Integer.valueOf(this.s.b()));
        if (b) {
            str = "000";
        }
        map.put("latestCountryCode", str);
        map.put("whoAmI", "odc");
        oVar.a(map);
        this.t = Y;
        return a(i2, oVar, (j) this, false);
    }

    private boolean c(int i2, int i3, int i4) {
        return a(i2, i3, i4, false);
    }

    public Dialog a(int i2, String str, DialogInterface.OnDismissListener onDismissListener) {
        l.a aVar = l.a.None;
        l.a aVar2 = i2 != 0 ? l.a.Warning : l.a.Information;
        if (str == null || str.length() <= 0) {
            str = c.O;
        }
        final Dialog dialogA = l.a(this.r, l.b.Popup);
        LinearLayout linearLayout = new LinearLayout(this.r);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundDrawable(i.d.g(this.r));
        dialogA.setContentView(linearLayout);
        linearLayout.addView(l.a(this.r, "", aVar2));
        ScrollView scrollView = new ScrollView(this.r);
        scrollView.setVerticalFadingEdgeEnabled(true);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, -2, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(this.r);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundDrawable(i.d.h(this.r));
        scrollView.addView(linearLayout2, -1, -2);
        TextView textView = new TextView(this.r);
        i.e.a(this.r, textView, Sdk.SDKError.Reason.INVALID_ASSET_URL_VALUE);
        textView.setText(str);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iA = i.a(this.r, 17.0f);
        int iA2 = i.a(this.r, 22.0f);
        layoutParams.setMargins(iA, iA2, iA, iA2);
        linearLayout2.addView(textView, layoutParams);
        h hVar = new h(this.r, false);
        hVar.a(new View.OnClickListener() { // from class: com.samsungapps.plasma.d.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Dialog dialog = dialogA;
                if (dialog == null || !dialog.isShowing()) {
                    return;
                }
                dialogA.dismiss();
            }
        });
        linearLayout.addView(hVar);
        if (onDismissListener != null) {
            dialogA.setOnDismissListener(onDismissListener);
        }
        return dialogA;
    }

    public Dialog a(View view) {
        return a(view, l.b.Page);
    }

    public Dialog a(View view, l.b bVar) {
        if (view == null) {
            return null;
        }
        Dialog dialogA = l.a(this.r, bVar);
        dialogA.setCancelable(true);
        dialogA.setContentView(view);
        return dialogA;
    }

    public b e() {
        return this.s;
    }

    public void a() {
        Dialog dialog = this.M;
        if (dialog != null) {
            dialog.dismiss();
            this.M = null;
        }
    }

    @Override // com.samsungapps.plasma.j
    public void a(int i2, int i3) {
        b(i2, 200);
    }

    @Override // com.samsungapps.plasma.j
    public void a(int i2, int i3, int i4, String str) {
        b(i2, i4);
    }

    public void a(int i2, int i3, PurchaseTicket purchaseTicket) {
        e eVar = this.v;
        if (eVar != null) {
            eVar.a(i2, i3, purchaseTicket);
        } else {
            a.a("MotorListener is null");
        }
    }

    public void a(int i2, int i3, String str) {
        Integer numRemove = this.y.remove(Integer.valueOf(i2));
        int iIntValue = numRemove.intValue();
        int iIntValue2 = this.A.remove(Integer.valueOf(i2)).intValue();
        j jVarRemove = this.z.remove(Integer.valueOf(i2));
        ProgressDialog progressDialogRemove = this.D.remove(Integer.valueOf(i2));
        if (progressDialogRemove != null) {
            progressDialogRemove.dismiss();
        }
        a.a(String.format("Network status code : %d", Integer.valueOf(i3)));
        if (i3 != 200) {
            jVarRemove.a(iIntValue, iIntValue2);
            return;
        }
        p pVarA = n.a(str);
        if (pVarA == null) {
            jVarRemove.a(iIntValue, iIntValue2, Plasma.STATUS_CODE_SERVICEUNAVAILABLE, null);
        } else if (pVarA.h() == 0) {
            jVarRemove.a(iIntValue, pVarA);
        } else {
            a.a(String.format("[%d] %s (%d)", numRemove, pVarA.j(), Integer.valueOf(pVarA.i())));
            jVarRemove.a(iIntValue, iIntValue2, pVarA.i(), pVarA.j());
        }
    }

    @Override // com.samsungapps.plasma.j
    public void a(int i2, p pVar) {
        if (pVar == null) {
            return;
        }
        int iC = pVar.c();
        if (iC == j) {
            c(i2, pVar);
            return;
        }
        if (iC == k) {
            e(i2, pVar);
        } else if (iC == l) {
            d(i2, pVar);
        } else {
            if (iC != m) {
                return;
            }
            f(i2, pVar);
        }
    }

    public void a(boolean z) {
        this.O = z;
    }

    public boolean a(int i2) {
        this.I = true;
        this.B.put(Integer.valueOf(i2), 103);
        return c(i2, 1, 15);
    }

    public boolean a(int i2, int i3, int i4) {
        this.B.put(Integer.valueOf(i2), 100);
        return c(i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i2, int i3, int i4, boolean z) {
        o oVar = new o();
        oVar.b(l);
        oVar.a(p);
        HashMap<String, String> map = new HashMap<>();
        map.put("guid", d());
        map.put("imei", this.s.a());
        map.put("startNum", String.valueOf(i3));
        map.put("endNum", String.valueOf(i4));
        map.put("resultCode", String.valueOf(b()));
        oVar.a(map);
        return a(i2, oVar, this, z);
    }

    public boolean a(int i2, o oVar, j jVar, boolean z) {
        return a(i2, oVar, jVar, z, 0);
    }

    public boolean a(int i2, o oVar, j jVar, boolean z, int i3) {
        if (oVar == null || jVar == null) {
            return false;
        }
        if (this.t == null && oVar.c() != j) {
            this.u = oVar;
            return c(i2);
        }
        int i4 = this.x;
        this.x = i4 + 1;
        oVar.a(i4);
        String strA = n.a(oVar, this.s);
        if (strA.length() <= 0) {
            return false;
        }
        if (this.O && !z) {
            this.D.put(Integer.valueOf(i4), ProgressDialog.show(this.r, "", c.L, true));
        }
        String strReplaceFirst = this.t;
        if (oVar.e() && !g) {
            strReplaceFirst = strReplaceFirst.replaceFirst("^http[s]?://", "https://");
        }
        f fVar = new f(new Handler() { // from class: com.samsungapps.plasma.d.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                d.this.a(message.what, message.arg1, (String) message.obj);
            }
        });
        fVar.a(i4);
        fVar.a(strReplaceFirst);
        fVar.b(strA);
        fVar.a(oVar.e());
        fVar.b(i3);
        fVar.start();
        this.y.put(Integer.valueOf(i4), Integer.valueOf(i2));
        this.A.put(Integer.valueOf(i4), Integer.valueOf(oVar.c()));
        this.z.put(Integer.valueOf(i4), jVar);
        return true;
    }

    public boolean a(int i2, String str) {
        this.B.put(Integer.valueOf(i2), 102);
        this.C.put(Integer.valueOf(i2), str);
        return b(i2, str);
    }

    public static boolean f() {
        if (V) {
            return true;
        }
        V = true;
        new Timer(true).schedule(new TimerTask() { // from class: com.samsungapps.plasma.d.7
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                boolean unused = d.V = false;
            }
        }, 1000L);
        return false;
    }

    public String d() {
        return c ? e : this.w;
    }

    private boolean d(int i2, int i3, int i4) {
        o oVar = new o();
        oVar.b(k);
        oVar.a(o);
        HashMap<String, String> map = new HashMap<>();
        map.put("guid", d());
        map.put("imei", this.s.a());
        map.put("startNum", String.valueOf(i3));
        map.put("endNum", String.valueOf(i4));
        map.put("resultCode", String.valueOf(b()));
        oVar.a(map);
        return a(i2, oVar, (j) this, false);
    }

    public int b() {
        return c ? d : this.P;
    }

    public void b(int i2) {
        this.P = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2, int i3) {
        Context context;
        String str;
        Dialog dialog = this.L;
        if (dialog != null) {
            dialog.dismiss();
            this.L = null;
        }
        Dialog dialog2 = this.K;
        if (dialog2 != null) {
            dialog2.dismiss();
            this.K = null;
        }
        Dialog dialog3 = this.M;
        if (dialog3 != null) {
            dialog3.dismiss();
            this.M = null;
        }
        int iA = k.a(i3);
        switch (this.B.remove(Integer.valueOf(i2)).intValue()) {
            case 100:
                e eVar = this.v;
                if (eVar != null) {
                    eVar.a(i2, iA, (ArrayList<ItemInformation>) null);
                    if (b || f) {
                        context = this.r;
                        str = String.format("Plasma Status Code : onItemInformationListReceived(%d)", Integer.valueOf(iA));
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 101:
                e eVar2 = this.v;
                if (eVar2 != null) {
                    eVar2.b(i2, iA, null);
                    if (b || f) {
                        context = this.r;
                        str = String.format("Plasma Status Code : onPurchasedItemInformationListReceived(%d)", Integer.valueOf(iA));
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 102:
                if (this.B.containsKey(Integer.valueOf(i2))) {
                    this.C.remove(Integer.valueOf(i2));
                }
                e eVar3 = this.v;
                if (eVar3 != null) {
                    eVar3.a(i2, iA, (PurchasedItemInformation) null);
                    if (b || f) {
                        context = this.r;
                        str = String.format("Plasma Status Code : onPurchaseItemFinished(%d)", Integer.valueOf(iA));
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 103:
                if (this.B.containsKey(Integer.valueOf(i2))) {
                    this.C.remove(Integer.valueOf(i2));
                }
                e eVar4 = this.v;
                if (eVar4 != null) {
                    eVar4.a(i2, iA, (PurchasedItemInformation) null);
                    if (b || f) {
                        context = this.r;
                        str = String.format("Plasma Status Code : onPurchaseItemFinished(%d)", Integer.valueOf(iA));
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            default:
                return;
        }
        Toast.makeText(context, str, 1).show();
    }

    public void b(int i2, p pVar) {
        if (pVar == null) {
            return;
        }
        Dialog dialog = this.L;
        PurchasedItemInformation purchasedItemInformation = null;
        if (dialog != null) {
            dialog.dismiss();
            this.L = null;
        }
        Dialog dialog2 = this.K;
        if (dialog2 != null) {
            dialog2.dismiss();
            this.K = null;
        }
        Dialog dialog3 = this.M;
        if (dialog3 != null) {
            dialog3.dismiss();
            this.M = null;
        }
        ArrayList<HashMap<String, String>> arrayListD = pVar.d();
        if (arrayListD != null) {
            for (int i3 = 0; i3 < arrayListD.size() && i3 <= 0; i3++) {
                HashMap<String, String> map = arrayListD.get(i3);
                if (map != null) {
                    purchasedItemInformation = new PurchasedItemInformation();
                    String str = map.get("currencyUnit");
                    purchasedItemInformation.setCurrencyUnit(str);
                    purchasedItemInformation.setCurrencyUnitPrecedes(this.Q);
                    purchasedItemInformation.setCurrencyUnitHasPenny(this.R);
                    purchasedItemInformation.setItemDescription(map.get("itemDesc"));
                    purchasedItemInformation.setItemId(map.get("itemID"));
                    purchasedItemInformation.setItemName(map.get("itemName"));
                    double dB = k.b(map.get("itemPrice"));
                    purchasedItemInformation.setItemPrice(dB);
                    purchasedItemInformation.a(k.a(dB, str, this.R, this.Q, this.S));
                    purchasedItemInformation.setItemDownloadUrl(k.d(map.get("itemDownloadUrl")));
                    purchasedItemInformation.setItemImageUrl(k.d(map.get("itemImageUrl")));
                    purchasedItemInformation.setReserved1(map.get("reserved1"));
                    purchasedItemInformation.setReserved2(map.get("reserved2"));
                    purchasedItemInformation.setPurchaseDate(k.e(map.get("purchaseDate")));
                    purchasedItemInformation.setPaymentId(map.get("paymentID"));
                }
            }
        }
        this.C.remove(Integer.valueOf(i2));
        this.B.remove(Integer.valueOf(i2));
        e eVar = this.v;
        if (eVar != null) {
            eVar.a(i2, 0, purchasedItemInformation);
        }
    }

    public boolean b(int i2, int i3, int i4) {
        this.B.put(Integer.valueOf(i2), 101);
        return d(i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(int i2, String str) {
        o oVar = new o();
        oVar.b(m);
        oVar.a(q);
        HashMap<String, String> map = new HashMap<>();
        map.put("itemID", str);
        map.put("itemGroupID", d());
        map.put("mode", String.valueOf(b()));
        oVar.a(map);
        return a(i2, oVar, (j) this, false);
    }
}
