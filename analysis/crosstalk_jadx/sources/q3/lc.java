package q3;
/* loaded from: classes.dex */
public final class lc {

    /* renamed from: a  reason: collision with root package name */
    private final jc f13278a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f13279b;

    /* renamed from: c  reason: collision with root package name */
    private final Integer f13280c;

    /* renamed from: d  reason: collision with root package name */
    private final Boolean f13281d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ lc(ic icVar, kc kcVar) {
        jc jcVar;
        Integer num;
        jcVar = icVar.f13171a;
        this.f13278a = jcVar;
        num = icVar.f13172b;
        this.f13279b = num;
        this.f13280c = null;
        this.f13281d = null;
    }

    @r2(zza = 1)
    public final jc a() {
        return this.f13278a;
    }

    @r2(zza = 2)
    public final Integer b() {
        return this.f13279b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lc) {
            lc lcVar = (lc) obj;
            return b3.q.a(this.f13278a, lcVar.f13278a) && b3.q.a(this.f13279b, lcVar.f13279b) && b3.q.a(null, null) && b3.q.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return b3.q.b(this.f13278a, this.f13279b, null, null);
    }
}
