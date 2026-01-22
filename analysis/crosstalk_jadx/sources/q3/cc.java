package q3;
/* loaded from: classes.dex */
public final class cc {

    /* renamed from: a  reason: collision with root package name */
    private Long f12899a;

    /* renamed from: b  reason: collision with root package name */
    private Long f12900b;

    /* renamed from: c  reason: collision with root package name */
    private Long f12901c;

    /* renamed from: d  reason: collision with root package name */
    private Long f12902d;

    /* renamed from: e  reason: collision with root package name */
    private Long f12903e;

    /* renamed from: f  reason: collision with root package name */
    private Long f12904f;

    public final cc a(Long l10) {
        this.f12901c = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final cc b(Long l10) {
        this.f12902d = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final cc c(Long l10) {
        this.f12899a = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final cc d(Long l10) {
        this.f12903e = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final cc e(Long l10) {
        this.f12900b = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final cc f(Long l10) {
        this.f12904f = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final ec g() {
        return new ec(this, null);
    }
}
