package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
/* compiled from: PG */
/* renamed from: bae  reason: default package */
/* loaded from: classes.dex */
public final class bae {
    public static final Executor a = Executors.newCachedThreadPool();
    public volatile bab b;
    private final Set c;
    private final Set d;
    private final Handler e;

    public bae(Callable callable) {
        this(callable, false);
    }

    public final synchronized void a(Throwable th) {
        ArrayList arrayList = new ArrayList(this.d);
        if (arrayList.isEmpty()) {
            bfq.b("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((azx) arrayList.get(i)).a(th);
        }
    }

    public final synchronized void b(Object obj) {
        ArrayList arrayList = new ArrayList(this.c);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((azx) arrayList.get(i)).a(obj);
        }
    }

    public final void c(bab babVar) {
        if (this.b == null) {
            this.b = babVar;
            this.e.post(new Runnable() { // from class: bac
                @Override // java.lang.Runnable
                public final void run() {
                    bae baeVar = bae.this;
                    bab babVar2 = baeVar.b;
                    if (babVar2 == null) {
                        return;
                    }
                    Object obj = babVar2.a;
                    if (obj != null) {
                        baeVar.b(obj);
                    } else {
                        baeVar.a(babVar2.b);
                    }
                }
            });
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public final synchronized void d(azx azxVar) {
        Throwable th;
        bab babVar = this.b;
        if (babVar != null && (th = babVar.b) != null) {
            azxVar.a(th);
        }
        this.d.add(azxVar);
    }

    public final synchronized void e(azx azxVar) {
        Object obj;
        bab babVar = this.b;
        if (babVar != null && (obj = babVar.a) != null) {
            azxVar.a(obj);
        }
        this.c.add(azxVar);
    }

    public final synchronized void f(azx azxVar) {
        this.d.remove(azxVar);
    }

    public final synchronized void g(azx azxVar) {
        this.c.remove(azxVar);
    }

    public bae(Callable callable, boolean z) {
        this.c = new LinkedHashSet(1);
        this.d = new LinkedHashSet(1);
        this.e = new Handler(Looper.getMainLooper());
        this.b = null;
        if (z) {
            try {
                c((bab) callable.call());
                return;
            } catch (Throwable th) {
                c(new bab(th));
                return;
            }
        }
        a.execute(new bad(this, callable));
    }
}
