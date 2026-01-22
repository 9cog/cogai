package androidx.camera.core.impl;

import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.m0;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import y.a;
/* loaded from: classes.dex */
public final class m0 implements a.InterfaceC0228a {

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f2351a = new StringBuilder();

    /* renamed from: b  reason: collision with root package name */
    private final Object f2352b;

    /* renamed from: c  reason: collision with root package name */
    private int f2353c;

    /* renamed from: d  reason: collision with root package name */
    private final y.a f2354d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<x.i, a> f2355e;

    /* renamed from: f  reason: collision with root package name */
    private int f2356f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private h0.a f2357a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f2358b;

        /* renamed from: c  reason: collision with root package name */
        private final b f2359c;

        /* renamed from: d  reason: collision with root package name */
        private final c f2360d;

        a(h0.a aVar, Executor executor, b bVar, c cVar) {
            this.f2357a = aVar;
            this.f2358b = executor;
            this.f2359c = bVar;
            this.f2360d = cVar;
        }

        h0.a a() {
            return this.f2357a;
        }

        void b() {
            try {
                Executor executor = this.f2358b;
                final b bVar = this.f2359c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m0.b.this.a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                x.r0.d("CameraStateRegistry", "Unable to notify camera to configure.", e10);
            }
        }

        void c() {
            try {
                Executor executor = this.f2358b;
                final c cVar = this.f2360d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m0.c.this.a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                x.r0.d("CameraStateRegistry", "Unable to notify camera to open.", e10);
            }
        }

