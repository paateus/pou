package com.samsungapps.plasma;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /content/classes2.dex */
final class i {
    private static BitmapFactory.Options a = null;
    private static final String b = "plasma/drawable/";

    public static final class b {
        static final int a = Color.parseColor("#505050");
        static final int b = Color.parseColor("#00000000");
        static final int c;
        static final int d;
        static final int e;
        static final int f;
        static final int g;
        static final int h;
        static final int i;
        static final int j;
        static final int k;
        static final int l;
        static final int m;
        static final int n;
        static final int o;
        static final int p;
        static final ColorStateList q;
        static final ColorStateList r;
        static final ColorStateList s;
        static final ColorStateList t;
        static final ColorStateList u;

        static {
            int color = Color.parseColor("#164e76");
            c = color;
            int color2 = Color.parseColor("#EBEBEB");
            d = color2;
            e = Color.parseColor("#EAE9E9");
            f = Color.parseColor("#131212");
            int color3 = Color.parseColor("#FF999999");
            g = color3;
            int color4 = Color.parseColor("#FFA6A6A6");
            h = color4;
            i = Color.parseColor("#9C9A9C");
            j = Color.parseColor("#929292");
            k = Color.parseColor("#FFFFFF");
            int color5 = Color.parseColor("#66B7B7B7");
            l = color5;
            int color6 = Color.parseColor("#000000");
            m = color6;
            n = Color.parseColor("#B2000000");
            int color7 = Color.parseColor("#FF000000");
            o = color7;
            int color8 = Color.parseColor("#D5D5D5");
            p = color8;
            q = new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{R.attr.state_enabled}}, new int[]{color5, color6});
            r = new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{R.attr.state_enabled}}, new int[]{color8, color6});
            s = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{color2, color6});
            t = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{color2, color});
            u = new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{-16842909}, new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused}, new int[]{R.attr.state_active}, new int[0]}, new int[]{color3, color3, color7, color7, color7, color4});
        }
    }

    public static final class c {
        public static final int a(Context context) {
            return i.a(context, 50.0f);
        }

        public static final int b(Context context) {
            return i.a(context, 60.0f);
        }

        public static final int c(Context context) {
            return i.a(context, 39.0f);
        }
    }

    public static final class d {
        public static final Drawable A(Context context) {
            return i.a(context, "tw_btn_radio_off_disabled_focused_holo_light.png");
        }

        public static final Drawable B(Context context) {
            return i.a(context, "tw_btn_radio_off_disabled_holo_light.png");
        }

        public static final Drawable C(Context context) {
            return i.a(context, "tw_btn_radio_off_focused_holo_light.png");
        }

        public static final Drawable D(Context context) {
            return i.a(context, "tw_btn_radio_off_holo_light.png");
        }

        public static final Drawable E(Context context) {
            return i.a(context, "tw_btn_radio_off_pressed_holo_light.png");
        }

        public static final Drawable F(Context context) {
            return i.a(context, "tw_btn_radio_on_disabled_focused_holo_light.png");
        }

        public static final Drawable G(Context context) {
            return i.a(context, "tw_btn_radio_on_disabled_holo_light.png");
        }

        public static final Drawable H(Context context) {
            return i.a(context, "tw_btn_radio_on_focused_holo_light.png");
        }

        public static final Drawable I(Context context) {
            return i.a(context, "tw_btn_radio_on_holo_light.png");
        }

        public static final Drawable J(Context context) {
            return i.a(context, "tw_btn_radio_on_pressed_holo_light.png");
        }

        public static final Drawable K(Context context) {
            return i.a(context, "tw_textfield_default_holo_light.9.png");
        }

        public static final Drawable L(Context context) {
            return i.a(context, "tw_textfield_disabled_focused_holo_light.9.png");
        }

        public static final Drawable M(Context context) {
            return i.a(context, "tw_textfield_disabled_holo_light.9.png");
        }

        public static final Drawable N(Context context) {
            return i.a(context, "tw_textfield_focused_holo_light.9.png");
        }

        public static final Drawable O(Context context) {
            return i.a(context, "tw_textfield_pressed_holo_light.9.png");
        }

        public static final Drawable P(Context context) {
            return i.a(context, "tw_btn_check_off_disabled_focused_holo_light.png");
        }

        public static final Drawable Q(Context context) {
            return i.a(context, "tw_btn_check_off_disabled_holo_light.png");
        }

        public static final Drawable R(Context context) {
            return i.a(context, "tw_btn_check_off_focused_holo_light.png");
        }

        public static final Drawable S(Context context) {
            return i.a(context, "tw_btn_check_off_holo_light.png");
        }

        public static final Drawable T(Context context) {
            return i.a(context, "tw_btn_check_off_pressed_holo_light.png");
        }

        public static final Drawable U(Context context) {
            return i.a(context, "tw_btn_check_on_disabled_focused_holo_light.png");
        }

        public static final Drawable V(Context context) {
            return i.a(context, "tw_btn_check_on_disabled_holo_light.png");
        }

        public static final Drawable W(Context context) {
            return i.a(context, "tw_btn_check_on_focused_holo_light.png");
        }

        public static final Drawable X(Context context) {
            return i.a(context, "tw_btn_check_on_holo_light.png");
        }

        public static final Drawable Y(Context context) {
            return i.a(context, "tw_btn_check_on_pressed_holo_light.png");
        }

        public static final Drawable Z(Context context) {
            return i.a(context, "tw_spinner_default_holo_light.9.png");
        }

        public static final Drawable a(Context context) {
            return i.a(context, "samsungapps_actionbar_icon.png");
        }

        public static final Drawable aa(Context context) {
            return i.a(context, "tw_spinner_disabled_holo_light.9.png");
        }

        public static final Drawable ab(Context context) {
            return i.a(context, "tw_spinner_focused_holo_light.9.png");
        }

        public static final Drawable ac(Context context) {
            return i.a(context, "tw_spinner_pressed_holo_light.9.png");
        }

        public static final Drawable ad(Context context) {
            return i.a(context, "tw_spinner_selected_holo_light.9.png");
        }

        public static final Drawable ae(Context context) {
            return i.a(context, "tw_spinner_dropdown_background_down_holo_light.9.png");
        }

        public static final Drawable af(Context context) {
            return i.a(context, "tw_spinner_dropdown_background_up_holo_light.9.png");
        }

        public static final Drawable ag(Context context) {
            return i.a(context, "tw_widget_progressbar_holo_light.png");
        }

        public static final Drawable ah(Context context) {
            return new TransitionDrawable(new Drawable[]{r(context), q(context)});
        }

        public static final StateListDrawable ai(Context context) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawableW = w(context);
            Drawable drawableX = x(context);
            Drawable drawableZ = z(context);
            Drawable drawableY = y(context);
            stateListDrawable.addState(new int[]{-16842910}, drawableW);
            stateListDrawable.addState(new int[]{R.attr.state_focused}, drawableX);
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableZ);
            stateListDrawable.addState(new int[0], drawableY);
            return stateListDrawable;
        }

        public static final StateListDrawable aj(Context context) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawableS = s(context);
            Drawable drawableT = t(context);
            Drawable drawableU = u(context);
            Drawable drawableV = v(context);
            stateListDrawable.addState(new int[]{-16842910}, drawableS);
            stateListDrawable.addState(new int[]{R.attr.state_focused}, drawableT);
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableU);
            stateListDrawable.addState(new int[0], drawableV);
            return stateListDrawable;
        }

        public static final StateListDrawable ak(Context context) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawableK = K(context);
            Drawable drawableM = M(context);
            Drawable drawableO = O(context);
            Drawable drawableN = N(context);
            Drawable drawableL = L(context);
            stateListDrawable.addState(new int[]{-16842909, R.attr.state_enabled}, drawableK);
            stateListDrawable.addState(new int[]{-16842909, -16842910}, drawableM);
            stateListDrawable.addState(new int[]{R.attr.state_enabled, R.attr.state_pressed}, drawableO);
            stateListDrawable.addState(new int[]{R.attr.state_enabled, R.attr.state_focused}, drawableN);
            stateListDrawable.addState(new int[]{R.attr.state_enabled, R.attr.state_active}, drawableN);
            stateListDrawable.addState(new int[]{R.attr.state_enabled}, drawableK);
            stateListDrawable.addState(new int[]{R.attr.state_focused}, drawableL);
            stateListDrawable.addState(new int[0], drawableM);
            return stateListDrawable;
        }

        public static final StateListDrawable al(Context context) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawableM = m(context);
            Drawable drawableN = n(context);
            Drawable drawableO = o(context);
            Drawable drawableE = e(context);
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableM);
            stateListDrawable.addState(new int[]{R.attr.state_focused}, drawableN);
            stateListDrawable.addState(new int[]{R.attr.state_selected}, drawableO);
            stateListDrawable.addState(new int[0], drawableE);
            return stateListDrawable;
        }

        public static final StateListDrawable am(Context context) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            int[] iArr = {R.attr.state_checked, -16842909, R.attr.state_enabled};
            int[] iArr2 = {-16842912, -16842909, R.attr.state_enabled};
            int[] iArr3 = {R.attr.state_checked, R.attr.state_pressed, R.attr.state_enabled};
            int[] iArr4 = {-16842912, R.attr.state_pressed, R.attr.state_enabled};
            int[] iArr5 = {R.attr.state_checked, R.attr.state_focused, R.attr.state_enabled};
            int[] iArr6 = {-16842912, R.attr.state_focused, R.attr.state_enabled};
            int[] iArr7 = {-16842912, R.attr.state_enabled};
            int[] iArr8 = {R.attr.state_checked, R.attr.state_enabled};
            int[] iArr9 = {R.attr.state_checked, -16842909};
            int[] iArr10 = {R.attr.state_checked, R.attr.state_focused};
            int[] iArr11 = {-16842912, R.attr.state_focused};
            int[] iArr12 = {R.attr.state_checked};
            Drawable drawableI = I(context);
            Drawable drawableD = D(context);
            Drawable drawableJ = J(context);
            Drawable drawableE = E(context);
            Drawable drawableH = H(context);
            Drawable drawableC = C(context);
            Drawable drawableG = G(context);
            Drawable drawableB = B(context);
            Drawable drawableF = F(context);
            Drawable drawableA = A(context);
            stateListDrawable.addState(iArr, drawableI);
            stateListDrawable.addState(iArr2, drawableD);
            stateListDrawable.addState(iArr3, drawableJ);
            stateListDrawable.addState(iArr4, drawableE);
            stateListDrawable.addState(iArr5, drawableH);
            stateListDrawable.addState(iArr6, drawableC);
            stateListDrawable.addState(iArr7, drawableD);
            stateListDrawable.addState(iArr8, drawableI);
            stateListDrawable.addState(iArr9, drawableG);
            stateListDrawable.addState(new int[]{-16842912, -16842909}, drawableB);
            stateListDrawable.addState(iArr10, drawableF);
            stateListDrawable.addState(iArr11, drawableA);
            stateListDrawable.addState(new int[]{-16842912}, drawableB);
            stateListDrawable.addState(iArr12, drawableG);
            return stateListDrawable;
        }

        public static final StateListDrawable an(Context context) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            int[] iArr = {R.attr.state_focused, -16842910, R.attr.state_pressed};
            int[] iArr2 = {R.attr.state_focused, -16842910};
            int[] iArr3 = {R.attr.state_focused, R.attr.state_pressed};
            int[] iArr4 = {-16842908, R.attr.state_pressed};
            int[] iArr5 = {R.attr.state_focused};
            ColorDrawable colorDrawable = new ColorDrawable(b.e);
            int i = b.b;
            ColorDrawable colorDrawable2 = new ColorDrawable(i);
            ColorDrawable colorDrawable3 = new ColorDrawable(i);
            Drawable drawableAh = ah(context);
            Drawable drawableAh2 = ah(context);
            Drawable drawableP = p(context);
            stateListDrawable.addState(new int[]{-16842909}, colorDrawable);
            stateListDrawable.addState(iArr, colorDrawable2);
            stateListDrawable.addState(iArr2, colorDrawable3);
            stateListDrawable.addState(iArr3, drawableAh);
            stateListDrawable.addState(iArr4, drawableAh2);
            stateListDrawable.addState(iArr5, drawableP);
            return stateListDrawable;
        }

        public static final StateListDrawable ao(Context context) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, af(context));
            stateListDrawable.addState(new int[0], ae(context));
            return stateListDrawable;
        }

        public static final StateListDrawable ap(Context context) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{-16842910}, aa(context));
            stateListDrawable.addState(new int[]{R.attr.state_selected}, ad(context));
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, ac(context));
            stateListDrawable.addState(new int[]{R.attr.state_focused}, ab(context));
            stateListDrawable.addState(new int[0], Z(context));
            return stateListDrawable;
        }

        public static final StateListDrawable aq(Context context) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            int[] iArr = {R.attr.state_checked, -16842909, R.attr.state_enabled};
            int[] iArr2 = {-16842912, -16842909, R.attr.state_enabled};
            int[] iArr3 = {R.attr.state_checked, R.attr.state_pressed, R.attr.state_enabled};
            int[] iArr4 = {-16842912, R.attr.state_pressed, R.attr.state_enabled};
            int[] iArr5 = {R.attr.state_checked, R.attr.state_focused, R.attr.state_enabled};
            int[] iArr6 = {-16842912, R.attr.state_focused, R.attr.state_enabled};
            int[] iArr7 = {-16842912, R.attr.state_enabled};
            int[] iArr8 = {R.attr.state_checked, R.attr.state_enabled};
            int[] iArr9 = {R.attr.state_checked, -16842909};
            int[] iArr10 = {R.attr.state_checked, R.attr.state_focused};
            int[] iArr11 = {-16842912, R.attr.state_focused};
            int[] iArr12 = {R.attr.state_checked};
            Drawable drawableX = X(context);
            Drawable drawableS = S(context);
            Drawable drawableY = Y(context);
            Drawable drawableT = T(context);
            Drawable drawableW = W(context);
            Drawable drawableR = R(context);
            Drawable drawableV = V(context);
            Drawable drawableQ = Q(context);
            Drawable drawableU = U(context);
            Drawable drawableP = P(context);
            stateListDrawable.addState(iArr, drawableX);
            stateListDrawable.addState(iArr2, drawableS);
            stateListDrawable.addState(iArr3, drawableY);
            stateListDrawable.addState(iArr4, drawableT);
            stateListDrawable.addState(iArr5, drawableW);
            stateListDrawable.addState(iArr6, drawableR);
            stateListDrawable.addState(iArr7, drawableS);
            stateListDrawable.addState(iArr8, drawableX);
            stateListDrawable.addState(iArr9, drawableV);
            stateListDrawable.addState(new int[]{-16842912, -16842909}, drawableQ);
            stateListDrawable.addState(iArr10, drawableU);
            stateListDrawable.addState(iArr11, drawableP);
            stateListDrawable.addState(new int[]{-16842912}, drawableQ);
            stateListDrawable.addState(iArr12, drawableV);
            return stateListDrawable;
        }

        public static final Drawable b(Context context) {
            return i.a(context, "tw_ic_dialog_alert_holo_light.png");
        }

        public static final Drawable c(Context context) {
            return i.a(context, "tw_ic_dialog_info_holo_light.png");
        }

        public static final Drawable d(Context context) {
            return i.a(context, "tw_ic_ab_back_holo_light.png");
        }

        public static final Drawable e(Context context) {
            return i.a(context, "samsungapps_transparent_bg.9.png");
        }

        public static final Drawable f(Context context) {
            return i.a(context, "tw_dialog_title_holo_light.9.png");
        }

        public static final Drawable g(Context context) {
            return i.a(context, "tw_dialog_full_holo_light.9.png");
        }

        public static final Drawable h(Context context) {
            return i.a(context, "tw_dialog_middle_holo_light.9.png");
        }

        public static final Drawable i(Context context) {
            return i.a(context, "tw_dialog_bottom_holo_light.9.png");
        }

        public static final Drawable j(Context context) {
            return i.a(context, "samsung_apps_screenshot_thumbnail_bg.9.png");
        }

        public static final Drawable k(Context context) {
            return i.a(context, "list_section_divider_bg.9.png");
        }

        public static final Drawable l(Context context) {
            return i.a(context, "samsungapps_divider.9.png");
        }

        public static final Drawable m(Context context) {
            return i.a(context, "tw_action_item_background_pressed_holo_light.9.png");
        }

        public static final Drawable n(Context context) {
            return i.a(context, "tw_action_item_background_focused_holo_light.9.png");
        }

        public static final Drawable o(Context context) {
            return i.a(context, "tw_action_item_background_selected_holo_light.9.png");
        }

        public static final Drawable p(Context context) {
            return i.a(context, "tw_list_focused_holo_light.9.png");
        }

        public static final Drawable q(Context context) {
            return i.a(context, "tw_list_longpressed_holo_light.9.png");
        }

        public static final Drawable r(Context context) {
            return i.a(context, "tw_list_pressed_holo_light.9.png");
        }

        public static final Drawable s(Context context) {
            return i.a(context, "tw_btn_default_disabled_holo_light.9.png");
        }

        public static final Drawable t(Context context) {
            return i.a(context, "tw_btn_default_focused_holo_light.9.png");
        }

        public static final Drawable u(Context context) {
            return i.a(context, "tw_btn_default_pressed_holo_light.9.png");
        }

        public static final Drawable v(Context context) {
            return i.a(context, "tw_btn_default_normal_holo_light.9.png");
        }

        public static final Drawable w(Context context) {
            return i.a(context, "tw_btn_orange_disabled_holo_light.9.png");
        }

        public static final Drawable x(Context context) {
            return i.a(context, "tw_btn_orange_focused_holo_light.9.png");
        }

        public static final Drawable y(Context context) {
            return i.a(context, "tw_btn_orange_normal_holo_light.9.png");
        }

        public static final Drawable z(Context context) {
            return i.a(context, "tw_btn_orange_pressed_holo_light.9.png");
        }
    }

    public static final Drawable a(Context context, String str) throws IOException {
        byte[] bArr;
        Rect rect;
        try {
            String str2 = b + str;
            InputStream inputStreamOpen = context.getAssets().open(str2);
            Rect rect2 = new Rect();
            if (a == null) {
                a = new BitmapFactory.Options();
            }
            int i = context.getResources().getDisplayMetrics().densityDpi;
            if (i != 320) {
                if (i > 320) {
                    a.inDensity = (int) (i * 0.66d);
                } else if (i == 240) {
                    a.inDensity = (int) (i * 1.33d);
                } else if (i == 213) {
                    a.inDensity = (int) (i * 1.5d);
                } else if (i == 160) {
                    a.inDensity = i * 2;
                } else if (i == 120) {
                    a.inDensity = (int) (i * 2.66d);
                }
                a.inScaled = false;
            }
            Bitmap bitmapDecodeResourceStream = BitmapFactory.decodeResourceStream(context.getResources(), null, inputStreamOpen, rect2, a);
            if (bitmapDecodeResourceStream != null) {
                byte[] ninePatchChunk = bitmapDecodeResourceStream.getNinePatchChunk();
                if (ninePatchChunk == null || !NinePatch.isNinePatchChunk(ninePatchChunk)) {
                    bArr = null;
                    rect = null;
                } else {
                    bArr = ninePatchChunk;
                    rect = rect2;
                }
                return bArr != null ? new NinePatchDrawable(context.getResources(), bitmapDecodeResourceStream, bArr, rect, str2) : new BitmapDrawable(context.getResources(), bitmapDecodeResourceStream);
            }
        } catch (IOException e2) {
            e = e2;
            a.a(e);
            return null;
        } catch (Exception e3) {
            e = e3;
            a.a(e);
            return null;
        }
        return null;
    }

    public static final int a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static final <T> ArrayAdapter<T> a(Context context) {
        return a(context, new ArrayList());
    }

    public static final <T> ArrayAdapter<T> a(final Context context, List<T> list) {
        ArrayAdapter<T> arrayAdapter = new ArrayAdapter<T>(context, R.layout.simple_spinner_item, list) { // from class: com.samsungapps.plasma.i.1
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                View view2 = view;
                if (view == null) {
                    TextView textView = new TextView(context);
                    int iA = i.a(context, 9.0f);
                    textView.setPadding(iA, iA, iA, iA);
                    textView.setGravity(16);
                    e.a(context, textView, 108);
                    view2 = textView;
                }
                Object item = getItem(i);
                if (item != null) {
                    ((TextView) view2).setText(item.toString());
                }
                return view2;
            }
        };
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        return arrayAdapter;
    }

    public static final <T> ArrayAdapter<T> a(Context context, T[] tArr) {
        return a(context, Arrays.asList(tArr));
    }

    public static final class e {
        static final int a = 101;
        static final int b = 102;
        static final int c = 103;
        static final int d = 104;
        static final int e = 105;
        static final int f = 106;
        static final int g = 107;
        static final int h = 108;
        static final int i = 109;
        static final int j = 110;
        static final int k = 111;
        static final int l = 112;
        static final int m = 113;
        static final int n = 114;
        static final int o = 115;
        static final int p = 201;
        static final int q = 202;
        static final int r = 301;
        static final int s = 501;
        static final int t = 801;
        static final int u = 901;

        public static final void a(Context context, TextView textView, int i2) {
            switch (i2) {
                case 101:
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setFocusable(true);
                    textView.setGravity(3);
                    textView.setTypeface(null, 1);
                    textView.setTextSize(2, 20.0f);
                    textView.setTextColor(b.f);
                    textView.setSelected(true);
                    break;
                case 102:
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setFocusable(false);
                    textView.setTextColor(b.a);
                    textView.setTextSize(1, 14.0f);
                    break;
                case 103:
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setTextSize(2, 16.0f);
                    textView.setTextColor(b.s);
                    break;
                case 104:
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 19.0f);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setShadowLayer(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, 0);
                    textView.setTextColor(b.n);
                    break;
                case 105:
                    textView.setSingleLine(true);
                    textView.setTextSize(2, 19.0f);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setTextColor(b.a);
                    textView.setText(com.samsungapps.plasma.c.L);
                    break;
                case 106:
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setGravity(3);
                    textView.setTextSize(2, 17.0f);
                    textView.setTypeface(null, 1);
                    textView.setTextColor(b.t);
                    break;
                case g /* 107 */:
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setGravity(3);
                    textView.setTextSize(2, 16.0f);
                    textView.setTextColor(b.c);
                    break;
                case h /* 108 */:
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setFocusable(false);
                    textView.setTextColor(b.a);
                    textView.setTextSize(1, 16.0f);
                    break;
                case 109:
                    textView.setSingleLine(false);
                    textView.setTextColor(b.a);
                    textView.setTextSize(1, 16.0f);
                    break;
                case 110:
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 21.0f);
                    textView.setShadowLayer(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, b.k);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setTextColor(b.m);
                    break;
                case 111:
                    textView.setSingleLine(false);
                    textView.setTextSize(1, 19.0f);
                    textView.setTextColor(b.m);
                    break;
                case 112:
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setFocusable(false);
                    textView.setTextColor(b.s);
                    textView.setTextSize(1, 20.0f);
                    break;
                case 113:
                    textView.setSingleLine(false);
                    textView.setTextColor(b.m);
                    textView.setTextSize(1, 20.0f);
                    break;
                case 114:
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setFocusable(false);
                    textView.setTextColor(b.j);
                    textView.setTextSize(1, 14.0f);
                    break;
                case 115:
                    textView.setText(com.samsungapps.plasma.c.K);
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    textView.setTextColor(b.a);
                    textView.setTextSize(1, 19.0f);
                    textView.setGravity(17);
                    break;
            }
        }

        public static final void a(Context context, EditText editText, int i2) {
            if (i2 != 301) {
                return;
            }
            editText.setTextAppearance(context, R.style.Widget.EditText);
            editText.setSingleLine(true);
            editText.setCursorVisible(true);
            editText.setBackgroundDrawable(d.ak(context));
            editText.setTextColor(b.u);
        }

        public static final void a(Context context, ListView listView, int i2) {
            if (i2 != t) {
                return;
            }
            listView.setBackgroundColor(b.e);
            listView.setCacheColorHint(b.b);
            listView.setPersistentDrawingCache(2);
            listView.setDivider(d.l(context));
            listView.setSelector(d.an(context));
            listView.setVerticalFadingEdgeEnabled(true);
        }

        public static final void a(Context context, ProgressBar progressBar, int i2) {
            if (i2 != s) {
                return;
            }
            progressBar.setIndeterminate(true);
            progressBar.setIndeterminateDrawable(a.a(context));
            progressBar.setMinimumWidth(i.a(context, 26.0f));
            progressBar.setMinimumHeight(i.a(context, 26.0f));
        }

        public static final void a(Context context, Spinner spinner, int i2) {
            if (i2 != u) {
                return;
            }
            spinner.setBackgroundDrawable(d.ap(context));
            spinner.setPadding(0, 0, 0, i.a(context, 4.0f));
        }

        public static final void a(Context context, Button button, int i2) {
            StateListDrawable stateListDrawableAi;
            if (i2 == 201) {
                button.setTextColor(b.q);
                button.setSingleLine(true);
                button.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                button.setTextSize(1, 17.0f);
                button.setGravity(17);
                stateListDrawableAi = d.ai(context);
            } else {
                if (i2 != 202) {
                    return;
                }
                button.setTextColor(b.r);
                button.setSingleLine(true);
                button.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                button.setTextSize(1, 17.0f);
                button.setGravity(17);
                stateListDrawableAi = d.aj(context);
            }
            button.setBackgroundDrawable(stateListDrawableAi);
        }
    }
}
