package defpackage;

import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: z  reason: default package */
/* loaded from: classes.dex */
public final class z implements aba {
    final /* synthetic */ ac a;

    public z(ac acVar) {
        this.a = acVar;
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        View view;
        if (aaxVar == aax.ON_STOP && (view = this.a.P) != null) {
            view.cancelPendingInputEvents();
        }
    }
}
