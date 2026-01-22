package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: hk  reason: default package */
/* loaded from: classes.dex */
public class hk extends RadioButton {
    private final hc a;
    private final gy b;
    private final ic c;
    private abs d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        ma.a(context);
        ly.d(this, getContext());
        hc hcVar = new hc(this);
        this.a = hcVar;
        hcVar.b(attributeSet, R.attr.radioButtonStyle);
        gy gyVar = new gy(this);
        this.b = gyVar;
        gyVar.b(attributeSet, R.attr.radioButtonStyle);
        ic icVar = new ic(this);
        this.c = icVar;
        icVar.c(attributeSet, R.attr.radioButtonStyle);
        a().o(attributeSet, R.attr.radioButtonStyle);
    }

    private final abs a() {
        if (this.d == null) {
            this.d = new abs(this);
        }
        return this.d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        gy gyVar = this.b;
        if (gyVar != null) {
            gyVar.a();
        }
        ic icVar = this.c;
        if (icVar != null) {
            icVar.a();
        }
    }

    @Override // android.widget.TextView
    public final void setAllCaps(boolean z) {
        super.setAllCaps(z);
        a();
        zt.i();
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        gy gyVar = this.b;
        if (gyVar != null) {
            gyVar.e();
        }
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        gy gyVar = this.b;
        if (gyVar != null) {
            gyVar.c(i);
        }
    }

    @Override // android.widget.CompoundButton
    public final void setButtonDrawable(int i) {
        setButtonDrawable(a.T(getContext(), i));
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ic icVar = this.c;
        if (icVar != null) {
            icVar.a();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ic icVar = this.c;
        if (icVar != null) {
            icVar.a();
        }
    }

    @Override // android.widget.TextView
    public final void setFilters(InputFilter[] inputFilterArr) {
        a();
        zt.i();
        super.setFilters(inputFilterArr);
    }

    @Override // android.widget.CompoundButton
    public final void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        hc hcVar = this.a;
        if (hcVar != null) {
            hcVar.c();
        }
    }
}
