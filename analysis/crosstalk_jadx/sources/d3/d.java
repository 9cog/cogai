package d3;

import a3.i;
import android.content.Context;
import b3.u;
import b3.w;
import b3.x;
import com.google.android.gms.common.api.internal.g;
import m3.f;
import w3.l;
import w3.m;
import z2.a;
import z2.e;
/* loaded from: classes.dex */
public final class d extends z2.e implements w {

    /* renamed from: k  reason: collision with root package name */
    private static final a.g f8337k;

    /* renamed from: l  reason: collision with root package name */
    private static final a.AbstractC0231a f8338l;

    /* renamed from: m  reason: collision with root package name */
    private static final z2.a f8339m;

    /* renamed from: n  reason: collision with root package name */
    public static final /* synthetic */ int f8340n = 0;

    static {
        a.g gVar = new a.g();
        f8337k = gVar;
        c cVar = new c();
        f8338l = cVar;
        f8339m = new z2.a("ClientTelemetry.API", cVar, gVar);
    }

    public d(Context context, x xVar) {
        super(context, f8339m, xVar, e.a.f16782c);
    }

    @Override // b3.w
    public final l<Void> a(final u uVar) {
        g.a a10 = g.a();
        a10.d(f.f11680a);
        a10.c(false);
        a10.b(new i() { // from class: d3.b
            @Override // a3.i
            public final void accept(Object obj, Object obj2) {
                int i10 = d.f8340n;
                ((a) ((e) obj).C()).G1(u.this);
                ((m) obj2).c(null);
            }
        });
        return i(a10.a());
    }
}
