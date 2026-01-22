package defpackage;

import java.io.File;
/* compiled from: PG */
/* renamed from: itg  reason: default package */
/* loaded from: classes.dex */
final class itg implements men {
    final /* synthetic */ String a;
    final /* synthetic */ File b;
    final /* synthetic */ itp c;
    final /* synthetic */ kbj d;

    public itg(itp itpVar, String str, kbj kbjVar, File file) {
        this.a = str;
        this.d = kbjVar;
        this.b = file;
        this.c = itpVar;
    }

    @Override // defpackage.men
    public final void a(meu meuVar, Exception exc) {
        this.c.f(this.a);
        String str = meuVar.a;
        hgz.at(str);
        this.d.d(str, this.b, exc);
        this.c.c.a(meuVar, exc);
    }

    @Override // defpackage.men
    public final void b(int i) {
        this.c.c.b(i);
    }

    @Override // defpackage.men
    public final void c(lwl lwlVar) {
        this.c.c.c(lwlVar);
    }

    @Override // defpackage.men
    public final void d(meu meuVar) {
        this.c.f(this.a);
        String str = meuVar.a;
        hgz.at(str);
        this.d.e(str, this.b);
        this.c.c.d(meuVar);
    }
}
