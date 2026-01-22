package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ar  reason: default package */
/* loaded from: classes.dex */
public final class ar extends nq {
    final /* synthetic */ bd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(bd bdVar) {
        super(false);
        this.a = bdVar;
    }

    @Override // defpackage.nq
    public final void a() {
        if (bd.V(3)) {
            Objects.toString(this.a);
        }
        bd bdVar = this.a;
        if (bd.V(3)) {
            Objects.toString(bdVar.e);
        }
        d dVar = bdVar.e;
        if (dVar != null) {
            dVar.b = false;
            dVar.b();
            d dVar2 = bdVar.e;
            at atVar = new at(bdVar, 1, null);
            if (dVar2.t == null) {
                dVar2.t = new ArrayList();
            }
            dVar2.t.add(atVar);
            bdVar.e.i();
            bdVar.f = true;
            bdVar.aa();
            bdVar.f = false;
            bdVar.e = null;
        }
    }

    @Override // defpackage.nq
    public final void b() {
        int i;
        if (bd.V(3)) {
            Objects.toString(this.a);
        }
        bd bdVar = this.a;
        bdVar.f = true;
        bdVar.ag(true);
        bdVar.f = false;
        if (bdVar.e != null) {
            if (!bdVar.i.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(bd.ab(bdVar.e));
                ArrayList arrayList = bdVar.i;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    az azVar = (az) arrayList.get(i2);
                    Iterator it = linkedHashSet.iterator();
                    while (true) {
                        i = i2 + 1;
                        if (it.hasNext()) {
                            ac acVar = (ac) it.next();
                            azVar.c();
                        }
                    }
                    i2 = i;
                }
            }
            ArrayList arrayList2 = bdVar.e.d;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ac acVar2 = ((bo) arrayList2.get(i3)).b;
                if (acVar2 != null) {
                    acVar2.s = false;
                }
            }
            for (cf cfVar : bdVar.k(new ArrayList(Collections.singletonList(bdVar.e)), 0, 1)) {
                bd.V(3);
                cfVar.h(cfVar.c);
                cfVar.e(cfVar.c);
            }
            ArrayList arrayList3 = bdVar.e.d;
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ac acVar3 = ((bo) arrayList3.get(i4)).b;
                if (acVar3 != null && acVar3.O == null) {
                    bdVar.i(acVar3).d();
                }
            }
            bdVar.e = null;
            bdVar.Q();
            if (bd.V(3)) {
                boolean z = bdVar.g.b;
                Objects.toString(bdVar);
            }
        } else if (bdVar.g.b) {
            bd.V(3);
            bdVar.Z();
        } else {
            bd.V(3);
            bdVar.d.c();
        }
    }

    @Override // defpackage.nq
    public final void c(mx mxVar) {
        if (bd.V(2)) {
            Objects.toString(this.a);
        }
        bd bdVar = this.a;
        d dVar = bdVar.e;
        if (dVar != null) {
            ArrayList arrayList = new ArrayList(Collections.singletonList(dVar));
            for (cf cfVar : bdVar.k(arrayList, 0, 1)) {
                ogo.e(mxVar, "backEvent");
                if (bd.V(2)) {
                    float f = mxVar.a;
                }
                List<ce> list = cfVar.c;
                ArrayList arrayList2 = new ArrayList();
                for (ce ceVar : list) {
                    obr.aA(arrayList2, ceVar.i);
                }
                List as = obr.as(obr.ax(arrayList2));
                int size = as.size();
                for (int i = 0; i < size; i++) {
                    ((ca) as.get(i)).c(mxVar, cfVar.a);
                }
            }
            ArrayList arrayList3 = this.a.i;
            int size2 = arrayList3.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((az) arrayList3.get(i2)).d();
            }
        }
    }

    @Override // defpackage.nq
    public final void d(mx mxVar) {
        if (bd.V(3)) {
            Objects.toString(this.a);
        }
        this.a.F();
        bd bdVar = this.a;
        bdVar.G(new bc(bdVar), false);
    }
}
