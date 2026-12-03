package com.unity3d.ads.core.data.datasource;

import android.database.ContentObserver;
import android.provider.Settings;
import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import defpackage.b12;
import defpackage.bn0;
import defpackage.c12;
import defpackage.j03;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.n32;
import defpackage.os;
import defpackage.r10;
import defpackage.r40;
import defpackage.rx1;
import defpackage.tx1;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1", f = "AndroidDynamicDeviceInfoDataSource.kt", l = {642}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1 extends lt2 implements bn0 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidDynamicDeviceInfoDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1(AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = androidDynamicDeviceInfoDataSource;
    }

    public static j03 f(AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource, AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1 androidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1) {
        androidDynamicDeviceInfoDataSource.getContext().getContentResolver().unregisterContentObserver(androidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1);
        return j03.a;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1 androidDynamicDeviceInfoDataSource$volumeSettingsChange$1 = new AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1(this.this$0, r10Var);
        androidDynamicDeviceInfoDataSource$volumeSettingsChange$1.L$0 = obj;
        return androidDynamicDeviceInfoDataSource$volumeSettingsChange$1;
    }

    @Override // defpackage.bn0
    public final Object invoke(tx1 tx1Var, r10 r10Var) {
        return ((AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1) create(tx1Var, r10Var)).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.database.ContentObserver, com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1] */
    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = xz0.f();
        int i = this.label;
        if (i == 0) {
            n32.b(obj);
            final tx1 tx1Var = (tx1) this.L$0;
            final b12 b12Var = new b12();
            double streamVolume = this.this$0.getStreamVolume(3);
            b12Var.a = streamVolume;
            os.b(tx1Var, new VolumeSettingsChange.VolumeChange(streamVolume));
            final c12 c12Var = new c12();
            int ringerMode = this.this$0.getRingerMode();
            c12Var.a = ringerMode;
            os.b(tx1Var, new VolumeSettingsChange.MuteChange(ringerMode == 0));
            final AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource = this.this$0;
            final ?? r4 = new ContentObserver() { // from class: com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean z) {
                    super.onChange(z);
                    double streamVolume2 = androidDynamicDeviceInfoDataSource.getStreamVolume(3);
                    b12 b12Var2 = b12Var;
                    if (streamVolume2 != b12Var2.a) {
                        b12Var2.a = streamVolume2;
                        os.b(tx1Var, new VolumeSettingsChange.VolumeChange(streamVolume2));
                    }
                    int ringerMode2 = androidDynamicDeviceInfoDataSource.getRingerMode();
                    c12 c12Var2 = c12Var;
                    if (ringerMode2 != c12Var2.a) {
                        c12Var2.a = ringerMode2;
                        os.b(tx1Var, new VolumeSettingsChange.MuteChange(ringerMode2 == 0));
                    }
                }
            };
            this.this$0.getContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, r4);
            final AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource2 = this.this$0;
            lm0 lm0Var = new lm0() { // from class: com.unity3d.ads.core.data.datasource.a
                @Override // defpackage.lm0
                public final Object invoke() {
                    return AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1.f(androidDynamicDeviceInfoDataSource2, r4);
                }
            };
            this.label = 1;
            if (rx1.a(tx1Var, lm0Var, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
