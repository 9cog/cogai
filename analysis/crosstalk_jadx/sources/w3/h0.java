package w3;

import java.util.ArrayDeque;
import java.util.Queue;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f15855a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private Queue f15856b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f15857c;

    public final void a(g0 g0Var) {
        synchronized (this.f15855a) {
            if (this.f15856b == null) {
                this.f15856b = new ArrayDeque();
            }
            this.f15856b.add(g0Var);
        }
    }

    public final void b(l lVar) {
        g0 g0Var;
        synchronized (this.f15855a) {
            if (this.f15856b != null && !this.f15857c) {
                this.f15857c = true;
                while (true) {
                    synchronized (this.f15855a) {
                        g0Var = (g0) this.f15856b.poll();
                        if (g0Var == null) {
                            this.f15857c = false;
                            return;
                        }
                    }
                    g0Var.c(lVar);
                }
            }
        }
    }
}
