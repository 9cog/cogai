package defpackage;

import java.util.NoSuchElementException;
import java.util.Set;
/* compiled from: PG */
/* renamed from: enf  reason: default package */
/* loaded from: classes.dex */
public final class enf extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ String c;
    final /* synthetic */ enk d;
    final /* synthetic */ Object e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enf(String str, enk enkVar, String str2, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.e = str;
        this.d = enkVar;
        this.c = str2;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return ((enf) c((okh) obj, (oei) obj2)).b(ocn.a);
                }
                return ((enf) c((okh) obj, (oei) obj2)).b(ocn.a);
            }
            return ((enf) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((enf) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
        if (((defpackage.elm) r3).b(new java.lang.String[]{r14.c}, r14) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00da, code lost:
        if (((defpackage.elm) r3).b(new java.lang.String[]{r14.c}, r14) == r0) goto L29;
     */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.Set, java.lang.Object] */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    oeq oeqVar = oeq.a;
                    int i2 = this.b;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            obr.k(obj);
                            return ocn.a;
                        }
                        obj5 = this.a;
                        obr.k(obj);
                    } else {
                        obr.k(obj);
                        enk.a.l().G("Setting %s to %s", this.c, this.e);
                        elm elmVar = new elm(null, null, null, null, obr.y(this.c), 15);
                        enk enkVar = this.d;
                        ene eneVar = new ene(enkVar, this.c, (Set) this.e, elmVar, (oei) null, 3, (byte[]) null);
                        this.a = elmVar;
                        this.b = 1;
                        if (dph.f(enkVar.b, eneVar, this) != oeqVar) {
                            obj5 = elmVar;
                        }
                        return oeqVar;
                    }
                    this.a = null;
                    this.b = 2;
                } else {
                    oeq oeqVar2 = oeq.a;
                    int i3 = this.b;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            obr.k(obj);
                            return ocn.a;
                        }
                        obj4 = this.a;
                        obr.k(obj);
                    } else {
                        obr.k(obj);
                        enk.a.l().G("Setting %s to %s", this.c, this.e);
                        elm elmVar2 = new elm(null, null, null, obr.y(this.c), null, 23);
                        enk enkVar2 = this.d;
                        ene eneVar2 = new ene(enkVar2, this.c, (String) this.e, elmVar2, (oei) null, 2, (byte[]) null);
                        this.a = elmVar2;
                        this.b = 1;
                        if (dph.f(enkVar2.b, eneVar2, this) != oeqVar2) {
                            obj4 = elmVar2;
                        }
                        return oeqVar2;
                    }
                    this.a = null;
                    this.b = 2;
                }
            } else {
                oeq oeqVar3 = oeq.a;
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        obr.k(obj);
                        return obj;
                    }
                    obj3 = this.a;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    elm elmVar3 = new elm(null, null, null, obr.y(this.e), null, 23);
                    enk enkVar3 = this.d;
                    ene eneVar3 = new ene(enkVar3, (String) this.e, this.c, elmVar3, (oei) null, 1);
                    this.a = elmVar3;
                    this.b = 1;
                    if (dph.f(enkVar3.b, eneVar3, this) != oeqVar3) {
                        obj3 = elmVar3;
                    }
                    return oeqVar3;
                }
                Object obj6 = this.e;
                this.a = null;
                this.b = 2;
                ojt ojtVar = (ojt) ((elm) obj3).d.get(obj6);
                if (ojtVar != null) {
                    obj = ojtVar.y(this);
                    if (obj != oeqVar3) {
                        return obj;
                    }
                    return oeqVar3;
                }
                throw new NoSuchElementException(a.am((String) obj6, "No string with key ", " was requested. Did you forget to pass stringKeys in constructor?"));
            }
        } else {
            oeq oeqVar4 = oeq.a;
            int i5 = this.b;
            if (i5 != 0) {
                if (i5 != 1) {
                    obr.k(obj);
                    return obj;
                }
                obj2 = this.a;
                obr.k(obj);
            } else {
                obr.k(obj);
                elm elmVar4 = new elm(null, null, null, null, obr.y(this.c), 15);
                enk enkVar4 = this.d;
                ene eneVar4 = new ene(enkVar4, this.c, (Set) this.e, elmVar4, (oei) null, 0);
                this.a = elmVar4;
                this.b = 1;
                if (dph.f(enkVar4.b, eneVar4, this) != oeqVar4) {
                    obj2 = elmVar4;
                }
                return oeqVar4;
            }
            String str = this.c;
            this.a = null;
            this.b = 2;
            ojt ojtVar2 = (ojt) ((elm) obj2).e.get(str);
            if (ojtVar2 != null) {
                obj = ojtVar2.y(this);
                if (obj != oeqVar4) {
                    return obj;
                }
                return oeqVar4;
            }
            throw new NoSuchElementException(a.am(str, "No string set with key ", " was requested. Did you forget to pass stringSetKeys in constructor?"));
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.Set, java.lang.Object] */
    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return new enf(this.c, (Set) this.e, this.d, oeiVar, 3);
                }
                return new enf(this.c, (String) this.e, this.d, oeiVar, 2);
            }
            return new enf((String) this.e, this.d, this.c, oeiVar, 1);
        }
        return new enf(this.c, this.d, (Set) this.e, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enf(String str, enk enkVar, Set set, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.c = str;
        this.d = enkVar;
        this.e = set;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enf(String str, String str2, enk enkVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.c = str;
        this.e = str2;
        this.d = enkVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enf(String str, Set set, enk enkVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.c = str;
        this.e = set;
        this.d = enkVar;
    }
}
