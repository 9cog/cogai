package defpackage;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: inn  reason: default package */
/* loaded from: classes.dex */
public final class inn {
    public inc a;
    public String b;
    public String c;
    private String d;
    private long e;
    private long f;
    private int g;
    private int h;
    private lgl i;
    private lgq j;
    private lgl k;
    private lgq l;
    private boolean m;
    private Date n;
    private lgu o;
    private lgy p;
    private byte q;

    public inn() {
    }

    public final ino a() {
        lgl lglVar = this.i;
        if (lglVar != null) {
            this.j = lglVar.f();
        } else if (this.j == null) {
            int i = lgq.d;
            this.j = lmc.a;
        }
        lgl lglVar2 = this.k;
        if (lglVar2 != null) {
            this.l = lglVar2.f();
        } else if (this.l == null) {
            int i2 = lgq.d;
            this.l = lmc.a;
        }
        lgu lguVar = this.o;
        if (lguVar != null) {
            this.p = lguVar.b();
        } else if (this.p == null) {
            this.p = lmh.a;
        }
        if (this.q == 31 && this.d != null && this.b != null && this.n != null) {
            ine ineVar = new ine(this.a, this.d, this.b, this.e, this.f, this.g, this.h, this.j, this.l, this.c, this.m, this.n, this.p);
            ikz.d(ineVar.g);
            ikz.d(ineVar.f);
            iln.e(ineVar.b);
            iln.e(ineVar.c);
            iln.f(ineVar.j);
            ina.s("compressedSize", ineVar.e);
            ina.s("size", ineVar.d);
            return ineVar;
        }
        StringBuilder sb = new StringBuilder();
        if (this.d == null) {
            sb.append(" namespace");
        }
        if (this.b == null) {
            sb.append(" name");
        }
        if ((this.q & 1) == 0) {
            sb.append(" size");
        }
        if ((this.q & 2) == 0) {
            sb.append(" compressedSize");
        }
        if ((this.q & 4) == 0) {
            sb.append(" gcPriority");
        }
        if ((this.q & 8) == 0) {
            sb.append(" downloadPriority");
        }
        if ((this.q & 16) == 0) {
            sb.append(" verifySizes");
        }
        if (this.n == null) {
            sb.append(" expiryDate");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final lgl b() {
        if (this.k == null) {
            if (this.l == null) {
                int i = lgq.d;
                this.k = new lgl();
            } else {
                int i2 = lgq.d;
                lgl lglVar = new lgl();
                this.k = lglVar;
                lglVar.i(this.l);
                this.l = null;
            }
        }
        return this.k;
    }

    public final lgu c() {
        if (this.o == null) {
            if (this.p == null) {
                this.o = new lgu();
            } else {
                lgu lguVar = new lgu();
                this.o = lguVar;
                lguVar.f(this.p);
                this.p = null;
            }
        }
        return this.o;
    }

    public final void d(String str) {
        if (this.i == null) {
            if (this.j == null) {
                int i = lgq.d;
                this.i = new lgl();
            } else {
                int i2 = lgq.d;
                lgl lglVar = new lgl();
                this.i = lglVar;
                lglVar.i(this.j);
                this.j = null;
            }
        }
        this.i.h(str);
    }

    public final void e(String str, Object obj) {
        c().h(str, obj);
    }

    public final void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            iln.f((String) it.next());
        }
        b().i(list);
    }

    public final void g(long j) {
        this.f = j;
        this.q = (byte) (this.q | 2);
    }

    public final void h(int i) {
        this.h = i;
        this.q = (byte) (this.q | 8);
    }

    public final void i(Date date) {
        if (date != null) {
            this.n = date;
            return;
        }
        throw new NullPointerException("Null expiryDate");
    }

    public final void j(int i) {
        this.g = i;
        this.q = (byte) (this.q | 4);
    }

    public final void k(String str) {
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null name");
    }

    public final void l(String str) {
        if (str != null) {
            this.d = str;
            return;
        }
        throw new NullPointerException("Null namespace");
    }

    public final void m(long j) {
        this.e = j;
        this.q = (byte) (this.q | 1);
    }

    public final void n(boolean z) {
        this.m = z;
        this.q = (byte) (this.q | 16);
    }

    public inn(ino inoVar) {
        ine ineVar = (ine) inoVar;
        this.a = ineVar.a;
        this.d = ineVar.b;
        this.b = ineVar.c;
        this.e = ineVar.d;
        this.f = ineVar.e;
        this.g = ineVar.f;
        this.h = ineVar.g;
        this.j = ineVar.h;
        this.l = ineVar.i;
        this.c = ineVar.j;
        this.m = ineVar.k;
        this.n = ineVar.l;
        this.p = ineVar.m;
        this.q = (byte) 31;
    }
}
