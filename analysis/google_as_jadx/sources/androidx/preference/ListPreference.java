package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ListPreference extends DialogPreference {
    private String C;
    private boolean D;
    public CharSequence[] f;
    public CharSequence[] g;
    public String h;

    public ListPreference(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final Parcelable f() {
        Parcelable f = super.f();
        if (this.t) {
            return f;
        }
        adr adrVar = new adr(f);
        adrVar.a = this.h;
        return adrVar;
    }

    @Override // androidx.preference.Preference
    protected final Object g(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final void h(Parcelable parcelable) {
        if (!parcelable.getClass().equals(adr.class)) {
            super.h(parcelable);
            return;
        }
        adr adrVar = (adr) parcelable;
        super.h(adrVar.getSuperState());
        o(adrVar.a);
    }

    @Override // androidx.preference.Preference
    protected final void i(Object obj) {
        o(t((String) obj));
    }

    public final int j(String str) {
        CharSequence[] charSequenceArr;
        if (str != null && (charSequenceArr = this.g) != null) {
            for (int length = charSequenceArr.length - 1; length >= 0; length--) {
                if (TextUtils.equals(this.g[length].toString(), str)) {
                    return length;
                }
            }
        }
        return -1;
    }

    public final CharSequence l() {
        CharSequence[] charSequenceArr;
        int j = j(this.h);
        if (j >= 0 && (charSequenceArr = this.f) != null) {
            return charSequenceArr[j];
        }
        return null;
    }

    @Override // androidx.preference.Preference
    public final CharSequence m() {
        aef aefVar = this.A;
        if (aefVar != null) {
            return aefVar.a(this);
        }
        CharSequence l = l();
        CharSequence m = super.m();
        String str = this.C;
        if (str != null) {
            if (l == null) {
                l = "";
            }
            String format = String.format(str, l);
            if (!TextUtils.equals(format, m)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return format;
            }
        }
        return m;
    }

    @Override // androidx.preference.Preference
    public final void n(CharSequence charSequence) {
        super.n(charSequence);
        if (charSequence == null) {
            this.C = null;
        } else {
            this.C = charSequence.toString();
        }
    }

    public void o(String str) {
        boolean equals = TextUtils.equals(this.h, str);
        if (!equals || !this.D) {
            this.h = str;
            this.D = true;
            X(str);
            if (!equals) {
                e();
            }
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ta.R(context, R.attr.dialogPreferenceStyle, 16842897));
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.e, i, i2);
        this.f = ta.Z(obtainStyledAttributes, 2, 0);
        this.g = ta.Z(obtainStyledAttributes, 3, 1);
        if (ta.X(obtainStyledAttributes, 4, 4, false)) {
            if (ads.a == null) {
                ads.a = new ads();
            }
            K(ads.a);
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, afd.g, i, i2);
        this.C = ta.W(obtainStyledAttributes2, 33, 7);
        obtainStyledAttributes2.recycle();
    }
}
