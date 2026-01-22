package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: kfv  reason: default package */
/* loaded from: classes.dex */
public final class kfv extends bj {
    public final List d;
    public final Integer e;
    public final kbd f;
    private lgy g;

    public kfv(bd bdVar, mwn mwnVar, Integer num, boolean z, boolean z2, kbd kbdVar, int i) {
        super(bdVar);
        ArrayList<kfn> arrayList = new ArrayList(mwnVar.g.size());
        for (mwt mwtVar : mwnVar.g) {
            int J = mic.J(mwtVar.i);
            int i2 = (J == 0 ? 1 : J) - 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            arrayList.add(new kdo(mwtVar));
                        }
                    } else {
                        arrayList.add(new kei(mwtVar));
                    }
                } else {
                    arrayList.add(new kdb(mwtVar));
                }
            } else {
                arrayList.add(new kew(mwtVar));
            }
        }
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        if (kbdVar == kbd.CARD) {
            mvt mvtVar = mwnVar.d;
            arrayList.add(new kga(mvtVar == null ? mvt.b : mvtVar));
        }
        this.d = arrayList;
        int i3 = 0;
        if (z && !arrayList.isEmpty()) {
            arrayList.remove(0);
            i--;
        }
        kcr.c();
        if (i > 0) {
            arrayList.subList(0, i).clear();
        }
        if (z2 && !arrayList.isEmpty()) {
            arrayList.subList(0, arrayList.size() - 1).clear();
        }
        lgu lguVar = new lgu();
        for (kfn kfnVar : arrayList) {
            int i4 = kfnVar.b;
            if (i4 != 0) {
                if (i4 != 5) {
                    lguVar.h(Integer.valueOf(kfnVar.a.e - 1), Integer.valueOf(i3));
                    i3++;
                }
            } else {
                throw null;
            }
        }
        this.g = lguVar.b();
        if (!this.d.isEmpty()) {
            this.e = num;
            this.f = kbdVar;
            return;
        }
        throw new NullPointerException("Questions were missing!");
    }

    public static int g(ac acVar) {
        Bundle bundle = acVar.l;
        if (bundle == null) {
            return -1;
        }
        return bundle.getInt("QuestionIndex", -1);
    }

    @Override // defpackage.alk
    public final int e() {
        return this.d.size();
    }

    public final int h(int i) {
        return ((Integer) this.g.get(Integer.valueOf(i))).intValue();
    }

    public final mwt i(int i) {
        return ((kfn) this.d.get(i)).a;
    }
}
