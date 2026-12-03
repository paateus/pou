package com.samsungapps.plasma;

import java.util.ArrayList;

/* loaded from: /content/classes2.dex */
public interface PlasmaListener {
    void onItemInformationListReceived(int i, int i2, ArrayList<ItemInformation> arrayList);

    void onPurchaseItemFinished(int i, int i2, PurchasedItemInformation purchasedItemInformation);

    void onPurchaseItemInitialized(int i, int i2, PurchaseTicket purchaseTicket);

    void onPurchasedItemInformationListReceived(int i, int i2, ArrayList<PurchasedItemInformation> arrayList);
}
