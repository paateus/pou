package com.samsungapps.plasma;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /content/classes2.dex */
abstract class g extends j {
    protected static final int J = 3;
    protected static final int K = 5000;
    protected static final int L = 6016;
    protected static final int M = 6020;
    protected static final String N = "getPurchaseID";
    protected static final int O = 3013;
    protected static final int P = 9219;
    protected boolean v;
    protected boolean w;
    protected boolean x;
    protected d o = null;
    protected Context p = null;
    protected String q = null;
    protected String r = null;
    protected String s = null;
    protected double t = -1.0d;
    protected String u = null;
    protected String y = null;
    protected String z = null;
    protected String A = null;
    protected int B = -1;
    protected String C = null;
    protected String D = null;
    protected String E = null;
    protected View F = null;
    protected int G = 0;
    protected String H = null;
    protected int I = 0;

    private void b(int i, p pVar) {
        if (pVar == null) {
            a.a("responseData is null");
            return;
        }
        ArrayList<HashMap<String, String>> arrayListD = pVar.d();
        PurchaseTicket purchaseTicket = null;
        if (arrayListD != null) {
            for (int i2 = 0; i2 < arrayListD.size() && i2 <= 0; i2++) {
                HashMap<String, String> map = arrayListD.get(i2);
                if (map != null) {
                    purchaseTicket = new PurchaseTicket();
                    purchaseTicket.a(this.C);
                    String str = map.get("purchaseID");
                    this.D = str;
                    purchaseTicket.b(str);
                    purchaseTicket.c(map.get("verifyUrl"));
                    purchaseTicket.d(map.get("param1"));
                    purchaseTicket.e(map.get("param2"));
                    purchaseTicket.f(map.get("param3"));
                }
            }
        }
        if (d()) {
            this.o.a(i, 0, purchaseTicket);
        }
    }

    public abstract String a();

    @Override // com.samsungapps.plasma.j
    public void a(int i, int i2, int i3, String str) {
        if (i3 == O) {
            this.o.a(i3, c.ar, (DialogInterface.OnDismissListener) null).show();
            return;
        }
        if (i3 != P) {
            this.o.a(i3, str, (DialogInterface.OnDismissListener) null).show();
            return;
        }
        int i4 = this.G;
        if (i4 >= 3) {
            this.o.a(i3, c.J, (DialogInterface.OnDismissListener) null).show();
            return;
        }
        this.G = i4 + 1;
        a.a("Purchase retry count " + this.G);
        a(this.B, this.C, this.H);
    }

    public abstract String a_();

    public abstract boolean b_();

    public void c(String str) {
        this.r = str;
    }

    public void d(String str) {
        this.s = str;
    }

    public abstract boolean d();

    public abstract View e();

    public void e(String str) {
        this.u = str;
    }

    public void f(String str) {
        this.y = str;
    }

    public String g() {
        return this.q;
    }

    public String h() {
        return this.r;
    }

    public String i() {
        return this.s;
    }

    public double j() {
        return this.t;
    }

    public String k() {
        return this.u;
    }

    public boolean l() {
        return this.v;
    }

    public boolean m() {
        return this.w;
    }

    public boolean n() {
        return this.x;
    }

    public String o() {
        return this.y;
    }

    public String p() {
        return this.z;
    }

    public String q() {
        return this.A;
    }

    public int r() {
        return this.B;
    }

    public String s() {
        return this.C;
    }

    public String t() {
        return this.E;
    }

    public boolean u() {
        return a(this.B, this.C);
    }

    public void v() {
        String strValueOf = this.D;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        this.H = strValueOf;
        this.G = 0;
    }

    public void c(boolean z) {
        this.x = z;
    }

    public void g(String str) {
        this.z = str;
    }

    public void h(String str) {
        this.A = str;
    }

    public void i(String str) {
        this.C = str;
    }

    public void j(String str) {
        this.E = str;
    }

    public void a(double d) {
        this.t = d;
    }

    @Override // com.samsungapps.plasma.j
    public void a(int i, int i2) {
        int i3;
        if (i2 != this.I || (i3 = this.G) >= 3) {
            this.o.a(200, c.s, (DialogInterface.OnDismissListener) null).show();
            return;
        }
        this.G = i3 + 1;
        a.a("Purchase retry count " + this.G);
        a(this.B, this.C, this.H);
    }

    @Override // com.samsungapps.plasma.j
    public void a(int i, p pVar) {
        if (pVar == null) {
            return;
        }
        int iC = pVar.c();
        if (iC == L) {
            this.o.b(i, pVar);
        } else {
            if (iC != M) {
                return;
            }
            b(i, pVar);
        }
    }

    public void a(Context context) {
        this.p = context;
    }

    public void a(d dVar) {
        this.o = dVar;
    }

    public void a(boolean z) {
        this.v = z;
    }

    private boolean a(int i, String str) {
        o oVar = new o();
        oVar.b(M);
        oVar.a(N);
        HashMap<String, String> map = new HashMap<>();
        map.put("imei", this.o.e().a());
        map.put("itemID", str);
        map.put("timeStamp", String.valueOf(System.currentTimeMillis()));
        oVar.a(map);
        return this.o.a(i, oVar, (j) this, false);
    }

    public boolean a(int i, String str, String str2) {
        o oVar = new o();
        oVar.a(true);
        oVar.b(L);
        oVar.a("checkPurchasedItem");
        HashMap<String, String> map = new HashMap<>();
        map.put("itemID", str);
        map.put("imei", this.o.e().a());
        map.put("transID", str2);
        map.put("mode", String.valueOf(this.o.b()));
        oVar.a(map);
        return this.o.a(i, oVar, (j) this, false, 5000);
    }

    public void b(int i) {
        this.B = i;
    }

    public void b(String str) {
        this.q = str;
    }

    public void b(boolean z) {
        this.w = z;
    }
}
