package com.unity3d.ads.core.domain;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.services.core.properties.ClientProperties;
import defpackage.bn0;
import defpackage.d50;
import defpackage.h20;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.t40;
import defpackage.wz0;
import defpackage.xp;
import defpackage.xz0;
import defpackage.zn;
import defpackage.zp;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidViewCapturer {
    private final CurrentActivityDataSource currentActivityDataSource;
    private final h20 mainDispatcher;
    private final int sdkInt;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2", f = "AndroidViewCapturer.kt", l = {90}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ View $view;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, r10 r10Var) {
            super(2, r10Var);
            this.$view = view;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidViewCapturer.this.new AnonymousClass2(this.$view, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Window window;
            Activity currentActivity;
            Object objF = xz0.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                return obj;
            }
            n32.b(obj);
            if (AndroidViewCapturer.this.sdkInt < 26) {
                throw new IllegalStateException(("Screen capture requires API 26+ (got " + AndroidViewCapturer.this.sdkInt + ')').toString());
            }
            int width = this.$view.getWidth();
            int height = this.$view.getHeight();
            if (width <= 0 || height <= 0) {
                throw new IllegalStateException(("Target view not laid out yet (" + width + 'x' + height + ')').toString());
            }
            CurrentActivityDataSource currentActivityDataSource = AndroidViewCapturer.this.currentActivityDataSource;
            if (currentActivityDataSource == null || (currentActivity = currentActivityDataSource.getCurrentActivity()) == null || (window = currentActivity.getWindow()) == null) {
                Activity activity = AndroidViewCapturer.this.activity(this.$view);
                window = activity != null ? activity.getWindow() : null;
                if (window == null) {
                    AndroidViewCapturer androidViewCapturer = AndroidViewCapturer.this;
                    View rootView = this.$view.getRootView();
                    rootView.getClass();
                    Activity activity2 = androidViewCapturer.activity(rootView);
                    window = activity2 != null ? activity2.getWindow() : null;
                    if (window == null) {
                        Activity activity3 = ClientProperties.getActivity();
                        window = activity3 != null ? activity3.getWindow() : null;
                        if (window == null) {
                            t72.a("No window available to capture the ad view");
                            return null;
                        }
                    }
                }
            }
            int[] iArr = new int[2];
            this.$view.getLocationInWindow(iArr);
            int i2 = iArr[0];
            int i3 = iArr[1];
            Rect rect = new Rect(i2, i3, i2 + width, i3 + height);
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            this.L$0 = window;
            this.L$1 = rect;
            this.L$2 = bitmapCreateBitmap;
            this.label = 1;
            final zp zpVar = new zp(wz0.c(this), 1);
            zpVar.G();
            PixelCopy.request(window, rect, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2$2$1
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i4) {
                    xp xpVar = zpVar;
                    if (i4 == 0) {
                        l32.a aVar = l32.b;
                        xpVar.resumeWith(l32.b(bitmapCreateBitmap));
                    } else {
                        l32.a aVar2 = l32.b;
                        xpVar.resumeWith(l32.b(n32.a(new IllegalStateException("PixelCopy failed with result " + i4))));
                    }
                }
            }, new Handler(Looper.getMainLooper()));
            Object objA = zpVar.A();
            if (objA == xz0.f()) {
                t40.c(this);
            }
            return objA == objF ? objF : objA;
        }
    }

    public /* synthetic */ AndroidViewCapturer(h20 h20Var, CurrentActivityDataSource currentActivityDataSource, int i, int i2, d50 d50Var) {
        this(h20Var, (i2 & 2) != 0 ? null : currentActivityDataSource, (i2 & 4) != 0 ? Build.VERSION.SDK_INT : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity activity(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public final Object invoke(View view, r10 r10Var) {
        return zn.g(this.mainDispatcher, new AnonymousClass2(view, null), r10Var);
    }

    public AndroidViewCapturer(h20 h20Var, CurrentActivityDataSource currentActivityDataSource, int i) {
        h20Var.getClass();
        this.mainDispatcher = h20Var;
        this.currentActivityDataSource = currentActivityDataSource;
        this.sdkInt = i;
    }
}
