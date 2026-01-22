package defpackage;

import android.content.ContentValues;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ips  reason: default package */
/* loaded from: classes.dex */
public final class ips implements imj {
    public static final /* synthetic */ int o = 0;
    public final ioh e;
    public final imm f;
    public final ilg g;
    public final File h;
    public long m;
    final ikh n;
    private final ilf q;
    static final kzk a = new kzk() { // from class: ipn
        @Override // defpackage.kzk
        public final boolean a(Object obj) {
            Integer num = (Integer) obj;
            int i = ips.o;
            hgz.at(num);
            if (num.intValue() > 0) {
                return true;
            }
            return false;
        }
    };
    private static final long p = TimeUnit.DAYS.toMillis(2);
    public final Object b = new Object();
    public final Map d = new HashMap();
    public final Map k = new HashMap();
    public final long l = p;
    public final ilm j = new ilm(lzj.a);
    public final ipv i = new ipv(new pac(this, null), new kza() { // from class: ipm
        @Override // defpackage.kza
        public final Object a(Object obj) {
            File parentFile = ((File) obj).getParentFile();
            if (parentFile == null) {
                return "";
            }
            return parentFile.getName();
        }
    });

    public ips(File file, ioh iohVar, imm immVar, ilg ilgVar, ikh ikhVar) {
        this.f = immVar;
        this.g = ilgVar;
        this.h = file;
        this.e = iohVar;
        this.n = ikhVar;
        this.q = new ilf(file, ilgVar);
    }

    private static String u(iqc iqcVar) {
        kzh kzhVar = new kzh("");
        kzhVar.f("reserved all", iqcVar.a());
        kzhVar.f("reserved ns", iqcVar.b());
        kzhVar.f("used all", iqcVar.c());
        kzhVar.f("used ns", iqcVar.d());
        kzhVar.f("cum. used", iqcVar.h);
        kzhVar.f("cum. deleted", iqcVar.i);
        return kzhVar.toString();
    }

    public final int a(ily ilyVar) {
        return Math.max(0, ((inz) this.e.a(ilyVar)).g);
    }

    public final ikz b(String str) {
        ikz ikzVar;
        synchronized (this.b) {
            ikzVar = (ikz) this.k.get(str);
            if (ikzVar == null) {
                ikzVar = ikz.a;
            }
        }
        return ikzVar;
    }

    public final inc c(ily ilyVar) {
        return ((inz) this.e.a(ilyVar)).a;
    }

    public final iqb e(String str) {
        iqb iqbVar = (iqb) this.d.get(str);
        if (iqbVar != null) {
            return iqbVar;
        }
        throw new IllegalArgumentException("Namespace is not registered: ".concat(str));
    }

    public final File f(ily ilyVar) {
        File g = g(ilyVar);
        File parentFile = g.getParentFile();
        hgz.at(parentFile);
        parentFile.mkdirs();
        if (parentFile.exists() && parentFile.isDirectory()) {
            return g;
        }
        throw new IOException("Failed to make directories for path: ".concat(parentFile.toString()));
    }

    public final File g(ily ilyVar) {
        return new File(h(ilyVar.b()), ilyVar.a());
    }

    public final File h(String str) {
        return new File(this.h, str);
    }

    public final String i(ily ilyVar) {
        return ((inz) this.e.a(ilyVar)).f;
    }

