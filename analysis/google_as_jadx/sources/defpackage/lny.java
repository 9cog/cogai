package defpackage;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lny  reason: default package */
/* loaded from: classes.dex */
public abstract class lny extends loh implements loq {
    /* JADX INFO: Access modifiers changed from: protected */
    public lny(Level level) {
        super(level);
    }

    @Override // defpackage.loh
    protected final lru a() {
        return lrs.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [loy] */
    /* JADX WARN: Type inference failed for: r14v10, types: [lpb] */
    /* JADX WARN: Type inference failed for: r14v11, types: [loy] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [loy] */
    /* JADX WARN: Type inference failed for: r4v15, types: [loy] */
    @Override // defpackage.loh
    protected final boolean b(lol lolVar) {
        int a;
        int i;
        boolean z;
        lnx lnxVar;
        Integer num;
        lnu lnuVar;
        ?? r14;
        int i2;
        lpt l = l();
        int b = l.b();
        int i3 = 0;
        while (true) {
            if (i3 >= b) {
                break;
            } else if (l.c(i3).a == "eye3tag") {
                if (l.d(lof.a) == null && l.d(lof.i) == null) {
                    p(lof.i, lpd.SMALL);
                }
            } else {
                i3++;
            }
        }
        log logVar = this.c;
        if (logVar != null) {
            if (lolVar != null) {
                long j = this.b;
                lon lonVar = lnx.a;
                lnw lnwVar = (lnw) logVar.d(lof.d);
                if (lnwVar == null) {
                    lnxVar = null;
                } else {
                    lnx lnxVar2 = (lnx) lnx.a.b(lolVar, logVar);
                    if (j >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lre.j(z, "timestamp cannot be negative");
                    long j2 = lnxVar2.b.get();
                    if (j2 >= 0) {
                        long nanos = lnwVar.b.toNanos(lnwVar.a) + j2;
                        if (nanos < 0 || j < nanos) {
                            lnxVar = lnx.c;
                        }
                    }
                    lnxVar2.b.compareAndSet(j2, -j);
                    lnxVar = lnxVar2;
                }
                log logVar2 = this.c;
                lon lonVar2 = lnu.a;
                if (((Integer) logVar2.d(lof.b)) == null) {
                    lnuVar = null;
                } else {
                    lnu lnuVar2 = (lnu) lnu.a.b(lolVar, logVar2);
                    AtomicLong atomicLong = lnuVar2.b;
                    lnuVar = lnuVar2;
                    if (atomicLong.incrementAndGet() < num.intValue()) {
                        lnuVar = lnu.c;
                    }
                }
                loy b2 = loy.b(lnxVar, lnuVar);
                log logVar3 = this.c;
                lon lonVar3 = lpb.a;
                Integer num2 = (Integer) logVar3.d(lof.c);
                if (num2 != null && num2.intValue() > 0) {
                    r14 = (lpb) lpb.a.b(lolVar, logVar3);
                    if (((Random) lpb.b.get()).nextInt(num2.intValue()) == 0) {
                        i2 = r14.e.incrementAndGet();
                    } else {
                        i2 = r14.e.get();
                    }
                    if (i2 <= 0) {
                        r14 = lpb.c;
                    }
                } else {
                    r14 = 0;
                }
                loy b3 = loy.b(b2, r14);
                this.d = b3;
                if (b3 == loy.c) {
                    return false;
                }
            }
            lpd lpdVar = (lpd) this.c.d(lof.i);
            if (lpdVar != null) {
                lot lotVar = lof.i;
                log logVar4 = this.c;
                if (logVar4 != null && (a = logVar4.a(lotVar)) >= 0) {
                    int i4 = a + a;
                    int i5 = i4 + 2;
                    while (true) {
                        i = logVar4.b;
                        if (i5 >= i + i) {
                            break;
                        }
                        Object obj = logVar4.a[i5];
                        if (!obj.equals(lotVar)) {
                            Object[] objArr = logVar4.a;
                            objArr[i4] = obj;
                            objArr[i4 + 1] = objArr[i5 + 1];
                            i4 += 2;
                        }
                        i5 += 2;
                    }
                    logVar4.b = i - ((i5 - i4) >> 1);
                    while (i4 < i5) {
                        logVar4.a[i4] = null;
                        i4++;
                    }
                }
                Throwable th = (Throwable) l().d(lof.a);
                int i6 = lpdVar.f;
                lsa lsaVar = lrx.a;
                if (i6 <= 0 && i6 != -1) {
                    throw new IllegalArgumentException("invalid maximum depth: 0");
                }
                p(lof.a, new loo(th, lpdVar, lrx.a.b(loh.class, i6)));
            }
        }
        return true;
    }
}
