package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.TwoStatePreference;
import com.android.settingslib.widget.MainSwitchPreference;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class MainSwitchPreference extends TwoStatePreference implements bjc {
    public MainSwitchBar c;
    private final List d;

    public MainSwitchPreference(Context context) {
        super(context);
        this.d = new ArrayList();
        ag(context, null);
    }

    private final void ag(Context context, AttributeSet attributeSet) {
        this.x = R.layout.settingslib_main_switch_layout;
        this.d.add(this);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.g, 0, 0);
            L(obtainStyledAttributes.getText(4));
            af(obtainStyledAttributes.getBoolean(15, true));
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.preference.Preference
    public final void L(CharSequence charSequence) {
        super.L(charSequence);
        MainSwitchBar mainSwitchBar = this.c;
        if (mainSwitchBar != null) {
            mainSwitchBar.c(charSequence);
        }
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        super.a(afcVar);
        afcVar.u = false;
        afcVar.v = false;
        MainSwitchBar mainSwitchBar = (MainSwitchBar) afcVar.C(R.id.settingslib_main_switch_bar);
        this.c = mainSwitchBar;
        mainSwitchBar.setOnClickListener(new View.OnClickListener() { // from class: bjb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainSwitchPreference mainSwitchPreference = MainSwitchPreference.this;
                boolean z = ((TwoStatePreference) mainSwitchPreference).a;
                if (!mainSwitchPreference.P(Boolean.valueOf(z))) {
                    mainSwitchPreference.c.b(!z);
                }
            }
        });
        af(this.v);
        j(((TwoStatePreference) this).a);
        MainSwitchBar mainSwitchBar2 = this.c;
        if (mainSwitchBar2 != null) {
            mainSwitchBar2.c(this.p);
            MainSwitchBar mainSwitchBar3 = this.c;
            mainSwitchBar3.setVisibility(0);
            mainSwitchBar3.b.setOnCheckedChangeListener(mainSwitchBar3);
        }
        for (bjc bjcVar : this.d) {
            this.c.a(bjcVar);
        }
    }

    @Override // defpackage.bjc
    public final void aR(boolean z) {
        super.j(z);
    }

    public final void ae(bjc bjcVar) {
        if (!this.d.contains(bjcVar)) {
            this.d.add(bjcVar);
        }
        MainSwitchBar mainSwitchBar = this.c;
        if (mainSwitchBar != null) {
            mainSwitchBar.a(bjcVar);
        }
    }

    public final void af(boolean z) {
        if (this.v != z) {
            this.v = z;
            e();
        }
    }

    @Override // androidx.preference.TwoStatePreference
    public final void j(boolean z) {
        super.j(z);
        MainSwitchBar mainSwitchBar = this.c;
        if (mainSwitchBar != null && mainSwitchBar.d() != z) {
            this.c.b(z);
        }
    }

    public MainSwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new ArrayList();
        ag(context, attributeSet);
    }

    public MainSwitchPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new ArrayList();
        ag(context, attributeSet);
    }

    public MainSwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.d = new ArrayList();
        ag(context, attributeSet);
    }
}
