package defpackage;

import android.view.View;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cb  reason: default package */
/* loaded from: classes.dex */
public final class cb extends ce {
    private final bn j;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cb(cd cdVar, cc ccVar, bn bnVar) {
        super(cdVar, ccVar, r0);
        ogo.e(cdVar, "finalState");
        ogo.e(ccVar, "lifecycleImpact");
        ac acVar = bnVar.a;
        ogo.d(acVar, "fragmentStateManager.fragment");
        this.j = bnVar;
    }

    @Override // defpackage.ce
    public final void a() {
        super.a();
        this.c.s = false;
        this.j.d();
    }

    @Override // defpackage.ce
    public final void b() {
        float f;
        if (!this.g) {
            super.b();
            cc ccVar = this.b;
            if (ccVar == cc.ADDING) {
                ac acVar = this.j.a;
                ogo.d(acVar, "fragmentStateManager.fragment");
                View findFocus = acVar.P.findFocus();
                if (findFocus != null) {
                    acVar.ab(findFocus);
                    if (bd.V(2)) {
                        Objects.toString(findFocus);
                        Objects.toString(acVar);
                    }
                }
                View I = this.c.I();
                if (I.getParent() == null) {
                    this.j.a();
                    I.setAlpha(0.0f);
                }
                if (I.getAlpha() == 0.0f && I.getVisibility() == 0) {
                    I.setVisibility(4);
                }
                aa aaVar = acVar.S;
                if (aaVar == null) {
                    f = 1.0f;
                } else {
                    f = aaVar.l;
                }
                I.setAlpha(f);
            } else if (ccVar == cc.REMOVING) {
                ac acVar2 = this.j.a;
                ogo.d(acVar2, "fragmentStateManager.fragment");
                View I2 = acVar2.I();
                if (bd.V(2)) {
                    Objects.toString(I2.findFocus());
                    Objects.toString(I2);
                    Objects.toString(acVar2);
                }
                I2.clearFocus();
            }
        }
    }
}
