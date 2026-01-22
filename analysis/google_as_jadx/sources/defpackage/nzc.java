package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: nzc  reason: default package */
/* loaded from: classes.dex */
public final class nzc {
    public int b;
    public int c;
    final /* synthetic */ nzf e;
    private final int f;
    private final nzb g;
    public final oyj a = new oyj();
    public boolean d = false;

    public nzc(nzf nzfVar, int i, int i2, nzb nzbVar) {
        this.e = nzfVar;
        this.f = i;
        this.b = i2;
        this.g = nzbVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a() {
        return Math.max(0, Math.min(this.b, (int) this.a.b)) - this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b() {
        return Math.min(this.b, ((nzc) this.e.d).b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(oyj oyjVar, int i, boolean z) {
        boolean z2;
        do {
            int min = Math.min(i, ((oaf) ((nyf) ((nye) this.e.c).b).a).a);
            int i2 = -min;
            ((nzc) this.e.d).f(i2);
            f(i2);
            try {
                boolean z3 = true;
                if (oyjVar.b == min && z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Object obj = this.e.c;
                int i3 = this.f;
                ((nye) obj).c.b(2, i3, oyjVar, min, z2);
                try {
                    ((nyf) ((nye) obj).b).a.b(z2, i3, oyjVar, min);
                } catch (IOException e) {
                    ((nye) obj).a.a(e);
                }
                nzb nzbVar = this.g;
                noa noaVar = (noa) nzbVar;
                synchronized (noaVar.a) {
                    hgz.an(((noa) nzbVar).e, "onStreamAllocated was not called, but it seems the stream is active");
                    int i4 = ((noa) nzbVar).d;
                    int i5 = ((noa) nzbVar).g;
                    int i6 = i4 - min;
                    ((noa) nzbVar).d = i6;
                    if (i4 < i5 || i6 >= i5) {
                        z3 = false;
                    }
                }
                if (z3) {
                    noaVar.b();
                }
                i -= min;
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } while (i > 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean d() {
        if (this.a.b > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e(int i, nze nzeVar) {
        int min = Math.min(i, b());
        int i2 = 0;
        while (d() && min > 0) {
            oyj oyjVar = this.a;
            long j = oyjVar.b;
            if (min >= j) {
                int i3 = (int) j;
                i2 += i3;
                c(oyjVar, i3, this.d);
            } else {
                i2 += min;
                c(oyjVar, min, false);
            }
            nzeVar.a++;
            min = Math.min(i - i2, b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(int i) {
        if (i > 0 && Integer.MAX_VALUE - i < this.b) {
            throw new IllegalArgumentException("Window size overflow for stream: " + this.f);
        }
        this.b += i;
    }
}
