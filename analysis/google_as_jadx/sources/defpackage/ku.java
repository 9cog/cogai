package defpackage;

import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ku  reason: default package */
/* loaded from: classes.dex */
public final class ku implements mo {
    final /* synthetic */ kw a;
    private final /* synthetic */ int b;

    public ku(kw kwVar, int i) {
        this.b = i;
        this.a = kwVar;
    }

    @Override // defpackage.mo
    public final int a(View view) {
        int bb;
        int i;
        if (this.b != 0) {
            bb = kw.bf(view);
            i = ((kx) view.getLayoutParams()).rightMargin;
        } else {
            bb = kw.bb(view);
            i = ((kx) view.getLayoutParams()).bottomMargin;
        }
        return bb + i;
    }

    @Override // defpackage.mo
    public final int b(View view) {
        int bg;
        int i;
        if (this.b != 0) {
            bg = kw.bc(view);
            i = ((kx) view.getLayoutParams()).leftMargin;
        } else {
            bg = kw.bg(view);
            i = ((kx) view.getLayoutParams()).topMargin;
        }
        return bg - i;
    }

    @Override // defpackage.mo
    public final int c() {
        int i;
        int ar;
        int i2 = this.b;
        kw kwVar = this.a;
        if (i2 != 0) {
            i = kwVar.C;
            ar = kwVar.at();
        } else {
            i = kwVar.D;
            ar = kwVar.ar();
        }
        return i - ar;
    }

    @Override // defpackage.mo
    public final int d() {
        int i = this.b;
        kw kwVar = this.a;
        if (i != 0) {
            return kwVar.as();
        }
        return kwVar.au();
    }

    @Override // defpackage.mo
    public final View e(int i) {
        int i2 = this.b;
        kw kwVar = this.a;
        if (i2 != 0) {
            return kwVar.ax(i);
        }
        return kwVar.ax(i);
    }
}
