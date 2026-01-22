package defpackage;
/* compiled from: PG */
/* renamed from: hqb  reason: default package */
/* loaded from: classes.dex */
public final class hqb {
    public String a;
    public String b;
    public String c;
    public boolean d;
    public boolean e;
    public myy f;
    public boolean g;
    public mxu h;
    public int i;
    public mmy j;
    public String k;
    public hpw l;
    public hqn m;
    public mxy n;
    public myq o;
    public myt p;
    public myn q;
    public myx r;
    public mxv s;
    public String t;
    public String u;
    public String v;
    public boolean w;
    public boolean x;
    public int y;

    public final void a(mxu mxuVar) {
        if (mxuVar != null) {
            this.h = mxuVar;
            return;
        }
        throw new NullPointerException("Null applicationDomain");
    }

    public final void b(boolean z) {
        this.w = z;
        this.y |= 16384;
    }

    public final void c(boolean z) {
        this.e = z;
        this.y |= 128;
    }

    public final void d(boolean z) {
        this.x = z;
        this.y |= 32768;
    }

    public final void e(boolean z) {
        this.g = z;
        this.y |= 256;
    }

    public final void f(String str) {
        if (str != null) {
            this.t = str;
            return;
        }
        throw new NullPointerException("Null languageModel");
    }

    public final void g(boolean z) {
        this.d = z;
        this.y |= 64;
    }

    public final void h(String str) {
        if (str != null) {
            this.v = str;
            return;
        }
        throw new NullPointerException("Null personalizedResourcesDir");
    }

    public final void i() {
        this.y |= 65536;
    }
}
