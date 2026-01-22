package defpackage;

import android.os.IBinder;
/* compiled from: PG */
/* renamed from: nlm  reason: default package */
/* loaded from: classes.dex */
final class nlm implements maa {
    final /* synthetic */ IBinder a;
    final /* synthetic */ nln b;

    public nlm(nln nlnVar, IBinder iBinder) {
        this.a = iBinder;
        this.b = nlnVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        this.b.e(th);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.b.f(this.a, (nkf) obj);
    }
}
