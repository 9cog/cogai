package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: PG */
/* renamed from: ljp  reason: default package */
/* loaded from: classes.dex */
public class ljp extends ReentrantLock {
    final lkp a;
    volatile int b;
    int c;
    int d;
    volatile AtomicReferenceArray e;
    final AtomicInteger f;

    public ljp(lkp lkpVar, int i) {
        this.f = new AtomicInteger();
        this.a = lkpVar;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(i);
        this.d = (atomicReferenceArray.length() * 3) / 4;
        this.e = atomicReferenceArray;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean m(ljl ljlVar) {
        if (ljlVar.d() == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void n(ReferenceQueue referenceQueue) {
        do {
        } while (referenceQueue.poll() != null);
    }

    final ljl a(ljl ljlVar, ljl ljlVar2) {
        return this.a.g.a(this, ljlVar, ljlVar2);
    }

    public final ljl b(Object obj, int i) {
        if (this.b != 0) {
            AtomicReferenceArray atomicReferenceArray = this.e;
            for (ljl ljlVar = (ljl) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & i); ljlVar != null; ljlVar = ljlVar.b()) {
                if (ljlVar.a() == i) {
                    Object c = ljlVar.c();
                    if (c == null) {
                        l();
                    } else if (this.a.f.d(obj, c)) {
                        return ljlVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ljl c(ljl ljlVar, ljl ljlVar2) {
        int i = this.b;
        ljl b = ljlVar2.b();
        while (ljlVar != ljlVar2) {
            ljl a = a(ljlVar, b);
            if (a != null) {
                b = a;
            } else {
                i--;
            }
            ljlVar = ljlVar.b();
        }
        this.b = i;
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object d(Object obj, int i, Object obj2, boolean z) {
        int i2;
        Object obj3;
        lock();
        try {
            j();
            int i3 = this.b + 1;
            if (i3 > this.d) {
                AtomicReferenceArray atomicReferenceArray = this.e;
                int length = atomicReferenceArray.length();
                if (length < 1073741824) {
                    int i4 = this.b;
                    AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length + length);
                    this.d = (atomicReferenceArray2.length() * 3) / 4;
                    int length2 = atomicReferenceArray2.length() - 1;
                    for (int i5 = 0; i5 < length; i5++) {
                        ljl ljlVar = (ljl) atomicReferenceArray.get(i5);
                        if (ljlVar != null) {
                            ljl b = ljlVar.b();
                            int a = ljlVar.a() & length2;
                            if (b == null) {
                                atomicReferenceArray2.set(a, ljlVar);
                            } else {
                                ljl ljlVar2 = ljlVar;
                                while (b != null) {
                                    int a2 = b.a() & length2;
                                    if (a2 != a) {
                                        i2 = a2;
                                    } else {
                                        i2 = a;
                                    }
                                    if (a2 != a) {
                                        ljlVar2 = b;
                                    }
                                    b = b.b();
                                    a = i2;
                                }
                                atomicReferenceArray2.set(a, ljlVar2);
                                while (ljlVar != ljlVar2) {
                                    int a3 = ljlVar.a() & length2;
                                    ljl a4 = a(ljlVar, (ljl) atomicReferenceArray2.get(a3));
                                    if (a4 != null) {
                                        atomicReferenceArray2.set(a3, a4);
                                    } else {
                                        i4--;
                                    }
                                    ljlVar = ljlVar.b();
                                }
                            }
                        }
                    }
                    this.e = atomicReferenceArray2;
                    this.b = i4;
                }
                i3 = this.b + 1;
            }
            AtomicReferenceArray atomicReferenceArray3 = this.e;
            int length3 = (atomicReferenceArray3.length() - 1) & i;
            ljl ljlVar3 = (ljl) atomicReferenceArray3.get(length3);
            ljl ljlVar4 = ljlVar3;
            while (true) {
                obj3 = null;
                if (ljlVar4 != null) {
                    Object c = ljlVar4.c();
                    if (ljlVar4.a() == i && c != null && this.a.f.d(obj, c)) {
                        Object d = ljlVar4.d();
                        if (d == null) {
                            this.c++;
                            k(ljlVar4, obj2);
                            this.b = this.b;
                        } else {
                            if (!z) {
                                this.c++;
                                k(ljlVar4, obj2);
                            }
                            obj3 = d;
                        }
                    } else {
                        ljlVar4 = ljlVar4.b();
                    }
                } else {
                    this.c++;
                    ljl b2 = this.a.g.b(this, obj, i, ljlVar3);
                    k(b2, obj2);
                    atomicReferenceArray3.set(length3, b2);
                    this.b = i3;
                    break;
                }
            }
            return obj3;
        } finally {
            unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e(ReferenceQueue referenceQueue) {
        int i = 0;
        do {
            Reference poll = referenceQueue.poll();
            if (poll != null) {
                lkp lkpVar = this.a;
                ljl ljlVar = (ljl) poll;
                int a = ljlVar.a();
                ljp c = lkpVar.c(a);
                c.lock();
                try {
                    int i2 = c.b;
                    AtomicReferenceArray atomicReferenceArray = c.e;
                    int length = a & (atomicReferenceArray.length() - 1);
                    ljl ljlVar2 = (ljl) atomicReferenceArray.get(length);
                    ljl ljlVar3 = ljlVar2;
                    while (true) {
                        if (ljlVar3 == null) {
                            break;
                        } else if (ljlVar3 == ljlVar) {
                            c.c++;
                            atomicReferenceArray.set(length, c.c(ljlVar2, ljlVar3));
                            c.b--;
                            break;
                        } else {
                            ljlVar3 = ljlVar3.b();
                        }
                    }
                    c.unlock();
                    i++;
                } catch (Throwable th) {
                    c.unlock();
                    throw th;
                }
            } else {
                return;
            }
        } while (i != 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(ReferenceQueue referenceQueue) {
        int i = 0;
        do {
            Reference poll = referenceQueue.poll();
            if (poll != null) {
                lkp lkpVar = this.a;
                lkm lkmVar = (lkm) poll;
                ljl a = lkmVar.a();
                int a2 = a.a();
                ljp c = lkpVar.c(a2);
                Object c2 = a.c();
                c.lock();
                try {
                    int i2 = c.b;
                    AtomicReferenceArray atomicReferenceArray = c.e;
                    int length = (atomicReferenceArray.length() - 1) & a2;
                    ljl ljlVar = (ljl) atomicReferenceArray.get(length);
                    ljl ljlVar2 = ljlVar;
                    while (true) {
                        if (ljlVar2 == null) {
                            break;
                        }
                        Object c3 = ljlVar2.c();
                        if (ljlVar2.a() == a2 && c3 != null && c.a.f.d(c2, c3)) {
                            if (((lkl) ljlVar2).e() == lkmVar) {
                                c.c++;
                                atomicReferenceArray.set(length, c.c(ljlVar, ljlVar2));
                                c.b--;
                            }
                        } else {
                            ljlVar2 = ljlVar2.b();
                        }
                    }
                    c.unlock();
                    i++;
                } catch (Throwable th) {
                    c.unlock();
                    throw th;
                }
            } else {
                return;
            }
        } while (i != 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i() {
        if ((this.f.incrementAndGet() & 63) == 0) {
            j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j() {
        if (tryLock()) {
            try {
                h();
                this.f.set(0);
            } finally {
                unlock();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k(ljl ljlVar, Object obj) {
        this.a.g.f(this, ljlVar, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void l() {
        if (tryLock()) {
            try {
                h();
            } finally {
                unlock();
            }
        }
    }

    public ljp(lkp lkpVar, int i, byte[] bArr) {
        this(lkpVar, i);
    }

    public ljp(lkp lkpVar, int i, char[] cArr) {
        this(lkpVar, i);
    }

    public void g() {
    }

    public void h() {
    }
}
