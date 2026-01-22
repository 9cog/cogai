package defpackage;

import android.support.v7.widget.RecyclerView;
/* compiled from: PG */
/* renamed from: ko  reason: default package */
/* loaded from: classes.dex */
public final class ko implements vw {
    final /* synthetic */ RecyclerView a;

    public ko(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // defpackage.vw
    public final float a() {
        float f;
        if (this.a.n.W()) {
            f = this.a.G;
        } else if (this.a.n.V()) {
            f = this.a.F;
        } else {
            return 0.0f;
        }
        return -f;
    }

    @Override // defpackage.vw
    public final void b() {
        this.a.ab();
    }

    @Override // defpackage.vw
    public final boolean c(float f) {
        int i;
        int i2;
        if (this.a.n.W()) {
            i2 = (int) f;
            i = 0;
        } else if (this.a.n.V()) {
            i = (int) f;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0) {
            if (i2 == 0) {
                return false;
            }
            i = 0;
        }
        this.a.ab();
        return this.a.ae(i, i2, 0, Integer.MAX_VALUE);
    }
}
