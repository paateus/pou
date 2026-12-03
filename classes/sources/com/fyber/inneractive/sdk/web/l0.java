package com.fyber.inneractive.sdk.web;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l0 implements View.OnTouchListener {
    public final k0 a;
    public float b;
    public float c;
    public final float d;

    public l0(k0 k0Var, Context context) {
        this.a = k0Var;
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.a != null) {
            if (motionEvent.getActionMasked() == 0) {
                ((i) this.a).i();
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
            } else if (motionEvent.getActionMasked() == 3) {
                ((i) this.a).i();
                this.c = -1.0f;
                this.b = -1.0f;
            } else if (motionEvent.getActionMasked() == 1) {
                float f = this.b;
                if (f >= 0.0f && this.c >= 0.0f) {
                    float fRound = Math.round(Math.abs(f - motionEvent.getX()));
                    float fRound2 = Math.round(Math.abs(this.c - motionEvent.getY()));
                    float f2 = this.d;
                    if (fRound < f2 && fRound2 < f2) {
                        i iVar = (i) this.a;
                        iVar.getClass();
                        IAlog.a("IAWebViewController onClicked()", new Object[0]);
                        if (iVar.l != null) {
                            IAlog.e("Native click detected in time. Processing pending click", new Object[0]);
                            iVar.l.d();
                            d dVar = iVar.m;
                            if (dVar != null) {
                                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar);
                            }
                            iVar.l = null;
                            iVar.i();
                        } else {
                            if (iVar.n != null) {
                                com.fyber.inneractive.sdk.util.r.b.postDelayed(iVar.n, IAConfigManager.Q.u.b.a("click_timeout", 1000, 1000));
                            }
                            iVar.j = true;
                        }
                    }
                    this.b = -1.0f;
                    this.c = -1.0f;
                }
            }
        }
        return false;
    }
}
