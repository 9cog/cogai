package defpackage;
/* compiled from: PG */
/* renamed from: iof  reason: default package */
/* loaded from: classes.dex */
public final class iof {
    public inc a;
    public String b;
    private ily c;
    private long d;
    private int e;
    private int f;
    private long g;
    private int h;
    private byte i;

    public final iog a() {
        ily ilyVar;
        if (this.i == 31 && (ilyVar = this.c) != null) {
            inz inzVar = new inz(ilyVar, this.a, this.d, this.e, this.f, this.g, this.b, this.h);
            long j = inzVar.b;
            if (j >= 0) {
                long j2 = inzVar.e;
                if (j2 >= 0) {
                    return inzVar;
                }
                throw new IllegalArgumentException(a.as(j2, "Last access must be larger or equals than 0, value: "));
            }
            throw new IllegalArgumentException(a.as(j, "Reserved size must be larger or equals than 0, value: "));
        }
        StringBuilder sb = new StringBuilder();
        if (this.c == null) {
            sb.append(" name");
        }
        if ((this.i & 1) == 0) {
            sb.append(" reservedSize");
        }
        if ((this.i & 2) == 0) {
            sb.append(" gcPriority");
        }
        if ((this.i & 4) == 0) {
            sb.append(" reservationState");
        }
        if ((this.i & 8) == 0) {
            sb.append(" lastAccessMillis");
        }
        if ((this.i & 16) == 0) {
            sb.append(" validationFailureCount");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(int i) {
        this.e = i;
        this.i = (byte) (this.i | 2);
    }

    public final void c(long j) {
        this.g = j;
        this.i = (byte) (this.i | 8);
    }

    public final void d(ily ilyVar) {
        if (ilyVar != null) {
            this.c = ilyVar;
            return;
        }
        throw new NullPointerException("Null name");
    }

    public final void e(int i) {
        this.f = i;
        this.i = (byte) (this.i | 4);
    }

    public final void f(long j) {
        this.d = j;
        this.i = (byte) (this.i | 1);
    }

    public final void g(int i) {
        this.h = i;
        this.i = (byte) (this.i | 16);
    }
}
