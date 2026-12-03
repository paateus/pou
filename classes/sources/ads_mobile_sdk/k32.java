package ads_mobile_sdk;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.common.base.Splitter;
import com.google.gson.JsonObject;
import defpackage.hg4;
import defpackage.z94;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k32 {
    public final Context a;
    public final ex0 b;
    public final z94 c;

    public k32(Context context, ex0 ex0Var, z94 z94Var) {
        context.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        this.a = context;
        this.b = ex0Var;
        this.c = z94Var;
    }

    public final JsonObject a(FrameLayout frameLayout, ImageView.ScaleType scaleType, Map map) {
        ViewGroup.LayoutParams layoutParams;
        char c = 0;
        map.getClass();
        scaleType.getClass();
        if (frameLayout == null) {
            return new JsonObject();
        }
        JsonObject jsonObject = new JsonObject();
        int i = 2;
        int[] iArr = new int[2];
        frameLayout.getLocationOnScreen(iArr);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            View view = (View) ((WeakReference) entry.getValue()).get();
            if (view != null) {
                int[] iArr2 = new int[i];
                view.getLocationOnScreen(iArr2);
                JsonObject jsonObject2 = new JsonObject();
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.z("width", Integer.valueOf(hg4.e(this.a, view.getMeasuredWidth())));
                jsonObject3.z("height", Integer.valueOf(hg4.e(this.a, view.getMeasuredHeight())));
                jsonObject3.z("x", Integer.valueOf(hg4.e(this.a, iArr2[c] - iArr[c])));
                char c2 = c;
                jsonObject3.z("y", Integer.valueOf(hg4.e(this.a, iArr2[1] - iArr[1])));
                jsonObject3.B("relative_to", "ad_view");
                Iterator it2 = it;
                jsonObject2.x("frame", jsonObject3);
                JsonObject jsonObject4 = new JsonObject();
                Rect rect = new Rect();
                if (view.getLocalVisibleRect(rect)) {
                    jsonObject4 = a(this.a, rect);
                } else {
                    jsonObject4.z("width", 0);
                    jsonObject4.z("height", 0);
                    jsonObject4.z("x", Integer.valueOf(hg4.e(this.a, iArr2[c2] - iArr[c2])));
                    jsonObject4.z("y", Integer.valueOf(hg4.e(this.a, iArr2[1] - iArr[1])));
                    jsonObject4.B("relative_to", "ad_view");
                }
                jsonObject2.x("visible_bounds", jsonObject4);
                if (vz0.a(str, "3010")) {
                    jsonObject2.B("mediaview_graphics_matrix", view.getMatrix().toShortString());
                    if (this.b.h0() && (layoutParams = view.getLayoutParams()) != null) {
                        jsonObject2.z("view_width_layout_type", Integer.valueOf(a(layoutParams.width).ordinal()));
                        jsonObject2.z("view_height_layout_type", Integer.valueOf(a(layoutParams.height).ordinal()));
                    }
                    ex0 ex0Var = this.b;
                    ex0Var.getClass();
                    if (((Boolean) ex0Var.a("gads:nas_collect_view_path:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Integer.valueOf(view.getId()));
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            arrayList.add(Integer.valueOf(((View) parent).getId()));
                        }
                        jsonObject2.B("view_path", bw.c0(arrayList, "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null));
                    }
                    jsonObject2.z("mediaview_scale_type", Integer.valueOf(scaleType.ordinal()));
                }
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    jsonObject2.z("text_color", Integer.valueOf(textView.getCurrentTextColor()));
                    jsonObject2.z("font_size", Float.valueOf(textView.getTextSize()));
                    jsonObject2.B("text", textView.getText().toString());
                }
                jsonObject2.y("is_clickable", Boolean.valueOf(view.isClickable()));
                if (this.b.g0()) {
                    jsonObject2.z("alpha", Float.valueOf(view.getAlpha()));
                }
                jsonObject.x(str, jsonObject2);
                it = it2;
                c = c2;
                i = 2;
            }
        }
        return jsonObject;
    }

    public final JsonObject b(FrameLayout frameLayout) {
        i32 i32Var;
        if (frameLayout == null) {
            return new JsonObject();
        }
        ViewParent parent = frameLayout.getParent();
        loop0: while (true) {
            if (parent == null) {
                i32Var = i32.b;
                break;
            }
            if (parent instanceof ScrollView) {
                i32Var = i32.c;
                break;
            }
            if (parent instanceof AbsListView) {
                i32Var = i32.d;
                break;
            }
            if (parent instanceof HorizontalScrollView) {
                i32Var = i32.e;
                break;
            }
            if (parent instanceof defpackage.j72) {
                i32Var = i32.f;
                break;
            }
            ex0 ex0Var = this.b;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:native:enable_scroll_view_type_by_keyword", Boolean.FALSE, yr.b)).booleanValue()) {
                ex0 ex0Var2 = this.b;
                ex0Var2.getClass();
                List listO = tv.o(new String[]{"recycler", "viewflipper"});
                listO.getClass();
                for (String str : (List) ex0Var2.a("gads:native:scrollable_container_keywords", listO, yr.g)) {
                    String lowerCase = parent.getClass().getName().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (es2.R(lowerCase, str, false, 2, (Object) null)) {
                        i32Var = i32.g;
                        break loop0;
                    }
                }
            }
            parent = parent.getParent();
        }
        JsonObject jsonObject = new JsonObject();
        ex0 ex0Var3 = this.b;
        ex0Var3.getClass();
        Boolean bool = Boolean.TRUE;
        ir irVar = yr.b;
        if (((Boolean) ex0Var3.a("gads:native:enable_contained_in_scroll_view_signal", bool, irVar)).booleanValue()) {
            jsonObject.y("contained_in_scroll_view", Boolean.valueOf(i32Var != i32.b));
        }
        ex0 ex0Var4 = this.b;
        ex0Var4.getClass();
        if (((Boolean) ex0Var4.a("gads:native:enable_scroll_view_type_signal", bool, irVar)).booleanValue()) {
            jsonObject.z("scroll_view_type", Integer.valueOf(i32Var.a));
        }
        return jsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JsonObject c(FrameLayout frameLayout) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        JsonObject jsonObjectA;
        Object objInvoke;
        ViewGroup.LayoutParams layoutParams;
        JsonObject jsonObject = new JsonObject();
        if (frameLayout != null) {
            int[] iArr = new int[2];
            frameLayout.getLocationOnScreen(iArr);
            int[] iArr2 = {frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight()};
            ViewParent parent = frameLayout.getParent();
            while (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                iArr2[0] = h02.e(viewGroup.getMeasuredWidth(), iArr2[0]);
                iArr2[1] = h02.e(viewGroup.getMeasuredHeight(), iArr2[1]);
                parent = viewGroup.getParent();
            }
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.z("width", Integer.valueOf(hg4.e(this.a, frameLayout.getMeasuredWidth())));
            jsonObject2.z("height", Integer.valueOf(hg4.e(this.a, frameLayout.getMeasuredHeight())));
            jsonObject2.z("x", Integer.valueOf(hg4.e(this.a, iArr[0])));
            jsonObject2.z("y", Integer.valueOf(hg4.e(this.a, iArr[1])));
            jsonObject2.z("maximum_visible_width", Integer.valueOf(hg4.e(this.a, iArr2[0])));
            jsonObject2.z("maximum_visible_height", Integer.valueOf(hg4.e(this.a, iArr2[1])));
            jsonObject2.B("relative_to", "window");
            jsonObject.x("frame", jsonObject2);
            Rect rect = new Rect();
            if (frameLayout.getGlobalVisibleRect(rect)) {
                jsonObjectA = a(this.a, rect);
            } else {
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.z("width", 0);
                jsonObject3.z("height", 0);
                jsonObject3.z("x", Integer.valueOf(hg4.e(this.a, iArr[0])));
                jsonObject3.z("y", Integer.valueOf(hg4.e(this.a, iArr[1])));
                jsonObject3.B("relative_to", "window");
                jsonObjectA = jsonObject3;
            }
            jsonObject.x("visible_bounds", jsonObjectA);
            ViewParent parent2 = frameLayout.getParent();
            if (parent2 != null) {
                try {
                    Method method = parent2.getClass().getMethod("getTemplateTypeName", null);
                    method.getClass();
                    objInvoke = method.invoke(parent2, null);
                } catch (IllegalAccessException e) {
                    Splitter splitter = f01.a;
                    f01.b("Cannot access method getTemplateTypeName: " + e, null);
                } catch (NoSuchMethodException unused) {
                } catch (SecurityException e2) {
                    Splitter splitter2 = f01.a;
                    f01.b("Cannot access method getTemplateTypeName: " + e2, null);
                } catch (InvocationTargetException e3) {
                    Splitter splitter3 = f01.a;
                    f01.b("Cannot access method getTemplateTypeName: " + e3, null);
                }
                if (objInvoke != null) {
                    String string = objInvoke.toString();
                    if (string == null) {
                        string = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    if (vz0.a(string, "small_template")) {
                        h32[] h32VarArr = h32.a;
                        jsonObject.z("native_template_type", 1);
                    } else if (vz0.a(string, "medium_template")) {
                        h32[] h32VarArr2 = h32.a;
                        jsonObject.z("native_template_type", 2);
                    } else {
                        h32[] h32VarArr3 = h32.a;
                        jsonObject.z("native_template_type", 0);
                    }
                    if (this.b.h0() && (layoutParams = frameLayout.getLayoutParams()) != null) {
                        jsonObject.z("view_width_layout_type", Integer.valueOf(a(layoutParams.width).ordinal()));
                        jsonObject.z("view_height_layout_type", Integer.valueOf(a(layoutParams.height).ordinal()));
                    }
                    if (this.b.g0()) {
                        jsonObject.z("alpha", Float.valueOf(frameLayout.getAlpha()));
                    }
                }
            }
        }
        return jsonObject;
    }

    public final NativeAd.NativeMediaAspectRatio b(String str) {
        if (str == null) {
            return NativeAd.NativeMediaAspectRatio.a;
        }
        Integer numQ = zr2.q(str);
        if (numQ == null) {
            ((as3) this.c).a("Failed to parse media aspect ratio.", (Throwable) new NumberFormatException("Media aspect ratio (" + str + ") is not a number."));
            return NativeAd.NativeMediaAspectRatio.a;
        }
        int iIntValue = numQ.intValue();
        if (iIntValue == 1) {
            return NativeAd.NativeMediaAspectRatio.b;
        }
        if (iIntValue == 2) {
            return NativeAd.NativeMediaAspectRatio.c;
        }
        if (iIntValue == 3) {
            return NativeAd.NativeMediaAspectRatio.d;
        }
        if (iIntValue != 4) {
            return NativeAd.NativeMediaAspectRatio.a;
        }
        return NativeAd.NativeMediaAspectRatio.e;
    }

    public static j32 a(int i) {
        if (i == -2) {
            return j32.c;
        }
        if (i != -1) {
            return j32.a;
        }
        return j32.b;
    }

    public final JsonObject a(String str, Point point, Point point2) {
        point.getClass();
        point2.getClass();
        JsonObject jsonObject = new JsonObject();
        jsonObject.z("x", Integer.valueOf(hg4.e(this.a, point2.x)));
        jsonObject.z("y", Integer.valueOf(hg4.e(this.a, point2.y)));
        jsonObject.z("start_x", Integer.valueOf(hg4.e(this.a, point.x)));
        jsonObject.z("start_y", Integer.valueOf(hg4.e(this.a, point.y)));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.x("click_point", jsonObject);
        jsonObject2.B("asset_id", str);
        return jsonObject2;
    }

    public final JsonObject a(FrameLayout frameLayout) {
        Window window;
        if (frameLayout != null) {
            JsonObject jsonObject = new JsonObject();
            View rootView = frameLayout.getRootView();
            Context context = rootView != null ? rootView.getContext() : null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            WindowManager.LayoutParams attributes = (activity == null || (window = activity.getWindow()) == null) ? null : window.getAttributes();
            jsonObject.y("can_show_on_lock_screen", Boolean.valueOf((attributes == null || (attributes.flags & 524288) == 0) ? false : true));
            KeyguardManager keyguardManager = (KeyguardManager) this.a.getSystemService(KeyguardManager.class);
            jsonObject.y("is_keyguard_locked", keyguardManager != null ? Boolean.valueOf(keyguardManager.isKeyguardLocked()) : null);
            return jsonObject;
        }
        return new JsonObject();
    }

    public final AdChoicesPlacement a(String str) {
        if (str == null) {
            return AdChoicesPlacement.c;
        }
        Integer numQ = zr2.q(str);
        if (numQ == null) {
            ((as3) this.c).a("Failed to parse ad choices position.", (Throwable) new NumberFormatException("Ad choices position (" + str + ") is not a number."));
            return AdChoicesPlacement.c;
        }
        int iIntValue = numQ.intValue();
        if (iIntValue == 0) {
            return AdChoicesPlacement.b;
        }
        if (iIntValue == 2) {
            return AdChoicesPlacement.d;
        }
        if (iIntValue != 3) {
            return AdChoicesPlacement.c;
        }
        return AdChoicesPlacement.e;
    }

    public final JsonObject a() {
        JsonObject jsonObject = new JsonObject();
        Context context = this.a;
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        float f = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        jsonObject.z("width", Integer.valueOf(dd1.d(f / displayMetrics2.density)));
        Context context2 = this.a;
        context2.getClass();
        DisplayMetrics displayMetrics3 = context2.getResources().getDisplayMetrics();
        displayMetrics3.getClass();
        float f2 = displayMetrics3.heightPixels;
        DisplayMetrics displayMetrics4 = context2.getResources().getDisplayMetrics();
        displayMetrics4.getClass();
        jsonObject.z("height", Integer.valueOf(dd1.d(f2 / displayMetrics4.density)));
        return jsonObject;
    }

    public static JsonObject a(Context context, Rect rect) {
        JsonObject jsonObject = new JsonObject();
        int i = rect.right - rect.left;
        context.getClass();
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        jsonObject.z("width", Integer.valueOf(dd1.d(i / displayMetrics.density)));
        float f = rect.bottom - rect.top;
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        jsonObject.z("height", Integer.valueOf(dd1.d(f / displayMetrics2.density)));
        float f2 = rect.left;
        DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
        displayMetrics3.getClass();
        jsonObject.z("x", Integer.valueOf(dd1.d(f2 / displayMetrics3.density)));
        float f3 = rect.top;
        DisplayMetrics displayMetrics4 = context.getResources().getDisplayMetrics();
        displayMetrics4.getClass();
        jsonObject.z("y", Integer.valueOf(dd1.d(f3 / displayMetrics4.density)));
        jsonObject.B("relative_to", "self");
        return jsonObject;
    }
}
