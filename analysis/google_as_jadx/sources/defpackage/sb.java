package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: sb  reason: default package */
/* loaded from: classes.dex */
public final class sb {
    static int a;
    public final int c;
    public int d;
    final ArrayList b = new ArrayList();
    ArrayList e = null;
    private int f = -1;

    public sb(int i) {
        int i2 = a;
        a = i2 + 1;
        this.c = i2;
        this.d = i;
    }

    public final int a(qz qzVar, int i) {
        int o;
        int o2;
        if (this.b.size() == 0) {
            return 0;
        }
        ArrayList arrayList = this.b;
        ri riVar = ((ri) arrayList.get(0)).U;
        qzVar.k();
        riVar.b(qzVar, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ri) arrayList.get(i2)).b(qzVar, false);
        }
        if (i == 0) {
            rj rjVar = (rj) riVar;
            if (rjVar.at > 0) {
                kr.v(rjVar, qzVar, arrayList, 0);
            }
        }
        if (i == 1) {
            rj rjVar2 = (rj) riVar;
            if (rjVar2.au > 0) {
                kr.v(rjVar2, qzVar, arrayList, 1);
            }
        }
        try {
            qzVar.j();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.e = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.e.add(new kr((ri) arrayList.get(i3)));
        }
        if (i == 0) {
            rj rjVar3 = (rj) riVar;
            o = qz.o(rjVar3.J);
            o2 = qz.o(rjVar3.L);
            qzVar.k();
        } else {
            rj rjVar4 = (rj) riVar;
            o = qz.o(rjVar4.K);
            o2 = qz.o(rjVar4.M);
            qzVar.k();
        }
        return o2 - o;
    }

    public final void b(ArrayList arrayList) {
        int size = this.b.size();
        if (this.f != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                sb sbVar = (sb) arrayList.get(i);
                if (this.f == sbVar.c) {
                    c(this.d, sbVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final void c(int i, sb sbVar) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ri riVar = (ri) arrayList.get(i2);
            sbVar.d(riVar);
            if (i == 0) {
                riVar.ao = sbVar.c;
            } else {
                riVar.ap = sbVar.c;
            }
        }
        this.f = sbVar.c;
    }

    public final boolean d(ri riVar) {
        if (this.b.contains(riVar)) {
            return false;
        }
        this.b.add(riVar);
        return true;
    }

    public final String toString() {
        String str;
        ArrayList arrayList;
        StringBuilder sb = new StringBuilder();
        int i = this.d;
        if (i == 0) {
            str = "Horizontal";
        } else if (i == 1) {
            str = "Vertical";
        } else {
            str = "Both";
        }
        sb.append(str);
        sb.append(" [");
        sb.append(this.c);
        sb.append("] <");
        String sb2 = sb.toString();
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            sb2 = sb2 + " " + ((ri) arrayList.get(i2)).ai;
        }
        return sb2.concat(" >");
    }
}
