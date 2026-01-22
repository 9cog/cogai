package q3;
/* loaded from: classes.dex */
public final class g3 {

    /* renamed from: a  reason: collision with root package name */
    private final dd f13067a;

    /* renamed from: c  reason: collision with root package name */
    private final Boolean f13069c;

    /* renamed from: e  reason: collision with root package name */
    private final bh f13071e;

    /* renamed from: f  reason: collision with root package name */
    private final k1 f13072f;

    /* renamed from: g  reason: collision with root package name */
    private final k1 f13073g;

    /* renamed from: b  reason: collision with root package name */
    private final Boolean f13068b = null;

    /* renamed from: d  reason: collision with root package name */
    private final lc f13070d = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ g3(e3 e3Var, f3 f3Var) {
        this.f13067a = e3.i(e3Var);
        this.f13069c = e3.k(e3Var);
        this.f13071e = e3.j(e3Var);
        this.f13072f = e3.a(e3Var);
        this.f13073g = e3.b(e3Var);
    }

    @r2(zza = 6)
    public final k1 a() {
        return this.f13072f;
    }

    @r2(zza = 7)
    public final k1 b() {
        return this.f13073g;
    }

    @r2(zza = 1)
    public final dd c() {
        return this.f13067a;
    }

    @r2(zza = 5)
    public final bh d() {
        return this.f13071e;
    }

    @r2(zza = 3)
    public final Boolean e() {
        return this.f13069c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g3) {
            g3 g3Var = (g3) obj;
            return b3.q.a(this.f13067a, g3Var.f13067a) && b3.q.a(null, null) && b3.q.a(this.f13069c, g3Var.f13069c) && b3.q.a(null, null) && b3.q.a(this.f13071e, g3Var.f13071e) && b3.q.a(this.f13072f, g3Var.f13072f) && b3.q.a(this.f13073g, g3Var.f13073g);
        }
        return false;
    }

    public final int hashCode() {
        return b3.q.b(this.f13067a, null, this.f13069c, null, this.f13071e, this.f13072f, this.f13073g);
    }
}
