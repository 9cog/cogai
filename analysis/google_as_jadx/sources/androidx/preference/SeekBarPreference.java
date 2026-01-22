package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SeekBarPreference extends Preference {
    private TextView C;
    private final boolean D;
    private final SeekBar.OnSeekBarChangeListener E;
    private final View.OnKeyListener F;
    public int a;
    public int b;
    public boolean c;
    public SeekBar d;
    public final boolean e;
    public final boolean f;
    private int g;
    private int h;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle, 0);
        this.E = new afe(this);
        this.F = new aff(this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.k, R.attr.seekBarPreferenceStyle, 0);
        this.b = obtainStyledAttributes.getInt(3, 0);
        int i = obtainStyledAttributes.getInt(1, 100);
        int i2 = this.b;
        i = i < i2 ? i2 : i;
        if (i != this.g) {
            this.g = i;
            e();
        }
        int i3 = obtainStyledAttributes.getInt(4, 0);
        if (i3 != this.h) {
            this.h = Math.min(this.g - this.b, Math.abs(i3));
            e();
        }
        this.e = obtainStyledAttributes.getBoolean(2, true);
        this.D = obtainStyledAttributes.getBoolean(5, false);
        this.f = obtainStyledAttributes.getBoolean(6, false);
        obtainStyledAttributes.recycle();
    }

    private final void o(int i, boolean z) {
        int i2 = this.b;
        if (i < i2) {
            i = i2;
        }
        int i3 = this.g;
        if (i > i3) {
            i = i3;
        }
        if (i != this.a) {
            this.a = i;
            l(i);
            if (T() && i != p(~i)) {
                wr ab = ab();
                if (ab != null) {
                    ab.f(this.q, i);
                } else {
                    SharedPreferences.Editor b = this.j.b();
                    b.putInt(this.q, i);
                    super.N(b);
                }
            }
            if (z) {
                e();
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        super.a(afcVar);
        afcVar.a.setOnKeyListener(this.F);
        this.d = (SeekBar) afcVar.C(R.id.seekbar);
        TextView textView = (TextView) afcVar.C(R.id.seekbar_value);
        this.C = textView;
        if (this.D) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.C = null;
        }
        SeekBar seekBar = this.d;
        if (seekBar == null) {
            Log.e("SeekBarPreference", "SeekBar view is null in onBindViewHolder.");
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.E);
        this.d.setMax(this.g - this.b);
        int i = this.h;
        if (i != 0) {
            this.d.setKeyProgressIncrement(i);
        } else {
            this.h = this.d.getKeyProgressIncrement();
        }
        this.d.setProgress(this.a - this.b);
        l(this.a);
        this.d.setEnabled(S());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final Parcelable f() {
        Parcelable f = super.f();
        if (this.t) {
            return f;
        }
        afh afhVar = new afh(f);
        afhVar.a = this.a;
        afhVar.b = this.b;
        afhVar.c = this.g;
        return afhVar;
    }

    @Override // androidx.preference.Preference
    protected final Object g(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final void h(Parcelable parcelable) {
        if (!parcelable.getClass().equals(afh.class)) {
            super.h(parcelable);
            return;
        }
        afh afhVar = (afh) parcelable;
        super.h(afhVar.getSuperState());
        this.a = afhVar.a;
        this.b = afhVar.b;
        this.g = afhVar.c;
        e();
    }

    @Override // androidx.preference.Preference
    protected final void i(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        o(p(((Integer) obj).intValue()), true);
    }

    public final void j(SeekBar seekBar) {
        int progress = this.b + seekBar.getProgress();
        if (progress != this.a) {
            if (P(Integer.valueOf(progress))) {
                o(progress, false);
                return;
            }
            seekBar.setProgress(this.a - this.b);
            l(this.a);
        }
    }

    public final void l(int i) {
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
    }
}
