package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jav  reason: default package */
/* loaded from: classes.dex */
public final class jav implements iys {
    private static final ico d = jfu.a;
    private final jau a;
    private final ojc b;
    private final hgz c;
    private final ftc e;

    public jav(iyl iylVar, hgz hgzVar, jau jauVar, ftc ftcVar) {
        jaj e;
        Iterable N;
        Collection N2;
        String str;
        ogo.e(iylVar, "chronicleContext");
        ogo.e(hgzVar, "policyEngine");
        ogo.e(ftcVar, "flags");
        this.c = hgzVar;
        this.a = jauVar;
        this.e = ftcVar;
        this.b = new ojc(iylVar, ojd.a);
        Set<jay> ax = obr.ax(iylVar.h.a);
        ArrayList arrayList = new ArrayList();
        for (jay jayVar : ax) {
            if (!ogy.v(jayVar.b)) {
                N2 = odc.a;
            } else {
                N2 = obr.N("Policy: \"" + jayVar.a + "\" has an empty description");
            }
            List<jbb> list = jayVar.c;
            ArrayList arrayList2 = new ArrayList();
            for (jbb jbbVar : list) {
                if (!jbbVar.c.isEmpty()) {
                    str = null;
                } else {
                    str = "Target \"" + jbbVar.a + "\" from policy: \"" + jayVar.a + "\" does not specify any retention rules";
                }
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            obr.aA(arrayList, obr.am(N2, arrayList2));
        }
        if (arrayList.isEmpty()) {
            for (iyw iywVar : iylVar.a) {
                Class<?> cls = iywVar.getClass();
                int i = ogx.a;
                new ogj(cls).b();
            }
            iyl iylVar2 = (iyl) this.b.a;
            ogo.e(iylVar2, "context");
            Set<iyw> set = iylVar2.a;
            ArrayList arrayList3 = new ArrayList();
            for (iyw iywVar2 : set) {
                izb c = iywVar2.c();
                Set<Class> b = c.b();
                if (!(b instanceof Collection) || !b.isEmpty()) {
                    for (Class cls2 : b) {
                        ogo.e(cls2, "<this>");
                        if (jai.class.isAssignableFrom(cls2)) {
                            iym iymVar = iylVar2.h;
                            izd a = c.a();
                            ogo.e(a, "dataTypeDescriptor");
                            Set<hie> set2 = (Set) iymVar.b.get(a.a);
                            set2 = set2 == null ? ode.a : set2;
                            if (set2.isEmpty()) {
                                N = obr.N(new jbh("h:" + c.a().a + " is \"must have a corresponding policy\""));
                            } else {
                                if (!set2.isEmpty()) {
                                    for (hie hieVar : set2) {
                                        if (iyn.a(c.d(), hieVar) <= 0) {
                                            N = odc.a;
                                            break;
                                        }
                                    }
                                }
                                N = obr.N(new jbh("h:" + c.a().a + " is \"management is at least as restrained as the most conservative policy\""));
                            }
                            obr.aA(arrayList3, N);
                        }
                    }
                }
                N = odc.a;
                obr.aA(arrayList3, N);
            }
            hjl z = hjl.z(arrayList3);
            if ((z instanceof jbi) && (e = e((jbi) z)) != null) {
                throw e;
            }
            return;
        }
        throw new jap(obr.aE(arrayList, ", ", "Malformed policies found: ", null, 0, null, null, 60));
    }

    private final jaj d(jaj jajVar) {
        int ordinal = this.a.a.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                throw new obz();
            }
        } else {
            String message = jajVar.getMessage();
            jajVar = null;
            if (message != null) {
                ico icoVar = d;
                Object[] objArr = {message};
                if (Log.isLoggable((String) icoVar.a, 6)) {
                    Object obj = icoVar.a;
                    Object[] copyOf = Arrays.copyOf(objArr, 1);
                    String format = String.format("Policy violation detected: %s", Arrays.copyOf(copyOf, copyOf.length));
                    ogo.d(format, "format(...)");
                    Log.e((String) obj, format);
                }
            }
        }
        return jajVar;
    }

    private final jaj e(jbi jbiVar) {
        return d(new jar(jbiVar.b));
    }

    @Override // defpackage.iys
    public final /* synthetic */ iyt a(iyx iyxVar) {
        return hgz.i(this, iyxVar);
    }

    @Override // defpackage.iys
    public final /* synthetic */ iyt b(iyx iyxVar, oft oftVar) {
        return hgz.j(this, iyxVar, oftVar);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [opc, java.lang.Object] */
    @Override // defpackage.iys
    public final hie c(iyx iyxVar) {
        iyl iylVar;
        iyw iywVar;
        boolean z;
        jav javVar;
        ojc ojcVar;
        Object obj;
        Object obj2;
        Object obj3;
        List list;
        Object obj4;
        iyo iyoVar;
        boolean z2;
        Iterator it;
        iyw iywVar2;
        LinkedHashMap linkedHashMap;
        ojc ojcVar2;
        iyl iylVar2;
        Object obj5;
        hgz hgzVar;
        Collection collection;
        Iterable am;
        jaj e;
        hie iyzVar;
        jaj d2;
        jav javVar2 = this;
        Objects.toString(iyxVar);
        System.nanoTime();
        try {
            if (((jas) javVar2.e.a.c()).a) {
                iyzVar = new iyy(new jao("Chronicle disabled via flags."));
            } else if (!iyxVar.a.c().contains(iyxVar.d)) {
                iyzVar = new iyy(new jak(iyxVar));
            } else {
                iyl iylVar3 = (iyl) javVar2.b.a;
                iyw iywVar3 = (iyw) iylVar3.d.get(iyxVar.c);
                if (iywVar3 == null) {
                    iywVar3 = (iyw) iylVar3.e.get(iyxVar.d);
                    if (iywVar3 == null) {
                        iyzVar = new iyy(new jal(iyxVar));
                    }
                }
                izd izdVar = (izd) iylVar3.f.get(iyxVar.c);
                if (izdVar == null) {
                    izdVar = (izd) iylVar3.g.get(iyxVar.d);
                    if (izdVar == null) {
                        iyzVar = new iyy(new jan(iyxVar));
                    }
                }
                jay jayVar = iyxVar.b;
                boolean n = hie.n(iyxVar.c);
                jad jadVar = iyxVar.a;
                if (jayVar != null && !((iyl) javVar2.b.a).h.a.contains(jayVar) && (d2 = javVar2.d(new jaq(a.al(jayVar, "Policy: ", " was not registered with Chronicle ahead of time.")))) != null) {
                    obj2 = obr.j(d2);
                } else if (jayVar == null && n && (e = javVar2.e(new jbi(obr.N(new jbh("ConnectionRequest.policy must be non-null for ReadConnection requests"))))) != null) {
                    obj2 = obr.j(e);
                } else {
                    ojc ojcVar3 = javVar2.b;
                    while (true) {
                        Object obj6 = ojcVar3.a;
                        iyl iylVar4 = (iyl) obj6;
                        jfz jfzVar = iylVar4.c;
                        iyl iylVar5 = r12;
                        iyl iylVar6 = new iyl(iylVar4.a, obr.A(iylVar4.b, jadVar), iylVar4.h, iylVar4.i, jfzVar);
                        if (jayVar != null && n) {
                            hgz hgzVar2 = javVar2.c;
                            ogo.e(izdVar, "dataTypeDescriptor");
                            Set set = iylVar5.a;
                            ogo.e(set, "connectionProviders");
                            List<jbb> list2 = jayVar.c;
                            ArrayList arrayList = new ArrayList(obr.aC(list2));
                            for (jbb jbbVar : list2) {
                                arrayList.add(jbbVar.a);
                            }
                            ohy ohyVar = new ohy(new oim(obr.ay(set), iyp.a), new iyq(obr.ax(arrayList)));
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            ohx ohxVar = new ohx(ohyVar);
                            while (ohxVar.hasNext()) {
                                Object next = ohxVar.next();
                                linkedHashMap2.put(((izb) next).a().a, next);
                            }
                            List list3 = jayVar.c;
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = list3.iterator();
                            while (it2.hasNext()) {
                                jbb jbbVar2 = (jbb) it2.next();
                                izb izbVar = (izb) linkedHashMap2.get(jbbVar2.a);
                                if (izbVar == null) {
                                    am = odc.a;
                                    iylVar2 = iylVar5;
                                    iywVar2 = iywVar3;
                                    z2 = n;
                                    ojcVar2 = ojcVar3;
                                    obj5 = obj6;
                                    hgzVar = hgzVar2;
                                    it = it2;
                                    linkedHashMap = linkedHashMap2;
                                } else {
                                    ogo.e(jbbVar2, "<this>");
                                    z2 = n;
                                    hie d3 = izbVar.d();
                                    List k = hgz.k(jbbVar2);
                                    it = it2;
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Object obj7 : k) {
                                        LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                        iyw iywVar4 = iywVar3;
                                        if (iyn.a(d3, (hie) obj7) > 0) {
                                            arrayList3.add(obj7);
                                        }
                                        linkedHashMap2 = linkedHashMap3;
                                        iywVar3 = iywVar4;
                                    }
                                    iywVar2 = iywVar3;
                                    linkedHashMap = linkedHashMap2;
                                    if (arrayList3.size() < jbbVar2.c.size()) {
                                        collection = odc.a;
                                        iylVar2 = iylVar5;
                                        ojcVar2 = ojcVar3;
                                        obj5 = obj6;
                                        hgzVar = hgzVar2;
                                    } else {
                                        List list4 = jbbVar2.c;
                                        ojcVar2 = ojcVar3;
                                        ArrayList arrayList4 = new ArrayList(obr.aC(list4));
                                        Iterator it3 = list4.iterator();
                                        while (it3.hasNext()) {
                                            Object obj8 = obj6;
                                            arrayList4.add(new jbh("h:" + izbVar.a().a + " is " + ((jba) it3.next()) + " with maxAgeMs = " + jbbVar2.b));
                                            it3 = it3;
                                            obj6 = obj8;
                                            iylVar5 = iylVar5;
                                            hgzVar2 = hgzVar2;
                                        }
                                        iylVar2 = iylVar5;
                                        obj5 = obj6;
                                        hgzVar = hgzVar2;
                                        collection = arrayList4;
                                    }
                                    ogo.e(jbbVar2, "<this>");
                                    hie d4 = izbVar.d();
                                    ogo.e(jbbVar2, "<this>");
                                    List list5 = jbbVar2.e;
                                    ArrayList<jbe> arrayList5 = new ArrayList();
                                    for (Object obj9 : list5) {
                                        if (ogo.i(((jbe) obj9).a, "deletionTrigger")) {
                                            arrayList5.add(obj9);
                                        }
                                    }
                                    ArrayList arrayList6 = new ArrayList(obr.aC(arrayList5));
                                    for (jbe jbeVar : arrayList5) {
                                        arrayList6.add(new ize((jah) Enum.valueOf(jah.class, jbeVar.a("trigger")), jbeVar.a("field")));
                                    }
                                    Set<ize> ax = obr.ax(arrayList6);
                                    ArrayList arrayList7 = new ArrayList();
                                    for (ize izeVar : ax) {
                                        ogo.e(d4, "<this>");
                                        ogo.e(izeVar, "policyDeletionTrigger");
                                        if (!ogo.i(d4, jaa.c)) {
                                            throw new obz();
                                        }
                                    }
                                    ArrayList arrayList8 = new ArrayList(obr.aC(arrayList7));
                                    Iterator it4 = arrayList7.iterator();
                                    while (it4.hasNext()) {
                                        arrayList8.add(new jbh("h:" + izbVar.a().a + " is " + ((ize) it4.next())));
                                    }
                                    am = obr.am(collection, arrayList8);
                                }
                                obr.aA(arrayList2, am);
                                it2 = it;
                                linkedHashMap2 = linkedHashMap;
                                n = z2;
                                iywVar3 = iywVar2;
                                ojcVar3 = ojcVar2;
                                obj6 = obj5;
                                iylVar5 = iylVar2;
                                hgzVar2 = hgzVar;
                            }
                            iylVar = iylVar5;
                            iywVar = iywVar3;
                            z = n;
                            ojc ojcVar4 = ojcVar3;
                            Object obj10 = obj6;
                            hgz hgzVar3 = hgzVar2;
                            Iterator it5 = jayVar.c.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    obj3 = it5.next();
                                    if (ogo.i(((jbb) obj3).a, izdVar.a)) {
                                        break;
                                    }
                                } else {
                                    obj3 = null;
                                    break;
                                }
                            }
                            jbb jbbVar3 = (jbb) obj3;
                            if (jbbVar3 == null) {
                                list = obr.N(new jbh("s:" + izdVar.a + " is not found in the given policy"));
                            } else {
                                ArrayList arrayList9 = new ArrayList();
                                for (Map.Entry entry : izdVar.b.entrySet()) {
                                    String str = (String) entry.getKey();
                                    hie hieVar = (hie) entry.getValue();
                                    Iterator it6 = jbbVar3.d.iterator();
                                    while (true) {
                                        if (it6.hasNext()) {
                                            Object next2 = it6.next();
                                            if (ogo.i(obr.aj(((jaz) next2).a), str)) {
                                                obj4 = next2;
                                                break;
                                            }
                                        } else {
                                            obj4 = null;
                                            break;
                                        }
                                    }
                                    jaz jazVar = (jaz) obj4;
                                    if (jazVar != null) {
                                        String str2 = izdVar.a + "." + str;
                                        if (jadVar instanceof jaf) {
                                            iyoVar = iyo.b;
                                        } else {
                                            iyoVar = iyo.a;
                                        }
                                        arrayList9.addAll(hgzVar3.t(hieVar, str2, jazVar, iyoVar, iylVar));
                                    } else {
                                        arrayList9.add(izdVar.a + "." + str);
                                    }
                                }
                                ArrayList arrayList10 = new ArrayList(obr.aC(arrayList9));
                                Iterator it7 = arrayList9.iterator();
                                while (it7.hasNext()) {
                                    arrayList10.add(new jbh("s:" + ((String) it7.next()) + " is not allowed for egress"));
                                }
                                list = arrayList10;
                            }
                            hjl z3 = hjl.z(obr.am(obr.am(arrayList2, list), odc.a));
                            if (z3 instanceof jbi) {
                                javVar = this;
                                jaj e2 = javVar.e((jbi) z3);
                                if (e2 != null) {
                                    obj2 = obr.j(e2);
                                    break;
                                }
                            } else {
                                javVar = this;
                            }
                            ojcVar = ojcVar4;
                            obj = obj10;
                        } else {
                            iylVar = iylVar5;
                            iywVar = iywVar3;
                            z = n;
                            javVar = javVar2;
                            ojcVar = ojcVar3;
                            obj = obj6;
                        }
                        if (ojcVar.d(obj, iylVar)) {
                            obj2 = ocn.a;
                            break;
                        }
                        ojcVar3 = ojcVar;
                        javVar2 = javVar;
                        n = z;
                        iywVar3 = iywVar;
                    }
                }
                iywVar = iywVar3;
                if (obj2 instanceof occ) {
                    Throwable a = ocd.a(obj2);
                    ogo.c(a, "null cannot be cast to non-null type com.google.android.libraries.pcc.chronicle.api.error.ChronicleError");
                    iyzVar = new iyy((jaj) a);
                } else {
                    iyzVar = new iyz(iywVar.b(iyxVar));
                }
            }
            return iyzVar;
        } finally {
            System.nanoTime();
        }
    }
}
