package k2;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
/* loaded from: classes.dex */
public class t implements s {

    /* renamed from: e  reason: collision with root package name */
    private static volatile u f11166e;

    /* renamed from: a  reason: collision with root package name */
    private final u2.a f11167a;

    /* renamed from: b  reason: collision with root package name */
    private final u2.a f11168b;

    /* renamed from: c  reason: collision with root package name */
    private final q2.e f11169c;

    /* renamed from: d  reason: collision with root package name */
    private final r2.r f11170d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(u2.a aVar, u2.a aVar2, q2.e eVar, r2.r rVar, r2.v vVar) {
        this.f11167a = aVar;
        this.f11168b = aVar2;
        this.f11169c = eVar;
        this.f11170d = rVar;
        vVar.c();
    }

    private i b(n nVar) {
        return i.a().i(this.f11167a.a()).k(this.f11168b.a()).j(nVar.g()).h(new h(nVar.b(), nVar.d())).g(nVar.c().a()).d();
    }

    public static t c() {
        u uVar = f11166e;
        if (uVar != null) {
            return uVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<i2.b> d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(i2.b.b("proto"));
    }

    public static void f(Context context) {
        if (f11166e == null) {
            synchronized (t.class) {
                if (f11166e == null) {
                    f11166e = e.c().a(context).build();
                }
            }
        }
    }

    @Override // k2.s
    public void a(n nVar, i2.h hVar) {
        this.f11169c.a(nVar.f().f(nVar.c().c()), b(nVar), hVar);
    }

    public r2.r e() {
        return this.f11170d;
    }

    public i2.g g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
