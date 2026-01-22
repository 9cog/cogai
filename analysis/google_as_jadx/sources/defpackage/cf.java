package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: cf  reason: default package */
/* loaded from: classes.dex */
public final class cf {
    public final ViewGroup a;
    public final List b;
    public final List c;
    public boolean d;
    public boolean e;

    public cf(ViewGroup viewGroup) {
        ogo.e(viewGroup, "container");
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public static final cf c(ViewGroup viewGroup, bd bdVar) {
        ogo.e(viewGroup, "container");
        a ah = bdVar.ah();
        ogo.d(ah, "fragmentManager.specialEffectsControllerFactory");
        return a.W(viewGroup, ah);
    }

    public final ce a(ac acVar) {
        Object obj;
        Iterator it = this.b.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                ce ceVar = (ce) obj;
                if (ogo.i(ceVar.c, acVar) && !ceVar.d) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (ce) obj;
    }

    public final ce b(ac acVar) {
        Object obj;
        Iterator it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                ce ceVar = (ce) obj;
                if (ogo.i(ceVar.c, acVar) && !ceVar.d) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (ce) obj;
    }

    public final void d(ce ceVar) {
        ogo.e(ceVar, "operation");
        if (ceVar.h) {
            ceVar.a.a(ceVar.c.I(), this.a);
            ceVar.h();
        }
    }

    public final void e(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            obr.aA(arrayList, ((ce) it.next()).i);
        }
        List as = obr.as(obr.ax(arrayList));
        int size = as.size();
        for (int i = 0; i < size; i++) {
            ((ca) as.get(i)).b(this.a);
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            d((ce) list.get(i2));
        }
        List as2 = obr.as(list);
        int size3 = as2.size();
        for (int i3 = 0; i3 < size3; i3++) {
            ce ceVar = (ce) as2.get(i3);
            if (ceVar.i.isEmpty()) {
                ceVar.a();
            }
        }
    }

    public final void f(cd cdVar, cc ccVar, bn bnVar) {
        synchronized (this.b) {
            ac acVar = bnVar.a;
            ogo.d(acVar, "fragmentStateManager.fragment");
            ce a = a(acVar);
            if (a == null) {
                ac acVar2 = bnVar.a;
                if (acVar2.s) {
                    ogo.d(acVar2, "fragmentStateManager.fragment");
                    a = b(acVar2);
                } else {
                    a = null;
                }
            }
            if (a != null) {
                a.g(cdVar, ccVar);
                return;
            }
            final cb cbVar = new cb(cdVar, ccVar, bnVar);
            this.b.add(cbVar);
            cbVar.c(new Runnable(this) { // from class: bz
                public final /* synthetic */ cf a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (r3 != 0) {
                        cf cfVar = this.a;
                        List list = cfVar.b;
                        cb cbVar2 = cbVar;
                        if (list.contains(cbVar2)) {
                            cd cdVar2 = cbVar2.a;
                            View view = cbVar2.c.P;
                            ogo.d(view, "operation.fragment.mView");
                            cdVar2.a(view, cfVar.a);
                            return;
                        }
                        return;
                    }
                    cf cfVar2 = this.a;
                    List list2 = cfVar2.b;
                    cb cbVar3 = cbVar;
                    list2.remove(cbVar3);
                    cfVar2.c.remove(cbVar3);
                }
            });
            cbVar.c(new Runnable(this) { // from class: bz
                public final /* synthetic */ cf a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (r3 != 0) {
                        cf cfVar = this.a;
                        List list = cfVar.b;
                        cb cbVar2 = cbVar;
                        if (list.contains(cbVar2)) {
                            cd cdVar2 = cbVar2.a;
                            View view = cbVar2.c.P;
                            ogo.d(view, "operation.fragment.mView");
                            cdVar2.a(view, cfVar.a);
                            return;
                        }
                        return;
                    }
                    cf cfVar2 = this.a;
                    List list2 = cfVar2.b;
                    cb cbVar3 = cbVar;
                    list2.remove(cbVar3);
                    cfVar2.c.remove(cbVar3);
                }
            });
        }
    }

    public final void g() {
        bd.V(2);
        boolean isAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            i();
            h(this.b);
            List<ce> au = obr.au(this.c);
            for (ce ceVar : au) {
                ceVar.f = false;
            }
            for (ce ceVar2 : au) {
                if (bd.V(2)) {
                    if (!isAttachedToWindow) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Container ");
                        sb.append(this.a);
                        sb.append(" is not attached to window. ");
                    }
                    Objects.toString(ceVar2);
                }
                ceVar2.e(this.a);
            }
            List<ce> au2 = obr.au(this.b);
            for (ce ceVar3 : au2) {
                ceVar3.f = false;
            }
            for (ce ceVar4 : au2) {
                if (bd.V(2)) {
                    if (!isAttachedToWindow) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Container ");
                        sb2.append(this.a);
                        sb2.append(" is not attached to window. ");
                    }
                    Objects.toString(ceVar4);
                }
                ceVar4.e(this.a);
            }
        }
    }

    public final void h(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ce) list.get(i)).b();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            obr.aA(arrayList, ((ce) it.next()).i);
        }
        List as = obr.as(obr.ax(arrayList));
        int size2 = as.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ca caVar = (ca) as.get(i2);
            ViewGroup viewGroup = this.a;
            ogo.e(viewGroup, "container");
            if (!caVar.b) {
                caVar.d(viewGroup);
            }
            caVar.b = true;
        }
    }

    public final void i() {
        for (ce ceVar : this.b) {
            if (ceVar.b == cc.ADDING) {
                ceVar.g(a.U(ceVar.c.I().getVisibility()), cc.NONE);
            }
        }
    }
}
