package defpackage;
/* compiled from: PG */
/* renamed from: oyw  reason: default package */
/* loaded from: classes.dex */
public final class oyw implements ozi {
    private final oyl a;
    private final oyj b;
    private ozd c;
    private int d;
    private boolean e;
    private long f;

    public oyw(oyl oylVar) {
        int i;
        this.a = oylVar;
        oyj oyjVar = ((ozc) oylVar).b;
        this.b = oyjVar;
        ozd ozdVar = oyjVar.a;
        this.c = ozdVar;
        if (ozdVar != null) {
            i = ozdVar.b;
        } else {
            i = -1;
        }
        this.d = i;
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return this.a.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
        if (r8 == r9.b) goto L12;
     */
    @Override // defpackage.ozi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(oyj oyjVar, long j) {
        ozd ozdVar;
        if (!this.e) {
            ozd ozdVar2 = this.c;
            if (ozdVar2 != null) {
                ozd ozdVar3 = this.b.a;
                if (ozdVar2 == ozdVar3) {
                    int i = this.d;
                    ogo.b(ozdVar3);
                }
                throw new IllegalStateException("Peek source is invalid because upstream source was used");
            }
            if (!this.a.A(this.f + 1)) {
                return -1L;
            }
            if (this.c == null && (ozdVar = this.b.a) != null) {
                this.c = ozdVar;
                this.d = ozdVar.b;
            }
            long j2 = this.b.b - this.f;
            oyj oyjVar2 = this.b;
            long min = Math.min(8192L, j2);
            oyjVar2.D(oyjVar, this.f, min);
            this.f += min;
            return min;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.e = true;
    }
}
