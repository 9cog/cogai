package defpackage;

import android.os.RemoteException;
/* compiled from: PG */
/* renamed from: iwm  reason: default package */
/* loaded from: classes.dex */
public final class iwm extends ivw {
    final /* synthetic */ oft a;

    public iwm(oft oftVar) {
        this.a = oftVar;
    }

    @Override // defpackage.ivx
    public final void b(String str) {
        this.a.a(new RemoteException(str));
    }

    @Override // defpackage.ivx
    public final void c() {
        this.a.a(null);
    }
}