        h0.a d(h0.a aVar) {
            h0.a aVar2 = this.f2357a;
            this.f2357a = aVar;
            return aVar2;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    /* loaded from: classes.dex */
    public interface c {
        void a();
    }

    public m0(y.a aVar, int i10) {
        Object obj = new Object();
        this.f2352b = obj;
        this.f2355e = new HashMap();
        this.f2353c = i10;
        synchronized (obj) {
            this.f2354d = aVar;
            this.f2356f = this.f2353c;
        }
    }

    private a b(String str) {
        for (x.i iVar : this.f2355e.keySet()) {
            if (str.equals(((f0) iVar.a()).b())) {
                return this.f2355e.get(iVar);
            }
        }
        return null;
    }

    private static boolean d(h0.a aVar) {
        return aVar != null && aVar.i();
    }

    private void f() {
        if (x.r0.f("CameraStateRegistry")) {
            this.f2351a.setLength(0);
            this.f2351a.append("Recalculating open cameras:\n");
            this.f2351a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f2351a.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry<x.i, a> entry : this.f2355e.entrySet()) {
            if (x.r0.f("CameraStateRegistry")) {
                this.f2351a.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().a() != null ? entry.getValue().a().toString() : "UNKNOWN"));
            }
            if (d(entry.getValue().a())) {
                i10++;
            }
        }
        if (x.r0.f("CameraStateRegistry")) {
            this.f2351a.append("-------------------------------------------------------------------\n");
            this.f2351a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i10), Integer.valueOf(this.f2353c)));
            x.r0.a("CameraStateRegistry", this.f2351a.toString());
        }
        this.f2356f = Math.max(this.f2353c - i10, 0);
    }

    private h0.a j(x.i iVar) {
        a remove = this.f2355e.remove(iVar);
        if (remove != null) {
            f();
            return remove.a();
        }
        return null;
    }

    private h0.a k(x.i iVar, h0.a aVar) {
        h0.a d10 = ((a) w0.h.l(this.f2355e.get(iVar), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).d(aVar);
        h0.a aVar2 = h0.a.OPENING;
        if (aVar == aVar2) {
            w0.h.n(d(aVar) || d10 == aVar2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (d10 != aVar) {
            f();
        }
        return d10;
    }

    @Override // y.a.InterfaceC0228a
    public void a(int i10, int i11) {
        synchronized (this.f2352b) {
            boolean z9 = true;
            this.f2353c = i11 == 2 ? 2 : 1;
            boolean z10 = i10 != 2 && i11 == 2;
            if (i10 != 2 || i11 == 2) {
                z9 = false;
            }
            if (z10 || z9) {
                f();
            }
        }
    }

    public boolean c() {
        synchronized (this.f2352b) {
            for (Map.Entry<x.i, a> entry : this.f2355e.entrySet()) {
                if (entry.getValue().a() == h0.a.CLOSING) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(x.i iVar, h0.a aVar, boolean z9) {
        a aVar2;
        synchronized (this.f2352b) {
            int i10 = this.f2356f;
            if ((aVar == h0.a.RELEASED ? j(iVar) : k(iVar, aVar)) == aVar) {
                return;
            }
            HashMap hashMap = null;
            if (this.f2354d.a() == 2 && aVar == h0.a.CONFIGURED) {
                String c10 = this.f2354d.c(((f0) iVar.a()).b());
                if (c10 != null) {
                    aVar2 = b(c10);
                    if (i10 >= 1 && this.f2356f > 0) {
                        hashMap = new HashMap();
                        for (Map.Entry<x.i, a> entry : this.f2355e.entrySet()) {
                            if (entry.getValue().a() == h0.a.PENDING_OPEN) {
                                hashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                    } else if (aVar == h0.a.PENDING_OPEN && this.f2356f > 0) {
                        hashMap = new HashMap();
                        hashMap.put(iVar, this.f2355e.get(iVar));
                    }
                    if (hashMap != null && !z9) {
                        hashMap.remove(iVar);
                    }
                    if (hashMap != null) {
                        for (a aVar3 : hashMap.values()) {
                            aVar3.c();
                        }
                    }
                    if (aVar2 == null) {
                        aVar2.b();
                        return;
                    }
                    return;
                }
            }
            aVar2 = null;
            if (i10 >= 1) {
            }
            if (aVar == h0.a.PENDING_OPEN) {
                hashMap = new HashMap();
                hashMap.put(iVar, this.f2355e.get(iVar));
            }
            if (hashMap != null) {
                hashMap.remove(iVar);
            }
            if (hashMap != null) {
            }
            if (aVar2 == null) {
            }
        }
    }

    public void g(x.i iVar, Executor executor, b bVar, c cVar) {
        synchronized (this.f2352b) {
            boolean z9 = !this.f2355e.containsKey(iVar);
            w0.h.n(z9, "Camera is already registered: " + iVar);
            this.f2355e.put(iVar, new a(null, executor, bVar, cVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0071 A[Catch: all -> 0x009b, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x001d, B:7:0x0052, B:9:0x0056, B:14:0x0069, B:16:0x0071, B:20:0x0080, B:22:0x0096, B:23:0x0099, B:13:0x0063), top: B:28:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096 A[Catch: all -> 0x009b, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x001d, B:7:0x0052, B:9:0x0056, B:14:0x0069, B:16:0x0071, B:20:0x0080, B:22:0x0096, B:23:0x0099, B:13:0x0063), top: B:28:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean h(x.i iVar) {
        boolean z9;
        synchronized (this.f2352b) {
            a aVar = (a) w0.h.l(this.f2355e.get(iVar), "Camera must first be registered with registerCamera()");
            if (x.r0.f("CameraStateRegistry")) {
                this.f2351a.setLength(0);
                this.f2351a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", iVar, Integer.valueOf(this.f2356f), Boolean.valueOf(d(aVar.a())), aVar.a()));
            }
            if (this.f2356f <= 0 && !d(aVar.a())) {
                z9 = false;
                if (x.r0.f("CameraStateRegistry")) {
                    StringBuilder sb = this.f2351a;
                    Locale locale = Locale.US;
                    Object[] objArr = new Object[1];
                    objArr[0] = z9 ? "SUCCESS" : "FAIL";
                    sb.append(String.format(locale, " --> %s", objArr));
                    x.r0.a("CameraStateRegistry", this.f2351a.toString());
                }
                if (z9) {
                    f();
                }
            }
            aVar.d(h0.a.OPENING);
            z9 = true;
            if (x.r0.f("CameraStateRegistry")) {
            }
            if (z9) {
            }
        }
        return z9;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0059 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean i(String str, String str2) {
        boolean z9;
        boolean z10;
        synchronized (this.f2352b) {
            boolean z11 = true;
            if (this.f2354d.a() != 2) {
                return true;
            }
            h0.a aVar = null;
            h0.a a10 = b(str) != null ? b(str).a() : null;
            if (str2 != null && b(str2) != null) {
                aVar = b(str2).a();
            }
            h0.a aVar2 = h0.a.OPEN;
            if (!aVar2.equals(a10) && !h0.a.CONFIGURED.equals(a10)) {
                z9 = false;
                if (!aVar2.equals(aVar) && !h0.a.CONFIGURED.equals(aVar)) {
                    z10 = false;
                    if (z9 || !z10) {
                        z11 = false;
                    }
                    return z11;
                }
                z10 = true;
                if (z9) {
                }
                z11 = false;
                return z11;
            }
            z9 = true;
            if (!aVar2.equals(aVar)) {
                z10 = false;
                if (z9) {
                }
                z11 = false;
                return z11;
            }
            z10 = true;
            if (z9) {
            }
            z11 = false;
            return z11;
        }
    }
}
