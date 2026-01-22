package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ivl  reason: default package */
/* loaded from: classes.dex */
public final class ivl {
    public static final ilm a;
    public static final Object b;
    public static final Map c;
    public static final Map d;
    public static final imj e;
    public static final izc f;

    static {
        ilm ilmVar = new ilm(lzj.a);
        a = ilmVar;
        b = new Object();
        c = new HashMap();
        d = new HashMap();
        f = new izc(ilmVar);
        e = new ivk();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Throwable th) {
        StringBuilder sb = new StringBuilder();
        while (th != null) {
            if (sb.length() > 0) {
                sb.append(" >>>> ");
            }
            sb.append(th.getClass().getSimpleName());
            sb.append(":");
            sb.append(th.getMessage());
            th = th.getCause();
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:213:0x054b A[Catch: all -> 0x0554, TryCatch #14 {all -> 0x0554, blocks: (B:211:0x0523, B:213:0x054b, B:214:0x054e, B:194:0x04d5, B:196:0x04fb, B:197:0x04fe, B:217:0x0552), top: B:242:0x0014 }] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v78, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.util.Map, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(ivr ivrVar, idq idqVar, ivo ivoVar, long j, String str) {
        List list;
        lhz lhzVar;
        int i;
        int i2;
        lhz lhzVar2;
        int i3;
        lhz lhzVar3;
        lhz lhzVar4;
        List list2;
        int i4;
        lhz lhzVar5;
        int i5;
        int i6;
        List list3;
        lhz lhzVar6;
        int i7;
        int i8;
        int i9;
        List<iom> list4;
        Object obj;
        lhz lhzVar7;
        Iterator it;
        int i10;
        final man H;
        int a2;
        ivo ivoVar2 = ivoVar;
        int i11 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        hgz.aa(i11 > 0);
        Object obj2 = b;
        synchronized (obj2) {
            try {
                if (ivoVar2 != null) {
                    try {
                        f.b.put(ivoVar2.e, ivoVar2);
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                List emptyList = Collections.emptyList();
                Set emptySet = Collections.emptySet();
                try {
                    List<iom> unmodifiableList = DesugarCollections.unmodifiableList(idqVar.b(false));
                    try {
                        Iterator it2 = f.d.values().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                i4 = 0;
                                break;
                            }
                            ity ityVar = (ity) it2.next();
                            if (!ityVar.b()) {
                                i4 = ityVar.a.a();
                                break;
                            }
                        }
                        HashMap hashMap = new HashMap();
                        int i12 = i4;
                        for (iom iomVar : unmodifiableList) {
                            if (!f.e(iomVar.l()) && (a2 = iomVar.a()) >= i12) {
                                if (a2 > i12) {
                                    hashMap.clear();
                                    i12 = a2;
                                }
                                imh a3 = ivp.a(iomVar);
                                List list5 = (List) hashMap.get(a3);
                                if (list5 == null) {
                                    list5 = new ArrayList();
                                    hashMap.put(a3, list5);
                                }
                                list5.add(iomVar);
                            }
                        }
                        lhx lhxVar = new lhx();
                        for (List list6 : hashMap.values()) {
                            lhxVar.i(list6);
                        }
                        lhz f2 = lhxVar.f();
                        try {
                            if (hashMap.isEmpty()) {
                                list4 = unmodifiableList;
                                obj = obj2;
                                lhzVar7 = f2;
                                i = 0;
                                i2 = 0;
                                i3 = 0;
                            } else {
                                try {
                                    int a4 = ((iom) ((List) hashMap.values().iterator().next()).get(0)).a();
                                    if (a4 > i4) {
                                        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "schedule", 485, "ScheduledDownloadManager.java")).x("Preempting all active downloads with lower priority of %d, incoming priority: %d", i4, a4);
                                        izc izcVar = f;
                                        for (ity ityVar2 : izcVar.d.values()) {
                                            ityVar2.a(itq.PREEMPTED, (ilm) izcVar.a);
                                        }
                                        i5 = izcVar.d.size();
                                    } else {
                                        i5 = 0;
                                    }
                                    try {
                                        Iterator it3 = f.b.values().iterator();
                                        ArrayList arrayList = null;
                                        i7 = 0;
                                        while (it3.hasNext()) {
                                            final ivo ivoVar3 = (ivo) it3.next();
                                            i6 = i5;
                                            try {
                                                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "downloadForActiveTasks", 762, "ScheduledDownloadManager.java")).v("Requesting downloads for params: %s", ivoVar3.e);
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                } else {
                                                    arrayList.clear();
                                                }
                                                ArrayList arrayList2 = arrayList;
                                                imh imhVar = ivoVar3.e;
                                                List list7 = (List) hashMap.get(imhVar);
                                                if (list7 != null) {
                                                    int size = arrayList2.size();
                                                    Iterator it4 = list7.iterator();
                                                    while (it4.hasNext()) {
                                                        Iterator it5 = it3;
                                                        final iom iomVar2 = (iom) it4.next();
                                                        Object obj3 = obj2;
                                                        try {
                                                            long j2 = iomVar2.e;
                                                            if (j2 <= j) {
                                                                try {
                                                                    it = it4;
                                                                    lhzVar6 = f2;
                                                                    try {
                                                                        ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "downloadForActiveTasks", 779, "ScheduledDownloadManager.java")).v("Requested download details: %s", iomVar2);
                                                                        try {
                                                                            a.c(new ihn() { // from class: ivj
                                                                                @Override // defpackage.ihn
                                                                                public final void a(Object obj4) {
                                                                                    int i13 = r2;
                                                                                    if (i13 != 0) {
                                                                                        if (i13 != 1) {
                                                                                            ilm ilmVar = ivl.a;
                                                                                            ((ivg) obj4).q((Throwable) iomVar2);
                                                                                            return;
                                                                                        }
                                                                                        ilm ilmVar2 = ivl.a;
                                                                                        ((ivg) obj4).q((Throwable) iomVar2);
                                                                                        return;
                                                                                    }
                                                                                    ilm ilmVar3 = ivl.a;
                                                                                    iom iomVar3 = (iom) iomVar2;
                                                                                    iomVar3.f();
                                                                                    ((ivg) obj4).u(iomVar3.i(), iomVar3.g());
                                                                                }
                                                                            });
                                                                            final String l = iomVar2.l();
                                                                            iri iriVar = ivoVar3.a;
                                                                            list3 = unmodifiableList;
                                                                            try {
                                                                                i10 = i11;
                                                                                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "addActiveDownload", 184, "ScheduledDownloadManager.java")).v("Adding download to active list: %s", iomVar2.l());
                                                                                synchronized (b) {
                                                                                    izc izcVar2 = f;
                                                                                    ity ityVar3 = new ity(iomVar2, iriVar);
                                                                                    hgz.am(izcVar2.b.containsKey(ityVar3.b));
                                                                                    izcVar2.d.put(ityVar3.a.l(), ityVar3);
                                                                                }
                                                                                try {
                                                                                    iri iriVar2 = ivoVar3.a;
                                                                                    ily d2 = ily.d(iomVar2.l());
                                                                                    inn p = ino.p();
                                                                                    p.l(((ikq) d2).a);
                                                                                    p.k(((ikq) d2).b);
                                                                                    p.a = iomVar2.g();
                                                                                    lgq i13 = iomVar2.i();
                                                                                    int size2 = i13.size();
                                                                                    for (int i14 = 0; i14 < size2; i14++) {
                                                                                        try {
                                                                                            p.d((String) i13.get(i14));
                                                                                        } catch (Throwable th2) {
                                                                                            th = th2;
                                                                                            ivoVar2 = ivoVar;
                                                                                            i2 = i6;
                                                                                            lhzVar2 = lhzVar6;
                                                                                            list = list3;
                                                                                            i = 0;
                                                                                            i3 = 0;
                                                                                            lhzVar3 = lhzVar2;
                                                                                            c(ivoVar, str, list, lhzVar3, i, i2, i3);
                                                                                            izc izcVar3 = f;
                                                                                            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "schedule", 510, "ScheduledDownloadManager.java")).v("Active after scheduling: %s", izcVar3.b());
                                                                                            if (ivoVar2 != null) {
                                                                                                izcVar3.d(ivoVar2);
                                                                                            }
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    H = iriVar2.d(p.a(), new ind(ikz.a, true != iomVar2.q() ? 2 : 1, true != iomVar2.o() ? 2 : 1, true != iomVar2.p() ? 2 : 1, true != iomVar2.n() ? 2 : 1, iomVar2.b()), iomVar2.j());
                                                                                } catch (IllegalStateException | NullPointerException e2) {
                                                                                    H = mgb.H(e2);
                                                                                }
                                                                                man[] manVarArr = new man[1];
                                                                                manVarArr[0] = H;
                                                                                lxz.h(mgb.T(manVarArr).a(new Callable() { // from class: ivm
                                                                                    /* JADX WARN: Removed duplicated region for block: B:107:0x020d A[Catch: all -> 0x032f, TRY_ENTER, TryCatch #3 {, blocks: (B:32:0x00b1, B:34:0x00bd, B:36:0x00c9, B:37:0x00cc, B:41:0x00d6, B:47:0x00e9, B:49:0x00ed, B:51:0x00f6, B:58:0x014d, B:60:0x015a, B:64:0x0166, B:90:0x01d3, B:107:0x020d, B:110:0x0219, B:113:0x022d, B:115:0x0237, B:118:0x023f, B:119:0x0258, B:139:0x0323, B:122:0x026f, B:123:0x0292, B:125:0x0294, B:126:0x02aa, B:127:0x02ab, B:111:0x0221, B:130:0x02b6, B:133:0x02c9, B:138:0x02d5, B:136:0x02cf, B:52:0x0118, B:53:0x0123), top: B:151:0x00b1, inners: #0 }] */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:128:0x02b0  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:151:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:21:0x0095  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:22:0x0097  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:66:0x019c  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:67:0x019f  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:70:0x01a5  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:73:0x01ad  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:76:0x01b3  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:77:0x01b6  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:80:0x01bc  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:81:0x01bf  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:84:0x01c5  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:85:0x01c8  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:88:0x01ce  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:89:0x01d1  */
                                                                                    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.Object, iod] */
                                                                                    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.Map, java.lang.Object] */
                                                                                    /* JADX WARN: Type inference failed for: r15v3, types: [java.util.Map, java.lang.Object] */
                                                                                    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, iod] */
                                                                                    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, iod] */
                                                                                    @Override // java.util.concurrent.Callable
                                                                                    /*
                                                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                                                    */
                                                                                    public final Object call() {
                                                                                        ini iniVar;
                                                                                        Throwable t;
                                                                                        long currentTimeMillis;
                                                                                        boolean z;
                                                                                        boolean z2;
                                                                                        boolean z3;
                                                                                        boolean z4;
                                                                                        boolean z5;
                                                                                        ivc ivcVar;
                                                                                        boolean z6;
                                                                                        long j3;
                                                                                        boolean z7;
                                                                                        boolean t2;
                                                                                        String str2;
                                                                                        String str3;
                                                                                        String str4;
                                                                                        String str5;
                                                                                        String str6;
                                                                                        String str7;
                                                                                        boolean z8;
                                                                                        boolean z9;
                                                                                        idq idqVar2;
                                                                                        ini iniVar2;
                                                                                        Throwable th3;
                                                                                        String str8 = l;
                                                                                        try {
                                                                                            iniVar = (ini) mgb.P(H);
                                                                                            try {
                                                                                                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadTask", "download", 99, "ScheduledDownloadTask.java")).v("Download completed successfully: %s", str8);
                                                                                                t = null;
                                                                                            } catch (Throwable th4) {
                                                                                                th = th4;
                                                                                                iom iomVar3 = iomVar2;
                                                                                                t = hfc.t(th);
                                                                                                boolean z10 = t instanceof iqw;
                                                                                                ily f3 = iomVar3.f();
                                                                                                if (z10 && ((iqw) t).a()) {
                                                                                                    ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/packs/PackUtil", "logDownloadError", 54, "PackUtil.java")).v("Download for %s was canceled", f3.e());
                                                                                                } else {
                                                                                                    ((lpe) ((lpe) ((lpe) ilj.a.h()).i(t)).j("com/google/android/libraries/micore/superpacks/packs/PackUtil", "logDownloadError", 56, "PackUtil.java")).v("Error downloading: %s", f3.e());
                                                                                                }
                                                                                                ivo ivoVar4 = ivo.this;
                                                                                                currentTimeMillis = System.currentTimeMillis();
                                                                                                if (t == null) {
                                                                                                }
                                                                                                if (iniVar == null) {
                                                                                                }
                                                                                                if (z == z2) {
                                                                                                }
                                                                                                ilm ilmVar = ivl.a;
                                                                                                hgz.aa(z3);
                                                                                                if (currentTimeMillis <= 0) {
                                                                                                }
                                                                                                hgz.aa(z4);
                                                                                                synchronized (ivl.b) {
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th5) {
                                                                                            th = th5;
                                                                                            iniVar = null;
                                                                                        }
                                                                                        ivo ivoVar42 = ivo.this;
                                                                                        currentTimeMillis = System.currentTimeMillis();
                                                                                        if (t == null) {
                                                                                            z = false;
                                                                                        } else {
                                                                                            z = true;
                                                                                        }
                                                                                        if (iniVar == null) {
                                                                                            z2 = false;
                                                                                        } else {
                                                                                            z2 = true;
                                                                                        }
                                                                                        if (z == z2) {
                                                                                            z3 = true;
                                                                                        } else {
                                                                                            z3 = false;
                                                                                        }
                                                                                        ilm ilmVar2 = ivl.a;
                                                                                        hgz.aa(z3);
                                                                                        if (currentTimeMillis <= 0) {
                                                                                            z4 = true;
                                                                                        } else {
                                                                                            z4 = false;
                                                                                        }
                                                                                        hgz.aa(z4);
                                                                                        synchronized (ivl.b) {
                                                                                            izc izcVar4 = ivl.f;
                                                                                            ity ityVar4 = (ity) izcVar4.d.remove(str8);
                                                                                            if (ityVar4 != null) {
                                                                                                ivo ivoVar5 = (ivo) izcVar4.b.get(ityVar4.b);
                                                                                                if (ivoVar5 != null) {
                                                                                                    izcVar4.d(ivoVar5);
                                                                                                }
                                                                                            }
                                                                                            hgz.at(ityVar4);
                                                                                            iom iomVar4 = ityVar4.a;
                                                                                            if (t == null) {
                                                                                                z5 = true;
                                                                                            } else {
                                                                                                z5 = false;
                                                                                            }
                                                                                            boolean containsKey = ivl.d.containsKey(str8);
                                                                                            boolean b2 = ityVar4.b();
                                                                                            ivc ivcVar2 = ivoVar42.d;
                                                                                            if (t != null) {
                                                                                                if (ivcVar2 != null) {
                                                                                                    Throwable th6 = t;
                                                                                                    while (th6 != null) {
                                                                                                        if ((th6 instanceof iqw) && ((iqw) th6).b()) {
                                                                                                            ivcVar = ivcVar2;
                                                                                                            ((lpe) ((lpe) ilj.a.l().i(t)).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "isPermanentFailure", 887, "ScheduledDownloadManager.java")).s("Failure is permanent");
                                                                                                        } else {
                                                                                                            th6 = th6.getCause();
                                                                                                            ivcVar2 = ivcVar2;
                                                                                                        }
                                                                                                    }
                                                                                                    ivcVar = ivcVar2;
                                                                                                    ((lpe) ((lpe) ilj.a.l().i(t)).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "isPermanentFailure", 892, "ScheduledDownloadManager.java")).s("Failure is NOT permanent");
                                                                                                } else {
                                                                                                    ivcVar = ivcVar2;
                                                                                                }
                                                                                                z6 = true;
                                                                                                ioo iooVar = iomVar4.b;
                                                                                                j3 = ((ioa) iooVar).l;
                                                                                                if (j3 <= 0 && currentTimeMillis > ((ioa) iooVar).e + j3) {
                                                                                                    z7 = true;
                                                                                                } else {
                                                                                                    z7 = false;
                                                                                                }
                                                                                                t2 = ina.t(iomVar4.b());
                                                                                                itq itqVar = ityVar4.c;
                                                                                                itq itqVar2 = itq.JOB_STOPPED;
                                                                                                ini iniVar3 = iniVar;
                                                                                                Throwable th7 = t;
                                                                                                lpe lpeVar = (lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "onStopped", 345, "ScheduledDownloadManager.java");
                                                                                                String e3 = iomVar4.f().e();
                                                                                                if (!z5) {
                                                                                                    str2 = "succeeded";
                                                                                                } else {
                                                                                                    str2 = "failed";
                                                                                                }
                                                                                                String str9 = str2;
                                                                                                if (z5) {
                                                                                                    if (z6) {
                                                                                                        str3 = " (permanent)";
                                                                                                    } else {
                                                                                                        str3 = " (retriable)";
                                                                                                    }
                                                                                                } else {
                                                                                                    str3 = "";
                                                                                                }
                                                                                                String str10 = str3;
                                                                                                if (!containsKey) {
                                                                                                    str4 = " cancelled";
                                                                                                } else {
                                                                                                    str4 = "";
                                                                                                }
                                                                                                String str11 = str4;
                                                                                                if (!b2) {
                                                                                                    str5 = " paused";
                                                                                                } else {
                                                                                                    str5 = "";
                                                                                                }
                                                                                                String str12 = str5;
                                                                                                if (!z7) {
                                                                                                    str6 = " expired";
                                                                                                } else {
                                                                                                    str6 = "";
                                                                                                }
                                                                                                String str13 = str6;
                                                                                                if (!t2) {
                                                                                                    str7 = " foreground";
                                                                                                } else {
                                                                                                    str7 = "";
                                                                                                }
                                                                                                lpeVar.P("Download stopped: %s, %s%s%s%s%s%s, size: %s", e3, str9, str10, str11, str12, str13, str7, ina.j(((ikq) iomVar4.f()).a, Long.valueOf(iomVar4.j().length())));
                                                                                                if (z5 && !containsKey && !z7 && ((!z6 || b2) && (!t2 || itqVar != itqVar2))) {
                                                                                                    z8 = false;
                                                                                                } else {
                                                                                                    z8 = true;
                                                                                                }
                                                                                                if (z8 && !b2) {
                                                                                                    z9 = true;
                                                                                                } else {
                                                                                                    z9 = false;
                                                                                                }
                                                                                                idqVar2 = ivoVar42.g;
                                                                                                if (!z8) {
                                                                                                    mbc mbcVar = (mbc) ivl.c.remove(str8);
                                                                                                    if (mbcVar != null) {
                                                                                                        if (th7 != null) {
                                                                                                            th3 = th7;
                                                                                                            mbcVar.n(th3);
                                                                                                            iniVar2 = iniVar3;
                                                                                                        } else {
                                                                                                            iniVar2 = iniVar3;
                                                                                                            th3 = th7;
                                                                                                            mbcVar.d(iniVar2);
                                                                                                        }
                                                                                                    } else {
                                                                                                        iniVar2 = iniVar3;
                                                                                                        th3 = th7;
                                                                                                    }
                                                                                                    mbc mbcVar2 = (mbc) ivl.d.remove(str8);
                                                                                                    if (mbcVar2 != null) {
                                                                                                        mbcVar2.d(null);
                                                                                                    }
                                                                                                    if (mbcVar == null && mbcVar2 == null) {
                                                                                                        String a5 = ivl.a(th3);
                                                                                                        ContentValues contentValues = new ContentValues(2);
                                                                                                        contentValues.put("completed", (Integer) 1);
                                                                                                        contentValues.put("failure", a5);
                                                                                                        try {
                                                                                                            int update = idqVar2.a.getReadableDatabase().update("pending_downloads", contentValues, "download_id=?", new String[]{str8});
                                                                                                            if (update != 1) {
                                                                                                                ?? r1 = idqVar2.a;
                                                                                                                IOException iOException = new IOException("SqlitePendingDownloadQueue#setCompleted, SQL update failed, download: " + str8 + ", updated: " + update);
                                                                                                                r1.a(iOException);
                                                                                                                throw iOException;
                                                                                                            }
                                                                                                        } catch (SQLiteException e4) {
                                                                                                            ?? r12 = idqVar2.a;
                                                                                                            IOException iOException2 = new IOException(String.format(Locale.US, "SqlitePendingDownloadQueue#setCompleted, SQL update failed, download: %s.", str8), e4);
                                                                                                            r12.a(iOException2);
                                                                                                            throw iOException2;
                                                                                                        }
                                                                                                    } else {
                                                                                                        idqVar2.c(str8);
                                                                                                    }
                                                                                                } else {
                                                                                                    iniVar2 = iniVar3;
                                                                                                    if (z9) {
                                                                                                        hgz.at(ivcVar);
                                                                                                        TimeUnit timeUnit = TimeUnit.SECONDS;
                                                                                                        long j4 = iomVar4.f;
                                                                                                        long j5 = ivcVar.c;
                                                                                                        long j6 = 30;
                                                                                                        while (true) {
                                                                                                            if (j4 > 0) {
                                                                                                                j6 += j6;
                                                                                                                if (j6 >= j5) {
                                                                                                                    break;
                                                                                                                }
                                                                                                                j4--;
                                                                                                            } else {
                                                                                                                j5 = j6;
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        long millis = timeUnit.toMillis(j5 + ivc.b.nextInt(10));
                                                                                                        iomVar4.f++;
                                                                                                        long j7 = currentTimeMillis + millis;
                                                                                                        iomVar4.m(j7);
                                                                                                        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "updateDownloadRetry", 907, "ScheduledDownloadManager.java")).K("Setting next retry time for %s to %s (%d ms from now)", iomVar4.f().e(), ina.e(j7), Long.valueOf(millis));
                                                                                                        iomVar4.d = ivl.a(th7);
                                                                                                        idqVar2.d(iomVar4);
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                ivcVar = ivcVar2;
                                                                                                t = null;
                                                                                            }
                                                                                            z6 = false;
                                                                                            ioo iooVar2 = iomVar4.b;
                                                                                            j3 = ((ioa) iooVar2).l;
                                                                                            if (j3 <= 0) {
                                                                                            }
                                                                                            z7 = false;
                                                                                            t2 = ina.t(iomVar4.b());
                                                                                            itq itqVar3 = ityVar4.c;
                                                                                            itq itqVar22 = itq.JOB_STOPPED;
                                                                                            ini iniVar32 = iniVar;
                                                                                            Throwable th72 = t;
                                                                                            lpe lpeVar2 = (lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "onStopped", 345, "ScheduledDownloadManager.java");
                                                                                            String e32 = iomVar4.f().e();
                                                                                            if (!z5) {
                                                                                            }
                                                                                            String str92 = str2;
                                                                                            if (z5) {
                                                                                            }
                                                                                            String str102 = str3;
                                                                                            if (!containsKey) {
                                                                                            }
                                                                                            String str112 = str4;
                                                                                            if (!b2) {
                                                                                            }
                                                                                            String str122 = str5;
                                                                                            if (!z7) {
                                                                                            }
                                                                                            String str132 = str6;
                                                                                            if (!t2) {
                                                                                            }
                                                                                            lpeVar2.P("Download stopped: %s, %s%s%s%s%s%s, size: %s", e32, str92, str102, str112, str122, str132, str7, ina.j(((ikq) iomVar4.f()).a, Long.valueOf(iomVar4.j().length())));
                                                                                            if (z5) {
                                                                                            }
                                                                                            z8 = true;
                                                                                            if (z8) {
                                                                                            }
                                                                                            z9 = false;
                                                                                            idqVar2 = ivoVar42.g;
                                                                                            if (!z8) {
                                                                                            }
                                                                                        }
                                                                                        ivl.b(ivoVar42.b, idqVar2, null, currentTimeMillis, "download stopped");
                                                                                        return iniVar2;
                                                                                    }
                                                                                }, ivoVar3.c), Throwable.class, new lzc() { // from class: ivn
                                                                                    @Override // defpackage.lzc
                                                                                    public final man a(Object obj4) {
                                                                                        ((lpe) ((lpe) ((lpe) ilj.a.g()).i((Throwable) obj4)).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadTask", "download", 123, "ScheduledDownloadTask.java")).v("Download %s failed to stop", iom.this.f().e());
                                                                                        return mgb.I(new ini(null));
                                                                                    }
                                                                                }, ivoVar3.c);
                                                                                arrayList2.add(iomVar2);
                                                                                i7++;
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                ivoVar2 = ivoVar;
                                                                                i2 = i6;
                                                                                lhzVar2 = lhzVar6;
                                                                                list = list3;
                                                                                i = 0;
                                                                                i3 = 0;
                                                                                lhzVar3 = lhzVar2;
                                                                                c(ivoVar, str, list, lhzVar3, i, i2, i3);
                                                                                izc izcVar32 = f;
                                                                                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "schedule", 510, "ScheduledDownloadManager.java")).v("Active after scheduling: %s", izcVar32.b());
                                                                                if (ivoVar2 != null) {
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            list3 = unmodifiableList;
                                                                        }
                                                                    } catch (Throwable th5) {
                                                                        th = th5;
                                                                        list3 = unmodifiableList;
                                                                    }
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    list3 = unmodifiableList;
                                                                    lhzVar6 = f2;
                                                                }
                                                            } else {
                                                                i10 = i11;
                                                                list3 = unmodifiableList;
                                                                lhzVar6 = f2;
                                                                it = it4;
                                                                ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "downloadForActiveTasks", 795, "ScheduledDownloadManager.java")).K("Skipping download: %s, next retry: %s, now: %s", iomVar2.f().e(), ina.e(j2), ina.e(j));
                                                            }
                                                            it3 = it5;
                                                            obj2 = obj3;
                                                            it4 = it;
                                                            f2 = lhzVar6;
                                                            unmodifiableList = list3;
                                                            i11 = i10;
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            list3 = unmodifiableList;
                                                            lhzVar6 = f2;
                                                            ivoVar2 = ivoVar;
                                                            i2 = i6;
                                                            lhzVar2 = lhzVar6;
                                                            list = list3;
                                                            i = 0;
                                                            i3 = 0;
                                                            lhzVar3 = lhzVar2;
                                                            c(ivoVar, str, list, lhzVar3, i, i2, i3);
                                                            izc izcVar322 = f;
                                                            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "schedule", 510, "ScheduledDownloadManager.java")).v("Active after scheduling: %s", izcVar322.b());
                                                            if (ivoVar2 != null) {
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    Iterator it6 = it3;
                                                    int i15 = i11;
                                                    List list8 = unmodifiableList;
                                                    Object obj4 = obj2;
                                                    lhz lhzVar8 = f2;
                                                    if (arrayList2.size() > size) {
                                                        ivrVar.b(imhVar);
                                                    }
                                                    list7.removeAll(arrayList2);
                                                    if (list7.isEmpty()) {
                                                        hashMap.remove(imhVar);
                                                    }
                                                    arrayList = arrayList2;
                                                    i5 = i6;
                                                    it3 = it6;
                                                    obj2 = obj4;
                                                    f2 = lhzVar8;
                                                    unmodifiableList = list8;
                                                    i11 = i15;
                                                } else {
                                                    arrayList = arrayList2;
                                                    i5 = i6;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                list3 = unmodifiableList;
                                                lhzVar6 = f2;
                                                ivoVar2 = ivoVar;
                                                i2 = i6;
                                                lhzVar2 = lhzVar6;
                                                list = list3;
                                                i = 0;
                                                i3 = 0;
                                                lhzVar3 = lhzVar2;
                                                c(ivoVar, str, list, lhzVar3, i, i2, i3);
                                                izc izcVar3222 = f;
                                                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "schedule", 510, "ScheduledDownloadManager.java")).v("Active after scheduling: %s", izcVar3222.b());
                                                if (ivoVar2 != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        i8 = i5;
                                        i9 = i11;
                                        list4 = unmodifiableList;
                                        obj = obj2;
                                        lhzVar7 = f2;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        i6 = i5;
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    list2 = unmodifiableList;
                                    lhzVar5 = f2;
                                    ivoVar2 = ivoVar;
                                    lhzVar = lhzVar5;
                                    list = list2;
                                    i = 0;
                                    i2 = 0;
                                    lhzVar2 = lhzVar;
                                    i3 = 0;
                                    lhzVar3 = lhzVar2;
                                    c(ivoVar, str, list, lhzVar3, i, i2, i3);
                                    izc izcVar32222 = f;
                                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "schedule", 510, "ScheduledDownloadManager.java")).v("Active after scheduling: %s", izcVar32222.b());
                                    if (ivoVar2 != null) {
                                    }
                                    throw th;
                                }
                                try {
                                    try {
                                        int i16 = 0;
                                        for (imh imhVar2 : hashMap.keySet()) {
                                            if (!ivrVar.d(imhVar2)) {
                                                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "scheduleForPending", 719, "ScheduledDownloadManager.java")).v("The scheduler will not schedule downloads for the unsupported scheduling parameter %s", imhVar2);
                                            } else {
                                                Collection<iom> collection = (Collection) hashMap.get(imhVar2);
                                                hgz.aa(i9 > 0);
                                                long j3 = Long.MAX_VALUE;
                                                for (iom iomVar3 : collection) {
                                                    long j4 = iomVar3.e - j;
                                                    if (j4 < j3) {
                                                        j3 = j4;
                                                    }
                                                }
                                                if (j3 < 0) {
                                                    j3 = 0;
                                                }
                                                int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(j3);
                                                ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "scheduleForPending", 731, "ScheduledDownloadManager.java")).K("Scheduling job with delay of %ds for %s, %d candidates", Integer.valueOf(seconds), imhVar2, Integer.valueOf(collection.size()));
                                                ivrVar.c(imhVar2, seconds);
                                                i16 += collection.size();
                                            }
                                        }
                                        i3 = i16;
                                        i = i7;
                                        i2 = i8;
                                    } catch (ivq e3) {
                                        a.c(new ihn() { // from class: ivj
                                            @Override // defpackage.ihn
                                            public final void a(Object obj42) {
                                                int i132 = r2;
                                                if (i132 != 0) {
                                                    if (i132 != 1) {
                                                        ilm ilmVar = ivl.a;
                                                        ((ivg) obj42).q((Throwable) e3);
                                                        return;
                                                    }
                                                    ilm ilmVar2 = ivl.a;
                                                    ((ivg) obj42).q((Throwable) e3);
                                                    return;
                                                }
                                                ilm ilmVar3 = ivl.a;
                                                iom iomVar32 = (iom) e3;
                                                iomVar32.f();
                                                ((ivg) obj42).u(iomVar32.i(), iomVar32.g());
                                            }
                                        });
                                        throw e3;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    ivoVar2 = ivoVar;
                                    i = i7;
                                    i2 = i8;
                                    lhzVar2 = lhzVar7;
                                    list = list4;
                                    i3 = 0;
                                    lhzVar3 = lhzVar2;
                                    c(ivoVar, str, list, lhzVar3, i, i2, i3);
                                    izc izcVar322222 = f;
                                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "schedule", 510, "ScheduledDownloadManager.java")).v("Active after scheduling: %s", izcVar322222.b());
                                    if (ivoVar2 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            list2 = unmodifiableList;
                            lhzVar5 = f2;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        list2 = unmodifiableList;
                        lhzVar = lhzVar4;
                    }
                } catch (Throwable th14) {
                    th = th14;
                    list = emptyList;
                    lhzVar = emptySet;
                }
                try {
                    HashSet<imh> hashSet = new HashSet(ivp.a);
                    for (iom iomVar4 : list4) {
                        hashSet.remove(ivp.a(iomVar4));
                    }
                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "cancelTasks", 581, "ScheduledDownloadManager.java")).v("Canceling download tasks with no pending downloads: %s", hashSet);
                    for (imh imhVar3 : hashSet) {
                        try {
                            ivrVar.a(imhVar3);
                        } catch (iua e4) {
                            ((lpe) ((lpe) ((lpe) ilj.a.h()).i(e4)).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "cancelTasks", 586, "ScheduledDownloadManager.java")).v("Failed to cancel job for params: %s", imhVar3);
                            a.c(new ihn() { // from class: ivj
                                @Override // defpackage.ihn
                                public final void a(Object obj42) {
                                    int i132 = r2;
                                    if (i132 != 0) {
                                        if (i132 != 1) {
                                            ilm ilmVar = ivl.a;
                                            ((ivg) obj42).q((Throwable) e4);
                                            return;
                                        }
                                        ilm ilmVar2 = ivl.a;
                                        ((ivg) obj42).q((Throwable) e4);
                                        return;
                                    }
                                    ilm ilmVar3 = ivl.a;
                                    iom iomVar32 = (iom) e4;
                                    iomVar32.f();
                                    ((ivg) obj42).u(iomVar32.i(), iomVar32.g());
                                }
                            });
                        }
                    }
                    if (list4.isEmpty()) {
                        a.c(new ihn() { // from class: ivi
                            @Override // defpackage.ihn
                            public final void a(Object obj5) {
                                ((ivg) obj5).b();
                            }
                        });
                    }
                    c(ivoVar, str, list4, lhzVar7, i, i2, i3);
                    izc izcVar4 = f;
                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "schedule", 510, "ScheduledDownloadManager.java")).v("Active after scheduling: %s", izcVar4.b());
                    if (ivoVar != null) {
                        izcVar4.d(ivoVar);
                    }
                    return;
                } catch (Throwable th15) {
                    th = th15;
                    ivoVar2 = ivoVar;
                    lhzVar3 = lhzVar7;
                    list = list4;
                    c(ivoVar, str, list, lhzVar3, i, i2, i3);
                    izc izcVar3222222 = f;
                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "schedule", 510, "ScheduledDownloadManager.java")).v("Active after scheduling: %s", izcVar3222222.b());
                    if (ivoVar2 != null) {
                    }
                    throw th;
                }
            } catch (Throwable th16) {
                th = th16;
            }
        }
        throw th;
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Map, java.lang.Object] */
    private static void c(ivo ivoVar, String str, List list, Set set, int i, int i2, int i3) {
        String str2;
        if (((lpe) ilj.a.f()).S() && !list.isEmpty()) {
            lpe lpeVar = (lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager", "logPendingDownloads", 607, "ScheduledDownloadManager.java");
            if (ivoVar == null) {
                str2 = "";
            } else {
                str2 = " (" + ivoVar.e.toString() + ")";
            }
            String str3 = str2;
            Integer valueOf = Integer.valueOf(i);
            Integer valueOf2 = Integer.valueOf(i2);
            Integer valueOf3 = Integer.valueOf(i3);
            Integer valueOf4 = Integer.valueOf(list.size());
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iom iomVar = (iom) it.next();
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(iomVar.f().e());
                if (f.d.containsKey(iomVar.l())) {
                    sb.append(" @");
                }
                if (set.contains(iomVar)) {
                    sb.append(" *");
                }
                sb.append(" ");
                sb.append(iomVar.b.m());
            }
            lpeVar.O("Scheduling: %s%s, %d started, %d paused, %d scheduled, %d pending: %s", str, str3, valueOf, valueOf2, valueOf3, valueOf4, sb.toString());
        }
    }
}
