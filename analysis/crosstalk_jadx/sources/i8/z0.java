package i8;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class z0 implements l1 {

    /* renamed from: e  reason: collision with root package name */
    private final boolean f9797e;

    public z0(boolean z9) {
        this.f9797e = z9;
    }

    @Override // i8.l1
    public boolean a() {
        return this.f9797e;
    }

    @Override // i8.l1
    public b2 d() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(a() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
