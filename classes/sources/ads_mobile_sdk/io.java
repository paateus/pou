package ads_mobile_sdk;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import defpackage.d94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class io extends ou {
    public final Context l;
    public final km m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io(Context context, ex0 ex0Var, km kmVar, o20 o20Var, d94 d94Var, g83 g83Var, f0 f0Var) {
        super(d94Var, o20Var, g83Var, ex0Var, f0Var);
        context.getClass();
        ex0Var.getClass();
        kmVar.getClass();
        o20Var.getClass();
        d94Var.getClass();
        g83Var.getClass();
        f0Var.getClass();
        this.l = context;
        this.m = kmVar;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.AUDIO;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        defpackage.lo1 lo1Var;
        Double d;
        Double dB;
        AudioManager audioManager = (AudioManager) this.l.getSystemService(AudioManager.class);
        int streamVolume = audioManager.getStreamVolume(3);
        ex0 ex0Var = this.f;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:normalized_device_volume:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
            int streamMinVolume = Build.VERSION.SDK_INT >= 28 ? audioManager.getStreamMinVolume(3) : 0;
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamMinVolume > streamVolume || streamVolume > streamMaxVolume) {
                dB = fn.b(-2.0d);
            } else {
                dB = fn.b(streamMinVolume == streamMaxVolume ? 1.0d : ((int) (((streamVolume - streamMinVolume) / (streamMaxVolume - streamMinVolume)) * 100.0d)) / 100.0d);
            }
            d = dB;
            lo1Var = new defpackage.lo1(fn.c(streamMinVolume), fn.c(streamMaxVolume));
        } else {
            lo1Var = null;
            d = null;
        }
        int mode = audioManager.getMode();
        boolean zIsMusicActive = audioManager.isMusicActive();
        boolean zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
        int ringerMode = audioManager.getRingerMode();
        int streamVolume2 = audioManager.getStreamVolume(2);
        km kmVar = this.m;
        return new q01(new ho(mode, zIsMusicActive, zIsSpeakerphoneOn, streamVolume, lo1Var, ringerMode, streamVolume2, kmVar.c, kmVar.d, d));
    }
}
