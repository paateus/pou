package defpackage;

import android.media.MediaPlayer;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class pf1 {
    public static float d = 0.3f;
    public App a;
    public MediaPlayer b;
    public float c;

    public pf1(App app) {
        this.a = app;
    }

    public void a() {
        try {
            this.b.pause();
        } catch (Exception unused) {
        }
    }

    public void b(int i) {
        if (i == 0) {
            return;
        }
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
                this.b = null;
            } catch (Exception unused) {
            }
        }
        try {
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this.a, i);
            this.b = mediaPlayerCreate;
            mediaPlayerCreate.setLooping(true);
            MediaPlayer mediaPlayer2 = this.b;
            float f = this.c;
            mediaPlayer2.setVolume(f, f);
            this.b.start();
        } catch (Exception unused2) {
        }
    }

    public void c() {
        try {
            this.b.release();
            this.b = null;
        } catch (Exception unused) {
        }
    }

    public void d() {
        try {
            this.b.start();
        } catch (Exception unused) {
        }
    }

    public void e(float f) {
        try {
            this.c = f;
            MediaPlayer mediaPlayer = this.b;
            if (mediaPlayer != null) {
                mediaPlayer.setVolume(f, f);
            }
        } catch (Exception unused) {
        }
    }

    public void f() {
        try {
            this.b.stop();
            this.b.release();
            this.b = null;
        } catch (Exception unused) {
        }
    }
}
