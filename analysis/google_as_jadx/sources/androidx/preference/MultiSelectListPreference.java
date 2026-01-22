package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.as.R;
import java.util.HashSet;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {
    public final CharSequence[] f;
    public final CharSequence[] g;
    public final Set h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, r0, 0);
        int R = ta.R(context, R.attr.dialogPreferenceStyle, 16842897);
        this.h = new HashSet();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.f, R, 0);
        this.f = ta.Z(obtainStyledAttributes, 2, 0);
        this.g = ta.Z(obtainStyledAttributes, 3, 1);
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final Parcelable f() {
        Parcelable f = super.f();
        if (this.t) {
            return f;
        }
        adw adwVar = new adw(f);
        adwVar.a = this.h;
        return adwVar;
    }

    @Override // androidx.preference.Preference
    protected final Object g(TypedArray typedArray, int i) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final void h(Parcelable parcelable) {
        if (!parcelable.getClass().equals(adw.class)) {
            super.h(parcelable);
            return;
        }
        adw adwVar = (adw) parcelable;
        super.h(adwVar.getSuperState());
        j(adwVar.a);
    }

    @Override // androidx.preference.Preference
    protected final void i(Object obj) {
        j(u((Set) obj));
    }

    public final void j(Set set) {
        this.h.clear();
        this.h.addAll(set);
        if (T() && !set.equals(u(null))) {
            wr ab = ab();
            if (ab != null) {
                ab.g(this.q, set);
            } else {
                SharedPreferences.Editor b = this.j.b();
                b.putStringSet(this.q, set);
                super.N(b);
            }
        }
        e();
    }
}
