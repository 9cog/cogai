package f3;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.f;
import com.google.android.gms.common.api.internal.g;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import z2.a;
import z2.e;
/* loaded from: classes.dex */
public final class v extends z2.e implements e3.d {

    /* renamed from: k  reason: collision with root package name */
    private static final a.g f8828k;

    /* renamed from: l  reason: collision with root package name */
    private static final a.AbstractC0231a f8829l;

    /* renamed from: m  reason: collision with root package name */
    private static final z2.a f8830m;

    /* renamed from: n  reason: collision with root package name */
    public static final /* synthetic */ int f8831n = 0;

    static {
        a.g gVar = new a.g();
        f8828k = gVar;
        q qVar = new q();
        f8829l = qVar;
        f8830m = new z2.a("ModuleInstall.API", qVar, gVar);
    }

    public v(Context context) {
        super(context, f8830m, a.d.f16769a, e.a.f16782c);
    }

    static final a u(boolean z9, z2.g... gVarArr) {
        b3.r.l(gVarArr, "Requested APIs must not be null.");
        b3.r.b(gVarArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (z2.g gVar : gVarArr) {
            b3.r.l(gVar, "Requested API must not be null.");
        }
        return a.d(Arrays.asList(gVarArr), z9);
    }

    @Override // e3.d
    public final w3.l<e3.g> d(e3.f fVar) {
        final a b10 = a.b(fVar);
        final e3.a b11 = fVar.b();
        Executor c10 = fVar.c();
        if (b10.c().isEmpty()) {
            return w3.o.d(new e3.g(0));
        }
        if (b11 == null) {
            g.a a10 = com.google.android.gms.common.api.internal.g.a();
            a10.d(m3.k.f11684a);
            a10.c(true);
            a10.e(27304);
            a10.b(new a3.i() { // from class: f3.p
                @Override // a3.i
                public final void accept(Object obj, Object obj2) {
                    ((i) ((w) obj).C()).H1(new s(v.this, (w3.m) obj2), b10, null);
                }
            });
            return j(a10.a());
        }
        b3.r.k(b11);
        com.google.android.gms.common.api.internal.c p10 = c10 == null ? p(b11, e3.a.class.getSimpleName()) : com.google.android.gms.common.api.internal.d.b(b11, c10, e3.a.class.getSimpleName());
        final d dVar = new d(p10);
        final AtomicReference atomicReference = new AtomicReference();
        a3.i iVar = new a3.i() { // from class: f3.l
            @Override // a3.i
            public final void accept(Object obj, Object obj2) {
                ((i) ((w) obj).C()).H1(new t(v.this, atomicReference, (w3.m) obj2, b11), b10, dVar);
            }
        };
        a3.i iVar2 = new a3.i() { // from class: f3.m
            @Override // a3.i
            public final void accept(Object obj, Object obj2) {
                ((i) ((w) obj).C()).I1(new u(v.this, (w3.m) obj2), dVar);
            }
        };
        f.a a11 = com.google.android.gms.common.api.internal.f.a();
        a11.g(p10);
        a11.d(m3.k.f11684a);
        a11.c(true);
        a11.b(iVar);
        a11.f(iVar2);
        a11.e(27305);
        return k(a11.a()).n(new w3.k() { // from class: f3.n
            @Override // w3.k
            public final w3.l a(Object obj) {
                Void r22 = (Void) obj;
                int i10 = v.f8831n;
                AtomicReference atomicReference2 = atomicReference;
                return atomicReference2.get() != null ? w3.o.d((e3.g) atomicReference2.get()) : w3.o.c(new z2.b(Status.f6317l));
            }
        });
    }

    @Override // e3.d
    public final w3.l<e3.b> f(z2.g... gVarArr) {
        final a u9 = u(false, gVarArr);
        if (u9.c().isEmpty()) {
            return w3.o.d(new e3.b(true, 0));
        }
        g.a a10 = com.google.android.gms.common.api.internal.g.a();
        a10.d(m3.k.f11684a);
        a10.e(27301);
        a10.c(false);
        a10.b(new a3.i() { // from class: f3.o
            @Override // a3.i
            public final void accept(Object obj, Object obj2) {
                ((i) ((w) obj).C()).G1(new r(v.this, (w3.m) obj2), u9);
            }
        });
        return j(a10.a());
    }
}
