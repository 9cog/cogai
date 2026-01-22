package defpackage;

import android.app.job.JobParameters;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import com.google.android.apps.miphone.aiai.echo.scheduler.EchoJobService;
import com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PixelSearchDatabase;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: fhb  reason: default package */
/* loaded from: classes.dex */
public final class fhb extends ofb implements ofx {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ EchoJobService f;
    final /* synthetic */ JobParameters g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fhb(EchoJobService echoJobService, JobParameters jobParameters, oei oeiVar) {
        super(2, oeiVar);
        this.f = echoJobService;
        this.g = jobParameters;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fhb) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x02ee, code lost:
        if (r7.g(r17) != r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, hdy] */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        eqg a;
        Object obj2;
        int size;
        double d;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        oeq oeqVar = oeq.a;
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                Object obj7 = this.d;
                obj6 = obj7;
                obj5 = this.c;
                obj2 = this.b;
                a = this.a;
            } else {
                Object obj8 = this.d;
                obj6 = obj8;
                obj5 = this.c;
                obj2 = this.b;
                a = this.a;
            }
            try {
                obr.k(obj);
                obj4 = obj6;
                obj3 = obj5;
                obj2 = obj2;
                a = a;
            } catch (Throwable th) {
                th = th;
                a.f((String) obj2);
                throw th;
            }
        } else {
            obr.k(obj);
            EchoJobService echoJobService = this.f;
            a = echoJobService.a();
            String a2 = echoJobService.a().a("EchoJobService", "onStartJob.launch");
            JobParameters jobParameters = this.g;
            EchoJobService echoJobService2 = this.f;
            a.g();
            a.d();
            try {
                Optional optional = null;
                Optional optional2 = null;
                Comparable comparable = null;
                switch (jobParameters.getJobId()) {
                    case 310487677:
                        this.a = a;
                        this.b = a2;
                        this.c = jobParameters;
                        this.d = echoJobService2;
                        this.e = 1;
                        break;
                    case 315933870:
                        eyu d2 = echoJobService2.d();
                        this.a = a;
                        this.b = a2;
                        this.c = jobParameters;
                        this.d = echoJobService2;
                        this.e = 2;
                        if (d2.b(this) != oeqVar) {
                            obj2 = a2;
                            obj3 = jobParameters;
                            obj4 = echoJobService2;
                            a = a;
                            break;
                        }
                        return oeqVar;
                    case 405939170:
                        hdy hdyVar = echoJobService2.i;
                        if (hdyVar == null) {
                            ogo.h("configReader");
                            hdyVar = null;
                        }
                        if (((exb) hdyVar.f()).K) {
                            for (fjb fjbVar : echoJobService2.e().b) {
                                if (fjbVar.c && fjbVar.d != ehc.SMARTSPACE_AGSA) {
                                    ehd ehdVar = echoJobService2.g;
                                    if (ehdVar == null) {
                                        ogo.h("activeUsersLogger");
                                        ehdVar = null;
                                    }
                                    ehdVar.a(fjbVar.d, echoJobService2.e().c(fjbVar.b, false));
                                }
                            }
                        }
                        obj2 = a2;
                        obj3 = jobParameters;
                        obj4 = echoJobService2;
                        a = a;
                        break;
                    case 441325365:
                        Optional optional3 = echoJobService2.m;
                        if (optional3 == null) {
                            ogo.h("mddOptional");
                        } else {
                            optional = optional3;
                        }
                        optional.isPresent();
                        obj2 = a2;
                        obj3 = jobParameters;
                        obj4 = echoJobService2;
                        a = a;
                        break;
                    case 452416931:
                        fhq fhqVar = echoJobService2.n;
                        if (fhqVar == null) {
                            ogo.h("appIndexHelper");
                            fhqVar = null;
                        }
                        if (((exb) fhqVar.c.f()).S) {
                            try {
                                ((AtomicBoolean) fhqVar.d).set(((exb) fhqVar.c.f()).R);
                                Instant now = Instant.now();
                                ogo.d(now, "now(...)");
                                List<UsageStats> queryUsageStats = ((UsageStatsManager) fhqVar.a).queryUsageStats(4, now.minus(Duration.ofDays(30L)).toEpochMilli(), now.toEpochMilli());
                                if (queryUsageStats != null) {
                                    ogo.e(now, "nowTime");
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj9 : queryUsageStats) {
                                        if (!Instant.ofEpochMilli(((UsageStats) obj9).getLastTimeUsed()).isAfter(now)) {
                                            arrayList.add(obj9);
                                        }
                                    }
                                    ArrayList<UsageStats> arrayList2 = new ArrayList();
                                    for (Object obj10 : arrayList) {
                                        if (((UsageStats) obj10).getTotalTimeInForeground() > 0) {
                                            arrayList2.add(obj10);
                                        }
                                    }
                                    for (UsageStats usageStats : arrayList2) {
                                        String packageName = usageStats.getPackageName();
                                        Long l = (Long) linkedHashMap.get(packageName);
                                        long totalTimeInForeground = usageStats.getTotalTimeInForeground();
                                        if (l != null) {
                                            totalTimeInForeground += l.longValue();
                                        }
                                        Long valueOf = Long.valueOf(totalTimeInForeground);
                                        linkedHashMap.put(packageName, valueOf);
                                        gbt.c(((AtomicBoolean) fhqVar.d).get(), fli.a, "AppIndexHelper new UsageStats %s : %d", packageName, valueOf);
                                    }
                                    Collection values = linkedHashMap.values();
                                    ogo.e(values, "<this>");
                                    Iterator it = values.iterator();
                                    if (it.hasNext()) {
                                        Comparable comparable2 = (Comparable) it.next();
                                        while (true) {
                                            comparable = comparable2;
                                            while (it.hasNext()) {
                                                comparable2 = (Comparable) it.next();
                                                if (comparable.compareTo(comparable2) < 0) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    Number number = (Long) comparable;
                                    if (number == null) {
                                        number = Double.valueOf(0.0d);
                                    }
                                    if (!ogo.i(number, Double.valueOf(0.0d))) {
                                        ggp z = ((PixelSearchDatabase) fhqVar.b).z();
                                        final List as = obr.as(linkedHashMap.keySet());
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("SELECT * from app_info WHERE package_name IN (");
                                        if (as == null) {
                                            size = 1;
                                        } else {
                                            size = as.size();
                                        }
                                        wo.n(sb, size);
                                        sb.append(")");
                                        final String sb2 = sb.toString();
                                        List<ggo> list = (List) wl.n((agp) z.a, true, false, new oft() { // from class: ggr
                                            @Override // defpackage.oft
                                            public final Object a(Object obj11) {
                                                aih aihVar;
                                                int i2;
                                                String e;
                                                int i3;
                                                String e2;
                                                int i4;
                                                String e3;
                                                String e4;
                                                int i5;
                                                String e5;
                                                int i6;
                                                String e6;
                                                int i7;
                                                String e7;
                                                String e8;
                                                int i8;
                                                String e9;
                                                int i9;
                                                String e10;
                                                String str;
                                                String str2;
                                                String str3;
                                                lgq lgqVar;
                                                lgq lgqVar2;
                                                lgq lgqVar3;
                                                lgq lgqVar4;
                                                lgq lgqVar5;
                                                String str4;
                                                String str5;
                                                String str6;
                                                aih l2 = ((bdx) obj11).l(sb2);
                                                List<String> list2 = as;
                                                try {
                                                    if (list2 == null) {
                                                        l2.h(1);
                                                    } else {
                                                        int i10 = 1;
                                                        for (String str7 : list2) {
                                                            if (str7 == null) {
                                                                l2.h(i10);
                                                            } else {
                                                                l2.i(i10, str7);
                                                            }
                                                            i10++;
                                                        }
                                                    }
                                                    int w = wn.w(l2, "id");
                                                    int w2 = wn.w(l2, "title");
                                                    int w3 = wn.w(l2, "package_name");
                                                    int w4 = wn.w(l2, "user_id");
                                                    int w5 = wn.w(l2, "class_name");
                                                    int w6 = wn.w(l2, "categories");
                                                    int w7 = wn.w(l2, "keywords");
                                                    int w8 = wn.w(l2, "title_breakpoint_info");
                                                    int w9 = wn.w(l2, "keywords_breakpoint_info");
                                                    int w10 = wn.w(l2, "categories_breakpoint_info");
                                                    int w11 = wn.w(l2, "title_tokens");
                                                    int w12 = wn.w(l2, "category_tokens");
                                                    int w13 = wn.w(l2, "keyword_tokens");
                                                    int w14 = wn.w(l2, "foreground_usage_score");
                                                    String str8 = "";
                                                    ArrayList arrayList3 = new ArrayList();
                                                    while (l2.m()) {
                                                        int i11 = w12;
                                                        int i12 = w13;
                                                        long c = l2.c(w);
                                                        String str9 = null;
                                                        if (l2.l(w2)) {
                                                            i2 = w;
                                                            e = null;
                                                        } else {
                                                            i2 = w;
                                                            e = l2.e(w2);
                                                        }
                                                        if (l2.l(w3)) {
                                                            i3 = w2;
                                                            i4 = w3;
                                                            e2 = null;
                                                        } else {
                                                            i3 = w2;
                                                            e2 = l2.e(w3);
                                                            i4 = w3;
                                                        }
                                                        int c2 = (int) l2.c(w4);
                                                        if (l2.l(w5)) {
                                                            e3 = null;
                                                        } else {
                                                            e3 = l2.e(w5);
                                                        }
                                                        if (l2.l(w6)) {
                                                            i5 = w4;
                                                            e4 = null;
                                                        } else {
                                                            e4 = l2.e(w6);
                                                            i5 = w4;
                                                        }
                                                        lgq b = ggy.b(e4);
                                                        if (l2.l(w7)) {
                                                            i6 = w5;
                                                            e5 = null;
                                                        } else {
                                                            e5 = l2.e(w7);
                                                            i6 = w5;
                                                        }
                                                        lgq b2 = ggy.b(e5);
                                                        if (l2.l(w8)) {
                                                            i7 = w6;
                                                            e6 = null;
                                                        } else {
                                                            e6 = l2.e(w8);
                                                            i7 = w6;
                                                        }
                                                        lgq a3 = ggy.a(e6);
                                                        if (l2.l(w9)) {
                                                            e7 = null;
                                                        } else {
                                                            e7 = l2.e(w9);
                                                        }
                                                        ggy.c(e7);
                                                        if (l2.l(w10)) {
                                                            e8 = null;
                                                        } else {
                                                            e8 = l2.e(w10);
                                                        }
                                                        ggy.c(e8);
                                                        if (l2.l(w11)) {
                                                            i8 = w7;
                                                            e9 = null;
                                                        } else {
                                                            i8 = w7;
                                                            e9 = l2.e(w11);
                                                        }
                                                        int i13 = w8;
                                                        if (l2.l(i11)) {
                                                            i9 = i11;
                                                            e10 = null;
                                                        } else {
                                                            i9 = i11;
                                                            e10 = l2.e(i11);
                                                        }
                                                        int i14 = w9;
                                                        if (!l2.l(i12)) {
                                                            str9 = l2.e(i12);
                                                        }
                                                        int i15 = w11;
                                                        String str10 = str9;
                                                        int i16 = w10;
                                                        double a4 = l2.a(w14);
                                                        int i17 = w14;
                                                        ggn ggnVar = new ggn();
                                                        ArrayList arrayList4 = arrayList3;
                                                        aihVar = l2;
                                                        try {
                                                            ggnVar.e(0L);
                                                            String str11 = str8;
                                                            ggnVar.i(str11);
                                                            ggnVar.h(str11);
                                                            ggnVar.l(0);
                                                            ggnVar.c(str11);
                                                            int i18 = lgq.d;
                                                            ggnVar.a(lmc.a);
                                                            ggnVar.g(lmc.a);
                                                            ggnVar.j(lmc.a);
                                                            lgq lgqVar6 = lmc.a;
                                                            if (lgqVar6 != null) {
                                                                ggnVar.i = lgqVar6;
                                                                ggnVar.j = lgqVar6;
                                                                ggnVar.k(str11);
                                                                ggnVar.b(str11);
                                                                ggnVar.f(str11);
                                                                str8 = str11;
                                                                ggnVar.d(0.0d);
                                                                ggnVar.e(c);
                                                                ggnVar.i(e);
                                                                ggnVar.h(e2);
                                                                ggnVar.l(c2);
                                                                ggnVar.c(e3);
                                                                ggnVar.a(b);
                                                                ggnVar.g(b2);
                                                                ggnVar.j(a3);
                                                                ggnVar.k(e9);
                                                                ggnVar.b(e10);
                                                                ggnVar.f(str10);
                                                                ggnVar.d(a4);
                                                                if (ggnVar.o == 7 && (str = ggnVar.b) != null && (str2 = ggnVar.c) != null && (str3 = ggnVar.e) != null && (lgqVar = ggnVar.f) != null && (lgqVar2 = ggnVar.g) != null && (lgqVar3 = ggnVar.h) != null && (lgqVar4 = ggnVar.i) != null && (lgqVar5 = ggnVar.j) != null && (str4 = ggnVar.k) != null && (str5 = ggnVar.l) != null && (str6 = ggnVar.m) != null) {
                                                                    arrayList4.add(new ggo(ggnVar.a, str, str2, ggnVar.d, str3, lgqVar, lgqVar2, lgqVar3, lgqVar4, lgqVar5, str4, str5, str6, ggnVar.n));
                                                                    w8 = i13;
                                                                    arrayList3 = arrayList4;
                                                                    w9 = i14;
                                                                    w3 = i4;
                                                                    w10 = i16;
                                                                    w = i2;
                                                                    w2 = i3;
                                                                    w13 = i12;
                                                                    w4 = i5;
                                                                    w5 = i6;
                                                                    w6 = i7;
                                                                    w7 = i8;
                                                                    w12 = i9;
                                                                    w11 = i15;
                                                                    w14 = i17;
                                                                    l2 = aihVar;
                                                                }
                                                                StringBuilder sb3 = new StringBuilder();
                                                                if ((ggnVar.o & 1) == 0) {
                                                                    sb3.append(" id");
                                                                }
                                                                if (ggnVar.b == null) {
                                                                    sb3.append(" title");
                                                                }
                                                                if (ggnVar.c == null) {
                                                                    sb3.append(" packageName");
                                                                }
                                                                if ((ggnVar.o & 2) == 0) {
                                                                    sb3.append(" userId");
                                                                }
                                                                if (ggnVar.e == null) {
                                                                    sb3.append(" className");
                                                                }
                                                                if (ggnVar.f == null) {
                                                                    sb3.append(" categories");
                                                                }
                                                                if (ggnVar.g == null) {
                                                                    sb3.append(" keywords");
                                                                }
                                                                if (ggnVar.h == null) {
                                                                    sb3.append(" titleBreakpointInfo");
                                                                }
                                                                if (ggnVar.i == null) {
                                                                    sb3.append(" keywordsBreakpointInfo");
                                                                }
                                                                if (ggnVar.j == null) {
                                                                    sb3.append(" categoriesBreakpointInfo");
                                                                }
                                                                if (ggnVar.k == null) {
                                                                    sb3.append(" titleTokens");
                                                                }
                                                                if (ggnVar.l == null) {
                                                                    sb3.append(" categoryTokens");
                                                                }
                                                                if (ggnVar.m == null) {
                                                                    sb3.append(" keywordTokens");
                                                                }
                                                                if ((ggnVar.o & 4) == 0) {
                                                                    sb3.append(" foregroundUsageScore");
                                                                }
                                                                throw new IllegalStateException("Missing required properties:".concat(sb3.toString()));
                                                            }
                                                            throw new NullPointerException("Null keywordsBreakpointInfo");
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            aihVar.j();
                                                            throw th;
                                                        }
                                                    }
                                                    ArrayList arrayList5 = arrayList3;
                                                    l2.j();
                                                    return arrayList5;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    aihVar = l2;
                                                }
                                            }
                                        });
                                        wl.n((agp) ((PixelSearchDatabase) fhqVar.b).z().a, false, true, new oft() { // from class: ggq
                                            @Override // defpackage.oft
                                            public final Object a(Object obj11) {
                                                aih l2 = ((bdx) obj11).l("UPDATE app_info SET foreground_usage_score = 0");
                                                try {
                                                    l2.m();
                                                    l2.j();
                                                    return null;
                                                } catch (Throwable th2) {
                                                    l2.j();
                                                    throw th2;
                                                }
                                            }
                                        });
                                        ogo.b(list);
                                        for (ggo ggoVar : list) {
                                            if (linkedHashMap.containsKey(ggoVar.a)) {
                                                Long l2 = (Long) linkedHashMap.get(ggoVar.a);
                                                if (l2 != null) {
                                                    d = l2.longValue();
                                                } else {
                                                    d = 0.0d;
                                                }
                                                double doubleValue = d / number.doubleValue();
                                                ggp z2 = ((PixelSearchDatabase) fhqVar.b).z();
                                                final String str = ggoVar.a;
                                                final Double valueOf2 = Double.valueOf(doubleValue);
                                                wl.n((agp) z2.a, false, true, new oft() { // from class: ggs
                                                    @Override // defpackage.oft
                                                    public final Object a(Object obj11) {
                                                        aih l3 = ((bdx) obj11).l("UPDATE app_info SET foreground_usage_score = ? where package_name IS ?");
                                                        try {
                                                            l3.f(1, valueOf2.doubleValue());
                                                            String str2 = str;
                                                            if (str2 == null) {
                                                                l3.h(2);
                                                            } else {
                                                                l3.i(2, str2);
                                                            }
                                                            l3.m();
                                                            l3.j();
                                                            return null;
                                                        } catch (Throwable th2) {
                                                            l3.j();
                                                            throw th2;
                                                        }
                                                    }
                                                });
                                            }
                                        }
                                    }
                                    gbt.c(((AtomicBoolean) fhqVar.d).get(), fli.a, "AppIndexHelper updated usage stats in AppInfo table.", new Object[0]);
                                }
                            } catch (Exception e) {
                                ((lpe) ((lpe) fli.a.g()).i(e)).v("AppIndexHelper has the exception %s", e.toString());
                            }
                        }
                        obj2 = a2;
                        obj3 = jobParameters;
                        obj4 = echoJobService2;
                        a = a;
                        break;
                    case 486216969:
                        hdy hdyVar2 = echoJobService2.j;
                        if (hdyVar2 == null) {
                            ogo.h("searchConfigReader");
                            hdyVar2 = null;
                        }
                        if (((fke) hdyVar2.f()).o) {
                            Optional optional4 = echoJobService2.o;
                            if (optional4 == null) {
                                ogo.h("pnbAggregatorOptional");
                            } else {
                                optional2 = optional4;
                            }
                            optional2.isPresent();
                        }
                        obj2 = a2;
                        obj3 = jobParameters;
                        obj4 = echoJobService2;
                        a = a;
                        break;
                    default:
                        ocn ocnVar = ocn.a;
                        a.f(a2);
                        return ocnVar;
                }
            } catch (Throwable th2) {
                th = th2;
                obj2 = a2;
                a.f((String) obj2);
                throw th;
            }
        }
        ((EchoJobService) obj4).jobFinished((JobParameters) obj3, false);
        a.f((String) obj2);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fhb(this.f, this.g, oeiVar);
    }
}
