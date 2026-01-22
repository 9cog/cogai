package defpackage;

import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* renamed from: eze  reason: default package */
/* loaded from: classes.dex */
final class eze extends ofb implements ofx {
    int a;
    final /* synthetic */ ezt b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eze(ezt eztVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.c = i;
        this.b = eztVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.c != 0) {
            return ((eze) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((eze) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
        if (r2 != 1) goto L10;
     */
    /* JADX WARN: Finally extract failed */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        int i;
        if (this.c != 0) {
            oeq oeqVar = oeq.a;
            int i2 = this.a;
            obr.k(obj);
            if (i2 == 0) {
                ezt eztVar = this.b;
                this.a = 1;
                if (eztVar.b.e(this) == oeqVar) {
                    return oeqVar;
                }
            }
            ezt eztVar2 = this.b;
            this.a = 2;
            obj = eztVar2.o(this);
            if (obj == oeqVar) {
                return oeqVar;
            }
            ezt eztVar3 = this.b;
            List list = (List) obj;
            ReentrantReadWriteLock reentrantReadWriteLock = eztVar3.e;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i3 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i = 0;
            }
            for (int i4 = 0; i4 < i; i4++) {
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                List r = eztVar3.r();
                r.clear();
                r.addAll(list);
                eztVar3.f.set(true);
                while (i3 < i) {
                    readLock.lock();
                    i3++;
                }
                writeLock.unlock();
                ezt eztVar4 = this.b;
                eztVar4.s(ezt.t(eztVar4.r()), eyz.b);
                this.b.i.d(true);
                return ocn.a;
            } catch (Throwable th) {
                while (i3 < i) {
                    readLock.lock();
                    i3++;
                }
                writeLock.unlock();
                throw th;
            }
        }
        oeq oeqVar2 = oeq.a;
        if (this.a != 0) {
            obr.k(obj);
        } else {
            obr.k(obj);
            ezt eztVar5 = this.b;
            this.a = 1;
            if (eztVar5.n(this) == oeqVar2) {
                return oeqVar2;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.c != 0) {
            return new eze(this.b, oeiVar, 1, null);
        }
        return new eze(this.b, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eze(ezt eztVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.c = i;
        this.b = eztVar;
    }
}
