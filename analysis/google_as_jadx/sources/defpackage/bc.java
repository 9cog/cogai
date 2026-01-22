package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: bc  reason: default package */
/* loaded from: classes.dex */
final class bc implements ba {
    final /* synthetic */ bd a;

    public bc(bd bdVar) {
        this.a = bdVar;
    }

    @Override // defpackage.ba
    public final boolean h(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        boolean ae;
        int i;
        bd bdVar = this.a;
        if (bd.V(2)) {
            Objects.toString(bdVar.a);
        }
        int i2 = 0;
        if (bdVar.b.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            ae = false;
        } else {
            bdVar.e = (d) bdVar.b.get(arrayList3.size() - 1);
            ArrayList arrayList4 = bdVar.e.d;
            int size = arrayList4.size();
            for (int i3 = 0; i3 < size; i3++) {
                ac acVar = ((bo) arrayList4.get(i3)).b;
                if (acVar != null) {
                    acVar.s = true;
                }
            }
            ae = bdVar.ae(arrayList, arrayList2, -1, 0);
        }
        if (!this.a.i.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).booleanValue();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                linkedHashSet.addAll(bd.ab((d) arrayList.get(i4)));
            }
            ArrayList arrayList5 = this.a.i;
            int size3 = arrayList5.size();
            while (i2 < size3) {
                az azVar = (az) arrayList5.get(i2);
                Iterator it = linkedHashSet.iterator();
                while (true) {
                    i = i2 + 1;
                    if (it.hasNext()) {
                        ac acVar2 = (ac) it.next();
                        azVar.e();
                    }
                }
                i2 = i;
            }
        }
        return ae;
    }
}
