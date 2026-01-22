package defpackage;

import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: err  reason: default package */
/* loaded from: classes.dex */
public final class err extends ofb implements ofx {
    int a;
    final /* synthetic */ esc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public err(esc escVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = escVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((err) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        int i;
        oeq oeqVar = oeq.a;
        int i2 = this.a;
        obr.k(obj);
        if (i2 == 0) {
            esc escVar = this.b;
            this.a = 1;
            obj = escVar.d(this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        esc escVar2 = this.b;
        List list = (List) obj;
        ReentrantReadWriteLock reentrantReadWriteLock = escVar2.f;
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
            escVar2.h.addAll(list);
            escVar2.g.set(true);
            while (i3 < i) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
            lnq it = ((lmi) this.b.d).iterator();
            while (it.hasNext()) {
                ((esy) it.next()).b();
            }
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

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new err(this.b, oeiVar);
    }
}
