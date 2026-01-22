package defpackage;

import android.support.v7.widget.RecyclerView;
/* compiled from: PG */
/* renamed from: jg  reason: default package */
/* loaded from: classes.dex */
final class jg extends kr {
    final /* synthetic */ jj a;

    public jg(jj jjVar) {
        this.a = jjVar;
    }

    @Override // defpackage.kr
    public final void c(RecyclerView recyclerView) {
        boolean z;
        boolean z2;
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        jj jjVar = this.a;
        int computeVerticalScrollRange = jjVar.l.computeVerticalScrollRange();
        int i = jjVar.k;
        if (computeVerticalScrollRange - i > 0 && i >= jjVar.a) {
            z = true;
        } else {
            z = false;
        }
        jjVar.m = z;
        int computeHorizontalScrollRange = jjVar.l.computeHorizontalScrollRange();
        int i2 = jjVar.j;
        if (computeHorizontalScrollRange - i2 > 0 && i2 >= jjVar.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        jjVar.n = z2;
        if (!jjVar.m) {
            if (!z2) {
                if (jjVar.o != 0) {
                    jjVar.f(0);
                    return;
                }
                return;
            }
        } else {
            float f = i;
            jjVar.e = (int) ((f * (computeVerticalScrollOffset + (f / 2.0f))) / computeVerticalScrollRange);
            jjVar.d = Math.min(i, (i * i) / computeVerticalScrollRange);
        }
        if (jjVar.n) {
            float f2 = computeHorizontalScrollOffset;
            float f3 = i2;
            jjVar.h = (int) ((f3 * (f2 + (f3 / 2.0f))) / computeHorizontalScrollRange);
            jjVar.g = Math.min(i2, (i2 * i2) / computeHorizontalScrollRange);
        }
        int i3 = jjVar.o;
        if (i3 != 0 && i3 != 1) {
            return;
        }
        jjVar.f(1);
    }
}
