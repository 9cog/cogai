package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.g3;
import androidx.core.view.l0;
import androidx.core.view.v0;
import androidx.fragment.app.o0;
import androidx.lifecycle.k0;
import com.google.android.material.datepicker.a;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* loaded from: classes.dex */
public final class k<S> extends androidx.fragment.app.m {

    /* renamed from: b1  reason: collision with root package name */
    static final Object f7497b1 = "CONFIRM_BUTTON_TAG";

    /* renamed from: c1  reason: collision with root package name */
    static final Object f7498c1 = "CANCEL_BUTTON_TAG";

    /* renamed from: d1  reason: collision with root package name */
    static final Object f7499d1 = "TOGGLE_BUTTON_TAG";
    private int B0;
    private com.google.android.material.datepicker.d<S> C0;
    private r<S> D0;
    private com.google.android.material.datepicker.a E0;
    private g F0;
    private i<S> G0;
    private int H0;
    private CharSequence I0;
    private boolean J0;
    private int K0;
    private int L0;
    private CharSequence M0;
    private int N0;
    private CharSequence O0;
    private int P0;
    private CharSequence Q0;
    private int R0;
    private CharSequence S0;
    private TextView T0;
    private TextView U0;
    private CheckableImageButton V0;
    private r4.g W0;
    private Button X0;
    private boolean Y0;
    private CharSequence Z0;

    /* renamed from: a1  reason: collision with root package name */
    private CharSequence f7500a1;

    /* renamed from: x0  reason: collision with root package name */
    private final LinkedHashSet<l<? super S>> f7501x0 = new LinkedHashSet<>();

    /* renamed from: y0  reason: collision with root package name */
    private final LinkedHashSet<View.OnClickListener> f7502y0 = new LinkedHashSet<>();

