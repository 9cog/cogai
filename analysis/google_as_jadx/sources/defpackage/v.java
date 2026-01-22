package defpackage;

import android.app.Dialog;
import android.view.View;
/* compiled from: PG */
/* renamed from: v  reason: default package */
/* loaded from: classes.dex */
final class v extends aj {
    final /* synthetic */ aj a;
    final /* synthetic */ w b;

    public v(w wVar, aj ajVar) {
        this.b = wVar;
        this.a = ajVar;
    }

    @Override // defpackage.aj
    public final View a(int i) {
        aj ajVar = this.a;
        if (ajVar.b()) {
            return ajVar.a(i);
        }
        Dialog dialog = this.b.c;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // defpackage.aj
    public final boolean b() {
        if (!this.a.b() && !this.b.d) {
            return false;
        }
        return true;
    }
}
