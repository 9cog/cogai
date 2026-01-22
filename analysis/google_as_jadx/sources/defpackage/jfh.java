package defpackage;

import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jfh  reason: default package */
/* loaded from: classes.dex */
public final class jfh implements jeo {
    private final jeu a;

    public jfh(jeu jeuVar) {
        ogo.e(jeuVar, "dao");
        this.a = jeuVar;
    }

    @Override // defpackage.jeo
    public final Object a(oei oeiVar) {
        return this.a.a(oeiVar);
    }

    @Override // defpackage.jeo
    public final Object b(long j, long j2, oei oeiVar) {
        return this.a.b(j, j2, oeiVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    @Override // defpackage.jeo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(long j, Set set, oei oeiVar) {
        jff jffVar;
        int i;
        Iterator it;
        if (oeiVar instanceof jff) {
            jffVar = (jff) oeiVar;
            int i2 = jffVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jffVar.c = i2 - Integer.MIN_VALUE;
                Object obj = jffVar.a;
                i = jffVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                        this = null;
                        it = null;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    it = set.iterator();
                }
                while (it.hasNext()) {
                    hnd hndVar = (hnd) it.next();
                    if (hndVar instanceof jet) {
                        jeu jeuVar = this.a;
                        jet jetVar = (jet) hndVar;
                        throw null;
                    }
                }
                return ocn.a;
            }
        }
        jffVar = new jff(this, oeiVar);
        Object obj2 = jffVar.a;
        i = jffVar.c;
        if (i == 0) {
        }
        while (it.hasNext()) {
        }
        return ocn.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    @Override // defpackage.jeo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Set set, oei oeiVar) {
        jfg jfgVar;
        int i;
        Iterator it;
        if (oeiVar instanceof jfg) {
            jfgVar = (jfg) oeiVar;
            int i2 = jfgVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jfgVar.c = i2 - Integer.MIN_VALUE;
                Object obj = jfgVar.a;
                i = jfgVar.c;
                if (i == 0) {
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    obr.k(obj);
                                    this = null;
                                    it = null;
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                obr.k(obj);
                                ((Number) obj).intValue();
                                throw null;
                            }
                        } else {
                            obr.k(obj);
                            throw null;
                        }
                    } else {
                        obr.k(obj);
                        ((Number) obj).intValue();
                        throw null;
                    }
                } else {
                    obr.k(obj);
                    it = set.iterator();
                }
                while (it.hasNext()) {
                    hnd hndVar = (hnd) it.next();
                    if (hndVar instanceof jet) {
                        jeu jeuVar = this.a;
                        jet jetVar = (jet) hndVar;
                        throw null;
                    }
                }
                return ocn.a;
            }
        }
        jfgVar = new jfg(this, oeiVar);
        Object obj2 = jfgVar.a;
        i = jfgVar.c;
        if (i == 0) {
        }
        while (it.hasNext()) {
        }
        return ocn.a;
    }
}
