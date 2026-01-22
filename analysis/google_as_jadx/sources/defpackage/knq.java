package defpackage;
/* compiled from: PG */
/* renamed from: knq  reason: default package */
/* loaded from: classes.dex */
public final class knq {
    public knh a;
    public knh b;
    public knh c;
    public knh d;
    public knj e;
    public knj f;
    public knj g;
    public knj h;
    public knj i;
    public knj j;
    public knj k;
    public knj l;

    public knq() {
        this.i = new knp();
        this.j = new knp();
        this.k = new knp();
        this.l = new knp();
        this.a = new kne(0.0f);
        this.b = new kne(0.0f);
        this.c = new kne(0.0f);
        this.d = new kne(0.0f);
        this.e = new knj();
        this.f = new knj();
        this.g = new knj();
        this.h = new knj();
    }

    private static void f(knj knjVar) {
        if (knjVar instanceof knp) {
            knp knpVar = (knp) knjVar;
        } else if (knjVar instanceof kni) {
            kni kniVar = (kni) knjVar;
        }
    }

    public final void a(float f) {
        this.a = new kne(f);
        this.b = new kne(f);
        this.c = new kne(f);
        this.d = new kne(f);
    }

    public final void b(knj knjVar) {
        this.l = knjVar;
        f(knjVar);
    }

    public final void c(knj knjVar) {
        this.k = knjVar;
        f(knjVar);
    }

    public final void d(knj knjVar) {
        this.i = knjVar;
        f(knjVar);
    }

    public final void e(knj knjVar) {
        this.j = knjVar;
        f(knjVar);
    }

    public knq(knr knrVar) {
        this.i = new knp();
        this.j = new knp();
        this.k = new knp();
        this.l = new knp();
        this.a = new kne(0.0f);
        this.b = new kne(0.0f);
        this.c = new kne(0.0f);
        this.d = new kne(0.0f);
        this.e = new knj();
        this.f = new knj();
        this.g = new knj();
        this.h = new knj();
        this.i = knrVar.j;
        this.j = knrVar.k;
        this.k = knrVar.l;
        this.l = knrVar.m;
        this.a = knrVar.b;
        this.b = knrVar.c;
        this.c = knrVar.d;
        this.d = knrVar.e;
        this.e = knrVar.f;
        this.f = knrVar.g;
        this.g = knrVar.h;
        this.h = knrVar.i;
    }
}
