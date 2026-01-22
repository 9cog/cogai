package defpackage;

import android.view.ScrollFeedbackProvider;
import android.view.View;
/* compiled from: PG */
/* renamed from: wf  reason: default package */
/* loaded from: classes.dex */
public final class wf implements wh {
    private final ScrollFeedbackProvider a;

    public wf(View view) {
        ScrollFeedbackProvider createProvider;
        createProvider = ScrollFeedbackProvider.createProvider(view);
        this.a = createProvider;
    }

    @Override // defpackage.wh
    public final void a(int i, int i2, int i3, boolean z) {
        this.a.onScrollLimit(i, i2, i3, z);
    }

    @Override // defpackage.wh
    public final void b(int i, int i2, int i3, int i4) {
        this.a.onScrollProgress(i, i2, i3, i4);
    }
}
