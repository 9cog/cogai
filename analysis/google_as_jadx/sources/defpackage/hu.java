package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.google.android.as.R;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hu  reason: default package */
/* loaded from: classes.dex */
public final class hu extends ke implements hx {
    public CharSequence a;
    ListAdapter b;
    public final Rect c;
    final /* synthetic */ hy d;
    private int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu(hy hyVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.d = hyVar;
        this.c = new Rect();
        this.l = hyVar;
        y();
        this.m = new hr(this);
    }

    @Override // defpackage.hx
    public final CharSequence d() {
        return this.a;
    }

    @Override // defpackage.ke, defpackage.hx
    public final void e(ListAdapter listAdapter) {
        super.e(listAdapter);
        this.b = listAdapter;
    }

    @Override // defpackage.hx
    public final void h(int i) {
        this.s = i;
    }

    @Override // defpackage.hx
    public final void i(CharSequence charSequence) {
        this.a = charSequence;
    }

    @Override // defpackage.hx
    public final void l(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        boolean u = u();
        n();
        x();
        super.s();
        je jeVar = this.e;
        jeVar.setChoiceMode(1);
        jeVar.setTextDirection(i);
        jeVar.setTextAlignment(i2);
        int selectedItemPosition = this.d.getSelectedItemPosition();
        je jeVar2 = this.e;
        if (u() && jeVar2 != null) {
            jeVar2.a = false;
            jeVar2.setSelection(selectedItemPosition);
            if (jeVar2.getChoiceMode() != 0) {
                jeVar2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!u && (viewTreeObserver = this.d.getViewTreeObserver()) != null) {
            hs hsVar = new hs(this, 0);
            viewTreeObserver.addOnGlobalLayoutListener(hsVar);
            v(new ht(this, hsVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.widget.SpinnerAdapter, android.widget.ListAdapter] */
    public final void n() {
        int i;
        int i2;
        Drawable c = c();
        if (c != null) {
            c.getPadding(this.d.d);
            if (a.ai(this.d)) {
                i = this.d.d.right;
            } else {
                i = -this.d.d.left;
            }
        } else {
            Rect rect = this.d.d;
            rect.right = 0;
            rect.left = 0;
            i = 0;
        }
        hy hyVar = this.d;
        int paddingLeft = hyVar.getPaddingLeft();
        int paddingRight = hyVar.getPaddingRight();
        int width = hyVar.getWidth();
        int i3 = hyVar.c;
        if (i3 == -2) {
            int i4 = (width - paddingLeft) - paddingRight;
            int a = hyVar.a(this.b, c());
            int i5 = (this.d.getContext().getResources().getDisplayMetrics().widthPixels - this.d.d.left) - this.d.d.right;
            if (a > i5) {
                a = i5;
            }
            r(Math.max(a, i4));
        } else if (i3 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i3);
        }
        if (a.ai(this.d)) {
            i2 = i + (((width - paddingRight) - this.f) - this.s);
        } else {
            i2 = i + paddingLeft + this.s;
        }
        this.g = i2;
    }
}
