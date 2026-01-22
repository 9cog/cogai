package defpackage;
/* compiled from: PG */
/* renamed from: hwz  reason: default package */
/* loaded from: classes.dex */
final class hwz implements maa {
    final /* synthetic */ huw a;
    final /* synthetic */ String b;
    final /* synthetic */ hxw c;
    final /* synthetic */ hxj d;

    public hwz(hxj hxjVar, huw huwVar, String str, hxw hxwVar) {
        this.a = huwVar;
        this.b = str;
        this.c = hxwVar;
        this.d = hxjVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (this.a.h.e()) {
            ((hux) this.a.h.b()).b(th);
            hxj hxjVar = this.d;
            ((igx) hxjVar.f.b()).i(this.b);
        }
        this.d.j.i(this.c.a);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        hug hugVar = (hug) obj;
    }
}
