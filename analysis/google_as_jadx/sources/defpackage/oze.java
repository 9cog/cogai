package defpackage;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: oze  reason: default package */
/* loaded from: classes.dex */
public final class oze {
    private static final ozd a = new ozd(new byte[0], 0, 0, false);
    private static final int b;
    private static final AtomicReference[] c;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        int highestOneBit = Integer.highestOneBit((availableProcessors + availableProcessors) - 1);
        b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final ozd a() {
        AtomicReference c2 = c();
        ozd ozdVar = a;
        ozd ozdVar2 = (ozd) c2.getAndSet(ozdVar);
        if (ozdVar2 == ozdVar) {
            return new ozd();
        }
        if (ozdVar2 == null) {
            c2.set(null);
            return new ozd();
        }
        c2.set(ozdVar2.f);
        ozdVar2.f = null;
        ozdVar2.c = 0;
        return ozdVar2;
    }

    public static final void b(ozd ozdVar) {
        int i;
        ogo.e(ozdVar, "segment");
        if (ozdVar.f == null && ozdVar.g == null) {
            if (!ozdVar.d) {
                AtomicReference c2 = c();
                ozd ozdVar2 = a;
                ozd ozdVar3 = (ozd) c2.getAndSet(ozdVar2);
                if (ozdVar3 != ozdVar2) {
                    if (ozdVar3 != null) {
                        i = ozdVar3.c;
                    } else {
                        i = 0;
                    }
                    if (i >= 65536) {
                        c2.set(ozdVar3);
                        return;
                    }
                    ozdVar.f = ozdVar3;
                    ozdVar.b = 0;
                    ozdVar.c = i + 8192;
                    c2.set(ozdVar);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    private static final AtomicReference c() {
        return c[(int) (Thread.currentThread().getId() & (b - 1))];
    }
}
