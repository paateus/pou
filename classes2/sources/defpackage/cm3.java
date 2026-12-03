package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: /content/classes2.dex */
public abstract class cm3 {
    public static wn1 a = wn1.UNKNOWN;

    public class a extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            wn1 wn1Var;
            if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                if (intExtra == 0) {
                    wn1Var = wn1.NOT_DETECTED;
                } else if (intExtra != 1) {
                    return;
                } else {
                    wn1Var = wn1.UNKNOWN;
                }
                wn1 unused = cm3.a = wn1Var;
            }
        }
    }

    public static wn1 a() {
        return tc3.a() != e60.CTV ? wn1.UNKNOWN : a;
    }

    public static void c(Context context) {
        context.registerReceiver(new a(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
    }
}
