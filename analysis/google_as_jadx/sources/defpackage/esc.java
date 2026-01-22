package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* renamed from: esc  reason: default package */
/* loaded from: classes.dex */
public abstract class esc implements ewy {
    public static final Duration c;
    private final hdy a;
    private final oft b;
    public final Set d;
    public final okh e;
    public final ReentrantReadWriteLock f;
    public final AtomicBoolean g;
    public final List h;

    static {
        Duration ofHours = Duration.ofHours(12L);
        ogo.d(ofHours, "ofHours(...)");
        c = ofHours;
    }

    public esc(Set set, fam famVar, lxu lxuVar, okh okhVar, hdy hdyVar) {
        ogo.e(set, "listeners");
        ogo.e(famVar, "onPackageChangedListener");
        ogo.e(lxuVar, "timeSource");
        ogo.e(okhVar, "scope");
        ogo.e(hdyVar, "configReader");
        this.d = set;
        this.e = okhVar;
        this.a = hdyVar;
        this.f = new ReentrantReadWriteLock();
        this.g = new AtomicBoolean(true);
        this.h = new ArrayList();
        this.b = new erv(2);
        if (((doe) hdyVar.f()).a) {
            if (!b()) {
                lnq it = ((lmi) set).iterator();
                while (it.hasNext()) {
                    ((esy) it.next()).b();
                }
            } else {
                ogl.s(okhVar, null, null, new err(this, null), 3);
            }
        }
        famVar.a(new ert(this));
    }

