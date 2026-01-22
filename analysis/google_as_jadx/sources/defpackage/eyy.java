package defpackage;

import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* renamed from: eyy  reason: default package */
/* loaded from: classes.dex */
public final class eyy implements fal {
    final /* synthetic */ ezt a;

    public eyy(ezt eztVar) {
        this.a = eztVar;
    }

    @Override // defpackage.fal
    public final void a(String str, int i) {
        ogo.e(str, "packageName");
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
        ezt eztVar = this.a;
        ReentrantReadWriteLock reentrantReadWriteLock = eztVar.e;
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
            eztVar.u(new ezj(str, i));
            ogl.s(eztVar.c, null, null, new ezl(eztVar, str, i, null), 3);
            eztVar.f.set(true);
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
