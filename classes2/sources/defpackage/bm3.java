package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: /content/classes2.dex */
public abstract class bm3 {
    public static vn1 a = vn1.UNKNOWN;

    public class a extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            vn1 vn1Var;
            if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                if (intExtra == 0) {
                    vn1Var = vn1.NOT_DETECTED;
                } else if (intExtra != 1) {
                    return;
                } else {
                    vn1Var = vn1.UNKNOWN;
                }
                vn1 unused = bm3.a = vn1Var;
            }
        }
    }

    public static vn1 a() {
        return ed3.a() != d60.CTV ? vn1.UNKNOWN : a;
    }

    public static void c(Context context) {
        context.registerReceiver(new a(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
    }
}
