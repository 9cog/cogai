package com.google.android.setupdesign;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.as.R;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.view.BottomScrollView;
/* compiled from: PG */
/* loaded from: classes.dex */
public class GlifLayout extends kpf {
    public static final /* synthetic */ int f = 0;
    private static final bdy k = new bdy(GlifLayout.class);
    private ColorStateList g;
    private boolean h;
    private boolean i;
    private ColorStateList j;

    public GlifLayout(Context context) {
        this(context, 0, 0);
    }

    private final void q(AttributeSet attributeSet, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int a;
        if (isInEditMode()) {
            return;
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, kqr.f, i, 0);
        boolean z2 = obtainStyledAttributes.getBoolean(4, false);
        if (e() && z2) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        k(kra.class, new kra(this, attributeSet, i));
        k(kqx.class, new kqx(this, attributeSet, i));
        k(krb.class, new krb(this, attributeSet, i));
        k(kre.class, new kre(this));
        k(krf.class, new krf(this, attributeSet, i));
        k(krd.class, new krd(this));
        k(kqy.class, new kqy(this));
        k(krg.class, new krg());
        ScrollView l = l();
        if (l != null) {
            new krh(l);
        }
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(2);
        if (colorStateList != null) {
            this.g = colorStateList;
            r();
            ProgressBar a2 = ((krf) i(krf.class)).a();
            if (a2 != null) {
                a2.setIndeterminateTintList(colorStateList);
                a2.setProgressBackgroundTintList(colorStateList);
            }
        }
        if (p() && !f()) {
            getRootView().setBackgroundColor(kpz.h(getContext()).c(getContext(), kpx.CONFIG_LAYOUT_BACKGROUND_COLOR));
        }
        View g = g(R.id.sud_layout_content);
        if (g != null) {
            if (e()) {
                kgj.r(g);
            }
            if (!(this instanceof kqp)) {
                Context context = g.getContext();
                boolean s = kpz.h(context).s(kpx.CONFIG_CONTENT_PADDING_TOP);
                if (e() && s && (a = (int) kpz.h(context).a(context, kpx.CONFIG_CONTENT_PADDING_TOP)) != g.getPaddingTop()) {
                    g.setPadding(g.getPaddingStart(), a, g.getPaddingEnd(), g.getPaddingBottom());
                }
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sud_glif_land_middle_horizontal_spacing);
        if (e() && kpz.h(getContext()).s(kpx.CONFIG_LAND_MIDDLE_HORIZONTAL_SPACING)) {
            dimensionPixelSize = (int) kpz.h(getContext()).a(getContext(), kpx.CONFIG_LAND_MIDDLE_HORIZONTAL_SPACING);
        }
        View g2 = g(R.id.sud_landscape_header_area);
        if (g2 != null) {
            if (e() && kpz.h(getContext()).s(kpx.CONFIG_LAYOUT_MARGIN_END)) {
                i4 = (int) kpz.h(getContext()).a(getContext(), kpx.CONFIG_LAYOUT_MARGIN_END);
            } else {
                TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(new int[]{R.attr.sudMarginEnd});
                int dimensionPixelSize2 = obtainStyledAttributes2.getDimensionPixelSize(0, 0);
                obtainStyledAttributes2.recycle();
                i4 = dimensionPixelSize2;
            }
            g2.setPadding(g2.getPaddingStart(), g2.getPaddingTop(), (dimensionPixelSize / 2) - i4, g2.getPaddingBottom());
        }
        View g3 = g(R.id.sud_landscape_content_area);
        if (g3 != null) {
            if (e() && kpz.h(getContext()).s(kpx.CONFIG_LAYOUT_MARGIN_START)) {
                i2 = (int) kpz.h(getContext()).a(getContext(), kpx.CONFIG_LAYOUT_MARGIN_START);
            } else {
                TypedArray obtainStyledAttributes3 = getContext().obtainStyledAttributes(new int[]{R.attr.sudMarginStart});
                int dimensionPixelSize3 = obtainStyledAttributes3.getDimensionPixelSize(0, 0);
                obtainStyledAttributes3.recycle();
                i2 = dimensionPixelSize3;
            }
            if (g2 != null) {
                i3 = (dimensionPixelSize / 2) - i2;
            } else {
                i3 = 0;
            }
            g3.setPadding(i3, g3.getPaddingTop(), g3.getPaddingEnd(), g3.getPaddingBottom());
        }
        if (kpz.r(getContext())) {
            View g4 = g(R.id.sud_header_scroll_view);
            if (g4 != null) {
                g4.setFocusable(false);
            }
            View g5 = g(R.id.sud_scroll_view);
            if (g5 != null) {
                g5.setFocusable(false);
            }
        }
        this.j = obtainStyledAttributes.getColorStateList(0);
        r();
        this.h = obtainStyledAttributes.getBoolean(1, true);
        r();
        int resourceId = obtainStyledAttributes.getResourceId(3, 0);
        if (resourceId != 0) {
            ViewStub viewStub = (ViewStub) g(R.id.sud_layout_sticky_header);
            viewStub.setLayoutResource(resourceId);
            viewStub.inflate();
        }
        if (kpz.q(getContext())) {
            m();
        }
        if (kpz.q(getContext())) {
            final Activity e = kpz.e(getContext());
            kqy kqyVar = (kqy) i(kqy.class);
            if (kqyVar != null) {
                Button a3 = kqyVar.a();
                if (a3 != null) {
                    a3.setVisibility(0);
                    kqyVar.b().setVisibility(0);
                }
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: kqm
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = GlifLayout.f;
                        e.onBackPressed();
                    }
                };
                Button a4 = kqyVar.a();
                if (a4 != null) {
                    a4.setOnClickListener(onClickListener);
                }
            } else {
                k.t("FloatingBackButtonMixin button is null");
            }
        }
        obtainStyledAttributes.recycle();
    }

    private final void r() {
        int i;
        Drawable colorDrawable;
        if (g(R.id.suc_layout_status) != null) {
            ColorStateList colorStateList = this.j;
            if (colorStateList != null) {
                i = colorStateList.getDefaultColor();
            } else {
                ColorStateList colorStateList2 = this.g;
                if (colorStateList2 != null) {
                    i = colorStateList2.getDefaultColor();
                } else {
                    i = 0;
                }
            }
            if (this.h) {
                colorDrawable = new kqo(i);
            } else {
                colorDrawable = new ColorDrawable(i);
            }
            ((kqj) i(kqj.class)).a(colorDrawable);
        }
    }

    @Override // defpackage.kpf, com.google.android.setupcompat.internal.TemplateLayout
    protected View a(LayoutInflater layoutInflater, int i) {
        if (i == 0) {
            Context context = getContext();
            boolean n = kpz.n(context);
            boolean j = bdx.o(context).j(kpz.e(context));
            if (n && j) {
                if (o()) {
                    i = R.layout.sud_glif_expressive_embedded_template;
                } else {
                    i = R.layout.sud_glif_embedded_template;
                }
            } else if (o()) {
                i = R.layout.sud_glif_expressive_template;
            } else {
                Context context2 = getContext();
                int i2 = kql.a;
                if (kpz.p(context2)) {
                    i = R.layout.sud_glif_template_two_pane;
                } else {
                    i = R.layout.sud_glif_template;
                }
            }
        }
        return h(layoutInflater, 2132018055, i);
    }

    @Override // defpackage.kpf, com.google.android.setupcompat.internal.TemplateLayout
    protected ViewGroup b(int i) {
        if (i == 0) {
            i = R.id.sud_layout_content;
        }
        return super.b(i);
    }

    public final ScrollView l() {
        View g = g(R.id.sud_scroll_view);
        if (g instanceof ScrollView) {
            return (ScrollView) g;
        }
        return null;
    }

    protected void m() {
        ScrollView l = l();
        if (l instanceof BottomScrollView) {
            ((BottomScrollView) l).a = new kqn(this);
        }
    }

    public final void n(boolean z) {
        LinearLayout linearLayout;
        kqd kqdVar = (kqd) i(kqd.class);
        if (kqdVar != null && (linearLayout = kqdVar.f) != null) {
            if (z) {
                linearLayout.setBackgroundColor(0);
                return;
            }
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(R.attr.sudFooterBackgroundColor, typedValue, true);
            linearLayout.setBackgroundColor(typedValue.data);
        }
    }

    protected final boolean o() {
        if (kpz.q(getContext()) && Build.VERSION.SDK_INT >= 35) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    protected final void onFinishInflate() {
        int i;
        ViewGroup.LayoutParams layoutParams;
        int dimension;
        super.onFinishInflate();
        krb krbVar = (krb) i(krb.class);
        int i2 = 0;
        if (kjt.x(krbVar.a)) {
            ImageView b = krbVar.b();
            FrameLayout a = krbVar.a();
            if (b != null && a != null) {
                Context context = b.getContext();
                int v = kjt.v(context);
                if (v != 0 && !kpz.q(context) && (b.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) b.getLayoutParams();
                    layoutParams2.gravity = v;
                    b.setLayoutParams(layoutParams2);
                }
                if (kpz.h(context).s(kpx.CONFIG_ICON_SIZE)) {
                    b.getViewTreeObserver().addOnPreDrawListener(new kri(b));
                    ViewGroup.LayoutParams layoutParams3 = b.getLayoutParams();
                    layoutParams3.height = (int) kpz.h(context).a(context, kpx.CONFIG_ICON_SIZE);
                    layoutParams3.width = -2;
                    b.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    Drawable drawable = b.getDrawable();
                    if (drawable != null) {
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        int intrinsicHeight = drawable.getIntrinsicHeight();
                        if (intrinsicWidth > intrinsicHeight + intrinsicHeight && layoutParams3.height > (dimension = (int) context.getResources().getDimension(R.dimen.sud_horizontal_icon_height))) {
                            i = layoutParams3.height - dimension;
                            layoutParams3.height = dimension;
                            layoutParams = a.getLayoutParams();
                            if (kpz.h(context).s(kpx.CONFIG_ICON_MARGIN_TOP) && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, ((int) kpz.h(context).a(context, kpx.CONFIG_ICON_MARGIN_TOP)) + i, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                            }
                        }
                    }
                }
                i = 0;
                layoutParams = a.getLayoutParams();
                if (kpz.h(context).s(kpx.CONFIG_ICON_MARGIN_TOP)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, ((int) kpz.h(context).a(context, kpx.CONFIG_ICON_MARGIN_TOP)) + i, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                }
            }
        }
        kra kraVar = (kra) i(kra.class);
        TextView textView = (TextView) kraVar.a.g(R.id.suc_layout_title);
        if (kjt.x(kraVar.a)) {
            View g = kraVar.a.g(R.id.sud_layout_header);
            kgj.r(g);
            if (textView != null) {
                kjt.t(textView, new krj(kpx.CONFIG_HEADER_TEXT_COLOR, null, kpx.CONFIG_HEADER_TEXT_SIZE, kpx.CONFIG_HEADER_FONT_FAMILY, kpx.CONFIG_HEADER_FONT_WEIGHT, null, kpx.CONFIG_HEADER_TEXT_MARGIN_TOP, kpx.CONFIG_HEADER_TEXT_MARGIN_BOTTOM, kjt.v(textView.getContext())));
            }
            ViewGroup viewGroup = (ViewGroup) g;
            if (viewGroup != null) {
                Context context2 = viewGroup.getContext();
                viewGroup.setBackgroundColor(kpz.h(context2).c(context2, kpx.CONFIG_HEADER_AREA_BACKGROUND_COLOR));
                if (kpz.h(context2).s(kpx.CONFIG_HEADER_CONTAINER_MARGIN_BOTTOM)) {
                    ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, (int) kpz.h(context2).a(context2, kpx.CONFIG_HEADER_CONTAINER_MARGIN_BOTTOM));
                        viewGroup.setLayoutParams(layoutParams4);
                    }
                }
            }
        }
        kraVar.c();
        if (kraVar.b) {
            kraVar.b(textView);
        }
        kqx kqxVar = (kqx) i(kqx.class);
        TextView textView2 = (TextView) kqxVar.a.g(R.id.sud_layout_subtitle);
        if (textView2 != null && kjt.x(kqxVar.a)) {
            kjt.t(textView2, new krj(kpx.CONFIG_DESCRIPTION_TEXT_COLOR, kpx.CONFIG_DESCRIPTION_LINK_TEXT_COLOR, kpx.CONFIG_DESCRIPTION_TEXT_SIZE, kpx.CONFIG_DESCRIPTION_FONT_FAMILY, kpx.CONFIG_DESCRIPTION_FONT_WEIGHT, kpx.CONFIG_DESCRIPTION_LINK_FONT_FAMILY, kpx.CONFIG_DESCRIPTION_TEXT_MARGIN_TOP, kpx.CONFIG_DESCRIPTION_TEXT_MARGIN_BOTTOM, kjt.v(textView2.getContext())));
        }
        krf krfVar = (krf) i(krf.class);
        ProgressBar a2 = krfVar.a();
        if (krfVar.b && a2 != null) {
            if (((GlifLayout) krfVar.a).p()) {
                Context context3 = a2.getContext();
                ViewGroup.LayoutParams layoutParams5 = a2.getLayoutParams();
                if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5;
                    int i3 = marginLayoutParams4.topMargin;
                    if (kpz.h(context3).s(kpx.CONFIG_PROGRESS_BAR_MARGIN_TOP)) {
                        i3 = (int) kpz.h(context3).b(context3, kpx.CONFIG_PROGRESS_BAR_MARGIN_TOP, context3.getResources().getDimension(R.dimen.sud_progress_bar_margin_top));
                    }
                    int i4 = marginLayoutParams4.bottomMargin;
                    if (kpz.h(context3).s(kpx.CONFIG_PROGRESS_BAR_MARGIN_BOTTOM)) {
                        i4 = (int) kpz.h(context3).b(context3, kpx.CONFIG_PROGRESS_BAR_MARGIN_BOTTOM, context3.getResources().getDimension(R.dimen.sud_progress_bar_margin_bottom));
                    }
                    if (i3 != marginLayoutParams4.topMargin || i4 != marginLayoutParams4.bottomMargin) {
                        marginLayoutParams4.setMargins(marginLayoutParams4.leftMargin, i3, marginLayoutParams4.rightMargin, i4);
                    }
                }
            } else {
                Context context4 = a2.getContext();
                ViewGroup.LayoutParams layoutParams6 = a2.getLayoutParams();
                if (layoutParams6 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams6;
                    marginLayoutParams5.setMargins(marginLayoutParams5.leftMargin, (int) context4.getResources().getDimension(R.dimen.sud_progress_bar_margin_top), marginLayoutParams5.rightMargin, (int) context4.getResources().getDimension(R.dimen.sud_progress_bar_margin_bottom));
                }
            }
        }
        kre kreVar = (kre) i(kre.class);
        if (kjt.x(kreVar.a)) {
            ImageView imageView = (ImageView) kreVar.a.g(R.id.sud_account_avatar);
            TextView textView3 = (TextView) kreVar.a.g(R.id.sud_account_name);
            LinearLayout linearLayout = (LinearLayout) kreVar.a.g(R.id.sud_layout_profile);
            kgj.r(kreVar.a.g(R.id.sud_layout_header));
            if (imageView != null && textView3 != null) {
                Context context5 = imageView.getContext();
                ViewGroup.LayoutParams layoutParams7 = imageView.getLayoutParams();
                if (layoutParams7 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams7;
                    marginLayoutParams6.setMargins(marginLayoutParams6.leftMargin, marginLayoutParams6.topMargin, (int) kpz.h(context5).a(context5, kpx.CONFIG_ACCOUNT_AVATAR_MARGIN_END), marginLayoutParams6.bottomMargin);
                }
                imageView.setMaxHeight((int) kpz.h(context5).b(context5, kpx.CONFIG_ACCOUNT_AVATAR_SIZE, context5.getResources().getDimension(R.dimen.sud_account_avatar_max_height)));
                textView3.setTextSize(0, (int) kpz.h(context5).b(context5, kpx.CONFIG_ACCOUNT_NAME_TEXT_SIZE, context5.getResources().getDimension(R.dimen.sud_account_name_text_size)));
                Typeface create = Typeface.create(kpz.h(context5).j(context5, kpx.CONFIG_ACCOUNT_NAME_FONT_FAMILY), 0);
                if (create != null) {
                    textView3.setTypeface(create);
                }
                linearLayout.setGravity(kjt.v(linearLayout.getContext()));
            }
        }
        kqy kqyVar = (kqy) i(kqy.class);
        if (kjt.x(kqyVar.a) && kqyVar.b() != null) {
            kgj.r(kqyVar.b());
            FrameLayout b2 = kqyVar.b();
            if (b2 != null) {
                Context context6 = b2.getContext();
                ViewGroup.LayoutParams layoutParams8 = b2.getLayoutParams();
                int dimension2 = (int) context6.getResources().getDimension(R.dimen.sud_glif_expressive_back_button_height);
                int s = kgj.s(context6, kpx.CONFIG_ICON_SIZE, 0);
                if (s > dimension2) {
                    i2 = s - dimension2;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams8;
                int s2 = kgj.s(context6, kpx.CONFIG_ICON_MARGIN_TOP, marginLayoutParams7.topMargin);
                if (i2 != 0) {
                    s2 += i2 / 2;
                }
                if (s2 != marginLayoutParams7.topMargin) {
                    FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams9.setMargins(marginLayoutParams7.leftMargin, s2, marginLayoutParams7.rightMargin, marginLayoutParams7.bottomMargin);
                    b2.setLayoutParams(layoutParams9);
                }
            }
        }
        TextView textView4 = (TextView) g(R.id.sud_layout_description);
        if (textView4 != null) {
            if (this.i) {
                kjt.t(textView4, new krj(kpx.CONFIG_DESCRIPTION_TEXT_COLOR, kpx.CONFIG_DESCRIPTION_LINK_TEXT_COLOR, kpx.CONFIG_DESCRIPTION_TEXT_SIZE, kpx.CONFIG_DESCRIPTION_FONT_FAMILY, kpx.CONFIG_DESCRIPTION_FONT_WEIGHT, kpx.CONFIG_DESCRIPTION_LINK_FONT_FAMILY, null, null, kjt.v(textView4.getContext())));
            } else if (e()) {
                krj krjVar = new krj(null, null, null, null, null, null, null, null, kjt.v(textView4.getContext()));
                kjt.u(textView4, krjVar);
                textView4.setGravity(krjVar.i);
            }
        }
    }

    public final boolean p() {
        if (this.i) {
            return true;
        }
        if (e() && kpz.v(getContext())) {
            return true;
        }
        return false;
    }

    public GlifLayout(Context context, int i) {
        this(context, i, 0);
    }

    public GlifLayout(Context context, int i, int i2) {
        super(context, i, i2);
        this.h = true;
        this.i = false;
        q(null, R.attr.sudLayoutTheme);
    }

    public GlifLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = true;
        this.i = false;
        q(attributeSet, R.attr.sudLayoutTheme);
    }

    public GlifLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = true;
        this.i = false;
        q(attributeSet, i);
    }
}
