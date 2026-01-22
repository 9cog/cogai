package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class DialogPreference extends Preference {
    public CharSequence a;
    public CharSequence b;
    public Drawable c;
    public CharSequence d;
    public CharSequence e;
    private int f;

    public DialogPreference(Context context) {
        this(context, null);
    }

    public int c() {
        return this.f;
    }

    @Override // androidx.preference.Preference
    protected void d() {
        aew aewVar = this.j.d;
        if (aewVar != null) {
            aewVar.ay(this);
        }
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ta.R(context, R.attr.dialogPreferenceStyle, 16842897));
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.c, i, i2);
        String W = ta.W(obtainStyledAttributes, 9, 0);
        this.a = W;
        if (W == null) {
            this.a = this.p;
        }
        this.b = ta.W(obtainStyledAttributes, 8, 1);
        Drawable drawable = obtainStyledAttributes.getDrawable(6);
        this.c = drawable == null ? obtainStyledAttributes.getDrawable(2) : drawable;
        this.d = ta.W(obtainStyledAttributes, 11, 3);
        this.e = ta.W(obtainStyledAttributes, 10, 4);
        this.f = ta.T(obtainStyledAttributes, 7, 5, 0);
        obtainStyledAttributes.recycle();
    }
}
