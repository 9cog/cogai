package j$.util.stream;
/* loaded from: classes2.dex */
class H1 extends I1 {
    public final /* synthetic */ int c;
    private final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H1(R0 r0, Object obj, int i) {
        super(r0);
        this.c = i;
        this.d = obj;
    }

    @Override // j$.util.stream.I1
    final void a() {
        switch (this.c) {
            case 0:
                ((Q0) this.a).s(this.b, this.d);
                return;
            default:
                this.a.i((Object[]) this.d, this.b);
                return;
        }
    }

    @Override // j$.util.stream.I1
    final I1 b(int i, int i2) {
        switch (this.c) {
            case 0:
                return new H1(this, ((Q0) this.a).b(i), i2);
            default:
                return new H1(this, this.a.b(i), i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H1(H1 h1, R0 r0, int i) {
        super(h1, r0, i);
        this.c = 1;
        this.d = (Object[]) h1.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H1(H1 h1, Q0 q0, int i) {
        super(h1, q0, i);
        this.c = 0;
        this.d = h1.d;
    }
}
