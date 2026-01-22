package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.v7.widget.SwitchCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    private final afj c;
    private final CharSequence d;
    private final CharSequence e;

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.switchPreferenceCompatStyle, 0);
        this.c = new afj(this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.m, R.attr.switchPreferenceCompatStyle, 0);
        o(ta.W(obtainStyledAttributes, 7, 0));
        l(ta.W(obtainStyledAttributes, 6, 1));
        this.d = ta.W(obtainStyledAttributes, 9, 3);
        e();
        this.e = ta.W(obtainStyledAttributes, 8, 4);
        e();
        ((TwoStatePreference) this).b = ta.X(obtainStyledAttributes, 5, 2, false);
        obtainStyledAttributes.recycle();
    }

    private final void ae(View view) {
        boolean z = view instanceof SwitchCompat;
        if (z) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.a);
        }
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.g(this.d);
            switchCompat.requestLayout();
            if (switchCompat.isChecked()) {
                switchCompat.d();
            }
            switchCompat.f(this.e);
            switchCompat.requestLayout();
            if (!switchCompat.isChecked()) {
                switchCompat.c();
            }
            switchCompat.setOnCheckedChangeListener(this.c);
        }
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        super.a(afcVar);
        ae(afcVar.C(R.id.switchWidget));
        ad(afcVar);
    }

    @Override // androidx.preference.Preference
    public final void b(View view) {
        D();
        if (!((AccessibilityManager) this.i.getSystemService("accessibility")).isEnabled()) {
            return;
        }
        ae(view.findViewById(R.id.switchWidget));
        ac(view.findViewById(16908304));
    }
}
