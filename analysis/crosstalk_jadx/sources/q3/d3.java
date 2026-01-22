package q3;
/* loaded from: classes.dex */
public final class d3 {

    /* renamed from: a  reason: collision with root package name */
    private g3 f12925a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f12926b;

    /* renamed from: c  reason: collision with root package name */
    private ec f12927c;

    public final d3 a(Integer num) {
        this.f12926b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final d3 b(ec ecVar) {
        this.f12927c = ecVar;
        return this;
    }

    public final d3 c(g3 g3Var) {
        this.f12925a = g3Var;
        return this;
    }

    public final i3 e() {
        return new i3(this, null);
    }
}
