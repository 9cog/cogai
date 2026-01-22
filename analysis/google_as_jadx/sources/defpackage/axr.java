package defpackage;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: axr  reason: default package */
/* loaded from: classes.dex */
public final class axr {
    private static final String a = apt.a("EnqueueRunnable");

    /* JADX WARN: Removed duplicated region for block: B:137:0x027d A[Catch: all -> 0x03f6, TryCatch #3 {all -> 0x03f6, blocks: (B:175:0x03a8, B:134:0x0273, B:135:0x0277, B:137:0x027d, B:141:0x028b, B:146:0x02aa, B:150:0x02ba, B:152:0x02e9, B:154:0x02f2, B:156:0x02f6, B:158:0x032a, B:162:0x0342, B:164:0x0355, B:166:0x0383, B:143:0x0295, B:144:0x029d, B:145:0x02a5, B:93:0x01cb, B:100:0x01f8, B:102:0x0200, B:106:0x0209, B:112:0x0217, B:109:0x0211, B:117:0x022d, B:123:0x023e, B:124:0x024a, B:126:0x0250, B:127:0x025c, B:128:0x0261, B:181:0x03c0, B:182:0x03eb, B:94:0x01e9, B:96:0x01ef, B:157:0x031a, B:165:0x0373, B:151:0x02d9, B:31:0x00bc, B:33:0x00c2), top: B:193:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.Set, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(arv arvVar) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        WorkDatabase workDatabase;
        int i2;
        int i3;
        boolean z5;
        int i4;
        int i5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i6;
        arv arvVar2 = arvVar;
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(arvVar2.e);
        HashSet hashSet2 = new HashSet();
        for (String str : hashSet) {
            if (hashSet2.contains(str)) {
                throw new IllegalStateException(a.al(arvVar2, "WorkContinuation has cycles (", ")"));
            }
        }
        hashSet.removeAll(arvVar2.e);
        ask askVar = arvVar2.a;
        WorkDatabase workDatabase2 = askVar.d;
        workDatabase2.p();
        try {
            aot aotVar = askVar.c;
            ogo.e(workDatabase2, "workDatabase");
            ogo.e(aotVar, "configuration");
            List Q = obr.Q(arvVar2);
            int i7 = 0;
            while (!Q.isEmpty()) {
                List<nzn> list = ((arv) obr.Y(Q)).d;
                ogo.d(list, "current.work");
                if ((list instanceof Collection) && list.isEmpty()) {
                    i6 = 0;
                } else {
                    i6 = 0;
                    for (nzn nznVar : list) {
                        if (((awp) nznVar.a).j.b() && (i6 = i6 + 1) < 0) {
                            obr.S();
                        }
                    }
                }
                i7 += i6;
            }
            if (i7 != 0) {
                awq E = workDatabase2.E();
                agx a2 = agx.a("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
                ((axj) E).a.o();
                Cursor p = wl.p(((axj) E).a, a2, false);
                try {
                    if (p.moveToFirst()) {
                        i = p.getInt(0);
                    } else {
                        i = 0;
                    }
                    p.close();
                    a2.j();
                    int i8 = aotVar.f;
                    if (i + i7 > 8) {
                        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: 8;\nalready enqueued count: " + i + ";\ncurrent enqueue operation count: " + i7 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
                    }
                } catch (Throwable th) {
                    th = th;
                    workDatabase2.q();
                    throw th;
                }
            }
            HashSet hashSet3 = new HashSet();
            ask askVar2 = arvVar2.a;
            List<nzn> list2 = arvVar2.d;
            String[] strArr = (String[]) hashSet3.toArray(new String[0]);
            String str2 = arvVar2.b;
            apg apgVar = arvVar2.c;
            aaw aawVar = askVar2.c.h;
            long currentTimeMillis = System.currentTimeMillis();
            WorkDatabase workDatabase3 = askVar2.d;
            if (strArr != null && strArr.length > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
                z3 = false;
                z4 = false;
                for (String str3 : strArr) {
                    awp b = workDatabase3.E().b(str3);
                    if (b == null) {
                        apt.b();
                        Log.e(a, a.am(str3, "Prerequisite ", " doesn't exist; not enqueuing"));
                        break;
                    }
                    aqg aqgVar = b.b;
                    if (aqgVar == aqg.SUCCEEDED) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z2 &= z8;
                    if (aqgVar == aqg.FAILED) {
                        z3 = true;
                    } else if (aqgVar == aqg.CANCELLED) {
                        z4 = true;
                    }
                }
            } else {
                z2 = true;
                z3 = false;
                z4 = false;
            }
            boolean isEmpty = TextUtils.isEmpty(str2);
            if (!isEmpty && !z) {
                List<awn> e = workDatabase3.E().e(str2);
                if (!e.isEmpty()) {
                    if (apgVar != apg.APPEND && apgVar != apg.APPEND_OR_REPLACE) {
                        if (apgVar == apg.KEEP) {
                            for (awn awnVar : e) {
                                aqg aqgVar2 = awnVar.b;
                                if (aqgVar2 != aqg.ENQUEUED) {
                                    if (aqgVar2 == aqg.RUNNING) {
                                    }
                                }
                                workDatabase = workDatabase2;
                                z5 = true;
                                i4 = 0;
                            }
                        }
                        wn.A(str2, askVar2);
                        awq E2 = workDatabase3.E();
                        for (awn awnVar2 : e) {
                            E2.f(awnVar2.a);
                        }
                        workDatabase = workDatabase2;
                        i3 = 1;
                        i2 = 0;
                        for (nzn nznVar2 : list2) {
                            Object obj = nznVar2.a;
                            if (z && !z2) {
                                if (z3) {
                                    ((awp) obj).b = aqg.FAILED;
                                } else if (z4) {
                                    ((awp) obj).b = aqg.CANCELLED;
                                } else {
                                    ((awp) obj).b = aqg.BLOCKED;
                                }
                            } else {
                                ((awp) obj).n = currentTimeMillis;
                            }
                            if (((awp) obj).b == aqg.ENQUEUED) {
                                i5 = i2;
                            } else {
                                i5 = 1;
                            }
                            int i9 = i3 | (i5 ^ 1);
                            awq E3 = workDatabase3.E();
                            awp u = wo.u(askVar2.e, (awp) obj);
                            ((axj) E3).a.o();
                            ((axj) E3).a.p();
                            ((axj) E3).b.b(u);
                            ((axj) E3).a.s();
                            ((axj) E3).a.q();
                            if (z) {
                                int length = strArr.length;
                                int i10 = i2;
                                while (i10 < length) {
                                    int i11 = i9;
                                    String[] strArr2 = strArr;
                                    csx csxVar = new csx(nznVar2.U(), strArr[i10], null, null);
                                    avq z9 = workDatabase3.z();
                                    ((avs) z9).a.o();
                                    ((avs) z9).a.p();
                                    ((avs) z9).b.b(csxVar);
                                    ((avs) z9).a.s();
                                    ((avs) z9).a.q();
                                    i10++;
                                    i9 = i11;
                                    strArr = strArr2;
                                }
                            }
                            int i12 = i9;
                            String[] strArr3 = strArr;
                            wn.O(workDatabase3.F(), nznVar2.U(), nznVar2.c);
                            if (!isEmpty) {
                                awf C = workDatabase3.C();
                                csx csxVar2 = new csx(str2, nznVar2.U(), (byte[]) null);
                                ((awh) C).a.o();
                                ((awh) C).a.p();
                                ((awh) C).b.b(csxVar2);
                                ((awh) C).a.s();
                                ((awh) C).a.q();
                            }
                            i3 = i12;
                            strArr = strArr3;
                            i2 = 0;
                        }
                        z5 = true;
                        i4 = i3;
                        arvVar2 = arvVar;
                        arvVar2.f = z5;
                        workDatabase.s();
                        workDatabase.q();
                        if (i4 != 0) {
                            ask askVar3 = arvVar2.a;
                            arm.a(askVar3.c, askVar3.d, askVar3.e);
                            return;
                        }
                        return;
                    }
                    avq z10 = workDatabase3.z();
                    List arrayList = new ArrayList();
                    Iterator it = e.iterator();
                    while (it.hasNext()) {
                        awn awnVar3 = (awn) it.next();
                        Iterator it2 = it;
                        String str4 = awnVar3.a;
                        WorkDatabase workDatabase4 = workDatabase2;
                        agx a3 = agx.a("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
                        a3.g(1, str4);
                        ((avs) z10).a.o();
                        avq avqVar = z10;
                        Cursor p2 = wl.p(((avs) z10).a, a3, false);
                        if (p2.moveToFirst() && p2.getInt(0) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        p2.close();
                        a3.j();
                        if (!z6) {
                            aqg aqgVar3 = awnVar3.b;
                            if (aqgVar3 == aqg.SUCCEEDED) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z2 &= z7;
                            if (aqgVar3 == aqg.FAILED) {
                                z3 = true;
                            } else if (aqgVar3 == aqg.CANCELLED) {
                                z4 = true;
                            }
                            arrayList.add(awnVar3.a);
                        }
                        z10 = avqVar;
                        it = it2;
                        workDatabase2 = workDatabase4;
                    }
                    workDatabase = workDatabase2;
                    i2 = 0;
                    if (apgVar == apg.APPEND_OR_REPLACE) {
                        if (!z4) {
                            if (z3) {
                            }
                            z3 = false;
                            z4 = false;
                        }
                        awq E4 = workDatabase3.E();
                        for (awn awnVar4 : E4.e(str2)) {
                            E4.f(awnVar4.a);
                        }
                        arrayList = Collections.emptyList();
                        z3 = false;
                        z4 = false;
                    }
                    strArr = (String[]) arrayList.toArray(strArr);
                    if (strArr.length > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i3 = i2;
                    while (r2.hasNext()) {
                    }
                    z5 = true;
                    i4 = i3;
                    arvVar2 = arvVar;
                    arvVar2.f = z5;
                    workDatabase.s();
                    workDatabase.q();
                    if (i4 != 0) {
                    }
                }
            }
            workDatabase = workDatabase2;
            i2 = 0;
            i3 = i2;
            while (r2.hasNext()) {
            }
            z5 = true;
            i4 = i3;
            arvVar2 = arvVar;
            arvVar2.f = z5;
            workDatabase.s();
            workDatabase.q();
            if (i4 != 0) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
