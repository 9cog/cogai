package defpackage;

import android.support.v7.widget.RecyclerView;
/* compiled from: PG */
@Deprecated
/* renamed from: afb  reason: default package */
/* loaded from: classes.dex */
public final class afb extends lm {
    final RecyclerView d;
    final vu e;
    final vu f;

    public afb(RecyclerView recyclerView) {
        super(recyclerView);
        this.e = ((lm) this).b;
        this.f = new afa(this);
        this.d = recyclerView;
    }

    @Override // defpackage.lm
    public final vu j() {
        return this.f;
    }
}
