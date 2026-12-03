package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.gms.internal.play_billing.zzjs;
import defpackage.b3;
import defpackage.c3;
import defpackage.v2;
import defpackage.x2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ProxyBillingActivityV2 extends ComponentActivity {
    public c3 a;
    public c3 b;
    public c3 c;
    public c3 d;
    public c3 e;
    public c3 f;
    public ResultReceiver g;
    public ResultReceiver h;
    public ResultReceiver i;
    public ResultReceiver j;
    public ResultReceiver k;
    public ResultReceiver l;

    public static final v2 q() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            return v2.a().b(3);
        }
        if (i >= 34) {
            return v2.a().b(1);
        }
        return null;
    }

    public final void k(ActivityResult activityResult) {
        Intent intentA = activityResult.a();
        int responseCode = com.google.android.gms.internal.play_billing.zzc.i(intentA, "ProxyBillingActivityV2").getResponseCode();
        ResultReceiver resultReceiver = this.g;
        if (resultReceiver != null) {
            resultReceiver.send(responseCode, intentA == null ? null : intentA.getExtras());
        }
        if (activityResult.b() != -1 || responseCode != 0) {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + activityResult.b() + " and billing's responseCode: " + responseCode);
        }
        finish();
    }

    public final void l(ActivityResult activityResult) {
        Intent intentA = activityResult.a();
        int responseCode = com.google.android.gms.internal.play_billing.zzc.i(intentA, "ProxyBillingActivityV2").getResponseCode();
        ResultReceiver resultReceiver = this.k;
        if (resultReceiver != null) {
            resultReceiver.send(responseCode, intentA == null ? null : intentA.getExtras());
        }
        if (activityResult.b() != -1 || responseCode != 0) {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivityV2", "Billing program info dialog finished with resultCode " + activityResult.b() + " and billing's responseCode: " + responseCode);
        }
        finish();
    }

    public final void m(ActivityResult activityResult) {
        Intent intentA = activityResult.a();
        int responseCode = com.google.android.gms.internal.play_billing.zzc.i(intentA, "ProxyBillingActivityV2").getResponseCode();
        ResultReceiver resultReceiver = this.h;
        if (resultReceiver != null) {
            resultReceiver.send(responseCode, intentA == null ? null : intentA.getExtras());
        }
        if (activityResult.b() != -1 || responseCode != 0) {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivityV2", String.format("External offer dialog finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(activityResult.b()), Integer.valueOf(responseCode)));
        }
        finish();
    }

    public final void n(ActivityResult activityResult) {
        Intent intentA = activityResult.a();
        Bundle extras = intentA == null ? null : intentA.getExtras();
        if (activityResult.b() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivityV2", String.format("External offer flow finished with resultCode: %s", Integer.valueOf(activityResult.b())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", zzjs.ERROR_IN_ACTIVITY_RESULT.zza());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("External offer flow finished with error resultCode: %s", Integer.valueOf(activityResult.b())));
        }
        int responseCode = com.google.android.gms.internal.play_billing.zzc.i(intentA, "ProxyBillingActivityV2").getResponseCode();
        ResultReceiver resultReceiver = this.i;
        if (resultReceiver != null) {
            resultReceiver.send(responseCode, extras);
        } else {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (responseCode != 0) {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivityV2", String.format("External offer flow finished with billing responseCode: %s", Integer.valueOf(responseCode)));
        }
        finish();
    }

    public final void o(ActivityResult activityResult) {
        Intent intentA = activityResult.a();
        Bundle extras = intentA == null ? null : intentA.getExtras();
        if (activityResult.b() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivityV2", String.format("Launch external link flow finished with resultCode: %s", Integer.valueOf(activityResult.b())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", zzjs.ERROR_IN_ACTIVITY_RESULT.zza());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("Launch external link flow finished with error resultCode: %s", Integer.valueOf(activityResult.b())));
        }
        int responseCode = com.google.android.gms.internal.play_billing.zzc.i(intentA, "ProxyBillingActivityV2").getResponseCode();
        ResultReceiver resultReceiver = this.j;
        if (resultReceiver != null) {
            resultReceiver.send(responseCode, extras);
        } else {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
        }
        if (responseCode != 0) {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivityV2", String.format("Launch external link flow finished with billing responseCode: %s", Integer.valueOf(responseCode)));
        }
        finish();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a = registerForActivityResult(new b3(), new x2() { // from class: com.android.billingclient.api.zzed
            @Override // defpackage.x2
            public final void onActivityResult(Object obj) {
                this.zza.k((ActivityResult) obj);
            }
        });
        this.b = registerForActivityResult(new b3(), new x2() { // from class: com.android.billingclient.api.zzee
            @Override // defpackage.x2
            public final void onActivityResult(Object obj) {
                this.zza.m((ActivityResult) obj);
            }
        });
        this.c = registerForActivityResult(new b3(), new x2() { // from class: com.android.billingclient.api.zzef
            @Override // defpackage.x2
            public final void onActivityResult(Object obj) {
                this.zza.n((ActivityResult) obj);
            }
        });
        this.d = registerForActivityResult(new b3(), new x2() { // from class: com.android.billingclient.api.zzeg
            @Override // defpackage.x2
            public final void onActivityResult(Object obj) {
                this.zza.o((ActivityResult) obj);
            }
        });
        this.e = registerForActivityResult(new b3(), new x2() { // from class: com.android.billingclient.api.zzeh
            @Override // defpackage.x2
            public final void onActivityResult(Object obj) {
                this.zza.l((ActivityResult) obj);
            }
        });
        this.f = registerForActivityResult(new b3(), new x2() { // from class: com.android.billingclient.api.zzei
            @Override // defpackage.x2
            public final void onActivityResult(Object obj) {
                this.zza.p((ActivityResult) obj);
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.g = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.h = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.i = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.j = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
            }
            if (bundle.containsKey("billing_program_information_dialog_result_receiver")) {
                this.k = (ResultReceiver) bundle.getParcelable("billing_program_information_dialog_result_receiver");
            }
            if (bundle.containsKey("subscription_management_action_result_receiver")) {
                this.l = (ResultReceiver) bundle.getParcelable("subscription_management_action_result_receiver");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.zzc.m("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.g = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            this.a.b(new IntentSenderRequest.a(pendingIntent).a(), q());
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.h = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            this.b.b(new IntentSenderRequest.a(pendingIntent2).a(), q());
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.i = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            this.c.b(new IntentSenderRequest.a(pendingIntent3).a(), q());
            return;
        }
        if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.j = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            this.d.b(new IntentSenderRequest.a(pendingIntent4).a(), q());
        } else if (getIntent().hasExtra("billing_program_information_dialog_pending_intent")) {
            PendingIntent pendingIntent5 = (PendingIntent) getIntent().getParcelableExtra("billing_program_information_dialog_pending_intent");
            this.k = (ResultReceiver) getIntent().getParcelableExtra("billing_program_information_dialog_result_receiver");
            this.e.b(new IntentSenderRequest.a(pendingIntent5).a(), q());
        } else if (getIntent().hasExtra("SUBSCRIPTION_MANAGEMENT_INTENT")) {
            PendingIntent pendingIntent6 = (PendingIntent) getIntent().getParcelableExtra("SUBSCRIPTION_MANAGEMENT_INTENT");
            this.l = (ResultReceiver) getIntent().getParcelableExtra("subscription_management_action_result_receiver");
            this.f.b(new IntentSenderRequest.a(pendingIntent6).a(), q());
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.g;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.h;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.i;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.j;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
        ResultReceiver resultReceiver5 = this.k;
        if (resultReceiver5 != null) {
            bundle.putParcelable("billing_program_information_dialog_result_receiver", resultReceiver5);
        }
        ResultReceiver resultReceiver6 = this.l;
        if (resultReceiver6 != null) {
            bundle.putParcelable("subscription_management_action_result_receiver", resultReceiver6);
        }
    }

    public final void p(ActivityResult activityResult) {
        Intent intentA = activityResult.a();
        int responseCode = com.google.android.gms.internal.play_billing.zzc.i(intentA, "ProxyBillingActivityV2").getResponseCode();
        ResultReceiver resultReceiver = this.l;
        if (resultReceiver != null) {
            resultReceiver.send(responseCode, intentA == null ? null : intentA.getExtras());
        }
        if (activityResult.b() != -1 || responseCode != 0) {
            com.google.android.gms.internal.play_billing.zzc.n("ProxyBillingActivityV2", String.format("Subscription management action finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(activityResult.b()), Integer.valueOf(responseCode)));
        }
        finish();
    }
}
