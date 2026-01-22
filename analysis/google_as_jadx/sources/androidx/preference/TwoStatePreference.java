package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {
    public boolean a;
    public boolean b;
    private CharSequence c;
    private CharSequence d;
    private boolean e;

    public TwoStatePreference(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void ac(View view) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            int i = 0;
            if (this.a && !TextUtils.isEmpty(this.c)) {
                textView.setText(this.c);
            } else if (!this.a && !TextUtils.isEmpty(this.d)) {
                textView.setText(this.d);
            } else {
                CharSequence m = m();
                if (!TextUtils.isEmpty(m)) {
                    textView.setText(m);
                } else {
                    i = 8;
                }
            }
            if (i != textView.getVisibility()) {
                textView.setVisibility(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void ad(afc afcVar) {
        ac(afcVar.C(16908304));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public void d() {
        boolean z = !this.a;
        if (P(Boolean.valueOf(z))) {
            j(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final Parcelable f() {
        Parcelable f = super.f();
        if (this.t) {
            return f;
        }
        afl aflVar = new afl(f);
        aflVar.a = this.a;
        return aflVar;
    }

    @Override // androidx.preference.Preference
    protected final Object g(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final void h(Parcelable parcelable) {
        if (!parcelable.getClass().equals(afl.class)) {
            super.h(parcelable);
            return;
        }
        afl aflVar = (afl) parcelable;
        super.h(aflVar.getSuperState());
        j(aflVar.a);
    }

    @Override // androidx.preference.Preference
    protected final void i(Object obj) {
        if (obj == null) {
            obj = false;
        }
        j(Q(((Boolean) obj).booleanValue()));
    }

    public void j(boolean z) {
        boolean z2;
        if (this.a != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || !this.e) {
            this.a = z;
            this.e = true;
            W(z);
            if (z2) {
                y(k());
                e();
            }
        }
    }

    @Override // androidx.preference.Preference
    public final boolean k() {
        if (this.b) {
            if (this.a) {
                return true;
            }
        } else if (!this.a) {
            return true;
        }
        if (super.k()) {
            return true;
        }
        return false;
    }

    public final void l(CharSequence charSequence) {
        this.d = charSequence;
        if (!this.a) {
            e();
        }
    }

    public final void o(CharSequence charSequence) {
        this.c = charSequence;
        if (this.a) {
            e();
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
