package f2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class k implements f7.m {

    /* renamed from: f  reason: collision with root package name */
    private static k f8782f;

    /* renamed from: e  reason: collision with root package name */
    private final List<p> f8783e = new CopyOnWriteArrayList();

    private k() {
    }

    public static synchronized k b() {
        k kVar;
        synchronized (k.class) {
            if (f8782f == null) {
                f8782f = new k();
            }
            kVar = f8782f;
        }
        return kVar;
    }

    private boolean d(Context context) {
        try {
            return y2.d.m().g(context) == 0;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    public p a(Context context, boolean z9, t tVar) {
        if (!z9 && d(context)) {
            return new j(context, tVar);
        }
        return new q(context, tVar);
    }

    public void c(Context context, boolean z9, c0 c0Var, e2.a aVar) {
        a(context, z9, null).d(c0Var, aVar);
    }

    public void e(Context context, u uVar) {
        if (context == null) {
            uVar.a(e2.b.locationServicesDisabled);
        }
        a(context, false, null).c(uVar);
    }

    public void f(p pVar, Activity activity, c0 c0Var, e2.a aVar) {
        this.f8783e.add(pVar);
        pVar.a(activity, c0Var, aVar);
    }

    public void g(p pVar) {
        this.f8783e.remove(pVar);
        pVar.e();
    }

    @Override // f7.m
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        for (p pVar : this.f8783e) {
            if (pVar.b(i10, i11)) {
                return true;
            }
        }
        return false;
    }
}
