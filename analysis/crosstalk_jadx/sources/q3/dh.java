package q3;
/* loaded from: classes.dex */
final class dh extends ih {

    /* renamed from: a  reason: collision with root package name */
    private String f12961a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f12962b;

    /* renamed from: c  reason: collision with root package name */
    private int f12963c;

    /* renamed from: d  reason: collision with root package name */
    private byte f12964d;

    @Override // q3.ih
    public final ih a(boolean z9) {
        this.f12962b = true;
        this.f12964d = (byte) (1 | this.f12964d);
        return this;
    }

    @Override // q3.ih
    public final ih b(int i10) {
        this.f12963c = 1;
        this.f12964d = (byte) (this.f12964d | 2);
        return this;
    }

    @Override // q3.ih
    public final jh c() {
        String str;
        if (this.f12964d != 3 || (str = this.f12961a) == null) {
            StringBuilder sb = new StringBuilder();
            if (this.f12961a == null) {
                sb.append(" libraryName");
            }
            if ((this.f12964d & 1) == 0) {
                sb.append(" enableFirelog");
            }
            if ((this.f12964d & 2) == 0) {
                sb.append(" firelogEventType");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new fh(str, this.f12962b, this.f12963c, null);
    }

    public final ih d(String str) {
        this.f12961a = str;
        return this;
    }
}