    /* renamed from: z0  reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f7503z0 = new LinkedHashSet<>();
    private final LinkedHashSet<DialogInterface.OnDismissListener> A0 = new LinkedHashSet<>();

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = k.this.f7501x0.iterator();
            while (it.hasNext()) {
                ((l) it.next()).a(k.this.D2());
            }
            k.this.e2();
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = k.this.f7502y0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            k.this.e2();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements l0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7506a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f7507b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f7508c;

        c(int i10, View view, int i11) {
            this.f7506a = i10;
            this.f7507b = view;
            this.f7508c = i11;
        }

        @Override // androidx.core.view.l0
        public g3 a(View view, g3 g3Var) {
            int i10 = g3Var.f(g3.m.d()).f3361b;
            if (this.f7506a >= 0) {
                this.f7507b.getLayoutParams().height = this.f7506a + i10;
                View view2 = this.f7507b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f7507b;
            view3.setPadding(view3.getPaddingLeft(), this.f7508c + i10, this.f7507b.getPaddingRight(), this.f7507b.getPaddingBottom());
            return g3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends q<S> {
        d() {
        }

        @Override // com.google.android.material.datepicker.q
        public void a(S s9) {
            k kVar = k.this;
            kVar.M2(kVar.B2());
            k.this.X0.setEnabled(k.this.y2().p());
        }
    }

    private String A2() {
        return y2().m(M1());
    }

    private static int C2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(x3.d.mtrl_calendar_content_padding);
        int i10 = n.A().f7518h;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(x3.d.mtrl_calendar_day_width) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(x3.d.mtrl_calendar_month_horizontal_padding));
    }

    private int E2(Context context) {
        int i10 = this.B0;
        return i10 != 0 ? i10 : y2().n(context);
    }

    private void F2(Context context) {
        this.V0.setTag(f7499d1);
        this.V0.setImageDrawable(w2(context));
        this.V0.setChecked(this.K0 != 0);
        v0.r0(this.V0, null);
        O2(this.V0);
        this.V0.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k.this.J2(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean G2(Context context) {
        return K2(context, 16843277);
    }

    private boolean H2() {
        return j0().getConfiguration().orientation == 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean I2(Context context) {
        return K2(context, x3.b.nestedScrollable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        this.X0.setEnabled(y2().p());
        this.V0.toggle();
        this.K0 = this.K0 == 1 ? 0 : 1;
        O2(this.V0);
        L2();
    }

    static boolean K2(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(o4.b.d(context, x3.b.materialCalendarStyle, i.class.getCanonicalName()), new int[]{i10});
        boolean z9 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z9;
    }

    private void L2() {
        int E2 = E2(M1());
        i<S> t22 = i.t2(y2(), E2, this.E0, this.F0);
        this.G0 = t22;
        k0 k0Var = t22;
        if (this.K0 == 1) {
            k0Var = m.d2(y2(), E2, this.E0);
        }
        this.D0 = (r<S>) k0Var;
        N2();
        M2(B2());
        o0 o10 = Q().o();
        o10.m(x3.f.mtrl_calendar_frame, this.D0);
        o10.h();
        this.D0.b2(new d());
    }

    private void N2() {
        this.T0.setText((this.K0 == 1 && H2()) ? this.f7500a1 : this.Z0);
    }

    private void O2(CheckableImageButton checkableImageButton) {
        this.V0.setContentDescription(checkableImageButton.getContext().getString(this.K0 == 1 ? x3.i.mtrl_picker_toggle_to_calendar_input_mode : x3.i.mtrl_picker_toggle_to_text_input_mode));
    }

    private static Drawable w2(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, i.a.b(context, x3.e.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], i.a.b(context, x3.e.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    private void x2(Window window) {
        if (this.Y0) {
            return;
        }
        View findViewById = N1().findViewById(x3.f.fullscreen_header);
        com.google.android.material.internal.d.a(window, true, com.google.android.material.internal.s.d(findViewById), null);
        v0.F0(findViewById, new c(findViewById.getLayoutParams().height, findViewById, findViewById.getPaddingTop()));
        this.Y0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.material.datepicker.d<S> y2() {
        if (this.C0 == null) {
            this.C0 = (com.google.android.material.datepicker.d) P().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.C0;
    }

    private static CharSequence z2(CharSequence charSequence) {
        if (charSequence != null) {
            String[] split = TextUtils.split(String.valueOf(charSequence), "\n");
            return split.length > 1 ? split[0] : charSequence;
        }
        return null;
    }

    public String B2() {
        return y2().g(getContext());
    }

    public final S D2() {
        return y2().r();
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.Fragment
    public final void L0(Bundle bundle) {
        super.L0(bundle);
        if (bundle == null) {
            bundle = P();
        }
        this.B0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.C0 = (com.google.android.material.datepicker.d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.E0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.F0 = (g) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.H0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.I0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.K0 = bundle.getInt("INPUT_MODE_KEY");
        this.L0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.M0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.N0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.O0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.P0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.Q0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.R0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.S0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence charSequence = this.I0;
        if (charSequence == null) {
            charSequence = M1().getResources().getText(this.H0);
        }
        this.Z0 = charSequence;
        this.f7500a1 = z2(charSequence);
    }

    void M2(String str) {
        this.U0.setContentDescription(A2());
        this.U0.setText(str);
    }

    @Override // androidx.fragment.app.Fragment
    public final View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View findViewById;
        LinearLayout.LayoutParams layoutParams;
        View inflate = layoutInflater.inflate(this.J0 ? x3.h.mtrl_picker_fullscreen : x3.h.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        g gVar = this.F0;
        if (gVar != null) {
            gVar.j(context);
        }
        if (this.J0) {
            findViewById = inflate.findViewById(x3.f.mtrl_calendar_frame);
            layoutParams = new LinearLayout.LayoutParams(C2(context), -2);
        } else {
            findViewById = inflate.findViewById(x3.f.mtrl_calendar_main_pane);
            layoutParams = new LinearLayout.LayoutParams(C2(context), -1);
        }
        findViewById.setLayoutParams(layoutParams);
        TextView textView = (TextView) inflate.findViewById(x3.f.mtrl_picker_header_selection_text);
        this.U0 = textView;
        v0.t0(textView, 1);
        this.V0 = (CheckableImageButton) inflate.findViewById(x3.f.mtrl_picker_header_toggle);
        this.T0 = (TextView) inflate.findViewById(x3.f.mtrl_picker_title_text);
        F2(context);
        this.X0 = (Button) inflate.findViewById(x3.f.confirm_button);
        if (y2().p()) {
            this.X0.setEnabled(true);
        } else {
            this.X0.setEnabled(false);
        }
        this.X0.setTag(f7497b1);
        CharSequence charSequence = this.M0;
        if (charSequence != null) {
            this.X0.setText(charSequence);
        } else {
            int i10 = this.L0;
            if (i10 != 0) {
                this.X0.setText(i10);
            }
        }
        CharSequence charSequence2 = this.O0;
        if (charSequence2 != null) {
            this.X0.setContentDescription(charSequence2);
        } else if (this.N0 != 0) {
            this.X0.setContentDescription(getContext().getResources().getText(this.N0));
        }
        this.X0.setOnClickListener(new a());
        Button button = (Button) inflate.findViewById(x3.f.cancel_button);
        button.setTag(f7498c1);
        CharSequence charSequence3 = this.Q0;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.P0;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        CharSequence charSequence4 = this.S0;
        if (charSequence4 == null) {
            if (this.R0 != 0) {
                charSequence4 = getContext().getResources().getText(this.R0);
            }
            button.setOnClickListener(new b());
            return inflate;
        }
        button.setContentDescription(charSequence4);
        button.setOnClickListener(new b());
        return inflate;
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.Fragment
    public final void h1(Bundle bundle) {
        super.h1(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.B0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.C0);
        a.b bVar = new a.b(this.E0);
        i<S> iVar = this.G0;
        n o22 = iVar == null ? null : iVar.o2();
        if (o22 != null) {
            bVar.b(o22.f7520j);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.F0);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.H0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.I0);
        bundle.putInt("INPUT_MODE_KEY", this.K0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.L0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.M0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.N0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.O0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.P0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.Q0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.R0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.S0);
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.Fragment
    public void i1() {
        super.i1();
        Window window = n2().getWindow();
        if (this.J0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.W0);
            x2(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = j0().getDimensionPixelOffset(x3.d.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.W0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new h4.a(n2(), rect));
        }
        L2();
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.Fragment
    public void j1() {
        this.D0.c2();
        super.j1();
    }

    @Override // androidx.fragment.app.m
    public final Dialog j2(Bundle bundle) {
        Dialog dialog = new Dialog(M1(), E2(M1()));
        Context context = dialog.getContext();
        this.J0 = G2(context);
        int i10 = x3.b.materialCalendarStyle;
        int i11 = x3.j.Widget_MaterialComponents_MaterialCalendar;
        this.W0 = new r4.g(context, null, i10, i11);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, x3.k.E2, i10, i11);
        int color = obtainStyledAttributes.getColor(x3.k.F2, 0);
        obtainStyledAttributes.recycle();
        this.W0.O(context);
        this.W0.Y(ColorStateList.valueOf(color));
        this.W0.X(v0.x(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f7503z0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.A0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) r0();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }
}
