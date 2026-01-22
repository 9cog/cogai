package defpackage;

import androidx.core.widget.NestedScrollView;
/* compiled from: PG */
/* renamed from: yh  reason: default package */
/* loaded from: classes.dex */
public final class yh implements vw {
    final /* synthetic */ NestedScrollView a;

    public yh(NestedScrollView nestedScrollView) {
        this.a = nestedScrollView;
    }

    @Override // defpackage.vw
    public final float a() {
        return -this.a.a();
    }

    @Override // defpackage.vw
    public final void b() {
        this.a.a.abortAnimation();
    }

    @Override // defpackage.vw
    public final boolean c(float f) {
        if (f == 0.0f) {
            return false;
        }
        b();
        this.a.i((int) f);
        return true;
    }
}
