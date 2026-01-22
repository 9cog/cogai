package defpackage;

import android.content.Context;
import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* renamed from: ezt  reason: default package */
/* loaded from: classes.dex */
public final class ezt implements eyv {
    public static final Duration a;
    public final fck b;
    public final okh c;
    public final Map d;
    public final ReentrantReadWriteLock e;
    public final AtomicBoolean f;
    public final List g;
    public final lxu h;
    public final ope i;
    private final Context j;
    private final Map k;
    private final eyx l;
    private final egr m;
    private final hdy n;
    private final Map o;
    private final llh p;
    private List q;
    private Instant r;
    private final oft s;
    private final fau t;

    static {
        Duration ofHours = Duration.ofHours(12L);
        ogo.d(ofHours, "ofHours(...)");
        a = ofHours;
    }

    public ezt(Context context, fck fckVar, lxu lxuVar, Map map, okh okhVar, eyx eyxVar, Map map2, fam famVar, egr egrVar, fau fauVar, hdy hdyVar) {
        ogo.e(context, "context");
        ogo.e(fckVar, "echoEventDao");
        ogo.e(lxuVar, "timeSource");
        ogo.e(okhVar, "echoCoroutineScope");
        ogo.e(eyxVar, "usageStatsRepository");
        ogo.e(famVar, "onPackageChangedListener");
        ogo.e(egrVar, "intelligenceStatsLog");
        ogo.e(fauVar, "stringInterner");
        ogo.e(hdyVar, "appPredictionConfigReader");
        this.j = context;
        this.b = fckVar;
        this.h = lxuVar;
        this.k = map;
        this.c = okhVar;
        this.l = eyxVar;
        this.d = map2;
        this.m = egrVar;
        this.t = fauVar;
        this.n = hdyVar;
        ews[] values = ews.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (ews ewsVar : values) {
            arrayList.add(new ocb(Integer.valueOf(ewsVar.s), ewsVar));
        }
        this.o = obr.F(arrayList);
        this.e = new ReentrantReadWriteLock();
        this.p = new lfz();
        this.i = opf.a(false);
        this.q = odc.a;
        this.f = new AtomicBoolean(true);
        Instant instant = Instant.EPOCH;
        ogo.d(instant, "EPOCH");
        this.r = instant;
        this.g = new ArrayList();
        this.s = new ezp(this, 2);
        ogl.s(this.c, null, null, new eze(this, null, 1, null), 3);
        famVar.a(new eyy(this));
    }