    public final String j(ily ilyVar) {
        try {
            return i(ilyVar);
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) ilj.a.h()).i(e)).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "getSourceOrLog", 485, "FileManager.java")).v("Failed to get source for %s", ilyVar.e());
            return null;
        }
    }

    public final List k(String str, long j, boolean z) {
        boolean z2;
        iqb iqbVar = (iqb) this.d.get(str);
        if (iqbVar == null) {
            ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "findGcCandidates", 971, "FileManager.java")).v("Skipping unregistered directory found during GC: %s", str);
            return Collections.emptyList();
        } else if (iqbVar.c) {
            return Collections.emptyList();
        } else {
            List<File> e = ilg.e(h(str));
            ArrayList arrayList = new ArrayList(e.size());
            for (File file : e) {
                String name = file.getName();
                int i = ily.c;
                arrayList.add(new ikq(str, name));
            }
            ija ijaVar = this.n.e(str).c;
            lmi lmiVar = lmi.a;
            LinkedList linkedList = new LinkedList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ily ilyVar = (ily) arrayList.get(i2);
                if (!lmiVar.contains(ilyVar)) {
                    File g = g(ilyVar);
                    if (!this.i.b(g)) {
                        int a2 = this.n.a(ilyVar.b());
                        if (!z || a2 == 2) {
                            inz inzVar = (inz) this.e.a(ilyVar);
                            if (inzVar.d == 0) {
                                long j2 = inzVar.e;
                                long lastModified = g.lastModified();
                                long currentTimeMillis = System.currentTimeMillis() - Math.max(j2, lastModified);
                                if (currentTimeMillis >= j) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/gc/FileManager", "shouldBeGarbageCollected", 1070, "FileManager.java")).N("GC candidate: %s, last access: %s, modified: %s, age: %d, ttl: %d, delete: %b", ilyVar, ina.e(j2), ina.e(lastModified), Long.valueOf(currentTimeMillis), Long.valueOf(j), Boolean.valueOf(z2));
                                if (!z2) {
                                }
                            }
                        }
                    }
                }
                linkedList.add(ilyVar);
            }
            return DesugarCollections.unmodifiableList(linkedList);
        }
    }

    public final Map l(String str, kzk kzkVar) {
        HashMap hashMap = new HashMap();
        File h = h(str);
        if (h.exists()) {
            for (File file : ilg.e(h)) {
                jgx jgxVar = new jgx();
                String name = file.getName();
                int i = ily.c;
                jgxVar.b = new ikq(str, name);
                jgxVar.e = file;
                jgxVar.a = b(str);
                jgxVar.d = this.e;
                jgxVar.c = this.g;
                ipk a2 = jgxVar.a();
                hashMap.put(a2.a, a2);
            }
        }
        for (iog iogVar : ((ipa) this.e).d(str)) {
            if (kzkVar.a(Integer.valueOf(iogVar.b()))) {
                ily f = iogVar.f();
                jgx jgxVar2 = new jgx();
                jgxVar2.e = g(f);
                jgxVar2.b = f;
                jgxVar2.a = b(str);
                jgxVar2.f = iogVar;
                jgxVar2.c = this.g;
                hashMap.put(f, jgxVar2.a());
            }
        }
        return hashMap;
    }

    public final void m(ily ilyVar, boolean z) {
        n(ilyVar, z, its.AGGRESSIVE_GC);
    }

    public final void n(ily ilyVar, boolean z, its itsVar) {
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/gc/FileManager", "release", 543, "FileManager.java")).H("Releasing file %s, delete: %b", ilyVar, z);
        File g = g(ilyVar);
        synchronized (this.b) {
            if (z) {
                if (!this.i.b(g)) {
                    r(ilyVar, itsVar, true);
                } else {
                    ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/gc/FileManager", "release", 551, "FileManager.java")).v("Released file %s is referenced, postponing deletion", ilyVar);
                }
            }
            if (g.exists()) {
                this.e.c(ilyVar, 0);
            } else {
                this.e.b(ilyVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0470 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x027d A[Catch: all -> 0x05e7, TryCatch #3 {all -> 0x05e7, blocks: (B:52:0x01eb, B:60:0x0269, B:72:0x02f8, B:77:0x030e, B:79:0x033f, B:80:0x0357, B:86:0x03b5, B:88:0x03b9, B:89:0x03be, B:91:0x03c2, B:92:0x03c7, B:94:0x03cd, B:95:0x03d4, B:97:0x03de, B:98:0x03e3, B:103:0x0470, B:104:0x048c, B:63:0x027d, B:68:0x028e, B:71:0x02dd, B:55:0x01fd, B:57:0x0208, B:59:0x024e, B:105:0x048d, B:106:0x04b6, B:107:0x04b7, B:109:0x04c6, B:111:0x04ec, B:112:0x0507, B:115:0x050d, B:116:0x0519, B:118:0x051f, B:81:0x0358, B:83:0x0362, B:85:0x03b4), top: B:147:0x01eb }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x033f A[Catch: all -> 0x05e7, TryCatch #3 {all -> 0x05e7, blocks: (B:52:0x01eb, B:60:0x0269, B:72:0x02f8, B:77:0x030e, B:79:0x033f, B:80:0x0357, B:86:0x03b5, B:88:0x03b9, B:89:0x03be, B:91:0x03c2, B:92:0x03c7, B:94:0x03cd, B:95:0x03d4, B:97:0x03de, B:98:0x03e3, B:103:0x0470, B:104:0x048c, B:63:0x027d, B:68:0x028e, B:71:0x02dd, B:55:0x01fd, B:57:0x0208, B:59:0x024e, B:105:0x048d, B:106:0x04b6, B:107:0x04b7, B:109:0x04c6, B:111:0x04ec, B:112:0x0507, B:115:0x050d, B:116:0x0519, B:118:0x051f, B:81:0x0358, B:83:0x0362, B:85:0x03b4), top: B:147:0x01eb }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(List list) {
        String str;
        Iterator it;
        iqc iqcVar;
        long j;
        iqc iqcVar2;
        int i;
        ily ilyVar;
        long b;
        int i2;
        long j2;
        long c;
        long j3;
        int i3;
        int i4;
        iqa iqaVar;
        iqc iqcVar3;
        ipx ipxVar;
        ily ilyVar2;
        long j4;
        ips ipsVar = this;
        if (list.isEmpty()) {
            return;
        }
        String str2 = ((ikq) ((ipx) list.get(0)).e()).a;
        try {
            try {
                synchronized (ipsVar.b) {
                    try {
                        iqb e = ipsVar.e(str2);
                        e.a();
                        int i5 = 1;
                        Collections.sort(list, new Comparator() { // from class: ipq
                            @Override // java.util.Comparator
                            public final int compare(Object obj, Object obj2) {
                                if (r1 != 0) {
                                    int i6 = ips.o;
                                    return ((ipx) obj).e().compareTo(((ipx) obj2).e());
                                }
                                ipx ipxVar2 = (ipx) obj;
                                ipx ipxVar3 = (ipx) obj2;
                                int i7 = ips.o;
                                int compare = Long.compare(ipxVar2.b(), ipxVar3.b());
                                if (compare == 0) {
                                    int compare2 = Long.compare(ipxVar2.f(), ipxVar3.f());
                                    if (compare2 == 0) {
                                        return Long.compare(ipxVar2.c(), ipxVar3.c());
                                    }
                                    return compare2;
                                }
                                return compare;
                            }
                        });
                        String str3 = e.a;
                        Iterator it2 = list.iterator();
                        ily ilyVar3 = null;
                        while (it2.hasNext()) {
                            ily e2 = ((ipx) it2.next()).e();
                            if (!e2.equals(ilyVar3)) {
                                String str4 = ((ikq) e2).a;
                                if (ilyVar3 != null && !TextUtils.equals(str4, str3)) {
                                    throw new IllegalArgumentException(String.format(Locale.US, "All files in the reservation block need to be in the same namespace. Found: %s, other: %s", str4, str3));
                                }
                                ilyVar3 = e2;
                            } else {
                                throw new IllegalArgumentException("Found duplicate reservation for ".concat(e2.toString()));
                            }
                        }
                        Collections.sort(list, new Comparator() { // from class: ipq
                            @Override // java.util.Comparator
                            public final int compare(Object obj, Object obj2) {
                                if (r1 != 0) {
                                    int i6 = ips.o;
                                    return ((ipx) obj).e().compareTo(((ipx) obj2).e());
                                }
                                ipx ipxVar2 = (ipx) obj;
                                ipx ipxVar3 = (ipx) obj2;
                                int i7 = ips.o;
                                int compare = Long.compare(ipxVar2.b(), ipxVar3.b());
                                if (compare == 0) {
                                    int compare2 = Long.compare(ipxVar2.f(), ipxVar3.f());
                                    if (compare2 == 0) {
                                        return Long.compare(ipxVar2.c(), ipxVar3.c());
                                    }
                                    return compare2;
                                }
                                return compare;
                            }
                        });
                        iqc iqcVar4 = new iqc(this, e, list, imm.a(ipsVar.h));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            try {
                                ipx ipxVar2 = (ipx) it3.next();
                                ily e3 = ipxVar2.e();
                                String str5 = ((ikq) e3).a;
                                jgx jgxVar = new jgx();
                                jgxVar.b = e3;
                                jgxVar.e = ipsVar.g(e3);
                                jgxVar.a = ipsVar.b(str5);
                                jgxVar.d = ipsVar.e;
                                jgxVar.c = ipsVar.g;
                                ipk a2 = jgxVar.a();
                                iog c2 = a2.c();
                                long c3 = ipxVar2.c();
                                int b2 = c2.b();
                                if (b2 != i5 && b2 != 2) {
                                    long j5 = ipsVar.e(str5).b;
                                    it = it3;
                                    ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/gc/FileManager", "reserveInternal", 1245, "FileManager.java")).M("Attempting to reserve %s, requested: %s, namespace quota: %s, global quota: %s, context: %s", e3, Long.valueOf(c3), ina.d(j5), ina.d(Long.MAX_VALUE), u(iqcVar4));
                                    long c4 = ipxVar2.c();
                                    long b3 = (iqcVar4.b() + c4) - j5;
                                    if (b3 > 0) {
                                        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "checkNamespaceQuota", 1291, "FileManager.java")).K("An extra %d bytes are needed to stay under namespace reservation quota for  %s, quota: %d", Long.valueOf(b3), ipxVar2, Long.valueOf(j5));
                                        j = j5;
                                        iqcVar2 = iqcVar4;
                                        iqcVar4.e(b3, ipxVar2, 1, 1);
                                        if ((iqcVar2.b() + c4) - j > 0) {
                                            throw new ilq("Not enough namespace quota (" + j + ") for " + String.valueOf(ipxVar2));
                                        }
                                    } else {
                                        j = j5;
                                        iqcVar2 = iqcVar4;
                                    }
                                    long c5 = ipxVar2.c();
                                    long a3 = (iqcVar2.a() + c5) - Long.MAX_VALUE;
                                    int i6 = 0;
                                    while (true) {
                                        i = (a3 > 0L ? 1 : (a3 == 0L ? 0 : -1));
                                        if (i <= 0 || i6 > 1) {
                                            break;
                                        }
                                        String str6 = str2;
                                        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "checkGlobalQuota", 1318, "FileManager.java")).K("An extra %d bytes are needed to stay under global quota for %s, quota: %d", Long.valueOf(a3), ipxVar2, Long.MAX_VALUE);
                                        iqcVar2.e(a3, ipxVar2, 3, i6);
                                        a3 = (iqcVar2.a() + c5) - Long.MAX_VALUE;
                                        i6++;
                                        str2 = str6;
                                    }
                                    str = str2;
                                    if (i <= 0) {
                                        try {
                                            long c6 = ipxVar2.c() - a2.b();
                                            if (c6 > 0) {
                                                long d = iqcVar2.d();
                                                long j6 = (d + c6) - j;
                                                if (j6 > 0) {
                                                    ilyVar = e3;
                                                    ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "checkActualSizeAgainstNamespaceQuota", 1348, "FileManager.java")).L("An extra %d bytes are needed to stay under actual usage quota, total used: %d, namespace quota: %d, requested: %d", Long.valueOf(j6), Long.valueOf(d), Long.valueOf(j), Long.valueOf(c6));
                                                    iqcVar2.e(j6, ipxVar2, 2, 0);
                                                    long d2 = (iqcVar2.d() + c6) - j;
                                                    if (d2 > 0) {
                                                        ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "checkActualSizeAgainstNamespaceQuota", 1363, "FileManager.java")).u("Extra space needed is still needed for namespace, this should not happen: %d", d2);
                                                    }
                                                    long c7 = ipxVar2.c();
                                                    b = c7 - a2.b();
                                                    long j7 = 0;
                                                    if (b > 0) {
                                                        j2 = j;
                                                    } else {
                                                        long c8 = iqcVar2.c();
                                                        long j8 = (c8 + b) - Long.MAX_VALUE;
                                                        int i7 = 0;
                                                        while (true) {
                                                            i2 = (j8 > j7 ? 1 : (j8 == j7 ? 0 : -1));
                                                            if (i2 <= 0 || i7 > 1) {
                                                                break;
                                                            }
                                                            ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "checkActualSizeAgainstGlobalQuota", 1389, "FileManager.java")).L("An extra %d bytes are needed to stay under actual usage quota, total used: %d, quota: %d, requested: %d", Long.valueOf(j8), Long.valueOf(c8), Long.MAX_VALUE, Long.valueOf(b));
                                                            iqcVar2.e(j8, ipxVar2, 3, i7);
                                                            j8 = (iqcVar2.a() + c7) - Long.MAX_VALUE;
                                                            i7++;
                                                            j = j;
                                                            j7 = 0;
                                                        }
                                                        j2 = j;
                                                        if (i2 > 0) {
                                                            ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "checkActualSizeAgainstGlobalQuota", 1405, "FileManager.java")).u("Extra space needed is still needed for all namespaces, this should not happen: %d", j8);
                                                        }
                                                    }
                                                    c = ipxVar2.c();
                                                    j3 = (c - iqcVar2.g) + iqcVar2.h;
                                                    i3 = 0;
                                                    while (true) {
                                                        i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                                        if (i4 <= 0 || i3 > 1) {
                                                            break;
                                                        }
                                                        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "checkDiskSpace", 1423, "FileManager.java")).u("An extra %d bytes are needed to fit within disk space", j3);
                                                        iqcVar2.e(j3, ipxVar2, 3, i3);
                                                        j3 = (c - iqcVar2.g) + iqcVar2.h;
                                                        i3++;
                                                    }
                                                    if (i4 > 0) {
                                                        ily e4 = ipxVar2.e();
                                                        ipz ipzVar = iqcVar2.f;
                                                        ily e5 = ipxVar2.e();
                                                        int f = ipxVar2.f();
                                                        int b4 = ipxVar2.b();
                                                        long c9 = ipxVar2.c();
                                                        synchronized (ipzVar.b) {
                                                            iqaVar = (iqa) ipzVar.b.get(e5);
                                                            if (iqaVar == null) {
                                                                iog iogVar = ipz.a;
                                                                ipxVar = ipxVar2;
                                                                iqcVar3 = iqcVar2;
                                                                j4 = c9;
                                                                ilyVar2 = e4;
                                                                iqa iqaVar2 = new iqa(e5, ((inz) iogVar).b, ((inz) iogVar).c, ((inz) iogVar).d, ((inz) iogVar).e, ((inz) iogVar).f, ((inz) iogVar).a, ((inz) iogVar).g);
                                                                ipzVar.b.put(e5, iqaVar2);
                                                                iqaVar = iqaVar2;
                                                            } else {
                                                                iqcVar3 = iqcVar2;
                                                                ipxVar = ipxVar2;
                                                                ilyVar2 = e4;
                                                                j4 = c9;
                                                            }
                                                        }
                                                        if (f != iqaVar.c) {
                                                            iqaVar.c = f;
                                                            iqaVar.a();
                                                        }
                                                        if (b4 != iqaVar.d) {
                                                            iqaVar.d = b4;
                                                            iqaVar.a();
                                                        }
                                                        if (j4 != iqaVar.b) {
                                                            iqaVar.b = j4;
                                                            iqaVar.a();
                                                        }
                                                        long currentTimeMillis = System.currentTimeMillis();
                                                        if (currentTimeMillis != iqaVar.e) {
                                                            iqaVar.e = currentTimeMillis;
                                                            iqaVar.a();
                                                        }
                                                        jgx jgxVar2 = new jgx();
                                                        ily ilyVar4 = ilyVar2;
                                                        jgxVar2.b = ilyVar4;
                                                        iqcVar = iqcVar3;
                                                        jgxVar2.e = iqcVar.a.g(ilyVar4);
                                                        jgxVar2.a = iqcVar.a.b(((ikq) ilyVar4).a);
                                                        jgxVar2.d = iqcVar.f;
                                                        jgxVar2.c = iqcVar.a.g;
                                                        ipk a4 = jgxVar2.a();
                                                        iqcVar.e.put(ilyVar4, a4);
                                                        iqcVar.d.put(ilyVar4, a4);
                                                        iqcVar.h += Math.max(0L, ipxVar.c() - a4.b());
                                                        ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/gc/FileManager", "reserveInternal", 1271, "FileManager.java")).M("File %s successfully reserved (uncommitted), used : %s, reserved: %s, namespace quota: %s, global quota: %s", ilyVar, ina.d(iqcVar.d()), ina.d(iqcVar.b()), ina.d(j2), ina.d(Long.MAX_VALUE));
                                                        ipsVar = this;
                                                        it3 = it;
                                                        iqcVar4 = iqcVar;
                                                        str2 = str;
                                                        i5 = 1;
                                                    } else {
                                                        throw new ilr(String.format(Locale.US, "Not enough available space (%d) for reservation of %d bytes.", Long.valueOf(iqcVar2.g), Long.valueOf(c)));
                                                    }
                                                }
                                            }
                                            ilyVar = e3;
                                            long c72 = ipxVar2.c();
                                            b = c72 - a2.b();
                                            long j72 = 0;
                                            if (b > 0) {
                                            }
                                            c = ipxVar2.c();
                                            j3 = (c - iqcVar2.g) + iqcVar2.h;
                                            i3 = 0;
                                            while (true) {
                                                i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                                if (i4 <= 0) {
                                                    break;
                                                }
                                                break;
                                                ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "checkDiskSpace", 1423, "FileManager.java")).u("An extra %d bytes are needed to fit within disk space", j3);
                                                iqcVar2.e(j3, ipxVar2, 3, i3);
                                                j3 = (c - iqcVar2.g) + iqcVar2.h;
                                                i3++;
                                            }
                                            if (i4 > 0) {
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            ipsVar = this;
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                final String str7 = str;
                                                ipsVar.j.c(new ihn() { // from class: ipo
                                                    @Override // defpackage.ihn
                                                    public final void a(Object obj) {
                                                        int i8 = ips.o;
                                                        ((ipl) obj).p(str7, th);
                                                    }
                                                });
                                                throw th;
                                            }
                                        }
                                    } else {
                                        throw new ilq("Not enough global quota (9223372036854775807) for " + String.valueOf(ipxVar2));
                                    }
                                }
                                it = it3;
                                str = str2;
                                iqcVar = iqcVar4;
                                long e6 = c2.e();
                                if (c3 == e6) {
                                    ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/gc/FileManager", "reserveInternal", 1236, "FileManager.java")).v("File %s was already reserved", e3);
                                    ipsVar = this;
                                    it3 = it;
                                    iqcVar4 = iqcVar;
                                    str2 = str;
                                    i5 = 1;
                                } else {
                                    throw new IllegalArgumentException(String.format(Locale.US, "File %s is already reserved with a different size of %d, new size: %d", e3, Long.valueOf(e6), Long.valueOf(c3)));
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str = str2;
                            }
                        }
                        iqc iqcVar5 = iqcVar4;
                        List<ipk> list2 = iqcVar5.c;
                        long j9 = 0;
                        for (ipk ipkVar : list2) {
                            j9 += ipkVar.b();
                            r(ipkVar.a, its.CHILL_GC, true);
                        }
                        if (!list2.isEmpty()) {
                            ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "commitReservation", 1183, "FileManager.java")).y("%d files were deleted to commit the reservation, total size: %d bytes", list2.size(), j9);
                        }
                        ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/gc/FileManager", "commitReservation", 1191, "FileManager.java")).v("Successfully committed reservation: %s", u(iqcVar5));
                        for (ipx ipxVar3 : iqcVar5.b) {
                            ioh iohVar = this.e;
                            ily e7 = ipxVar3.e();
                            int f2 = ipxVar3.f();
                            int b5 = ipxVar3.b();
                            long c10 = ipxVar3.c();
                            ContentValues contentValues = new ContentValues(6);
                            contentValues.put("namespace", ((ikq) e7).a);
                            contentValues.put("name", ((ikq) e7).b);
                            contentValues.put("gc_priority", Integer.valueOf(f2));
                            contentValues.put("reservation_state", Integer.valueOf(b5));
                            contentValues.put("reserved_size", Long.valueOf(c10));
                            contentValues.put("last_access_millis", Long.valueOf(System.currentTimeMillis()));
                            ((ipa) iohVar).e(e7, contentValues);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str = str2;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            str = str2;
        }
    }

    public final void p(ily ilyVar, String str) {
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("source", str);
        ((ipa) this.e).e(ilyVar, contentValues);
    }

    public final void q(ily ilyVar, inc incVar) {
        ContentValues contentValues = new ContentValues(2);
        contentValues.put("superpack_name", incVar.b());
        contentValues.put("superpack_version", Integer.valueOf(incVar.a()));
        ((ipa) this.e).e(ilyVar, contentValues);
    }

    public final boolean r(final ily ilyVar, final its itsVar, boolean z) {
        File file = new File(h(ilyVar.b()), ilyVar.a());
        if (this.i.b(file)) {
            ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "deleteFile", 835, "FileManager.java")).v("Deleting referenced file %s!", ina.k(ilyVar.b(), ina.g(file)));
        }
        boolean z2 = false;
        if (file.exists() && this.g.b(ilyVar.b(), file, itsVar)) {
            this.j.c(new ihn() { // from class: ipp
                @Override // defpackage.ihn
                public final void a(Object obj) {
                    inc incVar;
                    ips ipsVar = ips.this;
                    ipl iplVar = (ipl) obj;
                    ily ilyVar2 = ilyVar;
                    try {
                        incVar = ipsVar.c(ilyVar2);
                    } catch (IOException e) {
                        ((lpe) ((lpe) ((lpe) ilj.a.h()).i(e)).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "getSuperpackNameOrLog", 1092, "FileManager.java")).v("Failed to get superpack name for '%s'", ilyVar2);
                        incVar = null;
                    }
                    iplVar.j(ilyVar2, incVar, ipsVar.j(ilyVar2), itsVar);
                }
            });
            z2 = true;
        }
        if (z) {
            this.e.b(ilyVar);
        }
        return z2;
    }

    public final boolean s(String str) {
        boolean z;
        synchronized (this.b) {
            iqb iqbVar = (iqb) this.d.get(str);
            z = false;
            if (iqbVar != null && iqbVar.c) {
                z = true;
            }
        }
        return z;
    }

    public final int t(List list, its itsVar) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (r((ily) it.next(), itsVar, true)) {
                i++;
            }
        }
        return i;
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        String e;
        String i;
        String d;
        synchronized (this.b) {
            printWriter.println("## FileManager status report");
            printWriter.printf(Locale.US, "- root dir: %s\n", this.h.getAbsolutePath());
            printWriter.printf(Locale.US, "- gc min ttl: %d ms\n", Long.valueOf(this.l));
            Locale locale = Locale.US;
            long j = this.m;
            if (j == 0) {
                e = "never";
            } else {
                e = ina.e(j);
            }
            printWriter.printf(locale, "- last gc: %s\n", e);
            printWriter.printf(Locale.US, "- free space on device storage: %s\n", ina.d(imm.a(this.h)));
            printWriter.println();
            this.i.v(printWriter, z);
            printWriter.println();
            printWriter.println("## Namespace table");
            imp a2 = imq.a();
            a2.b('|');
            imo a3 = ina.a();
            a2.a = "namespace";
            a3.b(a2.a());
            a2.a = "quota";
            a3.b(a2.a());
            a2.a = "total reserved";
            a3.b(a2.a());
            a2.a = "total used";
            a3.b(a2.a());
            a2.a = "gc prio";
            a3.b(a2.a());
            a2.a = "gc behavior";
            a3.b(a2.a());
            a3.b = "-There are no registered namespaces-";
            for (iqb iqbVar : this.d.values()) {
                if (iqbVar.c) {
                    i = "(detached)";
                } else {
                    i = ina.i(iqbVar.b);
                }
                String str = i;
                String str2 = "";
                try {
                    Map l = l(iqbVar.a, a);
                    str2 = ina.d(hgz.q(l.values()));
                    d = ina.d(hgz.r(l.values()));
                } catch (IOException e2) {
                    printWriter.printf(Locale.US, "Error reading file stats: %s\n", e2.toString());
                }
                String str3 = iqbVar.a;
                a3.c(str3, str, str2, d, b(str3), ina.f(this.n.a(str3)));
            }
            a3.a().m(printWriter);
            printWriter.println();
            ((ipa) this.e).c.v(printWriter, z);
            printWriter.println();
            this.q.v(printWriter, z);
        }
    }
}
