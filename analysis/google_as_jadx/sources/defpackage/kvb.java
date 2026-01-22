package defpackage;

import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kvb  reason: default package */
/* loaded from: classes.dex */
public final class kvb extends lyo {
    private kvd a;
    private final int b;

    public kvb(kvd kvdVar, int i) {
        this.a = kvdVar;
        this.b = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lyo
    public final String a() {
        lzb lzbVar;
        kvd kvdVar = this.a;
        if (kvdVar == null || (lzbVar = kvdVar.a.a) == null) {
            return null;
        }
        String c = bfn.c(lzbVar, "callable=[", "]");
        kvc kvcVar = (kvc) this.a.c.get();
        if (kvcVar != null) {
            String obj = kvcVar.toString();
            return c + ", trial=[" + obj + "]";
        }
        return c;
    }

    @Override // defpackage.lyo
    protected final void b() {
        long j;
        int i;
        int a;
        boolean z;
        kvd kvdVar = this.a;
        this.a = null;
        if (kvdVar != null) {
            do {
                j = kvdVar.b.get();
                i = (int) j;
                a = kvd.a(j);
                if (i != Integer.MIN_VALUE) {
                    if (i == -2147483647) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        a++;
                    }
                } else {
                    throw new AssertionError(a.as(j, "Refcount is: "));
                }
            } while (!kvdVar.b.compareAndSet(j, kvd.b(a, i - 1)));
            if (z) {
                while (true) {
                    kvc kvcVar = (kvc) kvdVar.c.get();
                    if (kvcVar != null) {
                        if (kvcVar.a <= this.b) {
                            kvcVar.cancel(true);
                            AtomicReference atomicReference = kvdVar.c;
                            while (!atomicReference.compareAndSet(kvcVar, null)) {
                                if (atomicReference.get() != kvcVar) {
                                    break;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }
}
