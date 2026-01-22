package defpackage;
/* compiled from: PG */
/* renamed from: kww  reason: default package */
/* loaded from: classes.dex */
public final class kww implements maa {
    final /* synthetic */ kwl a;
    final /* synthetic */ maa b;

    public kww(kwl kwlVar, maa maaVar) {
        this.a = kwlVar;
        this.b = maaVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ogo.e(th, "t");
        kwl f = kvr.f(kvr.e(), this.a);
        try {
            this.b.a(th);
        } finally {
        }
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
        kwl f = kvr.f(kvr.e(), this.a);
        try {
            this.b.b(obj);
        } finally {
        }
    }
}
