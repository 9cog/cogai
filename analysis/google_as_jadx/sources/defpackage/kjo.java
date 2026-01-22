package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.v7.widget.AppCompatCheckBox;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* compiled from: PG */
/* renamed from: kjo  reason: default package */
/* loaded from: classes.dex */
public final class kjo extends AppCompatCheckBox {
    private static final int e = 2132019574;
    private static final int[] f = {R.attr.state_indeterminate};
    private static final int[] g = {R.attr.state_error};
    private static final int[][] h = {new int[]{16842910, R.attr.state_error}, new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    private static final int i = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    ColorStateList b;
    final ColorStateList c;
    public int[] d;
    private final LinkedHashSet j;
    private ColorStateList k;
    private boolean l;
    private final boolean m;
    private final boolean n;
    private final CharSequence o;
    private Drawable p;
    private Drawable q;
    private boolean r;
    private final PorterDuff.Mode s;
    private int t;
    private boolean u;
    private CharSequence v;
    private CompoundButton.OnCheckedChangeListener w;
    private final akx x;
    private final akr y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kjo(Context context, AttributeSet attributeSet) {
        super(kpc.a(context, attributeSet, R.attr.checkboxStyle, r0), attributeSet, R.attr.checkboxStyle);
        ColorStateList j;
        int i2;
        int i3 = e;
        new LinkedHashSet();
        this.j = new LinkedHashSet();
        Context context2 = getContext();
        akx akxVar = new akx(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = uj.a;
        Drawable drawable = resources.getDrawable(R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        drawable.setCallback(akxVar.b);
        new akw(drawable.getConstantState());
        akxVar.c = drawable;
        this.x = akxVar;
        this.y = new kjk(this);
        Context context3 = getContext();
        ColorStateList colorStateList = this.b;
        if (colorStateList == null) {
            if (super.getButtonTintList() != null) {
                colorStateList = super.getButtonTintList();
            } else {
                colorStateList = null;
            }
        }
        this.b = colorStateList;
        hc hcVar = this.a;
        if (hcVar != null) {
            hcVar.b = true;
            hcVar.a();
        }
        iru c = kla.c(context3, attributeSet, kjp.a, R.attr.checkboxStyle, i3);
        this.q = c.k(2);
        if (this.p != null && knj.q(context3, R.attr.isMaterial3Theme, false)) {
            int i4 = c.i(0, 0);
            int i5 = c.i(1, 0);
            if (i4 == i && i5 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.p = a.T(context3, R.drawable.mtrl_checkbox_button);
                this.r = true;
                if (this.q == null) {
                    this.q = a.T(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.c = (!c.q(3) || (i2 = c.i(3, 0)) == 0 || (j = tx.c(context3, i2)) == null) ? c.j(3) : j;
        this.s = a.f(c.f(4, -1), PorterDuff.Mode.SRC_IN);
        this.l = c.p(10, false);
        this.m = c.p(6, true);
        this.n = c.p(9, false);
        this.o = c.m(8);
        if (c.q(7)) {
            a(c.f(7, 0));
        }
        c.o();
        b();
    }

    private final void b() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        akx akxVar;
        this.p = kjt.e(this.p, this.b, getButtonTintMode());
        this.q = kjt.e(this.q, this.c, this.s);
        if (this.r) {
            akx akxVar2 = this.x;
            if (akxVar2 != null) {
                akr akrVar = this.y;
                if (akrVar != null) {
                    Drawable drawable = akxVar2.c;
                    if (drawable != null) {
                        ((AnimatedVectorDrawable) drawable).unregisterAnimationCallback(akrVar.a());
                    }
                    ArrayList arrayList = akxVar2.a;
                    if (arrayList != null) {
                        arrayList.remove(akrVar);
                        if (akxVar2.a.size() == 0) {
                            akxVar2.c();
                        }
                    }
                }
                this.x.b(this.y);
            }
            Drawable drawable2 = this.p;
            if ((drawable2 instanceof AnimatedStateListDrawable) && (akxVar = this.x) != null) {
                ((AnimatedStateListDrawable) drawable2).addTransition(R.id.checked, R.id.unchecked, akxVar, false);
                ((AnimatedStateListDrawable) this.p).addTransition(R.id.indeterminate, R.id.unchecked, this.x, false);
            }
        }
        Drawable drawable3 = this.p;
        if (drawable3 != null && (colorStateList2 = this.b) != null) {
            drawable3.setTintList(colorStateList2);
        }
        Drawable drawable4 = this.q;
        if (drawable4 != null && (colorStateList = this.c) != null) {
            drawable4.setTintList(colorStateList);
        }
        super.setButtonDrawable(kjt.c(this.p, this.q, -1, -1));
        refreshDrawableState();
    }

    private final void c() {
        String string;
        if (this.v == null) {
            int i2 = this.t;
            if (i2 == 1) {
                string = getResources().getString(R.string.mtrl_checkbox_state_description_checked);
            } else if (i2 == 0) {
                string = getResources().getString(R.string.mtrl_checkbox_state_description_unchecked);
            } else {
                string = getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
            }
            super.setStateDescription(string);
        }
    }

    public final void a(int i2) {
        boolean z;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.t != i2) {
            this.t = i2;
            if (i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            super.setChecked(z);
            refreshDrawableState();
            c();
            if (!this.u) {
                this.u = true;
                LinkedHashSet linkedHashSet = this.j;
                if (linkedHashSet != null) {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        ((kjl) it.next()).a();
                    }
                }
                if (this.t != 2 && (onCheckedChangeListener = this.w) != null) {
                    onCheckedChangeListener.onCheckedChanged(this, isChecked());
                }
                AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
                if (autofillManager != null) {
                    autofillManager.notifyValueChanged(this);
                }
                this.u = false;
            }
        }
    }

    @Override // android.widget.CompoundButton
    public final Drawable getButtonDrawable() {
        return this.p;
    }

    @Override // android.widget.CompoundButton
    public final ColorStateList getButtonTintList() {
        return this.b;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        if (this.t == 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.l && this.b == null && this.c == null) {
            this.l = true;
            if (this.k == null) {
                int[][] iArr = h;
                int length = iArr.length;
                int g2 = kjt.g(this, R.attr.colorControlActivated);
                int g3 = kjt.g(this, R.attr.colorError);
                int g4 = kjt.g(this, R.attr.colorSurface);
                int g5 = kjt.g(this, R.attr.colorOnSurface);
                this.k = new ColorStateList(iArr, new int[]{kjt.i(g4, g3, 1.0f), kjt.i(g4, g2, 1.0f), kjt.i(g4, g5, 0.54f), kjt.i(g4, g5, 0.38f), kjt.i(g4, g5, 0.38f)});
            }
            setButtonTintList(this.k);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected final int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        if (this.t == 2) {
            mergeDrawableStates(onCreateDrawableState, f);
        }
        if (this.n) {
            mergeDrawableStates(onCreateDrawableState, g);
        }
        this.d = kjt.d(onCreateDrawableState);
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected final void onDraw(Canvas canvas) {
        Drawable drawable;
        if (this.m && TextUtils.isEmpty(getText()) && (drawable = this.p) != null) {
            int i2 = 1;
            if (true == kjt.o(this)) {
                i2 = -1;
            }
            int width = getWidth() - drawable.getIntrinsicWidth();
            int save = canvas.save();
            int i3 = (width / 2) * i2;
            canvas.translate(i3, 0.0f);
            super.onDraw(canvas);
            canvas.restoreToCount(save);
            if (getBackground() != null) {
                Rect bounds = drawable.getBounds();
                getBackground().setHotspotBounds(bounds.left + i3, bounds.top, bounds.right + i3, bounds.bottom);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.n) {
            String valueOf = String.valueOf(accessibilityNodeInfo.getText());
            String valueOf2 = String.valueOf(this.o);
            accessibilityNodeInfo.setText(valueOf + ", " + valueOf2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof kjn)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        kjn kjnVar = (kjn) parcelable;
        super.onRestoreInstanceState(kjnVar.getSuperState());
        a(kjnVar.a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        kjn kjnVar = new kjn(super.onSaveInstanceState());
        kjnVar.a = this.t;
        return kjnVar;
    }

    @Override // android.support.v7.widget.AppCompatCheckBox, android.widget.CompoundButton
    public final void setButtonDrawable(int i2) {
        setButtonDrawable(a.T(getContext(), i2));
    }

    @Override // android.widget.CompoundButton
    public final void setButtonTintList(ColorStateList colorStateList) {
        if (this.b == colorStateList) {
            return;
        }
        this.b = colorStateList;
        b();
    }

    @Override // android.widget.CompoundButton
    public final void setButtonTintMode(PorterDuff.Mode mode) {
        hc hcVar = this.a;
        if (hcVar != null) {
            hcVar.a = mode;
            hcVar.c = true;
            hcVar.a();
        }
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void setChecked(boolean z) {
        a(z ? 1 : 0);
    }

    @Override // android.widget.CompoundButton
    public final void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.w = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public final void setStateDescription(CharSequence charSequence) {
        this.v = charSequence;
        if (charSequence == null) {
            c();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        a(!isChecked());
    }

    @Override // android.support.v7.widget.AppCompatCheckBox, android.widget.CompoundButton
    public final void setButtonDrawable(Drawable drawable) {
        this.p = drawable;
        this.r = false;
        b();
    }
}
