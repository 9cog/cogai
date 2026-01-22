package defpackage;
/* compiled from: PG */
/* renamed from: abk  reason: default package */
/* loaded from: classes.dex */
public class abk {
    static final Object a = new Object();
    final Object b;
    public final pe c;
    public int d;
    public boolean e;
    public volatile Object f;
    volatile Object g;
    public int h;
    public final Runnable i;
    private boolean j;
    private boolean k;

    public abk() {
        this.b = new Object();
        this.c = new pe();
        this.d = 0;
        Object obj = a;
        this.g = obj;
        this.i = new abg(this);
        this.f = obj;
        this.h = -1;
    }

    public static void b(String str) {
        if (ou.au().av()) {
            return;
        }
        throw new IllegalStateException(a.am(str, "Cannot invoke ", " on a background thread"));
    }

    private final void i(abj abjVar) {
        if (abjVar.d) {
            if (!abjVar.aN()) {
                abjVar.d(false);
                return;
            }
            int i = abjVar.e;
            int i2 = this.h;
            if (i < i2) {
                abjVar.e = i2;
                abjVar.c.a(this.f);
            }
        }
    }

    public final Object a() {
        Object obj = this.f;
        if (obj != a) {
            return obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(abj abjVar) {
        if (this.j) {
            this.k = true;
            return;
        }
        this.j = true;
        while (true) {
            this.k = false;
            if (abjVar != null) {
                i(abjVar);
            } else {
                pb e = this.c.e();
                while (e.hasNext()) {
                    i((abj) ((pa) e.next()).b);
                    if (this.k) {
                        break;
                    }
                }
            }
            if (this.k) {
                abjVar = null;
            } else {
                this.j = false;
                return;
            }
        }
    }

    public final void d(abc abcVar, abm abmVar) {
        b("observe");
        if (abcVar.J().a != aay.DESTROYED) {
            abi abiVar = new abi(this, abcVar, abmVar);
            abj abjVar = (abj) this.c.f(abmVar, abiVar);
            if (abjVar != null && !abjVar.c(abcVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
            if (abjVar != null) {
                return;
            }
            abcVar.J().a(abiVar);
        }
    }

    public void g(abm abmVar) {
        b("removeObserver");
        abj abjVar = (abj) this.c.b(abmVar);
        if (abjVar == null) {
            return;
        }
        abjVar.b();
        abjVar.d(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(Object obj) {
        throw null;
    }

    public abk(Object obj) {
        this.b = new Object();
        this.c = new pe();
        this.d = 0;
        this.g = a;
        this.i = new abg(this);
        this.f = obj;
        this.h = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f() {
    }
}
