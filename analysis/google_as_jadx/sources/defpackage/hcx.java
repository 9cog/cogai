package defpackage;

import android.content.ComponentName;
import android.graphics.Insets;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: hcx  reason: default package */
/* loaded from: classes.dex */
public final class hcx implements hcl {
    public static final /* synthetic */ int a = 0;
    private static final lph b = fmi.a;
    private static final long c = TimeUnit.SECONDS.convert(1, TimeUnit.DAYS);
    private final hcq d;
    private final hcz e;
    private final hdi i;
    private final hdo j;
    private final Optional k;
    private final hdy l;
    private hcn m;
    private hcp n;
    private long o;
    private long p;
    private long q;
    private long r;
    private int s;
    private ecm t;
    private final fqf v;
    private final ndp w;
    private pac x;
    private final ArrayList f = new ArrayList();
    private ggp u = new ggp((byte[]) null);
    private final HashMap g = new HashMap();
    private final HashMap h = new HashMap();

    /* JADX WARN: Type inference failed for: r6v11, types: [eda, java.lang.Object] */
    public hcx(hcz hczVar, hcq hcqVar, ndp ndpVar, hdi hdiVar, Optional optional, hdy hdyVar, fqf fqfVar) {
        this.e = hczVar;
        this.d = hcqVar;
        this.w = ndpVar;
        this.i = hdiVar;
        hcn hcnVar = new hcn(hdiVar.a(""));
        this.m = hcnVar;
        this.u.h("<ACTIVITY_EVENT>", hcnVar);
        int i = lgq.d;
        hcp hcpVar = new hcp(lmc.a);
        hcpVar.b();
        ((lpe) hcq.a.m().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/AnnotatorProcessorFactory", "createEmptyAnnotatorProcessor", 58, "AnnotatorProcessorFactory.java")).s("creating empty annotator graph");
        this.n = hcpVar;
        hdiVar.a.isPresent();
        this.j = new hdo(hdiVar.a.get().f(), "", hdiVar.c, hdiVar.b);
        this.k = optional;
        this.l = hdyVar;
        this.v = fqfVar;
        this.t = ecm.a;
    }

    private final synchronized bqu j(bqu bquVar, String str) {
        hda f = this.u.f(str);
        if (f == null) {
            return bquVar;
        }
        bqu d = f.d();
        while (r(d.b)) {
            String j = f.j();
            if (j == null) {
                ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "findTaskKey", 552, "PipelineImpl.java")).v("Could not find valid task key and component name in any parent of session %s, using original task key", str);
                return bquVar;
            }
            f = this.u.f(j);
            if (f == null) {
                ((lpe) b.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "findTaskKey", 561, "PipelineImpl.java")).v("Parent session %s is orphaned, using original task key", str);
                return bquVar;
            }
            d = f.d();
        }
        return d;
    }

    private final synchronized hda k(String str) {
        return this.u.f(str);
    }

    private final synchronized void l(final ComponentName componentName) {
        if (!r(componentName) && this.u.g().size() >= 99) {
            Stream filter = Collection.EL.stream(this.u.g()).filter(new Predicate() { // from class: hct
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    hda hdaVar = (hda) obj;
                    int i = hcx.a;
                    if (hdaVar.j() != null) {
                        if (hdaVar.d().b.equals(componentName) && (hdaVar instanceof hdh)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            });
            int i = lgq.d;
            List list = (List) filter.collect(led.a);
            int size = list.size() - 99;
            if (size > 0) {
                ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "cleanupChildSessionsOverLimit", 659, "PipelineImpl.java")).K("Removing %d tasks from the pipeline to avoid exceeding the maximum number of %d child sessions for component %s", Integer.valueOf(size), 100, componentName);
                Collection.EL.stream(list).sorted(new Comparator() { // from class: hcu
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        int i2 = hcx.a;
                        return Long.compare(((hda) obj).a(), ((hda) obj2).a());
                    }
                }).limit(size).map(new Function() { // from class: hcv
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((hda) obj).k();
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).forEach(new Consumer() { // from class: hcw
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        hcx.this.i((String) obj);
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
        }
    }

    private final synchronized void m(hda hdaVar) {
        HashMap hashMap;
        n();
        String k = hdaVar.k();
        hdo o = hdaVar.o();
        if (hdaVar.j() == null) {
            o.e();
            this.j.b(o);
            o.c();
        }
        Map map = (Map) this.g.get(hdaVar.d().b);
        if (map != null && map.containsKey(k) && (hashMap = (HashMap) this.h.get(hdaVar.d().b)) != null) {
            hashMap.put(k, Long.valueOf(SystemClock.elapsedRealtimeNanos()));
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [ehd, java.lang.Object] */
    private final void n() {
        this.k.isPresent();
        this.k.get().b(ehc.VISUAL_CORTEX);
    }

    private final synchronized void o(boolean z) {
        hdo hdoVar = this.j;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long convert = timeUnit.convert(hdoVar.l, TimeUnit.MICROSECONDS) + hdoVar.c.a(timeUnit);
        if (!z && convert < c) {
            return;
        }
        hdo hdoVar2 = this.m.a;
        this.j.b(hdoVar2);
        hdoVar2.e();
        hdoVar2.c();
        this.j.e();
        this.j.c();
        this.j.d();
    }

    private final void p() {
        hcp hcpVar;
        ecm ecmVar;
        synchronized (this) {
            if (this.f.isEmpty()) {
                return;
            }
            for (hda hdaVar : this.u.g()) {
                if ((hdaVar instanceof hdh) && ((hdh) hdaVar).h) {
                    return;
                }
            }
            ArrayList arrayList = new ArrayList(this.f);
            this.f.clear();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((bqs) arrayList.get(i)).b();
            }
            synchronized (this) {
                hcpVar = this.n;
                hcp a2 = this.d.a();
                this.n = a2;
                ecmVar = a2.c;
            }
            q(ecmVar);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((bqs) arrayList.get(i2)).a();
            }
            try {
                hcpVar.close();
            } catch (Exception e) {
                ((lpe) ((lpe) ((lpe) b.g()).i(e)).j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "tryUpdate", (char) 756, "PipelineImpl.java")).s("Failed to release current AnnotatorProcessor");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object, lab] */
    private final void q(ecm ecmVar) {
        java.util.Collection collection;
        if (this.x == null) {
            return;
        }
        this.t = ecmVar;
        ecm ecmVar2 = ecm.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        doz.g(this.t, arrayList);
        if (((hba) this.l.f()).b) {
            fqf fqfVar = this.v;
            if (fqfVar.d()) {
                collection = lmi.a;
            } else {
                collection = (lhz) fqfVar.a.a();
            }
            doz.g(ecm.a(collection), arrayList);
        }
        if (!((hba) this.l.f()).c.isEmpty()) {
            lgq lgqVar = ((hba) this.l.f()).c;
            if (lgqVar.size() == 1 && lgqVar.contains("*")) {
                this.t = ecm.a;
                pac pacVar = this.x;
                hgz.at(pacVar);
                ecm ecmVar3 = this.t;
                pacVar.B(ecmVar3.b, ecmVar3.c);
                return;
            }
            arrayList2.add(ecm.a(lgqVar));
        }
        this.t = doz.f(arrayList, arrayList2);
        pac pacVar2 = this.x;
        hgz.at(pacVar2);
        ecm ecmVar4 = this.t;
        pacVar2.B(ecmVar4.b, ecmVar4.c);
    }

    private static boolean r(ComponentName componentName) {
        if (componentName == null) {
            return true;
        }
        if (hgz.ay(componentName.getPackageName()) && hgz.ay(componentName.getClassName())) {
            return true;
        }
        return false;
    }

    private final synchronized void s(bqu bquVar, String str, String str2, bqp bqpVar) {
        hda hdaVar;
        hdo hdoVar;
        hdh r;
        n();
        if (bquVar == null) {
            ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "createTask", 484, "PipelineImpl.java")).v("Cannot create task without key for %s", str);
            return;
        }
        hdo hdoVar2 = null;
        if (str2 != null) {
            bquVar = j(bquVar, str2);
            hda f = this.u.f(str2);
            if (f instanceof hdh) {
                hdoVar2 = ((hdh) f).e;
            }
            hdaVar = f;
        } else {
            hdaVar = null;
        }
        if (hdoVar2 == null) {
            hdo a2 = this.i.a(bquVar.b.getPackageName());
            a2.d();
            hdoVar = a2;
        } else {
            hdoVar = hdoVar2;
        }
        if (((hba) this.l.f()).g) {
            bqp bqpVar2 = hdh.a;
            hdf hdfVar = new hdf();
            if (bqpVar == null) {
                bqpVar = hdh.a;
            }
            r = hdh.t(bquVar, str, hdfVar, bqpVar, hdoVar, hdaVar);
        } else {
            r = hdh.r(bquVar, str, bqpVar, hdoVar, hdaVar);
        }
        l(r.b.b);
        this.u.h(str, r);
        ((lpe) b.m().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "createTask", 519, "PipelineImpl.java")).G("TaskState.CREATED for %s/%s", bquVar, str);
        HashMap hashMap = (HashMap) this.g.get(bquVar.b);
        if (hashMap == null) {
            hashMap = new HashMap();
            this.g.put(bquVar.b, hashMap);
        }
        hashMap.put(str, Long.valueOf(SystemClock.elapsedRealtimeNanos()));
    }

    private final synchronized void t(String str, hda hdaVar, bqy bqyVar, dyt dytVar, dyw dywVar) {
        this.e.i(hdaVar, str);
        int i = 0;
        while (true) {
            lgq lgqVar = bqyVar.a;
            if (i < lgqVar.size()) {
                bqx bqxVar = (bqx) lgqVar.get(i);
                hcz hczVar = this.e;
                if (hczVar.d != bqxVar || hczVar.c != hdaVar || TextUtils.equals(hczVar.e, str)) {
                    hczVar.d = bqxVar;
                    hczVar.i(hdaVar, str);
                    hczVar.b.b();
                }
                if (bqxVar.a == bqw.VIEW_TREE_APPEARED) {
                    Trace.endAsyncSection("onContentCaptureEvent ViewTreeAppeared", (int) bqyVar.d);
                    Trace.beginSection("processViewTreeAppeared");
                    this.n.a(this.e, bqxVar, dytVar, dywVar);
                    Trace.endSection();
                } else {
                    this.n.a(this.e, bqxVar, dytVar, dywVar);
                }
                this.e.b.b();
                i++;
            } else {
                this.e.i(null, null);
            }
        }
    }

    @Override // defpackage.hcl
    public final synchronized void a() {
        hcz hczVar = this.e;
        hczVar.a.b();
        hczVar.b.b();
        hczVar.c = null;
        hczVar.d = null;
        for (hda hdaVar : this.u.g()) {
            m(hdaVar);
        }
        this.j.b(this.m.a);
        o(true);
        this.m = new hcn(this.i.a(""));
        ggp ggpVar = new ggp((byte[]) null);
        this.u = ggpVar;
        ggpVar.h("<ACTIVITY_EVENT>", this.m);
    }

    @Override // defpackage.hcl
    public final synchronized void b(String str) {
        for (hda hdaVar : this.u.g()) {
            if ((hdaVar instanceof hdh) && str.equals(hdaVar.d().b.getPackageName())) {
                ((lpe) b.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "clearByPackage", 295, "PipelineImpl.java")).v("clear annotations for visual task, taskKey=%s", hdaVar.d());
                hdaVar.n().b();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int, boolean] */
    @Override // defpackage.hcl
    public final synchronized void c(bqy bqyVar) {
        String str;
        brc v;
        hdo.f();
        lgq lgqVar = bqyVar.a;
        int size = lgqVar.size();
        int i = 0;
        while (true) {
            str = bqyVar.b;
            if (i >= size) {
                break;
            }
            bqx bqxVar = (bqx) lgqVar.get(i);
            if (bqxVar.a == bqw.SESSION_CREATED) {
                s(bqyVar.c, str, bqxVar.d, bqxVar.c);
            }
            i++;
        }
        hda k = k(str);
        this.m.r(bqyVar.c);
        ?? r1 = 1;
        if (k != null) {
            k.q(bqyVar.d);
            ((hdo) k.g()).e.e();
            for (int i2 = 0; i2 < size; i2++) {
                bqw bqwVar = ((bqx) lgqVar.get(i2)).a;
                if (bqwVar != bqw.VIEW_ADDED && bqwVar != bqw.VIEW_REMOVED && bqwVar != bqw.VIEW_TEXT_CHANGED && bqwVar != bqw.VIEW_TREE_APPEARING && bqwVar != bqw.VIEW_TREE_APPEARED && !bqx.b(bqwVar)) {
                    ((hdo) k.g()).n++;
                }
                ((hdo) k.g()).m++;
            }
        }
        this.s++;
        boolean z = k instanceof hdh;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        if (z) {
            hdh hdhVar = (hdh) k;
            lgq lgqVar2 = bqyVar.a;
            int i3 = 0;
            while (i3 < lgqVar2.size()) {
                bqx bqxVar2 = (bqx) lgqVar2.get(i3);
                bqw bqwVar2 = bqxVar2.a;
                if (bqwVar2 == bqw.CONTEXT_UPDATED) {
                    bqp bqpVar = bqxVar2.c;
                    if (bqpVar != null) {
                        bqp bqpVar2 = hdhVar.f;
                        bqo bqoVar = new bqo(bqpVar2);
                        String str2 = bqpVar.a;
                        if (str2 != null) {
                            bqoVar.a = str2;
                        }
                        Bundle bundle = bqpVar.c;
                        if (bundle != null) {
                            bqoVar.b = bundle;
                        }
                        IBinder iBinder = bqpVar.e;
                        if (iBinder != null) {
                            bqoVar.c = iBinder;
                        }
                        bqh bqhVar = bqpVar2.b;
                        bqh bqhVar2 = bqpVar.b;
                        if (bqhVar2 != null && bqhVar2.a()) {
                            bqhVar = bqhVar2;
                        }
                        bqoVar.c(bqhVar);
                        hdhVar.f = bqoVar.a();
                    }
                } else if (bqwVar2 == bqw.SESSION_RESUMED) {
                    if (hdhVar.j() == null) {
                        hdo hdoVar = hdhVar.e;
                        hdoVar.g.e();
                        hdoVar.d.e();
                    }
                    hdhVar.h = r1;
                    hdhVar.u();
                } else if (bqwVar2 == bqw.SESSION_PAUSED) {
                    if (hdhVar.j() == null) {
                        hdo hdoVar2 = hdhVar.e;
                        hdoVar2.d.f();
                        hdoVar2.g.f();
                    }
                    hdhVar.h = false;
                    if (!wr.w(hdhVar) && (v = wr.v(hdhVar)) != null) {
                        v.m(hdhVar.c);
                    }
                } else if (bqwVar2 == bqw.VIEW_INSETS_CHANGED) {
                    Insets insets = bqxVar2.j;
                    if (insets != null) {
                        Insets.NONE.equals(insets);
                    }
                } else {
                    bqi bqiVar = bqxVar2.f;
                    if (bqiVar != null) {
                        if (bqwVar2 == bqw.VIEW_REMOVED) {
                            hdg d = hdhVar.d.d(bqiVar);
                            if (d != null) {
                                hdhVar.e.t += r1;
                            }
                            if (d == null) {
                                ((lpe) hdd.a.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/UpdateProcessorImpl", "handleUpdate", 73, "UpdateProcessorImpl.java")).v("Remove for unknown node %s", bqiVar);
                            }
                        } else if (bqwVar2 == bqw.VIEW_ADDED) {
                            bqi bqiVar2 = bqxVar2.g;
                            brb brbVar = bqxVar2.h;
                            bqz bqzVar = bqxVar2.i;
                            hdhVar.e.s++;
                            hdhVar.d.e(bqiVar, bqiVar2, brbVar, bqzVar);
                        } else if (bqwVar2 == bqw.VIEW_TEXT_CHANGED) {
                            bqz bqzVar2 = bqxVar2.i;
                            hdhVar.e.u++;
                            if (hdhVar.d.b(bqiVar, bqzVar2) == null) {
                                ((lpe) hdd.a.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/UpdateProcessorImpl", "handleUpdate", 89, "UpdateProcessorImpl.java")).v("Update for unknown node %s", bqiVar);
                            }
                        }
                    }
                }
                i3++;
                r1 = 1;
            }
            long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - elapsedRealtimeNanos;
            brd g = k.g();
            ((hdo) g).j += elapsedRealtimeNanos2;
            ((hdo) g).h = Math.max(((hdo) g).h, elapsedRealtimeNanos2);
            this.q += elapsedRealtimeNanos2;
            if (this.o < elapsedRealtimeNanos2) {
                this.o = elapsedRealtimeNanos2;
            }
        } else if (k == null) {
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "processUpdates", 214, "PipelineImpl.java")).v(" --- unknown session: %s", str);
        }
        long elapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
        t(str, k, bqyVar, eqp.a, eqp.b);
        long elapsedRealtimeNanos4 = SystemClock.elapsedRealtimeNanos();
        long j = elapsedRealtimeNanos4 - elapsedRealtimeNanos;
        this.r += j;
        if (this.p < j) {
            this.p = j;
        }
        if (k != null) {
            ((hdo) k.g()).e.f();
            long j2 = elapsedRealtimeNanos4 - elapsedRealtimeNanos3;
            brd g2 = k.g();
            ((hdo) g2).k += j2;
            ((hdo) g2).i = Math.max(((hdo) g2).i, j2);
        }
        this.m.r(null);
        hdo.f();
        for (int i4 = 0; i4 < size; i4++) {
            if (((bqx) lgqVar.get(i4)).a == bqw.SESSION_DESTROYED) {
                i(str);
            }
        }
        o(false);
        p();
    }

    @Override // defpackage.hcl
    public final /* synthetic */ void d() {
        e(bqt.a);
    }

    @Override // defpackage.hcl
    public final synchronized void e(bqs bqsVar) {
        this.f.add(bqsVar);
        p();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.hcl
    public final synchronized boolean f(bqu bquVar, dyt dytVar, dyw dywVar) {
        hdh hdhVar;
        hdh hdhVar2 = null;
        loop0: while (true) {
            hdhVar = hdhVar2;
            for (hda hdaVar : this.u.a.values()) {
                if (hdaVar instanceof hdh) {
                    hdhVar2 = (hdh) hdaVar;
                    bqu bquVar2 = hdhVar2.b;
                    if (!bquVar.equals(bquVar2)) {
                        if (bquVar.c == -1 || bquVar2.c == -1) {
                            if (!bquVar.b.equals(bquVar2.b)) {
                                continue;
                            }
                        }
                    }
                    if (hdhVar != null && hdhVar2.g <= hdhVar.g) {
                    }
                }
            }
            break loop0;
        }
        if (hdhVar == null) {
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "requestProcessingAnnotation", 255, "PipelineImpl.java")).v("Cannot find task for the taskKey: %s", bquVar);
            return false;
        }
        bqv a2 = bqx.a();
        a2.c(bqw.EXTERNAL_PROCESS_REQUEST);
        bqx a3 = a2.a();
        htg a4 = bqy.a(hdhVar.c);
        a4.e(lgq.m(a3));
        t(hdhVar.c, hdhVar, a4.c(), dytVar, dywVar);
        return true;
    }

    @Override // defpackage.hcl
    public final synchronized void g(PrintWriter printWriter) {
        String str;
        if (this.x != null) {
            str = "connected (working)";
        } else {
            str = "NOT connected (ERROR!)";
        }
        printWriter.printf("Service connection: %s\n\n", str);
        for (hda hdaVar : this.u.g()) {
            hdaVar.s();
        }
        hcp hcpVar = this.n;
        lgy lgyVar = hcpVar.b;
        Map map = hcpVar.a;
        ecm ecmVar = hcpVar.c;
        printWriter.printf("---- Allowlisted packages (%d in total):%n", Integer.valueOf(ecmVar.b.size()));
        lgq x = lgq.x(ecmVar.b);
        int i = ((lmc) x).c;
        for (int i2 = 0; i2 < i; i2++) {
            printWriter.printf(" - %s/*%n", (String) x.get(i2));
        }
        printWriter.println();
        printWriter.printf("---- Allowlisted components (%d in total):%n", Integer.valueOf(ecmVar.c.size()));
        lnq it = ecmVar.c.iterator();
        while (it.hasNext()) {
            ComponentName componentName = (ComponentName) it.next();
            printWriter.printf(" - %s/%s%n", componentName.getPackageName(), componentName.getClassName());
        }
    }

    @Override // defpackage.hcl
    public final synchronized void h(pac pacVar) {
        this.x = pacVar;
        if (pacVar != null) {
            this.w.a = this;
            hcp a2 = this.d.a();
            this.n = a2;
            q(a2.c);
            this.j.d();
            return;
        }
        try {
            this.n.close();
        } catch (Exception e) {
            ((lpe) ((lpe) ((lpe) b.g()).i(e)).j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "setConnectorCallback", (char) 382, "PipelineImpl.java")).s("Failed to release AnnotatorProcessor");
        }
        this.j.e();
        this.w.a = null;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map, java.lang.Object] */
    public final synchronized void i(String str) {
        hda f = this.u.f(str);
        if (f != null) {
            lhz i = f.i();
            brc v = wr.v(f);
            ArrayList arrayList = new ArrayList(i);
            arrayList.add(f);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                brc brcVar = (brc) arrayList.get(i2);
                if (brcVar instanceof hdh) {
                    ggp ggpVar = this.u;
                    hda hdaVar = (hda) ggpVar.a.remove(brcVar.k());
                    if (hdaVar != null) {
                        if (v != null) {
                            v.m(hdaVar.k());
                        }
                        ((lpe) b.m().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl", "destroyTask", 599, "PipelineImpl.java")).G("TaskState.DESTROYED for %s/%s", hdaVar.d(), hdaVar.k());
                        m(hdaVar);
                    }
                }
            }
        }
    }
}
