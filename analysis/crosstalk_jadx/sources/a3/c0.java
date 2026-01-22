package a3;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import b3.n0;
import java.util.Set;
import z2.a;
import z2.f;
/* loaded from: classes.dex */
public final class c0 extends v3.d implements f.a, f.b {

    /* renamed from: m  reason: collision with root package name */
    private static final a.AbstractC0231a f45m = u3.e.f15658c;

    /* renamed from: f  reason: collision with root package name */
    private final Context f46f;

    /* renamed from: g  reason: collision with root package name */
    private final Handler f47g;

    /* renamed from: h  reason: collision with root package name */
    private final a.AbstractC0231a f48h;

    /* renamed from: i  reason: collision with root package name */
    private final Set f49i;

    /* renamed from: j  reason: collision with root package name */
    private final b3.e f50j;

    /* renamed from: k  reason: collision with root package name */
    private u3.f f51k;

    /* renamed from: l  reason: collision with root package name */
    private b0 f52l;

    public c0(Context context, Handler handler, b3.e eVar) {
        a.AbstractC0231a abstractC0231a = f45m;
        this.f46f = context;
        this.f47g = handler;
        this.f50j = (b3.e) b3.r.l(eVar, "ClientSettings must not be null");
        this.f49i = eVar.e();
        this.f48h = abstractC0231a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void I1(c0 c0Var, v3.l lVar) {
        y2.a b10 = lVar.b();
        if (b10.f()) {
            n0 n0Var = (n0) b3.r.k(lVar.c());
            b10 = n0Var.b();
            if (b10.f()) {
                c0Var.f52l.a(n0Var.c(), c0Var.f49i);
                c0Var.f51k.e();
            }
            String valueOf = String.valueOf(b10);
            Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
        }
        c0Var.f52l.d(b10);
        c0Var.f51k.e();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [u3.f, z2.a$f] */
    public final void J1(b0 b0Var) {
        u3.f fVar = this.f51k;
        if (fVar != null) {
            fVar.e();
        }
        this.f50j.i(Integer.valueOf(System.identityHashCode(this)));
        a.AbstractC0231a abstractC0231a = this.f48h;
        Context context = this.f46f;
        Handler handler = this.f47g;
        b3.e eVar = this.f50j;
        this.f51k = abstractC0231a.b(context, handler.getLooper(), eVar, eVar.f(), this, this);
        this.f52l = b0Var;
        Set set = this.f49i;
        if (set == null || set.isEmpty()) {
            this.f47g.post(new z(this));
        } else {
            this.f51k.p();
        }
    }

    public final void K1() {
        u3.f fVar = this.f51k;
        if (fVar != null) {
            fVar.e();
        }
    }

    @Override // a3.h
    public final void g(y2.a aVar) {
        this.f52l.d(aVar);
    }

    @Override // a3.c
    public final void j(int i10) {
        this.f52l.c(i10);
    }

    @Override // a3.c
    public final void l(Bundle bundle) {
        this.f51k.f(this);
    }

    @Override // v3.f
    public final void p(v3.l lVar) {
        this.f47g.post(new a0(this, lVar));
    }
}