    public static final Set t(List list) {
        ArrayList arrayList = new ArrayList(obr.aC(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ewl) it.next()).a());
        }
        return obr.ax(arrayList);
    }

    private final fcs v(fcs fcsVar) {
        if (fcsVar.e.length > 5000) {
            return null;
        }
        return fcsVar;
    }

    private final fcs w(ewl ewlVar) {
        int i = ewlVar.a().s;
        int i2 = ewlVar.a().t;
        return new fcs(i, ewlVar.b().toEpochMilli(), ewlVar.d(), 1);
    }

    @Override // defpackage.eyu
    public final int a() {
        return r().size();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[LOOP:0: B:17:0x0050->B:19:0x0056, LOOP_END] */
    @Override // defpackage.eyu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(oei oeiVar) {
        ezd ezdVar;
        int i;
        if (oeiVar instanceof ezd) {
            ezdVar = (ezd) oeiVar;
            int i2 = ezdVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ezdVar.c = i2 - Integer.MIN_VALUE;
                Object obj = ezdVar.a;
                oeq oeqVar = oeq.a;
                i = ezdVar.c;
                if (i == 0) {
                    if (i == 1) {
                        this = ezdVar.d;
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    eyx eyxVar = this.l;
                    List r = r();
                    Instant instant = this.r;
                    ezdVar.d = this;
                    ezdVar.c = 1;
                    obj = eyxVar.a(r, instant, ezdVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                eyw eywVar = (eyw) obj;
                Collection<ewk> collection = eywVar.a;
                Instant instant2 = eywVar.b;
                for (ewk ewkVar : collection) {
                    this.k(ewkVar);
                }
                this.r = instant2;
                return ocn.a;
            }
        }
        ezdVar = new ezd(this, oeiVar);
        Object obj2 = ezdVar.a;
        oeq oeqVar2 = oeq.a;
        i = ezdVar.c;
        if (i == 0) {
        }
        eyw eywVar2 = (eyw) obj2;
        Collection<ewk> collection2 = eywVar2.a;
        Instant instant22 = eywVar2.b;
        while (r0.hasNext()) {
        }
        this.r = instant22;
        return ocn.a;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.eyu
    public final List c() {
        long epochMilli = Instant.now().toEpochMilli();
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            if (this.f.get()) {
                this.q = obr.as(r());
                this.f.set(false);
            }
            List list = this.q;
            okh okhVar = this.c;
            egr egrVar = this.m;
            readLock.unlock();
            ogl.s(okhVar, null, null, new ezs(egrVar, Instant.now().toEpochMilli() - epochMilli, null, 0), 3);
            return list;
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.eyu
    public final /* synthetic */ opc d() {
        return this.i;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c A[LOOP:2: B:59:0x011a->B:60:0x011c, LOOP_END] */
    @Override // defpackage.eyu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(ewl ewlVar) {
        int i;
        int i2;
        int i3;
        int i4;
        long epochMilli = Instant.now().toEpochMilli();
        fcs v = v(w(ewlVar));
        if (v != null) {
            ReentrantReadWriteLock reentrantReadWriteLock = this.e;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i = 0;
            }
            for (int i5 = 0; i5 < i; i5++) {
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (((fjw) this.n.f()).b && (ewlVar instanceof eyk)) {
                    List<ewl> r = r();
                    if (!r.isEmpty()) {
                        int i6 = 0;
                        for (ewl ewlVar2 : r) {
                            if ((ewlVar2 instanceof eyk) && (i6 = i6 + 1) < 0) {
                                obr.S();
                            }
                        }
                        if (i6 >= 1000) {
                            List r2 = r();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : r2) {
                                if (obj instanceof eyk) {
                                    arrayList.add(obj);
                                }
                            }
                            for (eyk eykVar : obr.aq(arrayList, 500)) {
                                k(eykVar);
                            }
                        }
                    }
                }
                if (!r().isEmpty() && ewlVar.b().compareTo(((ewl) obr.aj(r())).b()) < 0) {
                    List r3 = r();
                    List r4 = r();
                    ezi eziVar = new ezi();
                    int size = r4.size();
                    obr.aF(r4.size(), size);
                    int i7 = size - 1;
                    int i8 = 0;
                    while (true) {
                        if (i8 <= i7) {
                            i3 = (i8 + i7) >>> 1;
                            int compare = eziVar.compare(r4.get(i3), ewlVar);
                            if (compare < 0) {
                                i8 = i3 + 1;
                            } else if (compare <= 0) {
                                break;
                            } else {
                                i7 = i3 - 1;
                            }
                        } else {
                            i3 = -(i8 + 1);
                            break;
                        }
                    }
                    if (i3 >= 0) {
                        i4 = i3 + 1;
                    } else {
                        i4 = -(i3 + 1);
                    }
                    r3.add(i4, ewlVar);
                    for (i2 = 0; i2 < i; i2++) {
                        readLock.lock();
                    }
                    writeLock.unlock();
                    this.i.d(true);
                    this.f.set(true);
                    s(obr.y(ewlVar.a()), new ezp(ewlVar, 1));
                    ogl.s(this.c, null, null, new ezo(v, this, (oei) null, 1), 3);
                }
                r().add(ewlVar);
                while (i2 < i) {
                }
                writeLock.unlock();
                this.i.d(true);
                this.f.set(true);
                s(obr.y(ewlVar.a()), new ezp(ewlVar, 1));
                ogl.s(this.c, null, null, new ezo(v, this, (oei) null, 1), 3);
            } catch (Throwable th) {
                for (int i9 = 0; i9 < i; i9++) {
                    readLock.lock();
                }
                writeLock.unlock();
                throw th;
            }
        }
        ogl.s(this.c, null, null, new ezs(this.m, Instant.now().toEpochMilli() - epochMilli, null, 1, null), 3);
    }

    @Override // defpackage.eyu
    public final void f(ews ewsVar, eyt eytVar) {
        int i;
        ogo.e(ewsVar, "monitoredEventType");
        ogo.e(eytVar, "listener");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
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
            this.p.q(ewsVar, eytVar);
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.eyu
    public final void g() {
        Set t = t(r());
        r().clear();
        s(t, eyz.c);
        ogl.s(this.c, null, null, new eza(this, null), 3);
        this.r = Instant.EPOCH;
    }

    @Override // defpackage.eyu
    public final void h(long j, long j2) {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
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
            u(new ezb(j, j2));
            ogl.s(this.c, null, null, new ezc(this, j, j2, null), 3);
            this.f.set(true);
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.eyu
    public final void i() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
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
            fli.a.l().s("deleteStaleData");
            u(this.s);
            ogl.s(this.c, null, null, new eze(this, null, 0), 3);
            this.f.set(true);
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.eyu
    public final void j(ews ewsVar, eyt eytVar) {
        int i;
        ogo.e(ewsVar, "monitoredEventType");
        ogo.e(eytVar, "listener");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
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
            this.p.y(ewsVar, eytVar);
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.eyu
    public final void k(ewl ewlVar) {
        int i;
        ogo.e(ewlVar, "echoEvent");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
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
            ogl.s(this.c, null, null, new ezo(this, ewlVar, (oei) null, 0), 3);
            u(new ezp(ewlVar, 0));
            this.f.set(true);
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085 A[LOOP:0: B:30:0x0083->B:31:0x0085, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2 A[LOOP:1: B:41:0x00a0->B:42:0x00a2, LOOP_END] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // defpackage.eyv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(oft oftVar, oei oeiVar) {
        ezm ezmVar;
        int i;
        int i2;
        int i3;
        ReentrantReadWriteLock.WriteLock writeLock;
        ReentrantReadWriteLock.ReadLock readLock;
        Throwable th;
        int i4;
        try {
            if (oeiVar instanceof ezm) {
                ezmVar = (ezm) oeiVar;
                int i5 = ezmVar.f;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    ezmVar.f = i5 - Integer.MIN_VALUE;
                    Object obj = ezmVar.d;
                    oeq oeqVar = oeq.a;
                    i = ezmVar.f;
                    i2 = 0;
                    if (i == 0) {
                        if (i == 1) {
                            i4 = ezmVar.c;
                            writeLock = ezmVar.b;
                            readLock = ezmVar.a;
                            ezt eztVar = ezmVar.g;
                            try {
                                obr.k(obj);
                                i3 = i4;
                                this = eztVar;
                                readLock = readLock;
                                writeLock = writeLock;
                            } catch (Throwable th2) {
                                th = th2;
                                while (i2 < i4) {
                                    readLock.lock();
                                    i2++;
                                }
                                ((ReentrantReadWriteLock.WriteLock) writeLock).unlock();
                                throw th;
                            }
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        obr.k(obj);
                        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
                        ReentrantReadWriteLock.ReadLock readLock2 = reentrantReadWriteLock.readLock();
                        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                            i3 = reentrantReadWriteLock.getReadHoldCount();
                        } else {
                            i3 = 0;
                        }
                        for (int i6 = 0; i6 < i3; i6++) {
                            readLock2.unlock();
                        }
                        ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock.writeLock();
                        writeLock2.lock();
                        try {
                            u(oftVar);
                            fck fckVar = this.b;
                            ezn eznVar = new ezn(oftVar, this, 1);
                            ezmVar.g = this;
                            ezmVar.a = readLock2;
                            ezmVar.b = writeLock2;
                            ezmVar.c = i3;
                            ezmVar.f = 1;
                            if (fckVar.b(eznVar, ezmVar) != oeqVar) {
                                writeLock = writeLock2;
                                readLock = readLock2;
                            } else {
                                return oeqVar;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            writeLock = writeLock2;
                            readLock = readLock2;
                            th = th;
                            i4 = i3;
                            while (i2 < i4) {
                            }
                            ((ReentrantReadWriteLock.WriteLock) writeLock).unlock();
                            throw th;
                        }
                    }
                    this.f.set(true);
                    while (i2 < i3) {
                        readLock.lock();
                        i2++;
                    }
                    ((ReentrantReadWriteLock.WriteLock) writeLock).unlock();
                    return ocn.a;
                }
            }
            this.f.set(true);
            while (i2 < i3) {
            }
            ((ReentrantReadWriteLock.WriteLock) writeLock).unlock();
            return ocn.a;
        } catch (Throwable th4) {
            th = th4;
            th = th;
            i4 = i3;
            while (i2 < i4) {
            }
            ((ReentrantReadWriteLock.WriteLock) writeLock).unlock();
            throw th;
        }
        ezmVar = new ezm(this, oeiVar);
        Object obj2 = ezmVar.d;
        oeq oeqVar2 = oeq.a;
        i = ezmVar.f;
        i2 = 0;
        if (i == 0) {
        }
    }

    public final ewl m(fcs fcsVar) {
        ewm ewmVar;
        ews ewsVar = (ews) this.o.get(Integer.valueOf(fcsVar.b));
        if (ewsVar != null && (ewmVar = (ewm) this.k.get(ewsVar)) != null) {
            return ewmVar.b(this.j, fcsVar.e, this.t);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007b -> B:22:0x007e). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(oei oeiVar) {
        ezf ezfVar;
        int i;
        ezt eztVar;
        int i2;
        int i3;
        ews[] ewsVarArr;
        if (oeiVar instanceof ezf) {
            ezfVar = (ezf) oeiVar;
            int i4 = ezfVar.e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ezfVar.e = i4 - Integer.MIN_VALUE;
                Object obj = ezfVar.c;
                oeq oeqVar = oeq.a;
                i = ezfVar.e;
                if (i == 0) {
                    if (i == 1) {
                        i2 = ezfVar.b;
                        i3 = ezfVar.a;
                        ewsVarArr = ezfVar.g;
                        ezt eztVar2 = ezfVar.f;
                        obr.k(obj);
                        eztVar = eztVar2;
                        i3++;
                        if (i3 < i2) {
                            ews ewsVar = ewsVarArr[i3];
                            lxu lxuVar = eztVar.h;
                            Instant now = Instant.now();
                            Duration duration = (Duration) eztVar.d.get(ewsVar);
                            if (duration == null) {
                                duration = ewsVar.u;
                                ogo.d(duration, "retentionPeriod");
                            }
                            long epochMilli = now.minus(duration).toEpochMilli();
                            fck fckVar = eztVar.b;
                            int i5 = ewsVar.s;
                            ezfVar.f = eztVar;
                            ezfVar.g = ewsVarArr;
                            ezfVar.a = i3;
                            ezfVar.b = i2;
                            ezfVar.e = 1;
                            if (fckVar.c(i5, epochMilli, ezfVar) == oeqVar) {
                                return oeqVar;
                            }
                            i3++;
                            if (i3 < i2) {
                                return ocn.a;
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    ews[] values = ews.values();
                    int length = values.length;
                    eztVar = this;
                    i2 = length;
                    i3 = 0;
                    ewsVarArr = values;
                    if (i3 < i2) {
                    }
                }
            }
        }
        ezfVar = new ezf(this, oeiVar);
        Object obj2 = ezfVar.c;
        oeq oeqVar2 = oeq.a;
        i = ezfVar.e;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(oei oeiVar) {
        ezh ezhVar;
        int i;
        List list;
        if (oeiVar instanceof ezh) {
            ezhVar = (ezh) oeiVar;
            int i2 = ezhVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ezhVar.c = i2 - Integer.MIN_VALUE;
                Object obj = ezhVar.a;
                oeq oeqVar = oeq.a;
                i = ezhVar.c;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj);
                            return obj;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = ezhVar.d;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    ezhVar.d = this;
                    ezhVar.c = 1;
                    obj = p(ezhVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                list = (List) obj;
                if (list.isEmpty()) {
                    return list;
                }
                ezhVar.d = null;
                ezhVar.c = 2;
                obj = this.q(ezhVar);
                if (obj == oeqVar) {
                    return oeqVar;
                }
                return obj;
            }
        }
        ezhVar = new ezh(this, oeiVar);
        Object obj2 = ezhVar.a;
        oeq oeqVar2 = oeq.a;
        i = ezhVar.c;
        if (i == 0) {
        }
        list = (List) obj2;
        if (list.isEmpty()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        if (n(r0) != r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091 A[LOOP:1: B:28:0x008b->B:30:0x0091, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(oei oeiVar) {
        ezq ezqVar;
        oeq oeqVar;
        int i;
        ArrayList arrayList;
        Object f;
        ezt eztVar;
        ArrayList arrayList2;
        if (oeiVar instanceof ezq) {
            ezqVar = (ezq) oeiVar;
            int i2 = ezqVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ezqVar.d = i2 - Integer.MIN_VALUE;
                Object obj = ezqVar.b;
                oeqVar = oeq.a;
                i = ezqVar.d;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            Object obj2 = ezqVar.a;
                            eztVar = ezqVar.e;
                            obr.k(obj);
                            arrayList2 = obj2;
                            ArrayList<ewl> arrayList3 = new ArrayList();
                            for (fcs fcsVar : (List) obj) {
                                ewl m = eztVar.m(fcsVar);
                                if (m != null) {
                                    arrayList3.add(m);
                                }
                            }
                            for (ewl ewlVar : arrayList3) {
                                arrayList2.add(ewlVar);
                            }
                            return arrayList2;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = ezqVar.a;
                    ezt eztVar2 = ezqVar.e;
                    obr.k(obj);
                    arrayList = obj3;
                    this = eztVar2;
                } else {
                    obr.k(obj);
                    arrayList = new ArrayList();
                    ezqVar.e = this;
                    ezqVar.a = arrayList;
                    ezqVar.d = 1;
                }
                fck fckVar = this.b;
                ezqVar.e = this;
                ezqVar.a = arrayList;
                ezqVar.d = 2;
                f = fckVar.f(ezqVar);
                if (f != oeqVar) {
                    eztVar = this;
                    arrayList2 = arrayList;
                    obj = f;
                    ArrayList<ewl> arrayList32 = new ArrayList();
                    while (r7.hasNext()) {
                    }
                    while (r7.hasNext()) {
                    }
                    return arrayList2;
                }
                return oeqVar;
            }
        }
        ezqVar = new ezq(this, oeiVar);
        Object obj4 = ezqVar.b;
        oeqVar = oeq.a;
        i = ezqVar.d;
        if (i == 0) {
        }
        fck fckVar2 = this.b;
        ezqVar.e = this;
        ezqVar.a = arrayList;
        ezqVar.d = 2;
        f = fckVar2.f(ezqVar);
        if (f != oeqVar) {
        }
        return oeqVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
        if (r8 != r1) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006e A[LOOP:0: B:19:0x0068->B:21:0x006e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(oei oeiVar) {
        ezr ezrVar;
        oeq oeqVar;
        int i;
        fck fckVar;
        ArrayList arrayList;
        List list;
        if (oeiVar instanceof ezr) {
            ezrVar = (ezr) oeiVar;
            int i2 = ezrVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ezrVar.d = i2 - Integer.MIN_VALUE;
                Object obj = ezrVar.b;
                oeqVar = oeq.a;
                i = ezrVar.d;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            list = (List) ezrVar.a;
                            obr.k(obj);
                            return obr.au(list);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (ezt) ezrVar.a;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    ooa b = this.l.b();
                    ezrVar.a = this;
                    ezrVar.d = 1;
                    obj = ogy.ao(b, new ArrayList(), ezrVar);
                }
                List<ewl> list2 = (List) obj;
                fckVar = this.b;
                ArrayList<fcs> arrayList2 = new ArrayList(obr.aC(list2));
                for (ewl ewlVar : list2) {
                    arrayList2.add(this.w(ewlVar));
                }
                arrayList = new ArrayList();
                for (fcs fcsVar : arrayList2) {
                    fcs v = this.v(fcsVar);
                    if (v != null) {
                        arrayList.add(v);
                    }
                }
                ezrVar.a = list2;
                ezrVar.d = 2;
                if (fckVar.h(arrayList, ezrVar) != oeqVar) {
                    list = list2;
                    return obr.au(list);
                }
                return oeqVar;
            }
        }
        ezrVar = new ezr(this, oeiVar);
        Object obj2 = ezrVar.b;
        oeqVar = oeq.a;
        i = ezrVar.d;
        if (i == 0) {
        }
        List<ewl> list22 = (List) obj2;
        fckVar = this.b;
        ArrayList<fcs> arrayList22 = new ArrayList(obr.aC(list22));
        while (r5.hasNext()) {
        }
        arrayList = new ArrayList();
        while (r4.hasNext()) {
        }
        ezrVar.a = list22;
        ezrVar.d = 2;
        if (fckVar.h(arrayList, ezrVar) != oeqVar) {
        }
        return oeqVar;
    }

    public final List r() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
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
            if (!this.g.isEmpty() && ((ewl) obr.aj(this.g)).b().compareTo(Instant.now()) > 0) {
                this.g.clear();
                ogl.s(this.c, null, null, new ezg(this, null), 3);
            }
            this.f.set(true);
            return this.g;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    public final void s(Set set, oft oftVar) {
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                for (Object obj : ((lds) this.p).b((ews) it.next())) {
                    oftVar.a(obj);
                }
            }
        } finally {
            readLock.unlock();
        }
    }

    public final void u(oft oftVar) {
        List r = r();
        ArrayList arrayList = new ArrayList();
        for (Object obj : r) {
            if (((Boolean) oftVar.a(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        Set t = t(arrayList);
        obr.aL(r(), oftVar);
        s(t, eyz.d);
    }
}
