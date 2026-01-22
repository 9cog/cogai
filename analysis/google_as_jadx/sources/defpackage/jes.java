package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jes  reason: default package */
/* loaded from: classes.dex */
public final class jes {
    public final Object a;
    public final Object b;

    public jes(Set set) {
        this.a = set;
        this.b = new ojc(ode.a, ojd.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.lang.Iterable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(oei oeiVar) {
        jep jepVar;
        int i;
        Iterator it;
        if (oeiVar instanceof jep) {
            jepVar = (jep) oeiVar;
            int i2 = jepVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jepVar.d = i2 - Integer.MIN_VALUE;
                Object obj = jepVar.b;
                oeq oeqVar = oeq.a;
                i = jepVar.d;
                if (i == 0) {
                    if (i == 1) {
                        Object obj2 = jepVar.a;
                        obr.k(obj);
                        it = obj2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    it = this.a.iterator();
                }
                while (it.hasNext()) {
                    jepVar.a = it;
                    jepVar.d = 1;
                    if (((jeo) it.next()).a(jepVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                return true;
            }
        }
        jepVar = new jep(this, oeiVar);
        Object obj3 = jepVar.b;
        oeq oeqVar2 = oeq.a;
        i = jepVar.d;
        if (i == 0) {
        }
        while (it.hasNext()) {
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.lang.Iterable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, long j2, oei oeiVar) {
        jeq jeqVar;
        int i;
        long j3;
        jeq jeqVar2;
        Iterator it;
        long j4;
        if (oeiVar instanceof jeq) {
            jeqVar = (jeq) oeiVar;
            int i2 = jeqVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jeqVar.f = i2 - Integer.MIN_VALUE;
                Object obj = jeqVar.d;
                oeq oeqVar = oeq.a;
                i = jeqVar.f;
                if (i == 0) {
                    if (i == 1) {
                        j3 = jeqVar.b;
                        long j5 = jeqVar.a;
                        Object obj2 = jeqVar.c;
                        obr.k(obj);
                        jeqVar2 = jeqVar;
                        it = obj2;
                        j4 = j5;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    j3 = j2;
                    jeqVar2 = jeqVar;
                    it = this.a.iterator();
                    j4 = j;
                }
                while (it.hasNext()) {
                    jeqVar2.c = it;
                    jeqVar2.a = j4;
                    jeqVar2.b = j3;
                    jeqVar2.f = 1;
                    if (((jeo) it.next()).b(j4, j3, jeqVar2) == oeqVar) {
                        return oeqVar;
                    }
                }
                return true;
            }
        }
        jeqVar = new jeq(this, oeiVar);
        Object obj3 = jeqVar.d;
        oeq oeqVar2 = oeq.a;
        i = jeqVar.f;
        if (i == 0) {
        }
        while (it.hasNext()) {
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0097 -> B:17:0x0058). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(oei oeiVar) {
        jer jerVar;
        int i;
        long epochMilli;
        Iterator it;
        jeo jeoVar;
        jes jesVar;
        if (oeiVar instanceof jer) {
            jerVar = (jer) oeiVar;
            int i2 = jerVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jerVar.f = i2 - Integer.MIN_VALUE;
                Object obj = jerVar.d;
                oeq oeqVar = oeq.a;
                i = jerVar.f;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            epochMilli = jerVar.c;
                            Object obj2 = jerVar.a;
                            jes jesVar2 = jerVar.g;
                            obr.k(obj);
                            it = obj2;
                            this = jesVar2;
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        epochMilli = jerVar.c;
                        Object obj3 = jerVar.b;
                        Object obj4 = jerVar.a;
                        jesVar = jerVar.g;
                        obr.k(obj);
                        it = obj4;
                        jeoVar = obj3;
                        jerVar.g = jesVar;
                        jerVar.a = it;
                        jerVar.b = null;
                        jerVar.c = epochMilli;
                        jerVar.f = 2;
                        if (jeoVar.d((Set) ((ojc) jesVar.b).a, jerVar) != oeqVar) {
                            this = jesVar;
                        }
                        return oeqVar;
                    }
                } else {
                    obr.k(obj);
                    epochMilli = jfx.a().toEpochMilli();
                    it = this.a.iterator();
                }
                if (!it.hasNext()) {
                    jeo jeoVar2 = (jeo) it.next();
                    jerVar.g = this;
                    jerVar.a = it;
                    jerVar.b = jeoVar2;
                    jerVar.c = epochMilli;
                    jerVar.f = 1;
                    if (jeoVar2.c(epochMilli, (Set) ((ojc) this.b).a, jerVar) != oeqVar) {
                        jesVar = this;
                        jeoVar = jeoVar2;
                        jerVar.g = jesVar;
                        jerVar.a = it;
                        jerVar.b = null;
                        jerVar.c = epochMilli;
                        jerVar.f = 2;
                        if (jeoVar.d((Set) ((ojc) jesVar.b).a, jerVar) != oeqVar) {
                        }
                    }
                    return oeqVar;
                }
                return ocn.a;
            }
        }
        jerVar = new jer(this, oeiVar);
        Object obj5 = jerVar.d;
        oeq oeqVar2 = oeq.a;
        i = jerVar.f;
        if (i == 0) {
        }
        if (!it.hasNext()) {
        }
    }

    public jes() {
        this.a = new Object();
        this.b = new LinkedHashMap();
    }
}
