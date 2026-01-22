package defpackage;
/* compiled from: PG */
/* renamed from: ggn  reason: default package */
/* loaded from: classes.dex */
public final class ggn {
    public long a;
    public String b;
    public String c;
    public int d;
    public String e;
    public lgq f;
    public lgq g;
    public lgq h;
    public lgq i;
    public lgq j;
    public String k;
    public String l;
    public String m;
    public double n;
    public byte o;

    public final void a(lgq lgqVar) {
        if (lgqVar != null) {
            this.f = lgqVar;
            return;
        }
        throw new NullPointerException("Null categories");
    }

    public final void b(String str) {
        if (str != null) {
            this.l = str;
            return;
        }
        throw new NullPointerException("Null categoryTokens");
    }

    public final void c(String str) {
        if (str != null) {
            this.e = str;
            return;
        }
        throw new NullPointerException("Null className");
    }

    public final void d(double d) {
        this.n = d;
        this.o = (byte) (this.o | 4);
    }

    public final void e(long j) {
        this.a = j;
        this.o = (byte) (this.o | 1);
    }

    public final void f(String str) {
        if (str != null) {
            this.m = str;
            return;
        }
        throw new NullPointerException("Null keywordTokens");
    }

    public final void g(lgq lgqVar) {
        if (lgqVar != null) {
            this.g = lgqVar;
            return;
        }
        throw new NullPointerException("Null keywords");
    }

    public final void h(String str) {
        if (str != null) {
            this.c = str;
            return;
        }
        throw new NullPointerException("Null packageName");
    }

    public final void i(String str) {
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null title");
    }

    public final void j(lgq lgqVar) {
        if (lgqVar != null) {
            this.h = lgqVar;
            return;
        }
        throw new NullPointerException("Null titleBreakpointInfo");
    }

    public final void k(String str) {
        if (str != null) {
            this.k = str;
            return;
        }
        throw new NullPointerException("Null titleTokens");
    }

    public final void l(int i) {
        this.d = i;
        this.o = (byte) (this.o | 2);
    }
}
