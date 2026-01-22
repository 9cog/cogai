package defpackage;

import java.lang.ref.ReferenceQueue;
/* compiled from: PG */
/* renamed from: lju  reason: default package */
/* loaded from: classes.dex */
public final class lju implements ljm {
    private final /* synthetic */ int g;
    public static final lju f = new lju(5);
    public static final lju e = new lju(4);
    public static final lju d = new lju(3);
    public static final lju c = new lju(2);
    public static final lju b = new lju(1);
    public static final lju a = new lju(0);

    public lju(int i) {
        this.g = i;
    }

    public static final ljw g(Object obj, int i, ljw ljwVar) {
        if (ljwVar == null) {
            return new ljw(obj, i);
        }
        return new ljv(obj, i, ljwVar);
    }

    public static final ljt h(Object obj, int i, ljt ljtVar) {
        if (ljtVar == null) {
            return new ljt(obj, i);
        }
        return new ljs(obj, i, ljtVar);
    }

    public static final ljy i(Object obj, int i, ljy ljyVar) {
        if (ljyVar == null) {
            return new ljy(obj, i);
        }
        return new ljx(obj, i, ljyVar);
    }

    public static final lkd j(lke lkeVar, Object obj, int i, lkd lkdVar) {
        ReferenceQueue referenceQueue = lkeVar.g;
        if (lkdVar == null) {
            return new lkd(referenceQueue, obj, i);
        }
        return new lkc(referenceQueue, obj, i, lkdVar);
    }

    public static final lkg k(lkh lkhVar, Object obj, int i, lkg lkgVar) {
        ReferenceQueue referenceQueue = lkhVar.g;
        if (lkgVar == null) {
            return new lkg(referenceQueue, obj, i);
        }
        return new lkf(referenceQueue, obj, i, lkgVar);
    }

    public static final lkj l(lkk lkkVar, Object obj, int i, lkj lkjVar) {
        ReferenceQueue referenceQueue = lkkVar.g;
        if (lkjVar == null) {
            return new lkj(referenceQueue, obj, i);
        }
        return new lki(referenceQueue, obj, i, lkjVar);
    }

    @Override // defpackage.ljm
    public final /* synthetic */ ljl a(ljp ljpVar, ljl ljlVar, ljl ljlVar2) {
        int i = this.g;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            lkk lkkVar = (lkk) ljpVar;
                            lkj lkjVar = (lkj) ljlVar;
                            lkj lkjVar2 = (lkj) ljlVar2;
                            Object obj = lkjVar.get();
                            if (obj == null || ljp.m(lkjVar)) {
                                return null;
                            }
                            lkj l = l(lkkVar, obj, lkjVar.a, lkjVar2);
                            l.b = lkjVar.b.b(lkkVar.h, l);
                            return l;
                        }
                        lkh lkhVar = (lkh) ljpVar;
                        lkg lkgVar = (lkg) ljlVar;
                        lkg lkgVar2 = (lkg) ljlVar2;
                        Object obj2 = lkgVar.get();
                        if (obj2 == null) {
                            return null;
                        }
                        lkg k = k(lkhVar, obj2, lkgVar.a, lkgVar2);
                        k.b = lkgVar.b;
                        return k;
                    }
                    lke lkeVar = (lke) ljpVar;
                    lkd lkdVar = (lkd) ljlVar;
                    lkd lkdVar2 = (lkd) ljlVar2;
                    Object obj3 = lkdVar.get();
                    if (obj3 == null) {
                        return null;
                    }
                    return j(lkeVar, obj3, lkdVar.a, lkdVar2);
                }
                ljz ljzVar = (ljz) ljpVar;
                ljy ljyVar = (ljy) ljlVar;
                ljy ljyVar2 = (ljy) ljlVar2;
                if (ljp.m(ljyVar)) {
                    return null;
                }
                ljy i2 = i(ljyVar.a, ljyVar.b, ljyVar2);
                i2.c = ljyVar.c.b(ljzVar.g, i2);
                return i2;
            }
            ljt ljtVar = (ljt) ljlVar;
            return h(ljtVar.a, ljtVar.b, (ljt) ljlVar2);
        }
        ljw ljwVar = (ljw) ljlVar;
        ljw g = g(ljwVar.a, ljwVar.b, (ljw) ljlVar2);
        g.c = ljwVar.c;
        return g;
    }

    @Override // defpackage.ljm
    public final /* synthetic */ ljl b(ljp ljpVar, Object obj, int i, ljl ljlVar) {
        int i2 = this.g;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            return l((lkk) ljpVar, obj, i, (lkj) ljlVar);
                        }
                        return k((lkh) ljpVar, obj, i, (lkg) ljlVar);
                    }
                    return j((lke) ljpVar, obj, i, (lkd) ljlVar);
                }
                ljz ljzVar = (ljz) ljpVar;
                return i(obj, i, (ljy) ljlVar);
            }
            return h(obj, i, (ljt) ljlVar);
        }
        return g(obj, i, (ljw) ljlVar);
    }

    @Override // defpackage.ljm
    public final /* synthetic */ ljp c(lkp lkpVar, int i) {
        int i2 = this.g;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            return new lkk(lkpVar, i);
                        }
                        return new lkh(lkpVar, i);
                    }
                    return new lke(lkpVar, i);
                }
                return new ljz(lkpVar, i);
            }
            return new ljp(lkpVar, i, (byte[]) null);
        }
        return new ljp(lkpVar, i, (char[]) null);
    }

    @Override // defpackage.ljm
    public final ljr d() {
        int i = this.g;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return ljr.WEAK;
                        }
                        return ljr.WEAK;
                    }
                    return ljr.WEAK;
                }
                return ljr.STRONG;
            }
            return ljr.STRONG;
        }
        return ljr.STRONG;
    }

    @Override // defpackage.ljm
    public final ljr e() {
        int i = this.g;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return ljr.WEAK;
                        }
                        return ljr.STRONG;
                    }
                    return ljr.STRONG;
                }
                return ljr.WEAK;
            }
            return ljr.STRONG;
        }
        return ljr.STRONG;
    }

    @Override // defpackage.ljm
    public final /* synthetic */ void f(ljp ljpVar, ljl ljlVar, Object obj) {
        int i = this.g;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            lkj lkjVar = (lkj) ljlVar;
                            lkm lkmVar = lkjVar.b;
                            lkjVar.b = new lkn(((lkk) ljpVar).h, obj, lkjVar);
                            lkmVar.clear();
                            return;
                        }
                        lkh lkhVar = (lkh) ljpVar;
                        ((lkg) ljlVar).b = obj;
                        return;
                    }
                    lke lkeVar = (lke) ljpVar;
                    lkd lkdVar = (lkd) ljlVar;
                    ljb ljbVar = (ljb) obj;
                    return;
                }
                ljy ljyVar = (ljy) ljlVar;
                lkm lkmVar2 = ljyVar.c;
                ljyVar.c = new lkn(((ljz) ljpVar).g, obj, ljyVar);
                lkmVar2.clear();
                return;
            }
            ljt ljtVar = (ljt) ljlVar;
            ljb ljbVar2 = (ljb) obj;
            return;
        }
        ((ljw) ljlVar).c = obj;
    }
}
