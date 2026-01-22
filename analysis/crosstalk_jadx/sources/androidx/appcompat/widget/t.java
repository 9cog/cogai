package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
/* loaded from: classes.dex */
class t extends PopupWindow {

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f1355b = false;

    /* renamed from: a  reason: collision with root package name */
    private boolean f1356a;

    public t(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(context, attributeSet, i10, i11);
    }

    private void a(Context context, AttributeSet attributeSet, int i10, int i11) {
        l2 v9 = l2.v(context, attributeSet, h.j.Y1, i10, i11);
        int i12 = h.j.f9257a2;
        if (v9.s(i12)) {
            b(v9.a(i12, false));
        }
        setBackgroundDrawable(v9.g(h.j.Z1));
        v9.w();
    }

    private void b(boolean z9) {
        if (f1355b) {
            this.f1356a = z9;
        } else {
            androidx.core.widget.o.a(this, z9);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11) {
        if (f1355b && this.f1356a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (f1355b && this.f1356a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i10, int i11, int i12, int i13) {
        if (f1355b && this.f1356a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }
}
