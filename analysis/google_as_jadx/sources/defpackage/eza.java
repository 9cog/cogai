package defpackage;

import j$.time.Duration;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* renamed from: eza  reason: default package */
/* loaded from: classes.dex */
final class eza extends ofb implements ofx {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    int f;
    final /* synthetic */ ezt g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eza(ezt eztVar, oei oeiVar) {
        super(2, oeiVar);
        this.g = eztVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((eza) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
        if (r9.b.a(r8) != r0) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c A[LOOP:0: B:25:0x007a->B:26:0x007c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0 A[LOOP:1: B:31:0x009e->B:32:0x00a0, LOOP_END] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        ezt eztVar;
        ReentrantReadWriteLock.ReadLock readLock;
        int i;
        ReentrantReadWriteLock.WriteLock writeLock;
        int i2;
        List list;
        ezt eztVar2;
        oeq oeqVar = oeq.a;
        int i3 = this.f;
        int i4 = 0;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    i2 = this.e;
                    ?? r1 = this.d;
                    writeLock = this.c;
                    readLock = this.b;
                    ?? r6 = this.a;
                    try {
                        obr.k(obj);
                        list = r1;
                        writeLock = writeLock;
                        readLock = readLock;
                        eztVar2 = r6;
                        list.addAll((Collection) obj);
                        Duration duration = ezt.a;
                        eztVar2.f.set(true);
                        while (i4 < i2) {
                            readLock.lock();
                            i4++;
                        }
                        ((ReentrantReadWriteLock.WriteLock) writeLock).unlock();
                        ezt eztVar3 = this.g;
                        eztVar3.s(ezt.t(eztVar3.r()), eyz.a);
                        return ocn.a;
                    } catch (Throwable th) {
                        th = th;
                        while (i4 < i2) {
                            readLock.lock();
                            i4++;
                        }
                        ((ReentrantReadWriteLock.WriteLock) writeLock).unlock();
                        throw th;
                    }
                }
                obr.k(obj);
            } else {
                obr.k(obj);
                ezt eztVar4 = this.g;
                this.f = 1;
            }
            List r = eztVar.r();
            this.a = eztVar;
            this.b = readLock;
            this.c = writeLock;
            this.d = r;
            this.e = i;
            this.f = 2;
            Object q = eztVar.q(this);
            if (q != oeqVar) {
                i2 = i;
                list = r;
                obj = q;
                writeLock = writeLock;
                readLock = readLock;
                eztVar2 = eztVar;
                list.addAll((Collection) obj);
                Duration duration2 = ezt.a;
                eztVar2.f.set(true);
                while (i4 < i2) {
                }
                ((ReentrantReadWriteLock.WriteLock) writeLock).unlock();
                ezt eztVar32 = this.g;
                eztVar32.s(ezt.t(eztVar32.r()), eyz.a);
                return ocn.a;
            }
            return oeqVar;
        } catch (Throwable th2) {
            th = th2;
            i2 = i;
            while (i4 < i2) {
            }
            ((ReentrantReadWriteLock.WriteLock) writeLock).unlock();
            throw th;
        }
        eztVar = this.g;
        ReentrantReadWriteLock reentrantReadWriteLock = eztVar.e;
        readLock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i5 = 0; i5 < i; i5++) {
            readLock.unlock();
        }
        writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new eza(this.g, oeiVar);
    }
}
