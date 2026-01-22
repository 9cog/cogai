package o3;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.c;
import com.google.android.gms.location.LocationRequest;
import java.util.Objects;
/* loaded from: classes.dex */
public final class e0 extends b3.h {
    private final l0.g I;
    private final l0.g J;
    private final l0.g K;
    private final l0.g L;

    public e0(Context context, Looper looper, b3.e eVar, a3.c cVar, a3.h hVar) {
        super(context, looper, 23, eVar, cVar, hVar);
        this.I = new l0.g();
        this.J = new l0.g();
        this.K = new l0.g();
        this.L = new l0.g();
    }

    private final boolean j0(y2.c cVar) {
        y2.c cVar2;
        y2.c[] m10 = m();
        if (m10 != null) {
            int i10 = 0;
            while (true) {
                if (i10 >= m10.length) {
                    cVar2 = null;
                    break;
                }
                cVar2 = m10[i10];
                if (cVar.b().equals(cVar2.b())) {
                    break;
                }
                i10++;
            }
            if (cVar2 != null && cVar2.c() >= cVar.c()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b3.c
    public final String D() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // b3.c
    protected final String E() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // b3.c
    public final void L(int i10) {
        super.L(i10);
        synchronized (this.I) {
            this.I.clear();
        }
        synchronized (this.J) {
            this.J.clear();
        }
        synchronized (this.K) {
            this.K.clear();
        }
    }

    @Override // b3.c
    public final boolean Q() {
        return true;
    }

    @Override // b3.c, z2.a.f
    public final int k() {
        return 11717000;
    }

    public final void k0(t3.d dVar, w3.m mVar) {
        if (j0(t3.v.f15525j)) {
            ((g1) C()).M0(dVar, g0.c(new x(mVar)));
        } else if (j0(t3.v.f15521f)) {
            ((g1) C()).C(dVar, new x(mVar));
        } else {
            mVar.c(((g1) C()).p1());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d A[Catch: all -> 0x0075, TryCatch #0 {, blocks: (B:4:0x001a, B:8:0x0028, B:11:0x003d, B:13:0x0073, B:12:0x0054, B:9:0x002e), top: B:18:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0054 A[Catch: all -> 0x0075, TryCatch #0 {, blocks: (B:4:0x001a, B:8:0x0028, B:11:0x003d, B:13:0x0073, B:12:0x0054, B:9:0x002e), top: B:18:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(z zVar, LocationRequest locationRequest, w3.m mVar) {
        d0 d0Var;
        com.google.android.gms.common.api.internal.c zza = zVar.zza();
        c.a b10 = zza.b();
        Objects.requireNonNull(b10);
        boolean j02 = j0(t3.v.f15525j);
        synchronized (this.J) {
            d0 d0Var2 = (d0) this.J.get(b10);
            if (d0Var2 != null && !j02) {
                d0Var2.l(zza);
                d0Var = d0Var2;
                d0Var2 = null;
                if (j02) {
                    ((g1) C()).V(new k0(1, i0.b(null, locationRequest), null, d0Var, null, new u(mVar, d0Var), b10.a()));
                } else {
                    ((g1) C()).W0(g0.b(d0Var2, d0Var, b10.a()), locationRequest, new w(null, mVar));
                }
            }
            d0 d0Var3 = new d0(zVar);
            this.J.put(b10, d0Var3);
            d0Var = d0Var3;
            if (j02) {
            }
        }
    }

    public final void m0(c.a aVar, boolean z9, w3.m mVar) {
        synchronized (this.J) {
            d0 d0Var = (d0) this.J.remove(aVar);
            if (d0Var == null) {
                mVar.c(Boolean.FALSE);
                return;
            }
            d0Var.G1();
            if (!z9) {
                mVar.c(Boolean.TRUE);
            } else if (j0(t3.v.f15525j)) {
                int identityHashCode = System.identityHashCode(d0Var);
                StringBuilder sb = new StringBuilder(String.valueOf(identityHashCode).length() + 18);
                sb.append("ILocationCallback@");
                sb.append(identityHashCode);
                ((g1) C()).o0(g0.b(null, d0Var, sb.toString()), new w(Boolean.TRUE, mVar));
            } else {
                ((g1) C()).V(new k0(2, null, null, d0Var, null, new y(Boolean.TRUE, mVar), null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b3.c
    public final /* synthetic */ IInterface r(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof g1 ? (g1) queryLocalInterface : new f1(iBinder);
    }

    @Override // b3.c
    public final y2.c[] u() {
        return t3.v.f15531p;
    }
}
