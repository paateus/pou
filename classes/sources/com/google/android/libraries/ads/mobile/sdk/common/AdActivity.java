package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.as3;
import ads_mobile_sdk.f01;
import ads_mobile_sdk.i0;
import ads_mobile_sdk.k0;
import ads_mobile_sdk.vf0;
import ads_mobile_sdk.ws3;
import ads_mobile_sdk.zz0;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import defpackage.ec3;
import defpackage.vp3;
import defpackage.z94;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdActivity extends ComponentActivity {
    public vp3 a;

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        b21 b21Var;
        Bundle bundle2;
        super.onCreate(bundle);
        ec3.a.getClass();
        if (!zz0.b.b()) {
            finish();
            return;
        }
        Bundle extras = getIntent().getExtras();
        Integer numValueOf = (extras == null || (bundle2 = extras.getBundle("ad_activity_delegate_bundle")) == null) ? null : Integer.valueOf(bundle2.getInt("ad_activity_delegate"));
        if (numValueOf == null) {
            ((as3) ((z94) ((vf0) zz0.a()).F.get())).a("AdActivityMissingDelegateKey", (Throwable) new Exception("AdActivityMissingDelegateKey"));
            f01.a("Could not retrieve AdActivityDelegate key", (Throwable) null);
            finish();
            return;
        }
        i0 i0Var = (i0) ((k0) ((vf0) zz0.a()).S.get()).d.remove(numValueOf);
        if (i0Var != null && (b21Var = i0Var.b) != null) {
            a.a(b21Var, (CancellationException) null, 1, (Object) null);
        }
        vp3 vp3Var = i0Var != null ? i0Var.a : null;
        if (vp3Var == null) {
            ((as3) ((z94) ((vf0) zz0.a()).F.get())).a("AdActivityMissingDelegate", (Throwable) new Exception("AdActivityMissingDelegate"));
            f01.a("No AdActivityDelegate associated with key", (Throwable) null);
            finish();
            return;
        }
        this.a = vp3Var;
        requestWindowFeature(1);
        try {
            getWindow().getDecorView().getClass();
            vp3Var.a(this);
        } catch (Exception e) {
            ec3.a.getClass();
            ((as3) ((z94) ((vf0) zz0.a()).F.get())).a("AdActivityDecorViewWorkaround", (Throwable) e);
            f01.a("Failed to get DecorView", e);
            o20 o20Var = (o20) ((vf0) zz0.a()).u.get();
            a aVar = new a(vp3Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(aVar, null), 2, (Object) null);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.onDestroy();
        }
        this.a = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.onPause();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.c();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.onResume();
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.a();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.onStop();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.b();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.e();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(View view) {
        super.setContentView(view);
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.e();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        vp3 vp3Var = this.a;
        if (vp3Var != null) {
            vp3Var.e();
        }
    }
}
