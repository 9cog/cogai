package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class NavigationMenuItemView extends kkv implements ft {
    private static final int[] e = {16842912};
    public boolean c;
    boolean d;
    private int i;
    private final CheckedTextView j;
    private FrameLayout k;
    private fi l;
    private final vu m;

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    @Override // defpackage.ft
    public final fi a() {
        return this.l;
    }

    @Override // defpackage.ft
    public final boolean e() {
        return false;
    }

    @Override // defpackage.ft
    public final void f(fi fiVar) {
        int i;
        StateListDrawable stateListDrawable;
        this.l = fiVar;
        int i2 = fiVar.a;
        if (i2 > 0) {
            setId(i2);
        }
        int i3 = 1;
        if (true != fiVar.isVisible()) {
            i = 8;
        } else {
            i = 0;
        }
        setVisibility(i);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(e, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            setBackground(stateListDrawable);
        }
        boolean isCheckable = fiVar.isCheckable();
        refreshDrawableState();
        if (this.c != isCheckable) {
            this.c = isCheckable;
            this.m.e(this.j, 2048);
        }
        boolean isChecked = fiVar.isChecked();
        refreshDrawableState();
        this.j.setChecked(isChecked);
        CheckedTextView checkedTextView = this.j;
        Typeface typeface = checkedTextView.getTypeface();
        if (!isChecked || !this.d) {
            i3 = 0;
        }
        checkedTextView.setTypeface(typeface, i3);
        setEnabled(fiVar.isEnabled());
        this.j.setText(fiVar.d);
        Drawable icon = fiVar.getIcon();
        if (icon != null) {
            int i4 = this.i;
            icon.setBounds(0, 0, i4, i4);
        }
        this.j.setCompoundDrawablesRelative(icon, null, null, null);
        View actionView = fiVar.getActionView();
        if (actionView != null) {
            if (this.k == null) {
                this.k = (FrameLayout) ((ViewStub) findViewById(R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (actionView.getParent() != null) {
                ((ViewGroup) actionView.getParent()).removeView(actionView);
            }
            this.k.removeAllViews();
            this.k.addView(actionView);
        }
        setContentDescription(fiVar.l);
        setTooltipText(fiVar.m);
        fi fiVar2 = this.l;
        if (fiVar2.d == null && fiVar2.getIcon() == null && this.l.getActionView() != null) {
            this.j.setVisibility(8);
            FrameLayout frameLayout = this.k;
            if (frameLayout != null) {
                js jsVar = (js) frameLayout.getLayoutParams();
                jsVar.width = -1;
                this.k.setLayoutParams(jsVar);
                return;
            }
            return;
        }
        this.j.setVisibility(0);
        FrameLayout frameLayout2 = this.k;
        if (frameLayout2 != null) {
            js jsVar2 = (js) frameLayout2.getLayoutParams();
            jsVar2.width = -2;
            this.k.setLayoutParams(jsVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        fi fiVar = this.l;
        if (fiVar != null && fiVar.isCheckable() && fiVar.isChecked()) {
            mergeDrawableStates(onCreateDrawableState, e);
        }
        return onCreateDrawableState;
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = true;
        kkw kkwVar = new kkw(this);
        this.m = kkwVar;
        q(0);
        LayoutInflater.from(context).inflate(R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.design_navigation_icon_size);
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(R.id.design_menu_item_text);
        this.j = checkedTextView;
        wt.g(checkedTextView, kkwVar);
    }
}
