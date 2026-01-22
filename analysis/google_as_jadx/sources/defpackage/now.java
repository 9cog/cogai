package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: now  reason: default package */
/* loaded from: classes.dex */
final class now extends npp {
    final /* synthetic */ nxt a;
    final /* synthetic */ noz b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public now(noz nozVar, nxt nxtVar) {
        super(nozVar.b.e);
        this.a = nxtVar;
        this.b = nozVar;
    }

    @Override // defpackage.npp
    public final void a() {
        int i = obq.a;
        if (this.b.a != null) {
            nrh.f(this.a);
            return;
        }
        while (true) {
            try {
                InputStream g = this.a.g();
                if (g != null) {
                    noz nozVar = this.b;
                    nozVar.c.af(nozVar.b.b.e.b(g));
                    g.close();
                } else {
                    return;
                }
            } catch (Throwable th) {
                nrh.f(this.a);
                this.b.b(nkf.c.e(th).f("Failed to read message."));
                return;
            }
        }
    }
}
