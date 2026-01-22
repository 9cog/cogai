package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.PopupWindow;
/* compiled from: PG */
/* renamed from: hi  reason: default package */
/* loaded from: classes.dex */
final class hi extends PopupWindow {
    public hi(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        iru t = iru.t(context, attributeSet, ed.s, i, 0);
        if (t.q(2)) {
            setOverlapAnchor(t.p(2, false));
        }
        setBackgroundDrawable(t.k(0));
        t.o();
    }
}
