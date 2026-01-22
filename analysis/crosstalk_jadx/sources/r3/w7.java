package r3;
/* loaded from: classes.dex */
public final class w7 {

    /* renamed from: a  reason: collision with root package name */
    private Long f14911a;

    /* renamed from: b  reason: collision with root package name */
    private x7 f14912b;

    /* renamed from: c  reason: collision with root package name */
    private r7 f14913c;

    /* renamed from: d  reason: collision with root package name */
    private Integer f14914d;

    /* renamed from: e  reason: collision with root package name */
    private Integer f14915e;

    /* renamed from: f  reason: collision with root package name */
    private Integer f14916f;

    /* renamed from: g  reason: collision with root package name */
    private Integer f14917g;

    public final w7 b(Long l10) {
        this.f14911a = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final w7 c(Integer num) {
        this.f14914d = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final w7 d(r7 r7Var) {
        this.f14913c = r7Var;
        return this;
    }

    public final w7 e(Integer num) {
        this.f14916f = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final w7 f(x7 x7Var) {
        this.f14912b = x7Var;
        return this;
    }

    public final w7 g(Integer num) {
        this.f14915e = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final w7 h(Integer num) {
        this.f14917g = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final z7 j() {
        return new z7(this, null);
    }
}
