package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
/* compiled from: PG */
/* renamed from: xo  reason: default package */
/* loaded from: classes.dex */
public final class xo extends ClickableSpan {
    private final int a;
    private final xq b;
    private final int c;

    public xo(int i, xq xqVar, int i2) {
        this.a = i;
        this.b = xqVar;
        this.c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.a);
        this.b.a.performAction(this.c, bundle);
    }
}
