package me.pou.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.net.Uri;
import android.os.IBinder;
import android.preference.PreferenceManager;
import android.provider.Settings;
import com.unity3d.services.UnityAdsConstants;
import defpackage.g33;
import defpackage.jz1;
import defpackage.ml1;
import defpackage.nl1;
import defpackage.ol1;
import defpackage.xz1;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class NotificationsService extends Service {
    public static long b;
    public static long c;
    public Timer a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends TimerTask {
        public final /* synthetic */ Context a;
        public final /* synthetic */ NotificationManager b;
        public final /* synthetic */ NotificationsService c;

        public a(NotificationsService notificationsService, Context context, NotificationManager notificationManager) {
            this.a = context;
            this.b = notificationManager;
            this.c = notificationsService;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            int i4;
            Notification.Builder builder;
            try {
                Calendar calendar = Calendar.getInstance();
                if (calendar.get(11) < 7 || calendar.get(11) >= 22 || System.currentTimeMillis() - NotificationsService.b <= 43200000) {
                    return;
                }
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
                if (defaultSharedPreferences.getBoolean("disableNotifications", false)) {
                    this.c.stopSelf();
                    return;
                }
                zp2 zp2Var = new zp2(true);
                if (zp2Var.f(defaultSharedPreferences.getString("state", ""), 4, 285)) {
                    zp2Var.l(System.currentTimeMillis() / 1000.0d, (g33) null);
                    boolean z = zp2Var.w;
                    if (!z && (zp2Var.x == 100.0d || !zp2Var.y)) {
                        i = jz1.d;
                        i2 = xz1.D3;
                        i3 = xz1.E3;
                        i4 = xz1.F3;
                    } else if (zp2Var.p < 50.0d) {
                        i = jz1.b;
                        i2 = xz1.M3;
                        i3 = xz1.N3;
                        i4 = xz1.O3;
                    } else if (zp2Var.k < 30.0d) {
                        i = jz1.a;
                        i2 = xz1.J3;
                        i3 = xz1.K3;
                        i4 = xz1.L3;
                    } else if (zp2Var.t || zp2Var.r <= 0) {
                        i = jz1.e;
                        i2 = xz1.G3;
                        i3 = xz1.H3;
                        i4 = xz1.I3;
                    } else if (!z || zp2Var.x >= 30.0d) {
                        i = 0;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                    } else {
                        i = jz1.c;
                        i2 = xz1.P3;
                        i3 = xz1.Q3;
                        i4 = xz1.R3;
                    }
                    if (i != 0) {
                        Uri uri = Uri.parse("android.resource://" + App.G0 + "/raw/naaa32");
                        if (App.N0 >= 26) {
                            nl1.a();
                            NotificationChannel notificationChannelA = dl1.a("pou_notif", App.k3(xz1.S3), 3);
                            notificationChannelA.setSound(uri, new AudioAttributes.Builder().setContentType(4).setUsage(6).build());
                            bl1.a(this.b, notificationChannelA);
                            ol1.a();
                            builder = ml1.a(this.a, "pou_notif");
                        } else {
                            builder = new Notification.Builder(this.a);
                        }
                        builder.setSmallIcon(i).setTicker(this.a.getString(i2)).setContentTitle(this.a.getString(i3)).setContentText(this.a.getString(i4));
                        builder.setContentIntent(PendingIntent.getActivity(this.a, 0, new Intent(this.a, (Class<?>) App.class), 67108864));
                        boolean z2 = ((AudioManager) this.c.getSystemService("audio")).getRingerMode() != 2;
                        boolean z3 = Settings.System.getInt(this.c.getContentResolver(), "airplane_mode_on", 0) != 0;
                        if (!defaultSharedPreferences.getBoolean("muteSound", false) && !z2 && !z3) {
                            builder.setSound(uri);
                        }
                        Notification notification = builder.getNotification();
                        if (App.N0 < 23) {
                            notification.icon = i;
                        }
                        notification.flags = 24;
                        notification.ledOnMS = UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT;
                        notification.ledOffMS = UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT;
                        this.b.cancelAll();
                        this.b.notify(1, notification);
                        NotificationsService.b = System.currentTimeMillis();
                        long j = NotificationsService.c + 1;
                        NotificationsService.c = j;
                        if (j == 2) {
                            this.c.stopSelf();
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void e() {
        b = 0L;
        c = 0L;
        Context applicationContext = getApplicationContext();
        NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
        Timer timer = this.a;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.a = timer2;
        try {
            timer2.scheduleAtFixedRate(new a(this, applicationContext, notificationManager), 5000L, 3600000L);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Timer timer = this.a;
        if (timer != null) {
            timer.cancel();
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        e();
        super.onStart(intent, i);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        e();
        return 1;
    }
}
