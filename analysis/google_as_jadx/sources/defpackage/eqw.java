package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: eqw  reason: default package */
/* loaded from: classes.dex */
public final class eqw implements brk {
    private final era a = new era();

    private static boolean c(bqw bqwVar) {
        if (bqwVar != bqw.ACTIVITY_STARTED && bqwVar != bqw.ACTIVITY_RESUMED && bqwVar != bqw.ACTIVITY_PAUSED && bqwVar != bqw.ACTIVITY_STOPPED && bqwVar != bqw.ACTIVITY_DESTROYED) {
            return false;
        }
        return true;
    }

    private static boolean d(bqw bqwVar) {
        if (bqwVar != bqw.SESSION_CREATED && bqwVar != bqw.SESSION_DESTROYED && bqwVar != bqw.SESSION_RESUMED && bqwVar != bqw.SESSION_PAUSED) {
            return false;
        }
        return true;
    }

    @Override // defpackage.bre
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        bqe a;
        ArrayList arrayList;
        bqx bqxVar = (bqx) bqjVar;
        bqw bqwVar = bqxVar.a;
        if (c(bqwVar) || d(bqwVar)) {
            bqu d = bqqVar.a().d();
            bqw bqwVar2 = bqxVar.a;
            long j = bqxVar.b;
            long a2 = bqqVar.a().a();
            if (c(bqwVar2)) {
                era eraVar = this.a;
                eqz eqzVar = (eqz) eraVar.a.get(d.b);
                if (eqzVar == null) {
                    eqzVar = new eqz(d);
                    while (eraVar.a.size() >= 20) {
                        eqz eqzVar2 = null;
                        for (eqz eqzVar3 : eraVar.a.values()) {
                            if (eqzVar3.b == bqw.ACTIVITY_DESTROYED || eraVar.a.size() >= 40) {
                                if (eqzVar2 == null || eqzVar3.e < eqzVar2.e) {
                                    eqzVar2 = eqzVar3;
                                }
                            }
                        }
                        if (eqzVar2 == null) {
                            break;
                        }
                        eraVar.a.remove(eqzVar2.a.b);
                    }
                    eraVar.a.put(d.b, eqzVar);
                }
                if (eqzVar.b != bqwVar2) {
                    eqzVar.a(bqwVar2, a2);
                    if (bqwVar2 == bqw.ACTIVITY_RESUMED) {
                        eraVar.d = d;
                        bqe bqeVar = new bqe(d, false, a2, Long.MAX_VALUE);
                        while (eraVar.b.size() >= 100) {
                            eraVar.b.remove(arrayList.size() - 1);
                        }
                        int i = 0;
                        while (i < eraVar.b.size() && ((bqe) eraVar.b.get(i)).c > bqeVar.c) {
                            i++;
                        }
                        eraVar.b.add(i, bqeVar);
                    } else if (bqwVar2 != bqw.ACTIVITY_PAUSED && eraVar.d != d) {
                        if (bqwVar2 == bqw.ACTIVITY_DESTROYED) {
                            eraVar.a.remove(d.b);
                        }
                    } else {
                        if (eraVar.d == d) {
                            eraVar.d = null;
                        }
                        bqe a3 = eraVar.a(d);
                        if (a3 != null && a3.d == Long.MAX_VALUE) {
                            ArrayList arrayList2 = eraVar.b;
                            arrayList2.set(arrayList2.indexOf(a3), new bqe(a3.a, a3.b, a3.c, a2));
                        }
                    }
                }
            } else if (d(bqwVar2)) {
                era eraVar2 = this.a;
                if (j > 0) {
                    eraVar2.c = (eraVar2.c / 2) + ((a2 - j) / 2);
                }
                if ((bqwVar2 == bqw.SESSION_RESUMED || bqwVar2 == bqw.SESSION_PAUSED) && (a = eraVar2.a(d)) != null && 1000 + j >= a.c && j - 1000 <= a.d) {
                    ArrayList arrayList3 = eraVar2.b;
                    arrayList3.set(arrayList3.indexOf(a), new bqe(a.a, true, a.c, a.d));
                }
            }
        }
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
