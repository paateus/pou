package com.android.billingclient.api;

import ads_mobile_sdk.fh;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzke;
import com.google.android.gms.internal.play_billing.zzkg;
import com.google.android.gms.internal.play_billing.zzla;
import com.google.android.gms.internal.play_billing.zzld;
import defpackage.lh4;
import defpackage.m10;
import defpackage.qh4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ProxyBillingActivity extends Activity {
    public ResultReceiver a;
    public boolean b;
    public boolean c;
    public int d;
    public long e;
    public boolean f;
    public o g;
    public lh4 h;

    public final zzjs a(int i, Intent intent) {
        return intent == null ? i != -1 ? i != 0 ? i != 3 ? i != 4 ? zzjs.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : zzjs.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE : zzjs.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE : zzjs.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : zzjs.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : intent.getExtras() == null ? zzjs.NULL_BUNDLE_IN_ACTIVITY_RESULT : i == 5 ? zzjs.PLAY_STORE_ON_CREATE_RUNTIME_EXCEPTION : zzjs.REASON_UNSPECIFIED;
    }

    public final boolean b(Bundle bundle) {
        if (bundle != null) {
            return bundle.containsKey("in_app_message_result_receiver");
        }
        if (getIntent() == null) {
            return false;
        }
        return getIntent().hasExtra("IN_APP_MESSAGE_INTENT");
    }

    public final boolean c(int i, Intent intent) {
        return !a(i, intent).equals(zzjs.REASON_UNSPECIFIED);
    }

    public final boolean d() {
        return this.g != null;
    }

    public final Intent e(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent f(zzjs zzjsVar, long j, boolean z) {
        Intent intentG = g();
        if (!z) {
            intentG.putExtra("RESPONSE_CODE", 6);
            intentG.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
            BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
            builderNewBuilder.setResponseCode(6);
            builderNewBuilder.setDebugMessage("An internal error occurred.");
            BillingResult billingResultBuild = builderNewBuilder.build();
            int i = zzdc.zza;
            intentG.putExtra("FAILURE_LOGGING_PAYLOAD", zzdc.zzb(zzjsVar, 2, billingResultBuild, null, zzjz.BROADCAST_ACTION_UNSPECIFIED).a());
        } else if (d() && this.g.a() != null) {
            BillingResult billingResultA = this.g.a();
            intentG.putExtra("RESPONSE_CODE", billingResultA.getResponseCode());
            intentG.putExtra("DEBUG_MESSAGE", billingResultA.getDebugMessage());
        } else if (d() && !this.g.c()) {
            intentG.putExtra("RESPONSE_CODE", 3);
            intentG.putExtra("DEBUG_MESSAGE", "Play Store is blocked.");
            BillingResult.Builder builderNewBuilder2 = BillingResult.newBuilder();
            builderNewBuilder2.setResponseCode(3);
            builderNewBuilder2.setDebugMessage("Play Store is blocked.");
            BillingResult billingResultBuild2 = builderNewBuilder2.build();
            zzjs zzjsVar2 = zzjs.PLAY_STORE_APP_BLOCKED;
            int i2 = zzdc.zza;
            intentG.putExtra("FAILURE_LOGGING_PAYLOAD", zzdc.zzb(zzjsVar2, 2, billingResultBuild2, null, zzjz.BROADCAST_ACTION_UNSPECIFIED).a());
        }
        intentG.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentG.putExtra("billingClientTransactionId", j);
        intentG.putExtra("wasServiceAutoReconnected", this.f);
        return intentG;
    }

    public final Intent g() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003b A[Catch: all -> 0x0022, TRY_ENTER, TryCatch #1 {all -> 0x0022, blocks: (B:5:0x001d, B:29:0x0067, B:21:0x0033, B:24:0x003b, B:26:0x005e, B:25:0x004d), top: B:31:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:5:0x001d, B:29:0x0067, B:21:0x0033, B:24:0x003b, B:26:0x005e, B:25:0x004d), top: B:31:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h() throws Throwable {
        ProxyBillingActivity proxyBillingActivity;
        boolean z;
        try {
            try {
                this.g = new o(this.h);
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
                intentFilter.addAction("com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION");
                proxyBillingActivity = this;
                try {
                    m10.j(proxyBillingActivity, this.g, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, 2);
                    return;
                } catch (NoSuchMethodError e) {
                    e = e;
                    Throwable th = e;
                    proxyBillingActivity.g = null;
                    z = th instanceof NoSuchMethodError;
                    lh4 lh4Var = proxyBillingActivity.h;
                    if (z) {
                        zzla zzlaVarE = zzld.E();
                        zzlaVarE.s(1);
                        lh4Var.f((zzld) zzlaVarE.j());
                    } else {
                        zzla zzlaVarE2 = zzld.E();
                        zzlaVarE2.s(2);
                        lh4Var.f((zzld) zzlaVarE2.j());
                    }
                    com.google.android.gms.internal.play_billing.zzc.o("ProxyBillingActivity", "Failed to register receiver.", th);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    Throwable th2 = e;
                    proxyBillingActivity.g = null;
                    z = th2 instanceof NoSuchMethodError;
                    lh4 lh4Var2 = proxyBillingActivity.h;
                    if (z) {
                    }
                    com.google.android.gms.internal.play_billing.zzc.o("ProxyBillingActivity", "Failed to register receiver.", th2);
                    return;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (NoSuchMethodError e3) {
            e = e3;
            proxyBillingActivity = this;
            Throwable th22 = e;
            proxyBillingActivity.g = null;
            z = th22 instanceof NoSuchMethodError;
            lh4 lh4Var22 = proxyBillingActivity.h;
            if (z) {
            }
            com.google.android.gms.internal.play_billing.zzc.o("ProxyBillingActivity", "Failed to register receiver.", th22);
            return;
        } catch (RuntimeException e4) {
            e = e4;
            proxyBillingActivity = this;
            Throwable th222 = e;
            proxyBillingActivity.g = null;
            z = th222 instanceof NoSuchMethodError;
            lh4 lh4Var222 = proxyBillingActivity.h;
            if (z) {
            }
            com.google.android.gms.internal.play_billing.zzc.o("ProxyBillingActivity", "Failed to register receiver.", th222);
            return;
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        Intent intentG;
        int iA;
        super.onActivityResult(i, i2, intent);
        if (i != 100) {
            if (i != 110) {
                if (i == 101) {
                    int i3 = com.google.android.gms.internal.play_billing.zzc.a;
                    if (intent == null) {
                        com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivity", "Got null intent!");
                        intent = null;
                        iA = 0;
                    } else {
                        iA = com.google.android.gms.internal.play_billing.zzc.a(intent.getExtras(), "ProxyBillingActivity");
                    }
                    ResultReceiver resultReceiver = this.a;
                    if (resultReceiver != null) {
                        resultReceiver.send(iA, intent != null ? intent.getExtras() : null);
                    }
                } else {
                    com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i + "; skipping...");
                }
                this.b = false;
                if (d()) {
                    this.g.b();
                }
                finish();
            }
            z = intent != null;
        } else if (intent == null) {
        }
        int responseCode = com.google.android.gms.internal.play_billing.zzc.i(intent, "ProxyBillingActivity").getResponseCode();
        int i4 = -1;
        if (i2 != -1) {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivity", "Activity finished with resultCode " + i2 + " and billing's responseCode: " + responseCode);
            i4 = i2;
            if (true == z) {
                com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivity", "Got null data with resultCode " + i4 + "!");
            } else if (intent.getExtras() == null) {
                com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivity", "Got null bundle!");
            }
            if (c(i4, intent)) {
                String string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentG = e(string);
                    intentG.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentG = g();
                    intentG.putExtras(intent.getExtras());
                    intentG.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentG.putExtra("billingClientTransactionId", this.e);
                intentG.putExtra("wasServiceAutoReconnected", this.f);
            } else {
                intentG = f(a(i4, intent), this.e, intent == null);
            }
            if (i == 110) {
                intentG.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentG);
        } else {
            if (responseCode != 0) {
                i2 = -1;
                com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivity", "Activity finished with resultCode " + i2 + " and billing's responseCode: " + responseCode);
                i4 = i2;
            }
            if (true == z) {
            }
            if (c(i4, intent)) {
            }
            if (i == 110) {
            }
            sendBroadcast(intentG);
        }
        this.b = false;
        if (d()) {
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        int i;
        PendingIntent pendingIntent;
        Bundle bundle2;
        Bundle bundle3;
        super.onCreate(bundle);
        if (!b(bundle)) {
            try {
                i = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                com.google.android.gms.internal.play_billing.zzc.o("ProxyBillingActivity", "Failed to get package info for current package.", e);
                i = -1;
            }
            if (this.h == null) {
                Context applicationContext = getApplicationContext();
                zzke zzkeVarO = zzkg.O();
                zzkeVarO.z(getPackageName());
                zzkeVarO.G("9.1.0");
                zzkeVarO.t(i);
                zzkeVarO.s(Build.VERSION.SDK_INT);
                zzkeVarO.y(926300087L);
                this.h = new qh4(applicationContext, (zzkg) zzkeVarO.j());
            }
            h();
        }
        if (bundle != null) {
            com.google.android.gms.internal.play_billing.zzc.m("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.b = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.a = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.c = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.d = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.e = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.zzc.m("ProxyBillingActivity", "Launching Play Store billing flow");
        this.d = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.c = true;
                this.d = fh.k1;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.a = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.d = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.e = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.b = true;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 36) {
                bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(3).toBundle();
            } else {
                if (i2 < 34) {
                    bundle2 = null;
                    startIntentSenderForResult(pendingIntent.getIntentSender(), this.d, new Intent(), 0, 0, 0, bundle2);
                }
                bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
            }
            bundle2 = bundle3;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.d, new Intent(), 0, 0, 0, bundle2);
        } catch (IntentSender.SendIntentException e2) {
            com.google.android.gms.internal.play_billing.zzc.o("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e2);
            ResultReceiver resultReceiver = this.a;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentF = f(zzjs.INTENT_SENDER_EXCEPTION, this.e, false);
                if (this.c) {
                    intentF.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentF);
            }
            this.b = false;
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        BillingResult billingResultA;
        super.onDestroy();
        if (d()) {
            billingResultA = this.g.a();
            try {
                unregisterReceiver(this.g);
            } catch (RuntimeException e) {
                com.google.android.gms.internal.play_billing.zzc.o("ProxyBillingActivity", "Failed to unregister receiver.", e);
            }
        } else {
            billingResultA = null;
        }
        if (isFinishing() && this.b) {
            Intent intentG = g();
            if (billingResultA != null) {
                intentG.putExtra("RESPONSE_CODE", billingResultA.getResponseCode());
                intentG.putExtra("DEBUG_MESSAGE", billingResultA.getDebugMessage());
            } else {
                intentG.putExtra("RESPONSE_CODE", 1);
                intentG.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            }
            if (this.c) {
                intentG.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i = this.d;
            if (i == 110 || i == 100) {
                intentG.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentG.putExtra("billingClientTransactionId", this.e);
            }
            sendBroadcast(intentG);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.a;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.b);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.c);
        bundle.putInt("activity_code", this.d);
        bundle.putLong("billingClientTransactionId", this.e);
        bundle.putBoolean("wasServiceAutoReconnected", this.f);
    }
}
