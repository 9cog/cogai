package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fzh  reason: default package */
/* loaded from: classes.dex */
final /* synthetic */ class fzh extends ogn implements oft {
    public fzh(Object obj) {
        super(1, obj, fzl.class, "reloadPipeline", "reloadPipeline(Ljava/util/List;)V");
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        int i;
        List<fxi> list = (List) obj;
        ogo.e(list, "p0");
        fzl fzlVar = (fzl) this.c;
        lph lphVar = fzl.a;
        if (!ogo.i(fzlVar.d, list)) {
            for (fxi fxiVar : list) {
                fzl.a.l().G("[%s] Register Labeler : [%s]", fzl.b, fye.h(fxiVar));
                for (Class cls : fxiVar.c()) {
                    fzlVar.c.b(cls);
                }
            }
            for (fxi fxiVar2 : obr.al(fzlVar.d, list)) {
                fzl.a.l().G("[%s] Unregister Labeler : [%s]", fzl.b, fye.h(fxiVar2));
                for (Class cls2 : fxiVar2.c()) {
                    fzlVar.c.a(cls2);
                }
            }
            ogo.e(list, "<this>");
            Set ax = obr.ax(list);
            List au = obr.au(ax);
            ArrayList<lxs> arrayList = new ArrayList(au.size());
            HashMap hashMap = new HashMap(au.size());
            int i2 = 0;
            for (Object obj2 : au) {
                lxs lxsVar = new lxs(obj2, i2);
                arrayList.add(lxsVar);
                List list2 = (List) hashMap.get(obj2);
                if (list2 == null) {
                    list2 = new ArrayList();
                    hashMap.put(obj2, list2);
                }
                list2.add(lxsVar);
                i2++;
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                lxs lxsVar2 = (lxs) arrayList.get(i3);
                fye.a(lxsVar2.a, ax);
                Iterator it = fye.a(lxsVar2.a, ax).iterator();
                while (true) {
                    i = i3 + 1;
                    if (it.hasNext()) {
                        List<lxs> list3 = (List) hashMap.get(it.next());
                        if (list3 != null) {
                            for (lxs lxsVar3 : list3) {
                                lxsVar3.c.add(lxsVar2);
                                lxsVar2.d++;
                            }
                        } else {
                            lxsVar2.d++;
                        }
                    }
                }
                i3 = i;
            }
            ArrayList<lxs> arrayList2 = new ArrayList(au.size());
            PriorityQueue priorityQueue = new PriorityQueue();
            ArrayList arrayList3 = new ArrayList();
            for (lxs lxsVar4 : arrayList) {
                if (lxsVar4.d == 0) {
                    arrayList3.add(lxsVar4);
                }
            }
            while (!arrayList3.isEmpty()) {
                priorityQueue.addAll(arrayList3);
                arrayList3.clear();
                while (!priorityQueue.isEmpty()) {
                    lxs lxsVar5 = (lxs) priorityQueue.poll();
                    arrayList2.add(lxsVar5);
                    for (lxs lxsVar6 : lxsVar5.c) {
                        int i4 = lxsVar6.d - 1;
                        lxsVar6.d = i4;
                        if (i4 == 0) {
                            if (lxsVar6.b < lxsVar5.b) {
                                arrayList3.add(lxsVar6);
                            } else {
                                priorityQueue.add(lxsVar6);
                            }
                        }
                    }
                }
            }
            if (arrayList2.size() != au.size()) {
                ArrayList arrayList4 = new ArrayList();
                for (lxs lxsVar7 : arrayList) {
                    if (lxsVar7.d > 0) {
                        arrayList4.add(lxsVar7.a);
                    }
                }
                throw new lxr();
            }
            au.clear();
            for (lxs lxsVar8 : arrayList2) {
                au.add(lxsVar8.a);
            }
            fzlVar.d = obr.as(au);
            fzl.a.l().G("[%s] Pipeline (re)loaded with enabled labelers : [%s]", fzl.b, obr.aE(fzlVar.d, ",", null, null, 0, null, fzj.b, 30));
            fzlVar.f.F(new fzk(fzlVar, 0));
        }
        ((lpe) fzl.a.f()).t("Pecan Pipeline (re)Initialized with %d Labelers Loaded.", fzlVar.d.size());
        return ocn.a;
    }
}
