package defpackage;

import j$.time.Instant;
import j$.util.Collection;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* renamed from: fel  reason: default package */
/* loaded from: classes.dex */
public final class fel implements fal {
    final /* synthetic */ fet a;

    public fel(fet fetVar) {
        this.a = fetVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.fal
    public final void a(String str, int i) {
        int i2;
        fet fetVar = this.a;
        ewi c = fetVar.e.c(str, i, 0.0f);
        if (c == null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = fetVar.a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i3 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i2 = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (!fetVar.c.isEmpty() && Instant.now().compareTo(((feo) obr.aj(fetVar.c)).b) < 0) {
                fetVar.c.clear();
            }
            List list = fetVar.c;
            Instant now = Instant.now();
            ogo.d(now, "instant(...)");
            list.add(new feo(c, now));
            while (i3 < i2) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
            fetVar.a(fen.d);
        } catch (Throwable th) {
            while (i3 < i2) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.fal
    public final void b(String str, int i) {
        ogo.e(str, "packageName");
    }

    @Override // defpackage.fal
    public final void c(String str, int i) {
        int i2;
        ogo.e(str, "packageName");
        ogo.e(str, "packageName");
        fet fetVar = this.a;
        ReentrantReadWriteLock reentrantReadWriteLock = fetVar.a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i3 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i2 = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Collection.EL.removeIf(fetVar.c, new fej(new feq(str, i), 1));
        } finally {
            while (i3 < i2) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.fal
    public final /* synthetic */ void d(String str, List list, int i) {
        fha.i(str, list);
    }

    @Override // defpackage.fal
    public final void e() {
    }

    @Override // defpackage.fal
    public final void f() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void h() {
    }
}
