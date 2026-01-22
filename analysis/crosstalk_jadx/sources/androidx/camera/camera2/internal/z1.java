package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class z1 {

    /* renamed from: a  reason: collision with root package name */
    final Executor f2180a;

    /* renamed from: b  reason: collision with root package name */
    final Object f2181b = new Object();

    /* renamed from: c  reason: collision with root package name */
    final Set<w2> f2182c = new LinkedHashSet();

    /* renamed from: d  reason: collision with root package name */
    final Set<w2> f2183d = new LinkedHashSet();

    /* renamed from: e  reason: collision with root package name */
    final Set<w2> f2184e = new LinkedHashSet();

    /* renamed from: f  reason: collision with root package name */
    private final CameraDevice.StateCallback f2185f = new a();

    /* loaded from: classes.dex */
    class a extends CameraDevice.StateCallback {
        a() {
        }

        private void b() {
            List<w2> g10;
            synchronized (z1.this.f2181b) {
                g10 = z1.this.g();
                z1.this.f2184e.clear();
                z1.this.f2182c.clear();
                z1.this.f2183d.clear();
            }
            for (w2 w2Var : g10) {
                w2Var.e();
            }
        }

        private void c() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (z1.this.f2181b) {
                linkedHashSet.addAll(z1.this.f2184e);
                linkedHashSet.addAll(z1.this.f2182c);
            }
            z1.this.f2180a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.y1
                @Override // java.lang.Runnable
                public final void run() {
                    z1.b(linkedHashSet);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            b();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            c();
            b();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            c();
            b();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z1(Executor executor) {
        this.f2180a = executor;
    }

    private void a(w2 w2Var) {
        w2 next;
        Iterator<w2> it = g().iterator();
        while (it.hasNext() && (next = it.next()) != w2Var) {
            next.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Set<w2> set) {
        for (w2 w2Var : set) {
            w2Var.c().p(w2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CameraDevice.StateCallback c() {
        return this.f2185f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<w2> d() {
        ArrayList arrayList;
        synchronized (this.f2181b) {
            arrayList = new ArrayList(this.f2182c);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<w2> e() {
        ArrayList arrayList;
        synchronized (this.f2181b) {
            arrayList = new ArrayList(this.f2183d);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<w2> f() {
        ArrayList arrayList;
        synchronized (this.f2181b) {
            arrayList = new ArrayList(this.f2184e);
        }
        return arrayList;
    }

    List<w2> g() {
        ArrayList arrayList;
        synchronized (this.f2181b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(f());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(w2 w2Var) {
        synchronized (this.f2181b) {
            this.f2182c.remove(w2Var);
            this.f2183d.remove(w2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(w2 w2Var) {
        synchronized (this.f2181b) {
            this.f2183d.add(w2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(w2 w2Var) {
        a(w2Var);
        synchronized (this.f2181b) {
            this.f2184e.remove(w2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(w2 w2Var) {
        synchronized (this.f2181b) {
            this.f2182c.add(w2Var);
            this.f2184e.remove(w2Var);
        }
        a(w2Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(w2 w2Var) {
        synchronized (this.f2181b) {
            this.f2184e.add(w2Var);
        }
    }
}
