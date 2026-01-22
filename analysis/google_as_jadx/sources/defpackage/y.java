package defpackage;

import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: y  reason: default package */
/* loaded from: classes.dex */
public final class y extends aj {
    final /* synthetic */ ac a;

    public y(ac acVar) {
        this.a = acVar;
    }

    @Override // defpackage.aj
    public final View a(int i) {
        View view = this.a.P;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + this.a + " does not have a view");
    }

    @Override // defpackage.aj
    public final boolean b() {
        if (this.a.P != null) {
            return true;
        }
        return false;
    }
}
