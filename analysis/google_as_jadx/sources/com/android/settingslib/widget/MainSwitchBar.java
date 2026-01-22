package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.android.settingslib.widget.MainSwitchBar;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class MainSwitchBar extends LinearLayout implements CompoundButton.OnCheckedChangeListener {
    protected TextView a;
    protected Switch b;
    private final List c;
    private View d;

    public MainSwitchBar(Context context) {
        this(context, null);
    }

    private final void e(boolean z) {
        this.d.setActivated(z);
    }

    public final void a(bjc bjcVar) {
        if (!this.c.contains(bjcVar)) {
            this.c.add(bjcVar);
        }
    }

    public final void b(boolean z) {
        Switch r0 = this.b;
        if (r0 != null) {
            r0.setChecked(z);
        }
        e(z);
    }

    public final void c(CharSequence charSequence) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final boolean d() {
        return this.b.isChecked();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        e(z);
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            ((bjc) this.c.get(i)).aR(z);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        MainSwitchBar mainSwitchBar;
        bja bjaVar = (bja) parcelable;
        super.onRestoreInstanceState(bjaVar.getSuperState());
        this.b.setChecked(bjaVar.a);
        b(bjaVar.a);
        e(bjaVar.a);
        if (true != bjaVar.b) {
            i = 8;
        } else {
            i = 0;
        }
        setVisibility(i);
        Switch r0 = this.b;
        if (true != bjaVar.b) {
            mainSwitchBar = null;
        } else {
            mainSwitchBar = this;
        }
        r0.setOnCheckedChangeListener(mainSwitchBar);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        bja bjaVar = new bja(super.onSaveInstanceState());
        bjaVar.a = this.b.isChecked();
        if (getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        bjaVar.b = z;
        return bjaVar;
    }

    @Override // android.view.View
    public final boolean performClick() {
        this.b.performClick();
        return super.performClick();
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        this.a.setEnabled(z);
        this.b.setEnabled(z);
        this.d.setEnabled(z);
        this.d.setActivated(d());
    }

    public MainSwitchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MainSwitchBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public MainSwitchBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.c = new ArrayList();
        LayoutInflater.from(context).inflate(R.layout.settingslib_main_switch_bar, this);
        setFocusable(true);
        setClickable(true);
        this.d = findViewById(R.id.frame);
        this.a = (TextView) findViewById(R.id.switch_text);
        this.b = (Switch) findViewById(16908352);
        a(new bjc() { // from class: biy
            @Override // defpackage.bjc
            public final void aR(boolean z) {
                MainSwitchBar.this.b(z);
            }
        });
        if (this.b.getVisibility() == 0) {
            this.b.setOnCheckedChangeListener(this);
        }
        b(this.b.isChecked());
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.g, 0, 0);
            c(obtainStyledAttributes.getText(4));
            obtainStyledAttributes.recycle();
        }
        e(this.b.isChecked());
    }
}
