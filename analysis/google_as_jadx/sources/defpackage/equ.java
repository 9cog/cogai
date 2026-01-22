package defpackage;

import android.util.ArrayMap;
import android.util.LruCache;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: equ  reason: default package */
/* loaded from: classes.dex */
public final class equ implements brk {
    public static final dyt a = new dyu(eqm.class, "batch_classified_entities");
    private static final lph b = fmi.a;
    private final bpj c;
    private long d;
    private long e;
    private long f;
    private long g;
    private final fhq h;

    public equ(bpq bpqVar, lhz lhzVar) {
        lgq lgqVar = bpj.a;
        ije ijeVar = new ije();
        ijeVar.f(false);
        ijeVar.b = lgq.j(dyn.a(lmi.a).getHints());
        ijeVar.c = lhzVar;
        ijeVar.a = (lgh) Collection.EL.stream(bpj.a).filter(new bpi(lhzVar, 1)).collect(led.a);
        bpj d = ijeVar.d();
        this.c = d;
        this.h = new fhq(bpqVar, d);
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
    }

    /* JADX WARN: Type inference failed for: r14v10, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v16, types: [bpq, java.lang.Object] */
    @Override // defpackage.bre
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        String str;
        String str2;
        String str3;
        lgq lgqVar;
        int i;
        lnr lnrVar;
        erc ercVar;
        eqo eqoVar = (eqo) bqqVar.c(bqqVar.a(), eqo.a);
        if (eqoVar != null) {
            int ordinal = ((bqx) bqjVar).a.ordinal();
            if (ordinal != 10) {
                if (ordinal == 13 || ordinal == 15) {
                    if (eqoVar.h < 0 || hnd.K().toEpochMilli() - eqoVar.h >= eqoVar.e) {
                        eqn eqnVar = eqoVar.f;
                        if (eqnVar.b < eqoVar.d && eqnVar.a.size() < eqoVar.c) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (eqoVar.a() <= 0) {
                return;
            }
            String str4 = "com/google/android/apps/miphone/aiai/common/visualcortex/annotators/BatchTextClassifierAnnotator";
            String str5 = "annotate";
            String str6 = "BatchTextClassifierAnnotator.java";
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/common/visualcortex/annotators/BatchTextClassifierAnnotator", "annotate", 93, "BatchTextClassifierAnnotator.java")).t("--- BatchTextClassifierAnnotator processing total size %d events", eqoVar.a());
            eqn eqnVar2 = eqoVar.f;
            StringBuilder sb = new StringBuilder(eqnVar2.b + (eqnVar2.a.size() * 5));
            Iterator it = eqoVar.f.a.iterator();
            while (it.hasNext()) {
                sb.length();
                sb.append((String) ((iir) it.next()).b);
                sb.length();
                sb.append("\n \n \n");
            }
            eqn eqnVar3 = eqoVar.f;
            eqnVar3.c = sb.toString();
            eqoVar.f = new eqn(eqoVar.b);
            eqoVar.h = hnd.K().toEpochMilli();
            this.d += eqoVar.a();
            this.g += eqoVar.g;
            hdo hdoVar = (hdo) bqqVar.a().g();
            hdoVar.x++;
            hdoVar.f.e();
            long millis = hnd.L().toMillis();
            int i2 = lgq.d;
            lgl lglVar = new lgl();
            Iterator it2 = eqnVar3.a.iterator();
            while (it2.hasNext()) {
                lglVar.h(((iir) it2.next()).b);
            }
            fhq fhqVar = this.h;
            lgq f = lglVar.f();
            lmc lmcVar = (lmc) f;
            ArrayMap arrayMap = new ArrayMap(lmcVar.c);
            StringBuilder sb2 = new StringBuilder();
            lnr listIterator = f.listIterator();
            while (listIterator.hasNext()) {
                String str7 = (String) listIterator.next();
                if (!arrayMap.containsKey(str7)) {
                    bpy bpyVar = (bpy) ((LruCache) fhqVar.a).get(str7);
                    if (bpyVar != null) {
                        lnrVar = listIterator;
                        ercVar = new erc(str7, bpyVar);
                    } else {
                        lnrVar = listIterator;
                        if (sb2.length() > 0) {
                            sb2.append((String) fhqVar.d);
                        }
                        int length = sb2.length();
                        sb2.append(str7);
                        ercVar = new erc(str7, length, sb2.length());
                    }
                    arrayMap.put(str7, ercVar);
                    listIterator = lnrVar;
                }
            }
            String sb3 = sb2.toString();
            if (sb3.length() > 0) {
                lgq lgqVar2 = fhqVar.c.d(bpx.b(sb3, (bpj) fhqVar.b), true).b;
                int size = lgqVar2.size();
                int i3 = 0;
                while (i3 < size) {
                    bpv bpvVar = (bpv) lgqVar2.get(i3);
                    Iterator it3 = arrayMap.values().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            erc ercVar2 = (erc) it3.next();
                            lgqVar = lgqVar2;
                            i = size;
                            if (bpvVar.b <= ercVar2.c && bpvVar.a >= ercVar2.b) {
                                ((ArrayList) ercVar2.d).add(bpvVar);
                                break;
                            } else {
                                size = i;
                                lgqVar2 = lgqVar;
                            }
                        } else {
                            lgqVar = lgqVar2;
                            i = size;
                            break;
                        }
                    }
                    i3++;
                    size = i;
                    lgqVar2 = lgqVar;
                }
                Iterator it4 = arrayMap.values().iterator();
                while (it4.hasNext()) {
                    erc ercVar3 = (erc) it4.next();
                    if (ercVar3.e == null) {
                        lgl lglVar2 = new lgl();
                        ?? r14 = ercVar3.d;
                        int size2 = r14.size();
                        Iterator it5 = it4;
                        int i4 = 0;
                        List list = r14;
                        while (i4 < size2) {
                            List list2 = list;
                            bpv bpvVar2 = (bpv) list.get(i4);
                            int i5 = size2;
                            if (!bpvVar2.c.isEmpty()) {
                                int i6 = bpvVar2.a;
                                str = str4;
                                int i7 = ercVar3.b;
                                str2 = str5;
                                str3 = str6;
                                lglVar2.h(bpv.a(i6 - i7, bpvVar2.b - i7, bpvVar2.c, null, bpvVar2.d));
                            } else {
                                str = str4;
                                str2 = str5;
                                str3 = str6;
                            }
                            i4++;
                            size2 = i5;
                            list = list2;
                            str4 = str;
                            str5 = str2;
                            str6 = str3;
                        }
                        ercVar3.e = bpy.a(ercVar3.a, lglVar2.f());
                        it4 = it5;
                        str4 = str4;
                    }
                }
            }
            String str8 = str4;
            String str9 = str5;
            String str10 = str6;
            lgl e = lgq.e(lmcVar.c);
            lnr listIterator2 = f.listIterator();
            while (listIterator2.hasNext()) {
                erc ercVar4 = (erc) arrayMap.get((String) listIterator2.next());
                e.h(ercVar4.e);
                ((LruCache) fhqVar.a).put(ercVar4.a, ercVar4.e);
            }
            lgq f2 = e.f();
            ((hdo) bqqVar.a().g()).f.f();
            long millis2 = hnd.L().toMillis() - millis;
            this.e++;
            this.f += millis2;
            if (!f2.isEmpty()) {
                lmc lmcVar2 = (lmc) f2;
                if (lmcVar2.c == eqnVar3.a.size()) {
                    eqm eqmVar = new eqm(lmcVar2.c);
                    Iterator it6 = eqnVar3.a.iterator();
                    int i8 = 0;
                    while (it6.hasNext()) {
                        iir iirVar = (iir) it6.next();
                        int i9 = i8 + 1;
                        lgq lgqVar3 = ((bpy) f2.get(i8)).b;
                        int size3 = lgqVar3.size();
                        for (int i10 = 0; i10 < size3; i10++) {
                            bpv bpvVar3 = (bpv) lgqVar3.get(i10);
                            ((lpe) b.m().j(str8, str9, 129, str10)).E(" -- processing %s with %d entities", iirVar.b, ((lmc) bpvVar3.c).c);
                            eqmVar.a.add(new eql(bpvVar3, (String) iirVar.b, iirVar));
                        }
                        i8 = i9;
                    }
                    bqqVar.d(a, eqmVar);
                }
            }
        }
    }

    @Override // defpackage.bre
    public final void b() {
    }
}
