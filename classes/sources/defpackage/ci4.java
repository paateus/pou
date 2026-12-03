package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.DeveloperProvidedBillingDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.UserChoiceDetails;
import com.android.billingclient.api.m;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzca;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjz;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ci4 extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ di4 c;

    public ci4(di4 di4Var, boolean z) {
        Objects.requireNonNull(di4Var);
        this.c = di4Var;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter, String str) {
        ci4 ci4Var;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    ci4Var = this;
                    context.registerReceiver(ci4Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    ci4Var = this;
                    context.registerReceiver(ci4Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                ci4Var.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void c(Context context) {
        if (!this.a) {
            zzc.n("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.a = false;
        }
    }

    public final void d(Bundle bundle, BillingResult billingResult, int i, zzjz zzjzVar, long j, boolean z) {
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            di4 di4Var = this.c;
            if (byteArray != null) {
                di4Var.e.m(zzjl.J(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j, z);
            } else {
                di4Var.e.m(zzdc.zzb(zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i, billingResult, null, zzjzVar), j, z);
            }
        } catch (Throwable unused) {
            zzc.n("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        zzjz zzjzVar;
        int i;
        int i2;
        BillingResult billingResultI;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                zzjzVar = (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) ? zzjz.ALTERNATIVE_BILLING_ACTION : zzjz.BROADCAST_ACTION_UNSPECIFIED;
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                zzjzVar = zzjz.LOCAL_PURCHASES_UPDATED_ACTION;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            zzjzVar = zzjz.PURCHASES_UPDATED_ACTION;
        }
        zzjz zzjzVar2 = zzjzVar;
        zzjz zzjzVar3 = zzjz.LOCAL_PURCHASES_UPDATED_ACTION;
        if (zzjzVar2.equals(zzjzVar3) || zzjzVar2.equals(zzjz.ALTERNATIVE_BILLING_ACTION)) {
            i = 2;
            i2 = 2;
        } else {
            i2 = zzjzVar2.equals(zzjz.PURCHASES_UPDATED_ACTION) ? 32 : 1;
            i = 2;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            zzc.n("BillingBroadcastManager", "Bundle is null.");
            di4 di4Var = this.c;
            lh4 lh4Var = di4Var.e;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            BillingResult billingResult = m.h;
            lh4Var.l(zzdc.zzb(zzjsVar, i2, billingResult, null, zzjzVar2));
            if (di4Var.b != null) {
                di4Var.b.onPurchasesUpdated(billingResult, null);
                return;
            }
            return;
        }
        if (i2 == i) {
            int i3 = zzc.a;
            BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
            builderNewBuilder.setResponseCode(zzc.b(intent.getExtras(), "BillingBroadcastManager"));
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                zzc.n("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    zzc.m("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                    builderNewBuilder.setOnPurchasesUpdatedSubResponseCode(iIntValue);
                    builderNewBuilder.setDebugMessage(zzc.j(intent.getExtras(), "BillingBroadcastManager"));
                    billingResultI = builderNewBuilder.build();
                } else {
                    zzc.n("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            iIntValue = 0;
            builderNewBuilder.setOnPurchasesUpdatedSubResponseCode(iIntValue);
            builderNewBuilder.setDebugMessage(zzc.j(intent.getExtras(), "BillingBroadcastManager"));
            billingResultI = builderNewBuilder.build();
        } else {
            billingResultI = zzc.i(intent, "BillingBroadcastManager");
        }
        long j = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (zzjzVar2.equals(zzjz.PURCHASES_UPDATED_ACTION) || zzjzVar2.equals(zzjzVar3)) {
            BillingResult billingResult2 = billingResultI;
            di4 di4Var2 = this.c;
            List<Purchase> listL = zzc.l(extras, di4Var2.i);
            if (billingResult2.getResponseCode() == 0) {
                di4Var2.e.g(zzdc.zzc(i2, zzjzVar2), j, z);
            } else {
                d(extras, billingResult2, i2, zzjzVar2, j, z);
            }
            di4Var2.b.onPurchasesUpdated(billingResult2, listL);
            return;
        }
        if (zzjzVar2.equals(zzjz.ALTERNATIVE_BILLING_ACTION)) {
            if (billingResultI.getResponseCode() != 0) {
                BillingResult billingResult3 = billingResultI;
                d(extras, billingResult3, i2, zzjzVar2, j, z);
                this.c.b.onPurchasesUpdated(billingResult3, zzca.q());
                return;
            }
            di4 di4Var3 = this.c;
            if (di4Var3.c == null && di4Var3.d == null) {
                zzc.n("BillingBroadcastManager", "No valid alternative billing listener is registered.");
                lh4 lh4Var2 = di4Var3.e;
                zzjs zzjsVar2 = zzjs.NULL_DEVELOPER_MANAGED_BILLING_LISTENER;
                BillingResult billingResult4 = m.h;
                lh4Var2.m(zzdc.zzb(zzjsVar2, i2, billingResult4, null, zzjzVar2), j, z);
                di4Var3.b.onPurchasesUpdated(billingResult4, zzca.q());
                return;
            }
            String string = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
            if (string == null) {
                zzc.n("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                lh4 lh4Var3 = di4Var3.e;
                zzjs zzjsVar3 = zzjs.MISSING_ALTERNATIVE_BILLING_USER_CHOICE_DATA;
                BillingResult billingResult5 = m.h;
                lh4Var3.m(zzdc.zzb(zzjsVar3, i2, billingResult5, null, zzjzVar2), j, z);
                di4Var3.b.onPurchasesUpdated(billingResult5, zzca.q());
                return;
            }
            try {
                if (di4Var3.c != null) {
                    di4Var3.c.userSelectedAlternativeBilling(new UserChoiceDetails(string));
                } else {
                    di4Var3.d.onUserSelectedDeveloperBilling(new DeveloperProvidedBillingDetails(string));
                }
                this.c.e.g(zzdc.zzc(i2, zzjzVar2), j, z);
            } catch (JSONException unused) {
                zzc.n("BillingBroadcastManager", String.format("Error when parsing invalid user choice data: [%s]", string));
                di4 di4Var4 = this.c;
                lh4 lh4Var4 = di4Var4.e;
                zzjs zzjsVar4 = zzjs.INVALID_ALTERNATIVE_BILLING_USER_CHOICE_DATA;
                BillingResult billingResult6 = m.h;
                lh4Var4.m(zzdc.zzb(zzjsVar4, i2, billingResult6, null, zzjzVar2), j, z);
                di4Var4.b.onPurchasesUpdated(billingResult6, zzca.q());
            }
        }
    }
}
