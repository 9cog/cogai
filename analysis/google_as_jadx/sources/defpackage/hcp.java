package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hcp  reason: default package */
/* loaded from: classes.dex */
public final class hcp implements AutoCloseable {
    private static final lph d = fmi.a;
    public final Map a = new HashMap();
    public lgy b = lmh.a;
    public ecm c;
    private final lgq e;

    public hcp(lgq lgqVar) {
        int i = lgq.d;
        lgq lgqVar2 = lmc.a;
        this.e = lgqVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(hcz hczVar, bqx bqxVar, dyt dytVar, dyw dywVar) {
        boolean z;
        lgq lgqVar;
        hck hckVar = null;
        hczVar.f = null;
        hczVar.d(dytVar, dywVar);
        List h = hczVar.h();
        int i = 0;
        while (!h.isEmpty()) {
            int i2 = 0;
            while (true) {
                int i3 = 1;
                if (i2 >= h.size()) {
                    break;
                }
                dyt dytVar2 = (dyt) h.get(i2);
                int i4 = lgq.d;
                lgq lgqVar2 = lmc.a;
                if (hczVar.c != null) {
                    lgqVar2 = (lgq) this.b.getOrDefault(dytVar2.b, lgqVar2);
                }
                brd g = hczVar.a().g();
                int i5 = 0;
                while (i5 < lgqVar2.size()) {
                    brg brgVar = (brg) lgqVar2.get(i5);
                    if (brgVar.a instanceof brk) {
                        hck hckVar2 = (hck) this.a.get(brgVar);
                        brf brfVar = brgVar.c;
                        hczVar.f = hckVar2;
                        bre breVar = brgVar.a;
                        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                        ((brk) breVar).a(hczVar, bqxVar, dytVar2);
                        long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                        hczVar.f = hckVar;
                        ((hdo) g).o += i3;
                        if (hckVar2 != null) {
                            hckVar2.a += i3;
                            long micros = TimeUnit.NANOSECONDS.toMicros(elapsedRealtimeNanos2 - elapsedRealtimeNanos);
                            lgqVar = lgqVar2;
                            hckVar2.d += micros;
                            if (micros < 1000) {
                                hckVar2.b++;
                            }
                            i5++;
                            lgqVar2 = lgqVar;
                            hckVar = null;
                            i3 = 1;
                        }
                    }
                    lgqVar = lgqVar2;
                    i5++;
                    lgqVar2 = lgqVar;
                    hckVar = null;
                    i3 = 1;
                }
                i2++;
                hckVar = null;
            }
            h = hczVar.h();
            i++;
            if (i < 10000) {
                z = true;
            } else {
                z = false;
            }
            hgz.an(z, "Possible cycle detected.");
            hckVar = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        ecm ecmVar = ecm.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ldv ldvVar = new ldv();
        lgq lgqVar = this.e;
        int i = ((lmc) lgqVar).c;
        int i2 = 0;
        while (i2 < i) {
            bri briVar = (bri) lgqVar.get(i2);
            lgq lgqVar2 = briVar.a;
            int size = lgqVar2.size();
            int i3 = 0;
            while (i3 < size) {
                brg brgVar = (brg) lgqVar2.get(i3);
                lgq lgqVar3 = brgVar.b.a;
                int size2 = lgqVar3.size();
                int i4 = 0;
                while (i4 < size2) {
                    dyt dytVar = (dyt) lgqVar3.get(i4);
                    ldvVar.q(dytVar.b, brgVar);
                    ((lpe) d.m().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/AnnotatorProcessor", "setupAnnotators", 154, "AnnotatorProcessor.java")).G("Adding: %s -> %s", dytVar.b, brgVar);
                    i4++;
                    lgqVar = lgqVar;
                    i = i;
                    lgqVar2 = lgqVar2;
                    size = size;
                    lgqVar3 = lgqVar3;
                }
                brgVar.a.b();
                this.a.put(brgVar, new hck());
                i3++;
                lgqVar = lgqVar;
                i = i;
            }
            doz.g(briVar.b, arrayList);
            i2++;
            lgqVar = lgqVar;
        }
        this.b = lgy.h(new lkz(ldvVar.u(), new pac(new kza() { // from class: hco
            @Override // defpackage.kza
            public final Object a(Object obj) {
                return lgq.j((List) obj);
            }
        }, null)));
        this.c = doz.f(arrayList, arrayList2);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        int i = 0;
        while (true) {
            lgq lgqVar = this.e;
            if (i < ((lmc) lgqVar).c) {
                ((bri) lgqVar.get(i)).close();
                i++;
            } else {
                return;
            }
        }
    }
}
