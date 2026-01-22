package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {
    private final adh c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, r0, 0);
        int R = ta.R(context, R.attr.checkBoxPreferenceStyle, 16842895);
        this.c = new adh(this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.b, R, 0);
        o(ta.W(obtainStyledAttributes, 5, 0));
        l(ta.W(obtainStyledAttributes, 4, 1));
        ((TwoStatePreference) this).b = ta.X(obtainStyledAttributes, 3, 2, false);
        obtainStyledAttributes.recycle();
    }

    private final void ae(View view) {
        boolean z = view instanceof CompoundButton;
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.a);
        }
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.c);
        }
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        super.a(afcVar);
        ae(afcVar.C(16908289));
        ad(afcVar);
    }

    @Override // androidx.preference.Preference
    public final void b(View view) {
        D();
        if (!((AccessibilityManager) this.i.getSystemService("accessibility")).isEnabled()) {
            return;
        }
        ae(view.findViewById(16908289));
        ac(view.findViewById(16908304));
    }
}
