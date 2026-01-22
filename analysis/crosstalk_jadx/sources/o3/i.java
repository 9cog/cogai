package o3;

import android.content.Context;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.location.LocationRequest;
import z2.a;
import z2.e;
/* loaded from: classes.dex */
public final class i extends z2.e implements t3.b {

    /* renamed from: k  reason: collision with root package name */
    static final a.g f12294k;

    /* renamed from: l  reason: collision with root package name */
    public static final z2.a f12295l;

    /* renamed from: m  reason: collision with root package name */
    private static final Object f12296m;

    static {
        a.g gVar = new a.g();
        f12294k = gVar;
        f12295l = new z2.a("LocationServices.API", new f(), gVar);
        f12296m = new Object();
    }

    public i(Context context) {
        super(context, f12295l, a.d.f16769a, e.a.f16782c);
    }

    private final w3.l u(final LocationRequest locationRequest, com.google.android.gms.common.api.internal.c cVar) {
        final h hVar = new h(this, cVar, m.f12309a);
        return k(com.google.android.gms.common.api.internal.f.a().b(new a3.i() { // from class: o3.j
            @Override // a3.i
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                z2.a aVar = i.f12295l;
                ((e0) obj).l0(h.this, locationRequest, (w3.m) obj2);
            }
        }).f(hVar).g(cVar).e(2436).a());
    }

    @Override // t3.b
    public final w3.l<Void> c(t3.e eVar) {
        return l(com.google.android.gms.common.api.internal.d.c(eVar, t3.e.class.getSimpleName()), 2418).h(o.f12314e, k.f12300a);
    }

    @Override // t3.b
    public final w3.l<Void> e(LocationRequest locationRequest, t3.e eVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            b3.r.l(looper, "invalid null looper");
        }
        return u(locationRequest, com.google.android.gms.common.api.internal.d.a(eVar, looper, t3.e.class.getSimpleName()));
    }

    @Override // t3.b
    public final w3.l<Location> g() {
        return j(com.google.android.gms.common.api.internal.g.a().b(l.f12308a).e(2414).a());
    }

    @Override // z2.e
    protected final String m(Context context) {
        return null;
    }
}
