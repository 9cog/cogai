package q3;
/* loaded from: classes.dex */
public final class pc {

    /* renamed from: a  reason: collision with root package name */
    private Long f13466a;

    /* renamed from: b  reason: collision with root package name */
    private dd f13467b;

    /* renamed from: c  reason: collision with root package name */
    private Boolean f13468c;

    /* renamed from: d  reason: collision with root package name */
    private Boolean f13469d;

    /* renamed from: e  reason: collision with root package name */
    private Boolean f13470e;

    public final pc a(Boolean bool) {
        this.f13469d = bool;
        return this;
    }

    public final pc b(Boolean bool) {
        this.f13470e = bool;
        return this;
    }

    public final pc c(Long l10) {
        this.f13466a = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final pc d(dd ddVar) {
        this.f13467b = ddVar;
        return this;
    }

    public final pc e(Boolean bool) {
        this.f13468c = bool;
        return this;
    }

    public final rc f() {
        return new rc(this, null);
    }
}
