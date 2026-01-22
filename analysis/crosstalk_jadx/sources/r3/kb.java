package r3;
/* loaded from: classes.dex */
final class kb extends qb {

    /* renamed from: a  reason: collision with root package name */
    private String f14493a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f14494b;

    /* renamed from: c  reason: collision with root package name */
    private int f14495c;

    /* renamed from: d  reason: collision with root package name */
    private byte f14496d;

    @Override // r3.qb
    public final qb a(boolean z9) {
        this.f14494b = true;
        this.f14496d = (byte) (1 | this.f14496d);
        return this;
    }

    @Override // r3.qb
    public final qb b(int i10) {
        this.f14495c = 1;
        this.f14496d = (byte) (this.f14496d | 2);
        return this;
    }

    @Override // r3.qb
    public final rb c() {
        String str;
        if (this.f14496d != 3 || (str = this.f14493a) == null) {
            StringBuilder sb = new StringBuilder();
            if (this.f14493a == null) {
                sb.append(" libraryName");
            }
            if ((this.f14496d & 1) == 0) {
                sb.append(" enableFirelog");
            }
            if ((this.f14496d & 2) == 0) {
                sb.append(" firelogEventType");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new nb(str, this.f14494b, this.f14495c, null);
    }

    public final qb d(String str) {
        this.f14493a = "vision-common";
        return this;
    }
}
