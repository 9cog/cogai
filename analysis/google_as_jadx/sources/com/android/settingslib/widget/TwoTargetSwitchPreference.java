package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.android.settingslib.widget.TwoTargetSwitchPreference;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class TwoTargetSwitchPreference extends TwoTargetPreference {
    public CompoundButton a;
    public boolean b;
    private boolean c;
    private boolean d;

    public TwoTargetSwitchPreference(Context context) {
        super(context);
        this.d = true;
    }

    @Override // com.android.settingslib.widget.TwoTargetPreference, androidx.preference.Preference
    public final void a(afc afcVar) {
        super.a(afcVar);
        View C = afcVar.C(16908312);
        if (C instanceof LinearLayout) {
            ((LinearLayout) C).setGravity(8388629);
        }
        CompoundButton compoundButton = (CompoundButton) afcVar.C(R.id.switchWidget);
        this.a = compoundButton;
        if (compoundButton != null) {
            compoundButton.setOnClickListener(new View.OnClickListener() { // from class: bje
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TwoTargetSwitchPreference twoTargetSwitchPreference = TwoTargetSwitchPreference.this;
                    CompoundButton compoundButton2 = twoTargetSwitchPreference.a;
                    if (compoundButton2 == null || compoundButton2.isEnabled()) {
                        boolean z = !twoTargetSwitchPreference.b;
                        if (twoTargetSwitchPreference.P(Boolean.valueOf(z))) {
                            twoTargetSwitchPreference.o(z);
                            twoTargetSwitchPreference.W(z);
                        }
                    }
                }
            });
            this.a.setOnTouchListener(new View.OnTouchListener() { // from class: bjf
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getActionMasked() == 2) {
                        return true;
                    }
                    return false;
                }
            });
            this.a.setContentDescription(this.p);
            this.a.setChecked(this.b);
            this.a.setEnabled(this.d);
        }
    }

    public final void ac(boolean z) {
        this.d = z;
        CompoundButton compoundButton = this.a;
        if (compoundButton != null) {
            compoundButton.setEnabled(z);
        }
    }

    public Boolean getCheckedState() {
        if (this.c) {
            return Boolean.valueOf(this.b);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.settingslib.widget.TwoTargetPreference
    public final int j() {
        if (bjd.a(this.i)) {
            return R.layout.settingslib_expressive_preference_switch;
        }
        return R.layout.preference_widget_primary_switch;
    }

    @Override // com.android.settingslib.widget.TwoTargetPreference
    protected final boolean l() {
        j();
        return false;
    }

    public final void o(boolean z) {
        if (this.b != z || !this.c) {
            this.b = z;
            this.c = true;
            CompoundButton compoundButton = this.a;
            if (compoundButton != null) {
                compoundButton.setChecked(z);
            }
        }
    }

    public TwoTargetSwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = true;
    }

    public TwoTargetSwitchPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = true;
    }

    public TwoTargetSwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.d = true;
    }
}
