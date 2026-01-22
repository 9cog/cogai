package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {
    public String f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, r0, 0);
        int R = ta.R(context, R.attr.editTextPreferenceStyle, 16842898);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.d, R, 0);
        if (ta.X(obtainStyledAttributes, 0, 0, false)) {
            if (adm.a == null) {
                adm.a = new adm();
            }
            K(adm.a);
        }
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    protected final Parcelable f() {
        Parcelable f = super.f();
        if (this.t) {
            return f;
        }
        adl adlVar = new adl(f);
        adlVar.a = this.f;
        return adlVar;
    }

    @Override // androidx.preference.Preference
    protected final Object g(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // androidx.preference.Preference
    protected final void h(Parcelable parcelable) {
        if (!parcelable.getClass().equals(adl.class)) {
            super.h(parcelable);
            return;
        }
        adl adlVar = (adl) parcelable;
        super.h(adlVar.getSuperState());
        j(adlVar.a);
    }

    @Override // androidx.preference.Preference
    protected final void i(Object obj) {
        j(t((String) obj));
    }

    public void j(String str) {
        boolean k = k();
        this.f = str;
        X(str);
        boolean k2 = k();
        if (k2 != k) {
            y(k2);
        }
        e();
    }

    @Override // androidx.preference.Preference
    public final boolean k() {
        if (!TextUtils.isEmpty(this.f) && !super.k()) {
            return false;
        }
        return true;
    }
}
