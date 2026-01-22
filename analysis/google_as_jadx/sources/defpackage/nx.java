package defpackage;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;
/* compiled from: PG */
/* renamed from: nx  reason: default package */
/* loaded from: classes.dex */
public final class nx {
    public final ocz a;
    public nq b;
    private final Runnable c;
    private OnBackInvokedCallback d;
    private OnBackInvokedDispatcher e;
    private boolean f;
    private boolean g;

    public nx() {
        this(null);
    }

    private final void f(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        OnBackInvokedCallback onBackInvokedCallback = this.d;
        if (onBackInvokedDispatcher != null && onBackInvokedCallback != null) {
            if (z) {
                if (!this.f) {
                    onBackInvokedDispatcher.registerOnBackInvokedCallback(0, onBackInvokedCallback);
                    this.f = true;
                }
            } else if (this.f) {
                onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void a(abc abcVar, nq nqVar) {
        ogo.e(abcVar, "owner");
        ogo.e(nqVar, "onBackPressedCallback");
        aaz J = abcVar.J();
        if (J.a == aay.DESTROYED) {
            return;
        }
        nqVar.e(new nu(this, J, nqVar));
        e();
        nqVar.d = new nw(this, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void b() {
        ?? r2;
        nq nqVar = this.b;
        if (nqVar == null) {
            ocz oczVar = this.a;
            ListIterator listIterator = oczVar.listIterator(oczVar.a);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((nq) r2).b) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            nqVar = r2;
        }
        this.b = null;
        if (nqVar != null) {
            nqVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void c() {
        ?? r2;
        nq nqVar = this.b;
        if (nqVar == null) {
            ocz oczVar = this.a;
            ListIterator listIterator = oczVar.listIterator(oczVar.a);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((nq) r2).b) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            nqVar = r2;
        }
        this.b = null;
        if (nqVar != null) {
            nqVar.b();
            return;
        }
        Runnable runnable = this.c;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void d(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        ogo.e(onBackInvokedDispatcher, "invoker");
        this.e = onBackInvokedDispatcher;
        f(this.g);
    }

    public final void e() {
        boolean z = this.g;
        ocz oczVar = this.a;
        boolean z2 = false;
        if (!oczVar.isEmpty()) {
            Iterator<E> it = oczVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((nq) it.next()).b) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 != z) {
            f(z2);
        }
    }

    public nx(Runnable runnable) {
        this.c = runnable;
        this.a = new ocz();
        this.d = new nt(new nr(this, 1), new nr(this, 0), new ns(this, 1), new ns(this, 0));
    }
}
