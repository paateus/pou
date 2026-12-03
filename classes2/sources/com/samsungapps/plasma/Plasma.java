package com.samsungapps.plasma;

import android.app.Activity;
import java.util.ArrayList;

/* loaded from: /content/classes2.dex */
public final class Plasma extends e {
    public static final int STATUS_CODE_BILLINGFAILED = 9299;
    public static final int STATUS_CODE_CANCEL = 100;

    @Deprecated
    public static final int STATUS_CODE_INVALIDACCOUNT = 9211;

    @Deprecated
    public static final int STATUS_CODE_INVALIDCREDITCARD = 9205;
    public static final int STATUS_CODE_ITEMGROUPIDNOTFOUND = 9201;
    public static final int STATUS_CODE_ITEMIDNOTFOUND = 9207;
    public static final int STATUS_CODE_NETWORKERROR = 200;

    @Deprecated
    public static final int STATUS_CODE_PAYMENTIDNOTFOUND = 9203;
    public static final int STATUS_CODE_PAYMENTMETHODNOTFOUND = 9213;
    public static final int STATUS_CODE_PROCESSERROR = 9000;
    public static final int STATUS_CODE_SERVICEUNAVAILABLE = 9200;
    public static final int STATUS_CODE_SUCCESS = 0;
    public static final int STATUS_CODE_WRONGPARAM = 9100;
    public static final int VERSION = 19500;
    static final String a = "Plasma";
    private d b;
    private PlasmaListener c = null;

    public Plasma(String str, Activity activity) {
        this.b = null;
        this.b = new d(this, str, activity);
    }

    @Override // com.samsungapps.plasma.e
    public void a(int i, int i2, PurchaseTicket purchaseTicket) {
        PlasmaListener plasmaListener = this.c;
        if (plasmaListener == null) {
            return;
        }
        plasmaListener.onPurchaseItemInitialized(i, i2, purchaseTicket);
    }

    @Override // com.samsungapps.plasma.e
    public void b(int i, int i2, ArrayList<PurchasedItemInformation> arrayList) {
        PlasmaListener plasmaListener = this.c;
        if (plasmaListener == null) {
            return;
        }
        plasmaListener.onPurchasedItemInformationListReceived(i, i2, arrayList);
    }

    public boolean requestItemInformationList(int i, int i2, int i3) {
        d dVar = this.b;
        if (dVar == null) {
            return false;
        }
        return dVar.a(i, i2, i3);
    }

    public boolean requestPurchaseItem(int i) {
        d dVar = this.b;
        if (dVar == null) {
            return false;
        }
        return dVar.a(i);
    }

    public boolean requestPurchasedItemInformationList(int i, int i2, int i3) {
        d dVar = this.b;
        if (dVar == null) {
            return false;
        }
        return dVar.b(i, i2, i3);
    }

    public void setDeveloperFlag(int i) {
        d dVar = this.b;
        if (dVar == null) {
            return;
        }
        dVar.b(i);
    }

    public void setPlasmaListener(PlasmaListener plasmaListener) {
        this.c = plasmaListener;
    }

    public void setShowProgressDialog(boolean z) {
        d dVar = this.b;
        if (dVar == null) {
            return;
        }
        dVar.a(z);
    }

    @Override // com.samsungapps.plasma.e
    public void a(int i, int i2, PurchasedItemInformation purchasedItemInformation) {
        PlasmaListener plasmaListener = this.c;
        if (plasmaListener == null) {
            return;
        }
        plasmaListener.onPurchaseItemFinished(i, i2, purchasedItemInformation);
    }

    @Override // com.samsungapps.plasma.e
    public void a(int i, int i2, ArrayList<ItemInformation> arrayList) {
        PlasmaListener plasmaListener = this.c;
        if (plasmaListener == null) {
            return;
        }
        plasmaListener.onItemInformationListReceived(i, i2, arrayList);
    }

    public boolean requestPurchaseItem(int i, String str) {
        d dVar = this.b;
        if (dVar == null) {
            return false;
        }
        return dVar.a(i, str);
    }
}
