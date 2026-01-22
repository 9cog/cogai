package defpackage;
/* compiled from: PG */
/* renamed from: imo  reason: default package */
/* loaded from: classes.dex */
public final class imo {
    public boolean a;
    public String b;
    public byte c;
    private lgl d;
    private lgq e;
    private lgl f;
    private lgq g;
    private int h;
    private boolean i;
    private boolean j;

    public final imt a() {
        lgl lglVar = this.d;
        if (lglVar != null) {
            this.e = lglVar.f();
        } else if (this.e == null) {
            int i = lgq.d;
            this.e = lmc.a;
        }
        lgl lglVar2 = this.f;
        if (lglVar2 != null) {
            this.g = lglVar2.f();
        } else if (this.g == null) {
            int i2 = lgq.d;
            this.g = lmc.a;
        }
        if (this.c != Byte.MAX_VALUE) {
            StringBuilder sb = new StringBuilder();
            if ((this.c & 1) == 0) {
                sb.append(" minWidth");
            }
            if ((this.c & 2) == 0) {
                sb.append(" maxWidth");
            }
            if ((this.c & 4) == 0) {
                sb.append(" showColumnNames");
            }
            if ((this.c & 8) == 0) {
                sb.append(" useEllipsis");
            }
            if ((this.c & 16) == 0) {
                sb.append(" isMultiline");
            }
            if ((this.c & 32) == 0) {
                sb.append(" headerBorder");
            }
            if ((this.c & 64) == 0) {
                sb.append(" hideEmptyColumns");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new ikv(this.e, this.g, this.h, this.a, this.b, this.i, this.j);
    }

    public final void b(imq imqVar) {
        if (this.d == null) {
            int i = lgq.d;
            this.d = new lgl();
        }
        this.d.h(imqVar);
    }

    public final void c(Object... objArr) {
        if (this.f == null) {
            int i = lgq.d;
            this.f = new lgl();
        }
        this.f.h(hie.P(objArr));
    }

    public final void d(boolean z) {
        this.j = z;
        this.c = (byte) (this.c | 64);
    }

    public final void e(boolean z) {
        this.i = z;
        this.c = (byte) (this.c | 16);
    }

    public final void f(int i) {
        this.h = i;
        this.c = (byte) (this.c | 2);
    }
}
