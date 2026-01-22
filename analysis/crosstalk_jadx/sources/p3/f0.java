package p3;
/* loaded from: classes.dex */
final class f0 extends j0 {

    /* renamed from: a  reason: collision with root package name */
    private String f12531a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f12532b;

    /* renamed from: c  reason: collision with root package name */
    private int f12533c;

    /* renamed from: d  reason: collision with root package name */
    private byte f12534d;

    @Override // p3.j0
    public final j0 a(boolean z9) {
        this.f12532b = true;
        this.f12534d = (byte) (1 | this.f12534d);
        return this;
    }

    @Override // p3.j0
    public final j0 b(int i10) {
        this.f12533c = 1;
        this.f12534d = (byte) (this.f12534d | 2);
        return this;
    }

    @Override // p3.j0
    public final k0 c() {
        String str;
        if (this.f12534d != 3 || (str = this.f12531a) == null) {
            StringBuilder sb = new StringBuilder();
            if (this.f12531a == null) {
                sb.append(" libraryName");
            }
            if ((this.f12534d & 1) == 0) {
                sb.append(" enableFirelog");
            }
            if ((this.f12534d & 2) == 0) {
                sb.append(" firelogEventType");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new h0(str, this.f12532b, this.f12533c, null);
    }

    public final j0 d(String str) {
        this.f12531a = "common";
        return this;
    }
}
