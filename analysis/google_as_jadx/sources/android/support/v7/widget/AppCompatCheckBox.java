package android.support.v7.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox {
    public final hc a;
    private final gy b;
    private final ic c;
    private abs d;

    public AppCompatCheckBox(Context context) {
        this(context, null);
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
    public void setButtonDrawable(int i) {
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

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        hc hcVar = this.a;
        if (hcVar != null) {
            hcVar.c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ma.a(context);
        ly.d(this, getContext());
        hc hcVar = new hc(this);
        this.a = hcVar;
        hcVar.b(attributeSet, i);
        gy gyVar = new gy(this);
        this.b = gyVar;
        gyVar.b(attributeSet, i);
        ic icVar = new ic(this);
        this.c = icVar;
        icVar.c(attributeSet, i);
        a().o(attributeSet, i);
    }
}
