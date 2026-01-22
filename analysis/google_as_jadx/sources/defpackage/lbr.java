package defpackage;

import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: lbr  reason: default package */
/* loaded from: classes.dex */
class lbr extends lfv implements Serializable {
    private static final long serialVersionUID = 1;
    final lbw b;
    final lbw c;
    final kyz d;
    final kyz e;
    final long f;
    final long g;
    final long h;
    final int i;
    final lcr j;
    final lai k;
    transient lak l;
    final lao m;
    final pac n;

    public lbr(lco lcoVar) {
        lbw lbwVar = lcoVar.j;
        lbw lbwVar2 = lcoVar.k;
        kyz kyzVar = lcoVar.h;
        kyz kyzVar2 = lcoVar.i;
        long j = lcoVar.n;
        long j2 = lcoVar.m;
        long j3 = lcoVar.l;
        lao laoVar = lcoVar.v;
        int i = lcoVar.g;
        lcr lcrVar = lcoVar.p;
        lai laiVar = lcoVar.q;
        pac pacVar = lcoVar.w;
        this.b = lbwVar;
        this.c = lbwVar2;
        this.d = kyzVar;
        this.e = kyzVar2;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.m = laoVar;
        this.i = i;
        this.j = lcrVar;
        this.k = (laiVar == lai.a || laiVar == lap.b) ? null : laiVar;
        this.n = pacVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        this.l = c().a();
    }

    private Object readResolve() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final lap c() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        lap lapVar = new lap();
        lbw lbwVar = lapVar.g;
        boolean z9 = true;
        if (lbwVar == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.aq(z, "Key strength was already set to %s", lbwVar);
        lbw lbwVar2 = this.b;
        hgz.at(lbwVar2);
        lapVar.g = lbwVar2;
        lbw lbwVar3 = lapVar.h;
        if (lbwVar3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        hgz.aq(z2, "Value strength was already set to %s", lbwVar3);
        lbw lbwVar4 = this.c;
        hgz.at(lbwVar4);
        lapVar.h = lbwVar4;
        kyz kyzVar = lapVar.k;
        if (kyzVar == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        hgz.aq(z3, "key equivalence was already set to %s", kyzVar);
        kyz kyzVar2 = this.d;
        hgz.at(kyzVar2);
        lapVar.k = kyzVar2;
        kyz kyzVar3 = lapVar.l;
        if (kyzVar3 == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        hgz.aq(z4, "value equivalence was already set to %s", kyzVar3);
        kyz kyzVar4 = this.e;
        hgz.at(kyzVar4);
        lapVar.l = kyzVar4;
        lapVar.d(this.i);
        lapVar.h(this.j);
        lapVar.c = false;
        long j = this.f;
        if (j > 0) {
            lapVar.f(j, TimeUnit.NANOSECONDS);
        }
        long j2 = this.g;
        if (j2 > 0) {
            lapVar.e(j2, TimeUnit.NANOSECONDS);
        }
        lao laoVar = this.m;
        if (laoVar != lao.a) {
            if (lapVar.p == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            hgz.am(z5);
            if (lapVar.c) {
                long j3 = lapVar.e;
                if (j3 == -1) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                hgz.ap(z8, "weigher can not be combined with maximum size (%s provided)", j3);
            }
            hgz.at(laoVar);
            lapVar.p = laoVar;
            long j4 = this.h;
            if (j4 != -1) {
                long j5 = lapVar.f;
                if (j5 == -1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                hgz.ap(z6, "maximum weight was already set to %s", j5);
                long j6 = lapVar.e;
                if (j6 == -1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                hgz.ap(z7, "maximum size was already set to %s", j6);
                hgz.ab(true, "maximum weight must not be negative");
                lapVar.f = j4;
            }
        } else {
            long j7 = this.h;
            if (j7 != -1) {
                lapVar.g(j7);
            }
        }
        lai laiVar = this.k;
        if (laiVar != null) {
            if (lapVar.n != null) {
                z9 = false;
            }
            hgz.am(z9);
            lapVar.n = laiVar;
        }
        return lapVar;
    }

    @Override // defpackage.lfv
    protected final /* synthetic */ Object i() {
        return this.l;
    }
}
