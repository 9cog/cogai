package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: bny  reason: default package */
/* loaded from: classes.dex */
public final class bny {
    public String a;
    public bnz b;
    public boq c;
    public Optional d;
    public Optional e;
    private gax f;
    private int g;
    private long h;
    private Optional i;
    private Optional j;
    private Optional k;
    private byte l;

    public bny() {
        throw null;
    }

    public final boa a() {
        if (this.l == 7 && this.a != null && this.b != null && this.c != null && this.f != null) {
            return new boa(this.a, this.b, this.c, this.f, this.g, this.h, this.i, this.d, this.e, this.j, this.k);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" id");
        }
        if (this.b == null) {
            sb.append(" entity");
        }
        if ((this.l & 1) == 0) {
            sb.append(" templateIdx");
        }
        if (this.c == null) {
            sb.append(" source");
        }
        if (this.f == null) {
            sb.append(" candidateProviderType");
        }
        if ((this.l & 2) == 0) {
            sb.append(" count");
        }
        if ((this.l & 4) == 0) {
            sb.append(" latestTimestamp");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(gax gaxVar) {
        if (gaxVar != null) {
            this.f = gaxVar;
            return;
        }
        throw new NullPointerException("Null candidateProviderType");
    }

    public final void c(int i) {
        this.g = i;
        this.l = (byte) (this.l | 2);
    }

    public final void d(long j) {
        this.h = j;
        this.l = (byte) (this.l | 4);
    }

    public final void e() {
        this.l = (byte) (this.l | 1);
    }

    public bny(byte[] bArr) {
        this.i = Optional.empty();
        this.d = Optional.empty();
        this.e = Optional.empty();
        this.j = Optional.empty();
        this.k = Optional.empty();
    }
}
