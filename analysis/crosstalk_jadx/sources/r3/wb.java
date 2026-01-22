package r3;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class wb {

    /* renamed from: k  reason: collision with root package name */
    private static mc f14918k;

    /* renamed from: l  reason: collision with root package name */
    private static final oc f14919l = oc.c("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* renamed from: a  reason: collision with root package name */
    private final String f14920a;

    /* renamed from: b  reason: collision with root package name */
    private final String f14921b;

    /* renamed from: c  reason: collision with root package name */
    private final pb f14922c;

    /* renamed from: d  reason: collision with root package name */
    private final x5.n f14923d;

    /* renamed from: e  reason: collision with root package name */
    private final w3.l f14924e;

    /* renamed from: f  reason: collision with root package name */
    private final w3.l f14925f;

    /* renamed from: g  reason: collision with root package name */
    private final String f14926g;

    /* renamed from: h  reason: collision with root package name */
    private final int f14927h;

    /* renamed from: i  reason: collision with root package name */
    private final Map f14928i = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    private final Map f14929j = new HashMap();

    public wb(Context context, final x5.n nVar, pb pbVar, String str) {
        this.f14920a = context.getPackageName();
        this.f14921b = x5.c.a(context);
        this.f14923d = nVar;
        this.f14922c = pbVar;
        jc.a();
        this.f14926g = str;
        this.f14924e = x5.g.a().b(new Callable() { // from class: r3.tb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return wb.this.a();
            }
        });
        x5.g a10 = x5.g.a();
        nVar.getClass();
        this.f14925f = a10.b(new Callable() { // from class: r3.ub
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x5.n.this.a();
            }
        });
        oc ocVar = f14919l;
        this.f14927h = ocVar.containsKey(str) ? DynamiteModule.b(context, (String) ocVar.get(str)) : -1;
    }

    private static synchronized mc d() {
        synchronized (wb.class) {
            mc mcVar = f14918k;
            if (mcVar != null) {
                return mcVar;
            }
            androidx.core.os.j a10 = androidx.core.os.f.a(Resources.getSystem().getConfiguration());
            mb mbVar = new mb();
            for (int i10 = 0; i10 < a10.g(); i10++) {
                mbVar.c(x5.c.b(a10.d(i10)));
            }
            mc d10 = mbVar.d();
            f14918k = d10;
            return d10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String a() {
        return b3.o.a().b(this.f14926g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(ob obVar, e8 e8Var, String str) {
        obVar.b(e8Var);
        String a10 = obVar.a();
        ja jaVar = new ja();
        jaVar.b(this.f14920a);
        jaVar.c(this.f14921b);
        jaVar.h(d());
        jaVar.g(Boolean.TRUE);
        jaVar.l(a10);
        jaVar.j(str);
        jaVar.i(this.f14925f.m() ? (String) this.f14925f.j() : this.f14923d.a());
        jaVar.d(10);
        jaVar.k(Integer.valueOf(this.f14927h));
        obVar.c(jaVar);
        this.f14922c.a(obVar);
    }

    public final void c(gc gcVar, final e8 e8Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f14928i.get(e8Var) != null && elapsedRealtime - ((Long) this.f14928i.get(e8Var)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.f14928i.put(e8Var, Long.valueOf(elapsedRealtime));
        int i10 = gcVar.f14355a;
        int i11 = gcVar.f14356b;
        int i12 = gcVar.f14357c;
        int i13 = gcVar.f14358d;
        int i14 = gcVar.f14359e;
        long j10 = gcVar.f14360f;
        int i15 = gcVar.f14361g;
        w7 w7Var = new w7();
        w7Var.d(i10 != -1 ? i10 != 35 ? i10 != 842094169 ? i10 != 16 ? i10 != 17 ? r7.UNKNOWN_FORMAT : r7.NV21 : r7.NV16 : r7.YV12 : r7.YUV_420_888 : r7.BITMAP);
        w7Var.f(i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? x7.ANDROID_MEDIA_IMAGE : x7.FILEPATH : x7.BYTEBUFFER : x7.BYTEARRAY : x7.BITMAP);
        w7Var.c(Integer.valueOf(i12));
        w7Var.e(Integer.valueOf(i13));
        w7Var.g(Integer.valueOf(i14));
        w7Var.b(Long.valueOf(j10));
        w7Var.h(Integer.valueOf(i15));
        z7 j11 = w7Var.j();
        f8 f8Var = new f8();
        f8Var.d(j11);
        final ob e10 = xb.e(f8Var);
        final String b10 = this.f14924e.m() ? (String) this.f14924e.j() : b3.o.a().b(this.f14926g);
        x5.g.d().execute(new Runnable() { // from class: r3.vb
            @Override // java.lang.Runnable
            public final void run() {
                wb.this.b(e10, e8Var, b10);
            }
        });
    }
}
