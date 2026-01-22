package defpackage;

import android.support.v7.widget.RecyclerView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: aei  reason: default package */
/* loaded from: classes.dex */
public final class aei implements Runnable {
    final /* synthetic */ aen a;

    public aei(aen aenVar) {
        this.a = aenVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.a.b;
        recyclerView.focusableViewAvailable(recyclerView);
    }
}
