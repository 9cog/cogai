package defpackage;

import android.database.DataSetObserver;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ka  reason: default package */
/* loaded from: classes.dex */
public final class ka extends DataSetObserver {
    final /* synthetic */ ke a;

    public ka(ke keVar) {
        this.a = keVar;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        if (this.a.u()) {
            this.a.s();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.k();
    }
}
