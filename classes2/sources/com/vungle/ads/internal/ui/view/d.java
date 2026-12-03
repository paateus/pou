package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.n1;
import com.vungle.ads.internal.ui.view.d;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.nativead.NativeVideoListener;
import defpackage.h02;
import defpackage.j03;
import defpackage.l32;
import defpackage.lm0;
import defpackage.n32;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class d extends FrameLayout implements TextureView.SurfaceTextureListener {
    public boolean a;
    public final ViewTreeObserver.OnScrollChangedListener b;
    public final ViewTreeObserver.OnGlobalLayoutListener c;
    public float d;
    public TextureView e;
    public Surface f;
    public MediaPlayer g;
    public Uri h;
    public AtomicBoolean i;
    public AtomicBoolean j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public com.vungle.ads.nativead.b t;
    public b u;
    public int v;
    public final Handler w;
    public final a x;
    public lm0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = new ViewTreeObserver.OnScrollChangedListener() { // from class: sj3
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() throws IllegalStateException {
                d.b(this.a);
            }
        };
        this.c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: tj3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() throws IllegalStateException {
                d.a(this.a);
            }
        };
        this.d = 0.01f;
        TextureView textureView = new TextureView(context);
        textureView.setSurfaceTextureListener(this);
        this.e = textureView;
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.v = -1;
        this.w = new Handler(Looper.getMainLooper());
        this.x = new a(this);
        this.y = c.a;
        setClickable(false);
        setFocusable(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.e, new FrameLayout.LayoutParams(-1, -1));
    }

    public static final void a(d dVar, MediaPlayer mediaPlayer) throws IllegalStateException {
        Surface surface;
        dVar.getClass();
        com.vungle.ads.nativead.b bVar = dVar.t;
        if (bVar != null) {
            ((m) bVar).b();
        }
        dVar.n = mediaPlayer.getDuration();
        dVar.j.set(false);
        dVar.i.set(true);
        int i = dVar.m;
        if (i > 0) {
            mediaPlayer.seekTo(i);
        }
        float f = dVar.o ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : 1.0f;
        MediaPlayer mediaPlayer2 = dVar.g;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setVolume(f, f);
        }
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onPrepared(): duration=");
        sbA.append(dVar.n);
        sbA.append(" ms lastPos=");
        sbA.append(dVar.m);
        sbA.append(" wantPlay=");
        sbA.append(dVar.k);
        t.a("NativeAd-Video", sbA.toString());
        if (dVar.k && (surface = dVar.f) != null && surface.isValid()) {
            t.a("NativeAd-Video", "start video on prepared.");
            mediaPlayer.start();
            dVar.f();
        }
    }

    public static final void b(d dVar, MediaPlayer mediaPlayer) {
        dVar.getClass();
        boolean z = u.a;
        t.a("NativeAd-Video", "onCompletion()");
        dVar.m = dVar.n;
        dVar.q = true;
        dVar.w.removeCallbacks(dVar.x);
        dVar.b();
        dVar.v = 100;
        com.vungle.ads.nativead.b bVar = dVar.t;
        if (bVar != null) {
            ((m) bVar).a(100);
        }
        com.vungle.ads.nativead.b bVar2 = dVar.t;
        if (bVar2 != null) {
            m mVar = (m) bVar2;
            n1.a(mVar.getInternal(), "video.close");
            mVar.getInternal().a(3, (Map) null);
            NativeVideoListener nativeVideoListener = mVar.getNativeVideoListener();
            if (nativeVideoListener != null) {
                nativeVideoListener.onVideoEnd();
            }
        }
    }

    public final void c() throws IllegalStateException {
        MediaPlayer mediaPlayer;
        Surface surface;
        if (this.a) {
            if (!e() || !this.k || this.l) {
                if (this.i.get() && (mediaPlayer = this.g) != null && mediaPlayer.isPlaying()) {
                    boolean z = u.a;
                    t.a("NativeAd-Video", "auto-pause: visibility NOT enough");
                    g();
                    return;
                }
                return;
            }
            if (!this.i.get() || (surface = this.f) == null || !surface.isValid()) {
                k();
                return;
            }
            MediaPlayer mediaPlayer2 = this.g;
            if ((mediaPlayer2 == null || !mediaPlayer2.isPlaying()) && !this.q) {
                boolean z2 = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("auto-resume: visibility OK, start() at pos=");
                MediaPlayer mediaPlayer3 = this.g;
                sbA.append(mediaPlayer3 != null ? Integer.valueOf(mediaPlayer3.getCurrentPosition()) : null);
                sbA.append(" ms");
                t.a("NativeAd-Video", sbA.toString());
                MediaPlayer mediaPlayer4 = this.g;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.start();
                }
                f();
            }
        }
    }

    public final void d() throws IllegalArgumentException {
        if (this.g != null) {
            return;
        }
        MediaPlayer mediaPlayer = (MediaPlayer) this.y.invoke();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build());
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: oj3
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) throws IllegalStateException {
                d.a(this.a, mediaPlayer2);
            }
        });
        mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: pj3
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, int i, int i2) {
                d.a(this.a, mediaPlayer2, i, i2);
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: qj3
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                d.b(this.a, mediaPlayer2);
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: rj3
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                return d.b(this.a, mediaPlayer2, i, i2);
            }
        });
        this.g = mediaPlayer;
    }

    public final boolean e() {
        if (!isShown()) {
            return false;
        }
        if (!getGlobalVisibleRect(new Rect())) {
            return false;
        }
        long height = getHeight() * getWidth();
        return height > 0 && ((float) (r0.height() * r0.width())) / ((float) height) >= this.d;
    }

    public final void f() {
        NativeVideoListener nativeVideoListener;
        this.w.removeCallbacks(this.x);
        this.w.post(this.x);
        com.vungle.ads.nativead.b bVar = this.t;
        if (bVar == null || (nativeVideoListener = ((m) bVar).getNativeVideoListener()) == null) {
            return;
        }
        nativeVideoListener.onVideoPlay();
    }

    public final void g() throws IllegalStateException {
        Object objB;
        NativeVideoListener nativeVideoListener;
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null && this.i.get() && mediaPlayer.isPlaying()) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("pauseInternal(): pos=");
            sbA.append(mediaPlayer.getCurrentPosition());
            sbA.append(" ms");
            t.a("NativeAd-Video", sbA.toString());
            mediaPlayer.pause();
            this.w.removeCallbacks(this.x);
            b();
            com.vungle.ads.nativead.b bVar = this.t;
            if (bVar != null && (nativeVideoListener = ((m) bVar).getNativeVideoListener()) != null) {
                nativeVideoListener.onVideoPause();
            }
        } else {
            boolean z2 = u.a;
            t.a("NativeAd-Video", "pauseInternal(): no-op (not playing or no player)");
        }
        try {
            l32.a aVar = l32.b;
            objB = l32.b(Integer.valueOf(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : this.m));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Integer numValueOf = Integer.valueOf(this.m);
        if (l32.g(objB)) {
            objB = numValueOf;
        }
        this.m = ((Number) objB).intValue();
    }

    public final int getCurrentPositionMs() {
        Object objB;
        if (!this.i.get()) {
            return h02.c(this.m, 0);
        }
        try {
            l32.a aVar = l32.b;
            MediaPlayer mediaPlayer = this.g;
            objB = l32.b(Integer.valueOf(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : this.m));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Integer numValueOf = Integer.valueOf(this.m);
        if (l32.g(objB)) {
            objB = numValueOf;
        }
        return h02.c(((Number) objB).intValue(), 0);
    }

    public final int getDurationMs() {
        return this.n;
    }

    public final lm0 getMediaPlayerFactory$vungle_ads_release() {
        return this.y;
    }

    public final Surface getSurface$vungle_ads_release() {
        return this.f;
    }

    public final TextureView getTexture$vungle_ads_release() {
        return this.e;
    }

    public final void h() throws IllegalStateException {
        this.l = true;
        g();
    }

    public final void i() throws IllegalStateException {
        Surface surface;
        this.k = true;
        this.l = false;
        this.q = false;
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("play(): prepared=");
        sbA.append(this.i);
        sbA.append(", surfaceValid=");
        Surface surface2 = this.f;
        sbA.append(surface2 != null ? Boolean.valueOf(surface2.isValid()) : null);
        sbA.append(", visible=");
        sbA.append(e());
        t.a("NativeAd-Video", sbA.toString());
        if (!this.i.get() || (surface = this.f) == null || !surface.isValid() || !e()) {
            k();
            return;
        }
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("play(): pos=");
            MediaPlayer mediaPlayer2 = this.g;
            sbA2.append(mediaPlayer2 != null ? Integer.valueOf(mediaPlayer2.getCurrentPosition()) : null);
            sbA2.append(" ms");
            t.a("NativeAd-Video", sbA2.toString());
            MediaPlayer mediaPlayer3 = this.g;
            if (mediaPlayer3 != null) {
                mediaPlayer3.start();
            }
            f();
        }
    }

    public final void j() throws IllegalStateException {
        if (this.k && this.l && !this.q) {
            i();
        }
    }

    public final void k() {
        Object objB;
        Uri uri;
        try {
            l32.a aVar = l32.b;
            uri = this.h;
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (uri != null && !this.i.get() && !this.j.get()) {
            d();
            this.j.set(true);
            this.i.set(false);
            MediaPlayer mediaPlayer = this.g;
            if (mediaPlayer != null) {
                mediaPlayer.reset();
            }
            MediaPlayer mediaPlayer2 = this.g;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setLooping(this.p);
            }
            MediaPlayer mediaPlayer3 = this.g;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setSurface(this.f);
            }
            MediaPlayer mediaPlayer4 = this.g;
            if (mediaPlayer4 != null) {
                mediaPlayer4.setDataSource(getContext(), uri);
            }
            boolean z = u.a;
            StringBuilder sb = new StringBuilder("prepareAsync(): uri=");
            sb.append(uri);
            sb.append(", surfaceValid=");
            Surface surface = this.f;
            j03 j03Var = null;
            sb.append(surface != null ? Boolean.valueOf(surface.isValid()) : null);
            t.a("NativeAd-Video", sb.toString());
            MediaPlayer mediaPlayer5 = this.g;
            if (mediaPlayer5 != null) {
                mediaPlayer5.prepareAsync();
                j03Var = j03.a;
            }
            objB = l32.b(j03Var);
            Throwable thE = l32.e(objB);
            if (thE != null) {
                String strValueOf = String.valueOf(thE.getLocalizedMessage());
                com.vungle.ads.nativead.b bVar = this.t;
                if (bVar != null) {
                    ((m) bVar).a(strValueOf, -1);
                }
            }
        }
    }

    public final void l() throws IllegalStateException {
        Object objB;
        Object objB2;
        Object objB3;
        j03 j03Var;
        j03 j03Var2;
        j03 j03Var3;
        boolean z = u.a;
        t.a("NativeAd-Video", "release()");
        StringBuilder sb = new StringBuilder("pause() at pos=");
        MediaPlayer mediaPlayer = this.g;
        sb.append(mediaPlayer != null ? Integer.valueOf(mediaPlayer.getCurrentPosition()) : null);
        sb.append(" ms");
        t.a("NativeAd-Video", sb.toString());
        this.l = true;
        this.k = false;
        g();
        this.w.removeCallbacks(this.x);
        try {
            l32.a aVar = l32.b;
            MediaPlayer mediaPlayer2 = this.g;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setSurface(null);
                j03Var3 = j03.a;
            } else {
                j03Var3 = null;
            }
            objB = l32.b(j03Var3);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z2 = u.a;
            t.a("NativeAd-Video", "Failed to clear Surface", thE);
        }
        try {
            MediaPlayer mediaPlayer3 = this.g;
            if (mediaPlayer3 != null) {
                mediaPlayer3.stop();
                j03Var2 = j03.a;
            } else {
                j03Var2 = null;
            }
            objB2 = l32.b(j03Var2);
        } catch (Throwable th2) {
            l32.a aVar3 = l32.b;
            objB2 = l32.b(n32.a(th2));
        }
        Throwable thE2 = l32.e(objB2);
        if (thE2 != null) {
            boolean z3 = u.a;
            t.a("NativeAd-Video", "Failed to stop MediaPlayer", thE2);
        }
        try {
            MediaPlayer mediaPlayer4 = this.g;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
                j03Var = j03.a;
            } else {
                j03Var = null;
            }
            objB3 = l32.b(j03Var);
        } catch (Throwable th3) {
            l32.a aVar4 = l32.b;
            objB3 = l32.b(n32.a(th3));
        }
        Throwable thE3 = l32.e(objB3);
        if (thE3 != null) {
            boolean z4 = u.a;
            t.a("NativeAd-Video", "Failed to release MediaPlayer", thE3);
        }
        this.g = null;
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        this.f = null;
        this.i.set(false);
        this.j.set(false);
    }

    public final void m() throws IllegalStateException {
        boolean z = u.a;
        t.a("NativeAd-Video", "setAutoVisibility enabled=true threshold=0.01");
        this.a = true;
        this.d = h02.h(0.01f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z = u.a;
        t.a("NativeAd-Video", "onAttachedToWindow()");
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.b);
        getViewTreeObserver().addOnGlobalLayoutListener(this.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() throws IllegalStateException {
        boolean z = u.a;
        t.a("NativeAd-Video", "onDetachedFromWindow()");
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.b);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.c);
        g();
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        this.f = null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws IllegalStateException {
        Object objB;
        j03 j03Var;
        surfaceTexture.getClass();
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        Surface surface2 = new Surface(surfaceTexture);
        this.f = surface2;
        try {
            l32.a aVar = l32.b;
            MediaPlayer mediaPlayer = this.g;
            if (mediaPlayer != null) {
                mediaPlayer.setSurface(surface2);
                j03Var = j03.a;
            } else {
                j03Var = null;
            }
            objB = l32.b(j03Var);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z = u.a;
            t.a("NativeAd-Video", "Failed to set surface", thE);
        }
        boolean zH = l32.h(objB);
        boolean z2 = u.a;
        t.a("NativeAd-Video", "onSurfaceTextureAvailable(): " + i + " x " + i2 + ", prepared=" + this.i + ", wantPlay=" + this.k + ", surfaceRet=" + zH);
        if (zH && this.i.get() && this.k) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onSurfaceTextureAvailable and videoCompleted=");
            sbA.append(this.q);
            t.a("NativeAd-Video", sbA.toString());
            if (this.q) {
                this.m = h02.c(this.n, 0);
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("seekTo ");
                sbA2.append(this.m);
                t.a("NativeAd-Video", sbA2.toString());
                if (this.i.get()) {
                    MediaPlayer mediaPlayer2 = this.g;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.seekTo(this.m);
                    }
                    b();
                }
                MediaPlayer mediaPlayer3 = this.g;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.start();
                }
                MediaPlayer mediaPlayer4 = this.g;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.pause();
                }
            } else {
                MediaPlayer mediaPlayer5 = this.g;
                if (mediaPlayer5 != null) {
                    mediaPlayer5.start();
                }
                f();
            }
        } else {
            k();
        }
        a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) throws IllegalStateException {
        Object objB;
        j03 j03Var;
        surfaceTexture.getClass();
        boolean z = u.a;
        t.a("NativeAd-Video", "onSurfaceTextureDestroyed()");
        g();
        try {
            l32.a aVar = l32.b;
            MediaPlayer mediaPlayer = this.g;
            if (mediaPlayer != null) {
                mediaPlayer.setSurface(null);
                j03Var = j03.a;
            } else {
                j03Var = null;
            }
            objB = l32.b(j03Var);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z2 = u.a;
            t.a("NativeAd-Video", "Failed to clear surface", thE);
        }
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        this.f = null;
        this.w.removeCallbacks(this.x);
        b();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        surfaceTexture.getClass();
        boolean z = u.a;
        t.a("NativeAd-Video", "onSurfaceTextureSizeChanged() width=" + i + " height=" + i2);
        a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
    }

    public final void setLooping(boolean z) {
        boolean z2 = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("setLooping to ");
        sbA.append(this.p);
        t.a("NativeAd-Video", sbA.toString());
        this.p = z;
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.setLooping(z);
    }

    public final void setMediaPlayerFactory$vungle_ads_release(lm0 lm0Var) {
        lm0Var.getClass();
        this.y = lm0Var;
    }

    public final void setMuted(boolean z) {
        boolean z2 = u.a;
        t.a("NativeAd-Video", "setMuted to " + z);
        this.o = z;
        float f = z ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : 1.0f;
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f);
        }
        com.vungle.ads.nativead.b bVar = this.t;
        if (bVar != null) {
            m mVar = (m) bVar;
            if (z) {
                n1.a(mVar.getInternal(), "video.mute");
                mVar.getInternal().a(9, (Map) null);
                NativeVideoListener nativeVideoListener = mVar.getNativeVideoListener();
                if (nativeVideoListener != null) {
                    nativeVideoListener.onVideoMute();
                    return;
                }
                return;
            }
            n1.a(mVar.getInternal(), "video.unmute");
            mVar.getInternal().a(10, (Map) null);
            NativeVideoListener nativeVideoListener2 = mVar.getNativeVideoListener();
            if (nativeVideoListener2 != null) {
                nativeVideoListener2.onVideoUnmute();
            }
        }
    }

    public final void setSource(Uri uri) {
        uri.getClass();
        this.h = uri;
        this.i.set(false);
        this.j.set(false);
        this.r = 0;
        this.s = 0;
        k();
    }

    public final void setSurface$vungle_ads_release(Surface surface) {
        this.f = surface;
    }

    public final void setTexture$vungle_ads_release(TextureView textureView) {
        textureView.getClass();
        this.e = textureView;
    }

    public final void setVideoLifecycleCallback(com.vungle.ads.nativead.b bVar) {
        bVar.getClass();
        this.t = bVar;
    }

    public final void setVideoTransformCallback$vungle_ads_release(b bVar) {
        this.u = bVar;
    }

    public static /* synthetic */ void getMediaPlayerFactory$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getSurface$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getTexture$vungle_ads_release$annotations() {
    }

    public static final void b(d dVar) throws IllegalStateException {
        dVar.getClass();
        dVar.c();
    }

    public static final boolean b(d dVar, MediaPlayer mediaPlayer, int i, int i2) {
        dVar.getClass();
        boolean z = u.a;
        t.c("NativeAd-Video", "onError(): what=" + i + ", extra=" + i2);
        dVar.j.set(false);
        dVar.i.set(false);
        String strValueOf = String.valueOf(i2);
        com.vungle.ads.nativead.b bVar = dVar.t;
        if (bVar == null) {
            return true;
        }
        ((m) bVar).a(strValueOf, i);
        return true;
    }

    public final void b() {
        int i;
        int i2 = this.n;
        if (i2 <= 0 || !this.i.get() || (i = h02.i((int) ((getCurrentPositionMs() * 100) / i2), 0, 100)) == this.v) {
            return;
        }
        this.v = i;
        com.vungle.ads.nativead.b bVar = this.t;
        if (bVar != null) {
            ((m) bVar).a(i);
        }
    }

    public /* synthetic */ d(Context context) {
        this(context, null);
    }

    public static final void a(d dVar) throws IllegalStateException {
        dVar.getClass();
        dVar.c();
    }

    public static final void a(d dVar, MediaPlayer mediaPlayer, int i, int i2) {
        dVar.getClass();
        if (i <= 0 || i2 <= 0) {
            return;
        }
        dVar.r = i;
        dVar.s = i2;
        SurfaceTexture surfaceTexture = dVar.e.getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        dVar.a();
    }

    public final void a() {
        float f;
        if (this.r <= 0 || this.s <= 0) {
            return;
        }
        int width = this.e.getWidth();
        int height = this.e.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        float f2 = width;
        float f3 = height;
        float f4 = f2 / f3;
        float f5 = this.r / this.s;
        Matrix matrix = new Matrix();
        if (f4 > f5) {
            f = f3 / this.s;
        } else {
            f = f2 / this.r;
        }
        matrix.setScale((this.r * f) / f2, (this.s * f) / f3, f2 / 2.0f, f3 / 2.0f);
        this.e.setTransform(matrix);
        this.e.invalidate();
        float f6 = (f2 - (this.r * f)) / 2.0f;
        float f7 = (f3 - (this.s * f)) / 2.0f;
        b bVar = this.u;
        if (bVar != null) {
            bVar.a(this.e.getX() + f6, this.e.getY() + f7);
        }
    }
}
