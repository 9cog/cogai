package q3;
/* loaded from: classes.dex */
public final class ic {

    /* renamed from: a  reason: collision with root package name */
    private jc f13171a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f13172b;

    public final ic a(jc jcVar) {
        this.f13171a = jcVar;
        return this;
    }

    public final ic b(Integer num) {
        this.f13172b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final lc d() {
        return new lc(this, null);
    }
}
