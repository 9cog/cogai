package defpackage;

import android.view.View;
import android.view.WindowInsets;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: wm  reason: default package */
/* loaded from: classes.dex */
public final class wm implements View.OnApplyWindowInsetsListener {
    final /* synthetic */ wd a;

    public wm(View view, wd wdVar) {
        this.a = wdVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        return this.a.a(view, xn.n(windowInsets, view)).e();
    }
}