    private final int a(oft oftVar) {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            int size = this.h.size();
            obr.aL(this.h, oftVar);
            int size2 = size - this.h.size();
            this.g.set(true);
            if (((doe) this.a.f()).a) {
                lnq it = ((lmi) this.d).iterator();
                while (it.hasNext()) {
                    ((esy) it.next()).a();
                }
            }
            return size2;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object f(esc escVar, oei oeiVar) {
        eru eruVar;
        int i;
        Object obj;
        if (oeiVar instanceof eru) {
            eruVar = (eru) oeiVar;
            int i2 = eruVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eruVar.d = i2 - Integer.MIN_VALUE;
                Object obj2 = eruVar.b;
                oeq oeqVar = oeq.a;
                i = eruVar.d;
                if (i == 0) {
                    if (i == 1) {
                        Object obj3 = eruVar.a;
                        obr.k(obj2);
                        obj = obj3;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj2);
                    erv ervVar = erv.b;
                    eruVar.a = escVar;
                    eruVar.d = 1;
                    Object c2 = escVar.c(ervVar, eruVar);
                    obj = escVar;
                    if (c2 == oeqVar) {
                        return oeqVar;
                    }
                }
                ((esc) obj).a(erv.a);
                return ocn.a;
            }
        }
        eruVar = new eru(escVar, oeiVar);
        Object obj22 = eruVar.b;
        oeq oeqVar2 = oeq.a;
        i = eruVar.d;
        if (i == 0) {
        }
        ((esc) obj).a(erv.a);
        return ocn.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object h(esc escVar, Instant instant, Instant instant2, oei oeiVar) {
        erw erwVar;
        int i;
        erx erxVar;
        if (oeiVar instanceof erw) {
            erwVar = (erw) oeiVar;
            int i2 = erwVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                erwVar.d = i2 - Integer.MIN_VALUE;
                Object obj = erwVar.b;
                oeq oeqVar = oeq.a;
                i = erwVar.d;
                if (i == 0) {
                    if (i == 1) {
                        erx erxVar2 = erwVar.e;
                        Object obj2 = erwVar.a;
                        obr.k(obj);
                        erxVar = erxVar2;
                        escVar = obj2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    erxVar = new erx(instant, instant2);
                    erwVar.a = escVar;
                    erwVar.e = erxVar;
                    erwVar.d = 1;
                    if (escVar.c(erxVar, erwVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                escVar.a(erxVar);
                return ocn.a;
            }
        }
        erwVar = new erw(escVar, oeiVar);
        Object obj3 = erwVar.b;
        oeq oeqVar2 = oeq.a;
        i = erwVar.d;
        if (i == 0) {
        }
        escVar.a(erxVar);
        return ocn.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object j(esc escVar, oei oeiVar) {
        ery eryVar;
        int i;
        Object obj;
        if (oeiVar instanceof ery) {
            eryVar = (ery) oeiVar;
            int i2 = eryVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eryVar.d = i2 - Integer.MIN_VALUE;
                Object obj2 = eryVar.b;
                oeq oeqVar = oeq.a;
                i = eryVar.d;
                if (i == 0) {
                    if (i == 1) {
                        Object obj3 = eryVar.a;
                        obr.k(obj2);
                        obj = obj3;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj2);
                    oft oftVar = escVar.b;
                    eryVar.a = escVar;
                    eryVar.d = 1;
                    Object c2 = escVar.c(oftVar, eryVar);
                    obj = escVar;
                    if (c2 == oeqVar) {
                        return oeqVar;
                    }
                }
                esc escVar2 = (esc) obj;
                escVar2.a(escVar2.b);
                return ocn.a;
            }
        }
        eryVar = new ery(escVar, oeiVar);
        Object obj22 = eryVar.b;
        oeq oeqVar2 = oeq.a;
        i = eryVar.d;
        if (i == 0) {
        }
        esc escVar22 = (esc) obj;
        escVar22.a(escVar22.b);
        return ocn.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object l(esc escVar, oft oftVar, oei oeiVar) {
        esb esbVar;
        int i;
        Object obj;
        if (oeiVar instanceof esb) {
            esbVar = (esb) oeiVar;
            int i2 = esbVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                esbVar.d = i2 - Integer.MIN_VALUE;
                Object obj2 = esbVar.b;
                oeq oeqVar = oeq.a;
                i = esbVar.d;
                if (i == 0) {
                    if (i == 1) {
                        oftVar = esbVar.e;
                        Object obj3 = esbVar.a;
                        obr.k(obj2);
                        obj = obj3;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj2);
                    esbVar.a = escVar;
                    esbVar.e = (fba) oftVar;
                    esbVar.d = 1;
                    Object c2 = escVar.c(oftVar, esbVar);
                    obj = escVar;
                    if (c2 == oeqVar) {
                        return oeqVar;
                    }
                }
                return new Integer(((esc) obj).a(oftVar));
            }
        }
        esbVar = new esb(escVar, oeiVar);
        Object obj22 = esbVar.b;
        oeq oeqVar2 = oeq.a;
        i = esbVar.d;
        if (i == 0) {
        }
        return new Integer(((esc) obj).a(oftVar));
    }

    public /* synthetic */ boolean b() {
        return true;
    }

    public abstract Object c(oft oftVar, oei oeiVar);

    public abstract Object d(oei oeiVar);

    @Override // defpackage.ewy
    public final Object e(oei oeiVar) {
        return f(this, oeiVar);
    }

    @Override // defpackage.ewy
    public final Object g(Instant instant, Instant instant2, oei oeiVar) {
        return h(this, instant, instant2, oeiVar);
    }

    @Override // defpackage.ewy
    public final Object i(oei oeiVar) {
        return j(this, oeiVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Type inference failed for: r4v0, types: [esc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, int i, oei oeiVar) {
        erz erzVar;
        int i2;
        ?? r4;
        if (oeiVar instanceof erz) {
            erzVar = (erz) oeiVar;
            int i3 = erzVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                erzVar.e = i3 - Integer.MIN_VALUE;
                Object obj = erzVar.c;
                oeq oeqVar = oeq.a;
                i2 = erzVar.e;
                if (i2 == 0) {
                    if (i2 == 1) {
                        i = erzVar.b;
                        str = erzVar.f;
                        Object obj2 = erzVar.a;
                        obr.k(obj);
                        r4 = obj2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    esa esaVar = new esa(str, i, 1);
                    erzVar.a = this;
                    erzVar.f = str;
                    erzVar.b = i;
                    erzVar.e = 1;
                    Object c2 = c(esaVar, erzVar);
                    this = this;
                    if (c2 == oeqVar) {
                        return oeqVar;
                    }
                }
                ((esc) r4).a(new esa(str, i, 0));
                return ocn.a;
            }
        }
        erzVar = new erz(this, oeiVar);
        Object obj3 = erzVar.c;
        oeq oeqVar2 = oeq.a;
        i2 = erzVar.e;
        if (i2 == 0) {
        }
        ((esc) r4).a(new esa(str, i, 0));
        return ocn.a;
    }
}
