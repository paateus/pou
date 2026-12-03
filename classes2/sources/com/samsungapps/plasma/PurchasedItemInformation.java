package com.samsungapps.plasma;

import java.util.Date;

/* loaded from: /content/classes2.dex */
public final class PurchasedItemInformation extends ItemInformation {
    private String a = null;
    private Date b = null;

    public String getPaymentId() {
        return this.a;
    }

    public Date getPurchaseDate() {
        return this.b;
    }

    @Deprecated
    public void setPaymentId(String str) {
        this.a = str;
    }

    @Deprecated
    public void setPurchaseDate(Date date) {
        this.b = date;
    }
}
