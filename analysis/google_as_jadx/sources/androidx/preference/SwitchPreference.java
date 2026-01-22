package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.Switch;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {
    private final afi c;
    private CharSequence d;
    private CharSequence e;

    public SwitchPreference(Context context) {
        this(context, null);
    }

    private final void ae(View view) {
        boolean z = view instanceof Switch;
        if (z) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.a);
        }
        if (z) {
            Switch r4 = (Switch) view;
            r4.setTextOn(this.d);
            r4.setTextOff(this.e);
            r4.setOnCheckedChangeListener(this.c);
        }
    }

    @Override // androidx.preference.Preference
    public void a(afc afcVar) {
        super.a(afcVar);
        ae(afcVar.C(16908352));
        ad(afcVar);
    }

    @Override // androidx.preference.Preference
    public final void b(View view) {
        D();
        if (!((AccessibilityManager) this.i.getSystemService("accessibility")).isEnabled()) {
            return;
        }
        ae(view.findViewById(16908352));
        ac(view.findViewById(16908304));
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ta.R(context, R.attr.switchPreferenceStyle, 16843629));
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.c = new afi(this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.l, i, i2);
        o(ta.W(obtainStyledAttributes, 7, 0));
        l(ta.W(obtainStyledAttributes, 6, 1));
        this.d = ta.W(obtainStyledAttributes, 9, 3);
        e();
        this.e = ta.W(obtainStyledAttributes, 8, 4);
        e();
        ((TwoStatePreference) this).b = ta.X(obtainStyledAttributes, 5, 2, false);
        obtainStyledAttributes.recycle();
    }
}
