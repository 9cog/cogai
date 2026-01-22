package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.l2;
import androidx.core.view.v0;
/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: e  reason: collision with root package name */
    private i f659e;

    /* renamed from: f  reason: collision with root package name */
    private ImageView f660f;

    /* renamed from: g  reason: collision with root package name */
    private RadioButton f661g;

    /* renamed from: h  reason: collision with root package name */
    private TextView f662h;

    /* renamed from: i  reason: collision with root package name */
    private CheckBox f663i;

    /* renamed from: j  reason: collision with root package name */
    private TextView f664j;

    /* renamed from: k  reason: collision with root package name */
    private ImageView f665k;

    /* renamed from: l  reason: collision with root package name */
    private ImageView f666l;

    /* renamed from: m  reason: collision with root package name */
    private LinearLayout f667m;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f668n;

    /* renamed from: o  reason: collision with root package name */
    private int f669o;

    /* renamed from: p  reason: collision with root package name */
    private Context f670p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f671q;

    /* renamed from: r  reason: collision with root package name */
    private Drawable f672r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f673s;

    /* renamed from: t  reason: collision with root package name */
    private LayoutInflater f674t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f675u;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h.a.D);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        l2 v9 = l2.v(getContext(), attributeSet, h.j.T1, i10, 0);
        this.f668n = v9.g(h.j.V1);
        this.f669o = v9.n(h.j.U1, -1);
        this.f671q = v9.a(h.j.W1, false);
        this.f670p = context;
        this.f672r = v9.g(h.j.X1);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, h.a.A, 0);
        this.f673s = obtainStyledAttributes.hasValue(0);
        v9.w();
        obtainStyledAttributes.recycle();
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i10) {
        LinearLayout linearLayout = this.f667m;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(h.g.f9224h, (ViewGroup) this, false);
        this.f663i = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(h.g.f9225i, (ViewGroup) this, false);
        this.f660f = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(h.g.f9227k, (ViewGroup) this, false);
        this.f661g = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f674t == null) {
            this.f674t = LayoutInflater.from(getContext());
        }
        return this.f674t;
    }

    private void setSubMenuArrowVisible(boolean z9) {
        ImageView imageView = this.f665k;
        if (imageView != null) {
            imageView.setVisibility(z9 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f666l;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f666l.getLayoutParams();
        rect.top += this.f666l.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void d(i iVar, int i10) {
        this.f659e = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.i(this));
        setCheckable(iVar.isCheckable());
        h(iVar.A(), iVar.g());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f659e;
    }

    public void h(boolean z9, char c10) {
        int i10 = (z9 && this.f659e.A()) ? 0 : 8;
        if (i10 == 0) {
            this.f664j.setText(this.f659e.h());
        }
        if (this.f664j.getVisibility() != i10) {
            this.f664j.setVisibility(i10);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        v0.v0(this, this.f668n);
        TextView textView = (TextView) findViewById(h.f.M);
        this.f662h = textView;
        int i10 = this.f669o;
        if (i10 != -1) {
            textView.setTextAppearance(this.f670p, i10);
        }
        this.f664j = (TextView) findViewById(h.f.F);
        ImageView imageView = (ImageView) findViewById(h.f.I);
        this.f665k = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f672r);
        }
        this.f666l = (ImageView) findViewById(h.f.f9208r);
        this.f667m = (LinearLayout) findViewById(h.f.f9202l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f660f != null && this.f671q) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f660f.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z9) {
        CompoundButton compoundButton;
        View view;
        if (!z9 && this.f661g == null && this.f663i == null) {
            return;
        }
        if (this.f659e.m()) {
            if (this.f661g == null) {
                g();
            }
            compoundButton = this.f661g;
            view = this.f663i;
        } else {
            if (this.f663i == null) {
                e();
            }
            compoundButton = this.f663i;
            view = this.f661g;
        }
        if (z9) {
            compoundButton.setChecked(this.f659e.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f663i;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f661g;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z9) {
        CompoundButton compoundButton;
        if (this.f659e.m()) {
            if (this.f661g == null) {
                g();
            }
            compoundButton = this.f661g;
        } else {
            if (this.f663i == null) {
                e();
            }
            compoundButton = this.f663i;
        }
        compoundButton.setChecked(z9);
    }

    public void setForceShowIcon(boolean z9) {
        this.f675u = z9;
        this.f671q = z9;
    }

    public void setGroupDividerEnabled(boolean z9) {
        ImageView imageView = this.f666l;
        if (imageView != null) {
            imageView.setVisibility((this.f673s || !z9) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z9 = this.f659e.z() || this.f675u;
        if (z9 || this.f671q) {
            ImageView imageView = this.f660f;
            if (imageView == null && drawable == null && !this.f671q) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f671q) {
                this.f660f.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f660f;
            if (!z9) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f660f.getVisibility() != 0) {
                this.f660f.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i10;
        TextView textView;
        if (charSequence != null) {
            this.f662h.setText(charSequence);
            if (this.f662h.getVisibility() == 0) {
                return;
            }
            textView = this.f662h;
            i10 = 0;
        } else {
            i10 = 8;
            if (this.f662h.getVisibility() == 8) {
                return;
            }
            textView = this.f662h;
        }
        textView.setVisibility(i10);
    }
}
