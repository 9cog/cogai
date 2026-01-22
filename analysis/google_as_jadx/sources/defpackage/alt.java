package defpackage;

import android.database.DataSetObserver;
/* compiled from: PG */
/* renamed from: alt  reason: default package */
/* loaded from: classes.dex */
final class alt extends DataSetObserver {
    final /* synthetic */ alw a;

    public alt(alw alwVar) {
        this.a = alwVar;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        this.a.d();
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.d();
    }
}
