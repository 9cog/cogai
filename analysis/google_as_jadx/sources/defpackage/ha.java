package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: ha  reason: default package */
/* loaded from: classes.dex */
public final class ha extends CheckedTextView {
    private final hb a;
    private final gy b;
    private final ic c;
    private abs d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        ma.a(context);
        ly.d(this, getContext());
        ic icVar = new ic(this);
        this.c = icVar;
        icVar.c(attributeSet, R.attr.checkedTextViewStyle);
        icVar.a();
        gy gyVar = new gy(this);
        this.b = gyVar;
        gyVar.b(attributeSet, R.attr.checkedTextViewStyle);
        hb hbVar = new hb(this);
        this.a = hbVar;
        hbVar.b(attributeSet);
        a().o(attributeSet, R.attr.checkedTextViewStyle);
    }

    private final abs a() {
        if (this.d == null) {
            this.d = new abs(this);
        }
        return this.d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        ic icVar = this.c;
        if (icVar != null) {
            icVar.a();
        }
        gy gyVar = this.b;
        if (gyVar != null) {
            gyVar.a();
        }
        hb hbVar = this.a;
        if (hbVar != null) {
            hbVar.a();
        }
    }

    @Override // android.widget.TextView
    public final ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        wr.d(customSelectionActionModeCallback);
        return customSelectionActionModeCallback;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        kr.o(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public final void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(a.T(getContext(), i));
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
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ic icVar = this.c;
        if (icVar != null) {
            icVar.d(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public final void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        hb hbVar = this.a;
        if (hbVar != null) {
            if (hbVar.a) {
                hbVar.a = false;
                return;
            }
            hbVar.a = true;
            hbVar.a();
        }
    }
}
