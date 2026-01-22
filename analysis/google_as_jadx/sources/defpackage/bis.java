package defpackage;

import android.text.style.URLSpan;
import android.view.View;
/* compiled from: PG */
/* renamed from: bis  reason: default package */
/* loaded from: classes.dex */
public final class bis extends URLSpan {
    private final View.OnClickListener a;

    public bis(View.OnClickListener onClickListener) {
        super("");
        this.a = onClickListener;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
