package defpackage;

import android.view.View;
import android.view.Window;
/* compiled from: PG */
/* renamed from: mz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class mz implements aba {
    public final /* synthetic */ ni a;
    private final /* synthetic */ int b;

    public /* synthetic */ mz(ni niVar, int i) {
        this.b = i;
        this.a = niVar;
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        Window window;
        View peekDecorView;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                this.a.bl();
                this.a.f.d(this);
            } else if (aaxVar == aax.ON_STOP && (window = this.a.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                peekDecorView.cancelPendingInputEvents();
            }
        } else if (aaxVar == aax.ON_DESTROY) {
            ni niVar = this.a;
            niVar.g.b = null;
            if (!niVar.isChangingConfigurations()) {
                niVar.av().r();
            }
            ne neVar = niVar.n;
            neVar.b.getWindow().getDecorView().removeCallbacks(neVar);
            neVar.b.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(neVar);
        }
    }

    public mz(ni niVar, int i, char[] cArr) {
        this.b = i;
        this.a = niVar;
    }
}
