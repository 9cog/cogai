package defpackage;

import android.support.v7.widget.ActionBarOverlayLayout;
import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dz  reason: default package */
/* loaded from: classes.dex */
public final class dz extends xa {
    final /* synthetic */ ec a;

    public dz(ec ecVar) {
        this.a = ecVar;
    }

    @Override // defpackage.xa, defpackage.wz
    public final void a() {
        View view;
        ec ecVar = this.a;
        if (ecVar.j && (view = ecVar.e) != null) {
            view.setTranslationY(0.0f);
            this.a.c.setTranslationY(0.0f);
        }
        this.a.c.setVisibility(8);
        this.a.c.a(false);
        ec ecVar2 = this.a;
        ecVar2.l = null;
        eh ehVar = ecVar2.h;
        if (ehVar != null) {
            ehVar.a(ecVar2.g);
            ecVar2.g = null;
            ecVar2.h = null;
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.a.b;
        if (actionBarOverlayLayout != null) {
            int i = wt.a;
            wl.i(actionBarOverlayLayout);
        }
    }
}
