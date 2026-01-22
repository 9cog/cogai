package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.LinearLayout;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import com.google.android.material.button.MaterialButton;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupcompat.template.FooterActionButton;
import java.util.HashMap;
/* compiled from: PG */
/* renamed from: kqd  reason: default package */
/* loaded from: classes.dex */
public final class kqd implements kqi {
    public static final bdy o = new bdy("FooterBarMixin");
    public final Context a;
    final boolean b;
    final boolean c;
    final boolean d;
    final boolean e;
    public LinearLayout f;
    public kqe g;
    public kqe h;
    public int i;
    int j;
    int k;
    final int l;
    final int m;
    public final nfq n;
    private final ViewStub p;
    private int q;
    private int r;
    private int s;
    private final int t;
    private final int u;
    private final int v;
    private final int w;

    public kqd(TemplateLayout templateLayout, AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        nfq nfqVar = new nfq((byte[]) null);
        this.n = nfqVar;
        Context context = templateLayout.getContext();
        this.a = context;
        this.p = (ViewStub) templateLayout.g(R.id.suc_layout_footer);
        kqf.a.clear();
        kpf kpfVar = (kpf) templateLayout;
        this.b = kpfVar.e();
        this.c = kpfVar.d();
        this.d = kpfVar.f();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kpg.a, i, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(16, 0);
        this.l = dimensionPixelSize;
        this.r = obtainStyledAttributes.getDimensionPixelSize(15, dimensionPixelSize);
        this.s = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        this.j = obtainStyledAttributes.getDimensionPixelSize(14, 0);
        this.k = obtainStyledAttributes.getDimensionPixelSize(13, 0);
        int color = obtainStyledAttributes.getColor(17, 0);
        this.t = color;
        int color2 = obtainStyledAttributes.getColor(21, 0);
        this.u = color2;
        this.e = obtainStyledAttributes.getBoolean(0, false);
        int color3 = obtainStyledAttributes.getColor(20, 0);
        this.v = color3;
        int color4 = obtainStyledAttributes.getColor(24, 0);
        this.w = color4;
        obtainStyledAttributes.getColor(19, 0);
        obtainStyledAttributes.getColor(23, 0);
        this.m = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        int resourceId = obtainStyledAttributes.getResourceId(18, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(22, 0);
        obtainStyledAttributes.recycle();
        if (resourceId2 != 0) {
            kqe w = kgj.w(resourceId2, context);
            knj.c("setSecondaryButton");
            j();
            if (true != kpz.q(context)) {
                i3 = 2132017923;
            } else {
                i3 = 2132017921;
            }
            kpk kpkVar = new kpk(i(w, i3, kpx.CONFIG_FOOTER_SECONDARY_BUTTON_BG_COLOR), kpx.CONFIG_FOOTER_SECONDARY_BUTTON_BG_COLOR, kpx.CONFIG_FOOTER_BUTTON_DISABLED_ALPHA, kpx.CONFIG_FOOTER_BUTTON_DISABLED_BG_COLOR, kpx.CONFIG_FOOTER_SECONDARY_BUTTON_DISABLED_TEXT_COLOR, k(w.a), kpx.CONFIG_FOOTER_SECONDARY_BUTTON_TEXT_COLOR, kpx.CONFIG_FOOTER_SECONDARY_BUTTON_MARGIN_START, kpx.CONFIG_FOOTER_BUTTON_TEXT_SIZE, kpx.CONFIG_FOOTER_BUTTON_MIN_HEIGHT, kpx.CONFIG_FOOTER_BUTTON_FONT_FAMILY, kpx.CONFIG_FOOTER_BUTTON_FONT_WEIGHT, kpx.CONFIG_FOOTER_BUTTON_TEXT_STYLE, kpx.CONFIG_FOOTER_BUTTON_RADIUS, kpx.CONFIG_FOOTER_BUTTON_RIPPLE_COLOR_ALPHA);
            kqg l = l(w, kpkVar);
            final Button button = (Button) l;
            this.q = button.getId();
            if (l instanceof kqh) {
                kqh kqhVar = (kqh) l;
            } else if (button instanceof FooterActionButton) {
                ((FooterActionButton) l).b = false;
            } else {
                o.r("Set the primary button style error when setting secondary button.");
            }
            this.h = w;
            c(button, color2);
            m(button, kpkVar);
            if (kpz.q(context)) {
                boolean z = this.h.c;
                kqf.c(button, color4);
            }
            d();
            button.post(new Runnable(this) { // from class: kqb
                public final /* synthetic */ kqd a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (r3 != 0) {
                        kqd kqdVar = this.a;
                        if (kpz.r(kqdVar.a) && kgj.v(kqdVar.a)) {
                            button.requestFocus();
                            return;
                        }
                        return;
                    }
                    kqd kqdVar2 = this.a;
                    if (kpz.r(kqdVar2.a) && kgj.v(kqdVar2.a)) {
                        if (kqdVar2.i == 0 || kqdVar2.a().getVisibility() != 0) {
                            button.requestFocus();
                        }
                    }
                }
            });
            nfqVar.f(true, true);
        }
        if (resourceId != 0) {
            kqe w2 = kgj.w(resourceId, context);
            knj.c("setPrimaryButton");
            j();
            if (true != kpz.q(context)) {
                i2 = 2132017922;
            } else {
                i2 = 2132017920;
            }
            kpk kpkVar2 = new kpk(i(w2, i2, kpx.CONFIG_FOOTER_PRIMARY_BUTTON_BG_COLOR), kpx.CONFIG_FOOTER_PRIMARY_BUTTON_BG_COLOR, kpx.CONFIG_FOOTER_BUTTON_DISABLED_ALPHA, kpx.CONFIG_FOOTER_BUTTON_DISABLED_BG_COLOR, kpx.CONFIG_FOOTER_PRIMARY_BUTTON_DISABLED_TEXT_COLOR, k(w2.a), kpx.CONFIG_FOOTER_PRIMARY_BUTTON_TEXT_COLOR, kpx.CONFIG_FOOTER_PRIMARY_BUTTON_MARGIN_START, kpx.CONFIG_FOOTER_BUTTON_TEXT_SIZE, kpx.CONFIG_FOOTER_BUTTON_MIN_HEIGHT, kpx.CONFIG_FOOTER_BUTTON_FONT_FAMILY, kpx.CONFIG_FOOTER_BUTTON_FONT_WEIGHT, kpx.CONFIG_FOOTER_BUTTON_TEXT_STYLE, kpx.CONFIG_FOOTER_BUTTON_RADIUS, kpx.CONFIG_FOOTER_BUTTON_RIPPLE_COLOR_ALPHA);
            kqg l2 = l(w2, kpkVar2);
            final Button button2 = (Button) l2;
            this.i = button2.getId();
            if (l2 instanceof kqh) {
                kqh kqhVar2 = (kqh) l2;
            } else if (button2 instanceof FooterActionButton) {
                ((FooterActionButton) l2).b = true;
            } else {
                o.r("Set the primary button style error when setting primary button.");
            }
            this.g = w2;
            c(button2, color);
            m(button2, kpkVar2);
            if (kpz.q(context)) {
                boolean z2 = this.g.c;
                kqf.c(button2, color3);
            }
            d();
            button2.post(new Runnable(this) { // from class: kqb
                public final /* synthetic */ kqd a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (r3 != 0) {
                        kqd kqdVar = this.a;
                        if (kpz.r(kqdVar.a) && kgj.v(kqdVar.a)) {
                            button2.requestFocus();
                            return;
                        }
                        return;
                    }
                    kqd kqdVar2 = this.a;
                    if (kpz.r(kqdVar2.a) && kgj.v(kqdVar2.a)) {
                        if (kqdVar2.i == 0 || kqdVar2.a().getVisibility() != 0) {
                            button2.requestFocus();
                        }
                    }
                }
            });
            nfqVar.g(true, true);
        }
    }

    public static final boolean h(Button button, float f) {
        if (new StaticLayout(button.getText().toString(), button.getPaint(), (((int) f) - button.getPaddingLeft()) - button.getPaddingRight(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false).getLineCount() > 1) {
            return true;
        }
        return false;
    }

    private final int i(kqe kqeVar, int i, kpx kpxVar) {
        int i2 = kqeVar.d;
        if (i2 != 0 && !this.b && !kpz.q(this.a)) {
            i = i2;
        }
        if (this.b) {
            Context context = this.a;
            if (kpz.h(context).c(context, kpxVar) == 0) {
                if (true != kpz.q(this.a)) {
                    return 2132017923;
                }
                return 2132017921;
            } else if (true != kpz.q(this.a)) {
                return 2132017922;
            } else {
                return 2132017920;
            }
        }
        return i;
    }

    private final LinearLayout j() {
        if (this.f == null) {
            if (this.p != null) {
                this.p.setLayoutInflater(LayoutInflater.from(new ContextThemeWrapper(this.a, 2132017925)));
                this.p.setLayoutResource(R.layout.suc_footer_button_bar);
                LinearLayout linearLayout = (LinearLayout) this.p.inflate();
                this.f = linearLayout;
                if (linearLayout != null) {
                    linearLayout.setId(View.generateViewId());
                    linearLayout.setPadding(this.j, this.r, this.k, this.s);
                    if (e()) {
                        linearLayout.setGravity(8388629);
                    }
                }
                LinearLayout linearLayout2 = this.f;
                if (linearLayout2 != null && this.b) {
                    if (!this.d) {
                        Context context = this.a;
                        linearLayout2.setBackgroundColor(kpz.h(context).c(context, kpx.CONFIG_FOOTER_BAR_BG_COLOR));
                    }
                    if (kpz.h(this.a).s(kpx.CONFIG_FOOTER_BUTTON_PADDING_TOP)) {
                        Context context2 = this.a;
                        this.r = (int) kpz.h(context2).a(context2, kpx.CONFIG_FOOTER_BUTTON_PADDING_TOP);
                    }
                    if (kpz.h(this.a).s(kpx.CONFIG_FOOTER_BUTTON_PADDING_BOTTOM)) {
                        Context context3 = this.a;
                        this.s = (int) kpz.h(context3).a(context3, kpx.CONFIG_FOOTER_BUTTON_PADDING_BOTTOM);
                    }
                    if (kpz.h(this.a).s(kpx.CONFIG_FOOTER_BAR_PADDING_START)) {
                        Context context4 = this.a;
                        this.j = (int) kpz.h(context4).a(context4, kpx.CONFIG_FOOTER_BAR_PADDING_START);
                    }
                    if (kpz.h(this.a).s(kpx.CONFIG_FOOTER_BAR_PADDING_END)) {
                        Context context5 = this.a;
                        this.k = (int) kpz.h(context5).a(context5, kpx.CONFIG_FOOTER_BAR_PADDING_END);
                    }
                    linearLayout2.setPadding(this.j, this.r, this.k, this.s);
                    if (kpz.h(this.a).s(kpx.CONFIG_FOOTER_BAR_MIN_HEIGHT)) {
                        Context context6 = this.a;
                        int a = (int) kpz.h(context6).a(context6, kpx.CONFIG_FOOTER_BAR_MIN_HEIGHT);
                        if (a > 0) {
                            linearLayout2.setMinimumHeight(a);
                        }
                    }
                }
            } else {
                throw new IllegalStateException("Footer stub is not found in this template");
            }
        }
        return this.f;
    }

    private static kpx k(int i) {
        switch (i) {
            case 1:
                return kpx.CONFIG_FOOTER_BUTTON_ICON_ADD_ANOTHER;
            case 2:
                return kpx.CONFIG_FOOTER_BUTTON_ICON_CANCEL;
            case 3:
                return kpx.CONFIG_FOOTER_BUTTON_ICON_CLEAR;
            case 4:
                return kpx.CONFIG_FOOTER_BUTTON_ICON_DONE;
            case Barcode.PRODUCT /* 5 */:
                return kpx.CONFIG_FOOTER_BUTTON_ICON_NEXT;
            case Barcode.SMS /* 6 */:
                return kpx.CONFIG_FOOTER_BUTTON_ICON_OPT_IN;
            case Barcode.TEXT /* 7 */:
                return kpx.CONFIG_FOOTER_BUTTON_ICON_SKIP;
            case 8:
                return kpx.CONFIG_FOOTER_BUTTON_ICON_STOP;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final kqg l(kqe kqeVar, kpk kpkVar) {
        kqg kqgVar;
        Context context = this.a;
        int i = kpkVar.o;
        if (kpz.q(context)) {
            try {
                if (i == 2132017920) {
                    kqgVar = new kqh(new ContextThemeWrapper(context, 2132017920), R.attr.sucMaterialButtonStyle);
                } else {
                    kqgVar = new kqh(new ContextThemeWrapper(context, i), R.attr.sucMaterialOutlinedButtonStyle);
                }
            } catch (IllegalArgumentException e) {
                o.r("Applyed invalid material theme: ".concat(e.toString()));
                if (i == 2132017920) {
                    i = 2132017922;
                } else {
                    i = 2132017923;
                }
            }
            Button button = (Button) kqgVar;
            button.setId(View.generateViewId());
            button.setText(kqeVar.b);
            button.setOnClickListener(kqeVar);
            button.setVisibility(0);
            button.setEnabled(true);
            if (!(kqgVar instanceof kqh)) {
                ((kqh) kqgVar).g = kqeVar;
            } else if (button instanceof FooterActionButton) {
                ((FooterActionButton) kqgVar).a = kqeVar;
            } else {
                o.r("Set the footer button error!");
            }
            button.getId();
            return kqgVar;
        }
        kqgVar = (kqg) LayoutInflater.from(new ContextThemeWrapper(context, i)).inflate(R.layout.suc_button, (ViewGroup) null, false);
        Button button2 = (Button) kqgVar;
        button2.setId(View.generateViewId());
        button2.setText(kqeVar.b);
        button2.setOnClickListener(kqeVar);
        button2.setVisibility(0);
        button2.setEnabled(true);
        if (!(kqgVar instanceof kqh)) {
        }
        button2.getId();
        return kqgVar;
    }

    private final void m(Button button, kpk kpkVar) {
        int c;
        RippleDrawable rippleDrawable;
        int i;
        Typeface create;
        GradientDrawable gradientDrawable;
        Drawable drawable;
        Drawable drawable2;
        if (this.b) {
            Context context = this.a;
            boolean z = this.c;
            int id = button.getId();
            int i2 = this.i;
            kqf.a.put(Integer.valueOf(button.getId()), button.getTextColors());
            if (!z) {
                if (button.isEnabled()) {
                    kqf.d(context, button, kpkVar.f);
                } else {
                    kqf.b(context, button, kpkVar.d);
                }
                kpx kpxVar = kpkVar.a;
                kpx kpxVar2 = kpkVar.b;
                kpx kpxVar3 = kpkVar.c;
                knj.b(true, "Update button background only support on sdk Q or higher");
                int c2 = kpz.h(context).c(context, kpxVar);
                float A = kpz.h(context).A(context, kpxVar2);
                int c3 = kpz.h(context).c(context, kpxVar3);
                int[] iArr = {-16842910};
                int[] iArr2 = new int[0];
                if (c2 != 0) {
                    if (A <= 0.0f) {
                        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{16842803});
                        float f = obtainStyledAttributes.getFloat(0, 0.26f);
                        obtainStyledAttributes.recycle();
                        A = f;
                    }
                    if (c3 == 0) {
                        c3 = c2;
                    }
                    ColorStateList colorStateList = new ColorStateList(new int[][]{iArr, iArr2}, new int[]{kqf.a(c3, A), c2});
                    button.getBackground().mutate().setState(new int[0]);
                    button.refreshDrawableState();
                    button.setBackgroundTintList(colorStateList);
                }
            }
            kpx kpxVar4 = kpkVar.f;
            kpx kpxVar5 = kpkVar.n;
            if (z) {
                c = button.getTextColors().getDefaultColor();
            } else {
                c = kpz.h(context).c(context, kpxVar4);
            }
            float A2 = kpz.h(context).A(context, kpxVar5);
            Drawable background = button.getBackground();
            if (background instanceof InsetDrawable) {
                rippleDrawable = (RippleDrawable) ((InsetDrawable) background).getDrawable();
            } else if (background instanceof RippleDrawable) {
                rippleDrawable = (RippleDrawable) background;
            } else {
                rippleDrawable = null;
            }
            if (rippleDrawable != null) {
                int a = kqf.a(c, A2);
                ColorStateList colorStateList2 = new ColorStateList(new int[][]{new int[]{16842919}, new int[]{16842908}, StateSet.NOTHING}, new int[]{a, a, 0});
                if (kpz.q(context) && (button instanceof kqh)) {
                    kqh kqhVar = (kqh) button;
                    if (kqhVar.g()) {
                        kjd kjdVar = ((MaterialButton) kqhVar).b;
                        if (kjdVar.m != colorStateList2) {
                            kjdVar.m = colorStateList2;
                            if (kjdVar.a.getBackground() instanceof RippleDrawable) {
                                ((RippleDrawable) kjdVar.a.getBackground()).setColor(knc.a(colorStateList2));
                            }
                        }
                    }
                } else {
                    rippleDrawable.setColor(colorStateList2);
                }
            }
            kpx kpxVar6 = kpkVar.g;
            ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
            if (kpz.h(context).s(kpxVar6) && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins((int) kpz.h(context).a(context, kpxVar6), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
            float a2 = kpz.h(context).a(context, kpkVar.h);
            if (a2 > 0.0f) {
                button.setTextSize(0, a2);
            }
            kpx kpxVar7 = kpkVar.i;
            if (kpz.h(context).s(kpxVar7)) {
                float a3 = kpz.h(context).a(context, kpxVar7);
                if (a3 > 0.0f) {
                    button.setMinHeight((int) a3);
                }
            }
            kpx kpxVar8 = kpkVar.j;
            kpx kpxVar9 = kpkVar.k;
            kpx kpxVar10 = kpkVar.l;
            String j = kpz.h(context).j(context, kpxVar8);
            if (kpz.h(context).s(kpxVar10)) {
                i = kpz.h(context).d(context, kpxVar10, 0);
            } else {
                i = 0;
            }
            if (kpz.o(context) && kpz.h(context).s(kpxVar9)) {
                create = Typeface.create(Typeface.create(j, i), kpz.h(context).d(context, kpxVar9, 400), false);
            } else {
                create = Typeface.create(j, i);
            }
            if (create != null) {
                button.setTypeface(create);
            }
            float a4 = kpz.h(context).a(context, kpkVar.m);
            if (kpz.q(context) && (button instanceof kqh)) {
                kqh kqhVar2 = (kqh) button;
                int i3 = (int) a4;
                if (kqhVar2.g()) {
                    kjd kjdVar2 = ((MaterialButton) kqhVar2).b;
                    if (!kjdVar2.p || kjdVar2.h != i3) {
                        kjdVar2.h = i3;
                        kjdVar2.p = true;
                        kjdVar2.c(kjdVar2.b.e(i3));
                    }
                }
            } else {
                Drawable background2 = button.getBackground();
                if (background2 instanceof InsetDrawable) {
                    gradientDrawable = (GradientDrawable) ((LayerDrawable) ((InsetDrawable) background2).getDrawable()).getDrawable(0);
                } else if (background2 instanceof RippleDrawable) {
                    RippleDrawable rippleDrawable2 = (RippleDrawable) background2;
                    if (rippleDrawable2.getDrawable(0) instanceof GradientDrawable) {
                        gradientDrawable = (GradientDrawable) rippleDrawable2.getDrawable(0);
                    } else {
                        gradientDrawable = (GradientDrawable) ((InsetDrawable) rippleDrawable2.getDrawable(0)).getDrawable();
                    }
                } else {
                    gradientDrawable = null;
                }
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadius(a4);
                }
            }
            kpx kpxVar11 = kpkVar.e;
            if (button != null) {
                if (kpxVar11 != null) {
                    drawable = kpz.h(context).f(context, kpxVar11);
                } else {
                    drawable = null;
                }
                if (drawable != null) {
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                }
                if (id != i2) {
                    drawable2 = null;
                } else {
                    drawable2 = drawable;
                }
                if (id == i2) {
                    drawable = null;
                }
                button.setCompoundDrawablesRelative(drawable, null, drawable2, null);
            }
            if (!this.c) {
                kpx kpxVar12 = kpkVar.f;
                kpx kpxVar13 = kpkVar.d;
                if (button.isEnabled()) {
                    kqf.d(this.a, button, kpxVar12);
                } else {
                    kqf.b(this.a, button, kpxVar13);
                }
            }
        }
    }

    public final Button a() {
        LinearLayout linearLayout = this.f;
        if (linearLayout == null) {
            return null;
        }
        return (Button) linearLayout.findViewById(this.i);
    }

    public final Button b() {
        LinearLayout linearLayout = this.f;
        if (linearLayout == null) {
            return null;
        }
        return (Button) linearLayout.findViewById(this.q);
    }

    protected final void c(Button button, int i) {
        boolean z;
        if (!this.c && i != 0) {
            HashMap hashMap = kqf.a;
            button.getBackground().mutate().setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
        this.f.addView(button);
        Button a = a();
        Button b = b();
        boolean z2 = true;
        int i2 = 0;
        if (a != null && a.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (b == null || b.getVisibility() != 0) {
            z2 = false;
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            if (!z && !z2) {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
        }
    }

    protected final void d() {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout j = j();
        Button a = a();
        Button b = b();
        j.removeAllViews();
        int i = this.a.getResources().getConfiguration().orientation;
        if (b != null) {
            j.addView(b);
        }
        if (!e() && !kpz.q(this.a)) {
            Context context = this.a;
            LinearLayout j2 = j();
            View view = new View(context);
            view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
            view.setVisibility(4);
            j2.addView(view);
        }
        if (a != null) {
            j.addView(a);
        }
        if (a != null && (layoutParams2 = (LinearLayout.LayoutParams) a.getLayoutParams()) != null) {
            layoutParams2.width = -2;
            layoutParams2.weight = 0.0f;
            a.setLayoutParams(layoutParams2);
        }
        if (b != null && (layoutParams = (LinearLayout.LayoutParams) b.getLayoutParams()) != null) {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
            b.setLayoutParams(layoutParams);
        }
        if (kpz.q(this.a)) {
            this.f.getViewTreeObserver().addOnGlobalLayoutListener(new kqc(this));
        }
    }

    protected final boolean e() {
        if (kpz.h(this.a).s(kpx.CONFIG_FOOTER_BUTTON_ALIGNED_END)) {
            Context context = this.a;
            return kpz.h(context).l(context, kpx.CONFIG_FOOTER_BUTTON_ALIGNED_END, false);
        }
        return this.e;
    }

    public final boolean f() {
        if (a() != null && a().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        if (b() != null && b().getVisibility() == 0) {
            return true;
        }
        return false;
    }
}
