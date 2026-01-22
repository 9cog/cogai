package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;
/* compiled from: PG */
/* renamed from: kcm  reason: default package */
/* loaded from: classes.dex */
public final class kcm extends ClickableSpan {
    final /* synthetic */ kcp a;

    public kcm(kcp kcpVar) {
        this.a = kcpVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a.a();
    }
}
