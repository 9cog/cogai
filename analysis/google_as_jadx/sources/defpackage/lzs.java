package defpackage;

import j$.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lzs  reason: default package */
/* loaded from: classes.dex */
public final class lzs extends AtomicReference implements Executor, Runnable {
    lzt a;
    Executor b;
    Runnable c;
    Thread d;

    public lzs(Executor executor, lzt lztVar) {
        super(lzr.NOT_RUN);
        this.b = executor;
        this.a = lztVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        boolean z;
        if (get() == lzr.CANCELLED) {
            this.b = null;
            this.a = null;
            return;
        }
        this.d = Thread.currentThread();
        try {
            Object obj = ((lzt) Objects.requireNonNull(this.a)).a;
            if (((nqj) obj).a == this.d) {
                this.a = null;
                if (((nqj) obj).c == null) {
                    z = true;
                } else {
                    z = false;
                }
                hgz.am(z);
                ((nqj) obj).c = runnable;
                ((nqj) obj).b = (Executor) Objects.requireNonNull(this.b);
                this.b = null;
            } else {
                this.b = null;
                this.c = runnable;
                ((Executor) Objects.requireNonNull(this.b)).execute(this);
            }
        } finally {
            this.d = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r0;
        Thread currentThread = Thread.currentThread();
        if (currentThread != this.d) {
            this.c = null;
            ((Runnable) Objects.requireNonNull(this.c)).run();
            return;
        }
        nqj nqjVar = new nqj();
        nqjVar.a = currentThread;
        ((lzt) Objects.requireNonNull(this.a)).a = nqjVar;
        this.a = null;
        try {
            this.c = null;
            ((Runnable) Objects.requireNonNull(this.c)).run();
            while (true) {
                ?? r3 = nqjVar.c;
                if (r3 == 0 || (r0 = nqjVar.b) == 0) {
                    break;
                }
                nqjVar.c = null;
                nqjVar.b = null;
                r0.execute(r3);
            }
        } finally {
            nqjVar.a = null;
        }
    }
}
