package x5;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
/* loaded from: classes.dex */
public class i {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f16353b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static i f16354c;

    /* renamed from: a  reason: collision with root package name */
    private c5.m f16355a;

    private i() {
    }

    public static i c() {
        i iVar;
        synchronized (f16353b) {
            b3.r.o(f16354c != null, "MlKitContext has not been initialized");
            iVar = (i) b3.r.k(f16354c);
        }
        return iVar;
    }

    public static i d(Context context) {
        i iVar;
        synchronized (f16353b) {
            b3.r.o(f16354c == null, "MlKitContext is already initialized");
            i iVar2 = new i();
            f16354c = iVar2;
            Context e10 = e(context);
            c5.m c10 = c5.m.e(w3.n.f15867a).b(c5.f.b(e10, MlKitComponentDiscoveryService.class).a()).a(c5.c.l(e10, Context.class, new Class[0])).a(c5.c.l(iVar2, i.class, new Class[0])).c();
            iVar2.f16355a = c10;
            c10.h(true);
            iVar = f16354c;
        }
        return iVar;
    }

    private static Context e(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public <T> T a(Class<T> cls) {
        b3.r.o(f16354c == this, "MlKitContext has been deleted");
        b3.r.k(this.f16355a);
        return (T) this.f16355a.a(cls);
    }

    public Context b() {
        return (Context) a(Context.class);
    }
}
