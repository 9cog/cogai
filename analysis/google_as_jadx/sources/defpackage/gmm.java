package defpackage;

import j$.time.Duration;
import java.util.ArrayDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gmm  reason: default package */
/* loaded from: classes.dex */
public final class gmm {
    public static final Duration a = Duration.ofSeconds(1);
    public final egr b;
    public final mar c;
    private final nsa d;

    public gmm(egr egrVar, mar marVar) {
        this.b = egrVar;
        this.c = marVar;
        this.d = new nsa(new par((byte[]) null, (byte[]) null), marVar);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final void a(final Consumer consumer) {
        int size;
        kxo kxnVar;
        try {
            nsa nsaVar = this.d;
            lzb lzbVar = new lzb() { // from class: gml
                @Override // defpackage.lzb
                public final man a() {
                    final gmm gmmVar = gmm.this;
                    final Consumer consumer2 = consumer;
                    return gmmVar.c.d(new Runnable() { // from class: gmk
                        @Override // java.lang.Runnable
                        public final void run() {
                            consumer2.accept(gmm.this.b);
                        }
                    }, gmm.a.toMillis(), TimeUnit.MILLISECONDS);
                }
            };
            hgz.ah(true, "Permit size (%s) cannot be larger than max permits (%s)", 1, 1);
            hgz.ad(true, "Permit size must be > 0: %s", 1);
            ?? r5 = nsaVar.b;
            Object obj = nsaVar.a;
            synchronized (((par) obj).b) {
                size = ((ArrayDeque) ((par) obj).b).size();
            }
            if (size == 0 && ((par) obj).o(1)) {
                kxnVar = new kxl((par) obj);
            } else {
                kxnVar = new kxn((par) obj);
                synchronized (((par) obj).b) {
                    if (((ArrayDeque) ((par) obj).b).size() < 999) {
                        ((ArrayDeque) ((par) obj).b).add(kxnVar);
                        ((par) obj).m(Thread.currentThread());
                    } else {
                        ((par) obj).m(Thread.currentThread());
                        throw new RejectedExecutionException();
                    }
                }
            }
            lys.h(kxnVar.a(), new kxk(lzbVar), r5).c(kxnVar, lzj.a);
        } catch (RejectedExecutionException unused) {
        }
    }
}
