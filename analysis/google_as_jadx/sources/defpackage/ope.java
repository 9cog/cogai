package defpackage;

import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: ope  reason: default package */
/* loaded from: classes.dex */
public final class ope extends opk implements ooa, opy, opc, oot {
    private final ojc a;
    private int b;

    public ope(Object obj) {
        this.a = new ojc(obj, ojd.a);
    }

    @Override // defpackage.oot, defpackage.oob
    public final Object a(Object obj, oei oeiVar) {
        d(obj);
        return ocn.a;
    }

    @Override // defpackage.opy
    public final ooa bT(oeo oeoVar) {
        boolean z = okk.a;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0091, code lost:
        if (defpackage.ogo.i(r12, r8) == false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0056: MOVE  (r11 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:22:0x0055 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:32:0x0082, B:34:0x0088, B:36:0x008d, B:45:0x00ad, B:47:0x00be, B:49:0x00e0, B:50:0x00e5, B:52:0x00ed, B:53:0x00f0, B:55:0x00f4, B:38:0x0093, B:42:0x009a, B:24:0x005f, B:31:0x0074, B:29:0x0070, B:59:0x00fa, B:60:0x0105), top: B:63:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:32:0x0082, B:34:0x0088, B:36:0x008d, B:45:0x00ad, B:47:0x00be, B:49:0x00e0, B:50:0x00e5, B:52:0x00ed, B:53:0x00f0, B:55:0x00f4, B:38:0x0093, B:42:0x009a, B:24:0x005f, B:31:0x0074, B:29:0x0070, B:59:0x00fa, B:60:0x0105), top: B:63:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:32:0x0082, B:34:0x0088, B:36:0x008d, B:45:0x00ad, B:47:0x00be, B:49:0x00e0, B:50:0x00e5, B:52:0x00ed, B:53:0x00f0, B:55:0x00f4, B:38:0x0093, B:42:0x009a, B:24:0x005f, B:31:0x0074, B:29:0x0070, B:59:0x00fa, B:60:0x0105), top: B:63:0x0022 }] */
    /* JADX WARN: Type inference failed for: r11v1, types: [opk] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r12v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, opm] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00bc -> B:32:0x0082). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00f8 -> B:32:0x0082). Please submit an issue!!! */
    @Override // defpackage.ooa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bU(oob oobVar, oei oeiVar) {
        opd opdVar;
        oeq oeqVar;
        ?? r2;
        opg opgVar;
        olm olmVar;
        Object obj;
        oob oobVar2;
        Object andSet;
        oob oobVar3;
        Object obj2;
        Object obj3;
        oob oobVar4;
        Object obj4;
        try {
            if (oeiVar instanceof opd) {
                opdVar = (opd) oeiVar;
                int i = opdVar.f;
                if ((i & Integer.MIN_VALUE) != 0) {
                    opdVar.f = i - Integer.MIN_VALUE;
                    Object obj5 = opdVar.d;
                    oeqVar = oeq.a;
                    r2 = opdVar.f;
                    if (r2 == 0) {
                        if (r2 != 1) {
                            try {
                                if (r2 != 2) {
                                    if (r2 == 3) {
                                        Object obj6 = opdVar.c;
                                        ?? r12 = opdVar.b;
                                        opgVar = opdVar.h;
                                        Object obj7 = opdVar.a;
                                        ope opeVar = opdVar.g;
                                        obr.k(obj5);
                                        olmVar = r12;
                                        obj = obj6;
                                        this = opeVar;
                                        oobVar3 = obj7;
                                        obj2 = this.a.a;
                                        if (olmVar != null) {
                                            okl.m(olmVar);
                                        }
                                        if (obj != null) {
                                            oobVar2 = oobVar3;
                                        }
                                        if (obj2 == oqb.a) {
                                            obj3 = null;
                                        } else {
                                            obj3 = obj2;
                                        }
                                        opdVar.g = this;
                                        opdVar.a = oobVar3;
                                        opdVar.h = opgVar;
                                        opdVar.b = olmVar;
                                        opdVar.c = obj2;
                                        opdVar.f = 2;
                                        if (oobVar3.a(obj3, opdVar) != oeqVar) {
                                            obj = obj2;
                                            oobVar2 = oobVar3;
                                            andSet = opgVar.a.getAndSet(opf.a);
                                            ogo.b(andSet);
                                            boolean z = okk.a;
                                            oobVar3 = oobVar2;
                                            if (andSet != opf.b) {
                                                opdVar.g = this;
                                                opdVar.a = oobVar2;
                                                opdVar.h = opgVar;
                                                opdVar.b = olmVar;
                                                opdVar.c = obj;
                                                opdVar.f = 3;
                                                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(opdVar), 1);
                                                cancellableContinuationImpl.q();
                                                if (!a.s(opgVar.a, opf.a, cancellableContinuationImpl)) {
                                                    cancellableContinuationImpl.bN(ocn.a);
                                                }
                                                Object a = cancellableContinuationImpl.a();
                                                if (a == oeq.a) {
                                                    ogl.F(opdVar);
                                                }
                                                if (a != oeq.a) {
                                                    a = ocn.a;
                                                }
                                                if (a != oeqVar) {
                                                    oobVar3 = oobVar2;
                                                }
                                            }
                                            obj2 = this.a.a;
                                            if (olmVar != null) {
                                            }
                                            if (obj != null) {
                                            }
                                            if (obj2 == oqb.a) {
                                            }
                                            opdVar.g = this;
                                            opdVar.a = oobVar3;
                                            opdVar.h = opgVar;
                                            opdVar.b = olmVar;
                                            opdVar.c = obj2;
                                            opdVar.f = 2;
                                            if (oobVar3.a(obj3, opdVar) != oeqVar) {
                                            }
                                        }
                                        return oeqVar;
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Object obj8 = opdVar.c;
                                ?? r122 = opdVar.b;
                                opgVar = opdVar.h;
                                ?? r7 = opdVar.a;
                                ope opeVar2 = opdVar.g;
                                obr.k(obj5);
                                olmVar = r122;
                                obj = obj8;
                                this = opeVar2;
                                oobVar2 = r7;
                                andSet = opgVar.a.getAndSet(opf.a);
                                ogo.b(andSet);
                                boolean z2 = okk.a;
                                oobVar3 = oobVar2;
                                if (andSet != opf.b) {
                                }
                                obj2 = this.a.a;
                                if (olmVar != null) {
                                }
                                if (obj != null) {
                                }
                                if (obj2 == oqb.a) {
                                }
                                opdVar.g = this;
                                opdVar.a = oobVar3;
                                opdVar.h = opgVar;
                                opdVar.b = olmVar;
                                opdVar.c = obj2;
                                opdVar.f = 2;
                                if (oobVar3.a(obj3, opdVar) != oeqVar) {
                                }
                                return oeqVar;
                            } catch (Throwable th) {
                                th = th;
                                this = obj4;
                                this.j(r2);
                                throw th;
                            }
                        }
                        opgVar = opdVar.h;
                        ?? r123 = opdVar.a;
                        this = opdVar.g;
                        obr.k(obj5);
                        oobVar4 = r123;
                    } else {
                        obr.k(obj5);
                        opgVar = (opg) i();
                        boolean z3 = oobVar instanceof oph;
                        oobVar4 = oobVar;
                        if (z3) {
                            oph ophVar = (oph) oobVar;
                            opdVar.g = this;
                            opdVar.a = oobVar;
                            opdVar.h = opgVar;
                            opdVar.f = 1;
                            throw null;
                        }
                    }
                    olmVar = (olm) opdVar.e().get(olm.c);
                    oobVar3 = oobVar4;
                    obj = null;
                    obj2 = this.a.a;
                    if (olmVar != null) {
                    }
                    if (obj != null) {
                    }
                    if (obj2 == oqb.a) {
                    }
                    opdVar.g = this;
                    opdVar.a = oobVar3;
                    opdVar.h = opgVar;
                    opdVar.b = olmVar;
                    opdVar.c = obj2;
                    opdVar.f = 2;
                    if (oobVar3.a(obj3, opdVar) != oeqVar) {
                    }
                    return oeqVar;
                }
            }
            if (r2 == 0) {
            }
            olmVar = (olm) opdVar.e().get(olm.c);
            oobVar3 = oobVar4;
            obj = null;
            obj2 = this.a.a;
            if (olmVar != null) {
            }
            if (obj != null) {
            }
            if (obj2 == oqb.a) {
            }
            opdVar.g = this;
            opdVar.a = oobVar3;
            opdVar.h = opgVar;
            opdVar.b = olmVar;
            opdVar.c = obj2;
            opdVar.f = 2;
            if (oobVar3.a(obj3, opdVar) != oeqVar) {
            }
            return oeqVar;
        } catch (Throwable th2) {
            th = th2;
        }
        opdVar = new opd(this, oeiVar);
        Object obj52 = opdVar.d;
        oeqVar = oeq.a;
        r2 = opdVar.f;
    }

    @Override // defpackage.opc
    public final Object c() {
        orr orrVar = oqb.a;
        Object obj = this.a.a;
        if (obj == orrVar) {
            return null;
        }
        return obj;
    }

    public final void d(Object obj) {
        if (obj == null) {
            obj = oqb.a;
        }
        f(null, obj);
    }

    @Override // defpackage.opk
    public final /* synthetic */ opm e() {
        return new opg();
    }

    public final boolean f(Object obj, Object obj2) {
        int i;
        opm[] opmVarArr;
        orr orrVar;
        synchronized (this) {
            Object obj3 = this.a.a;
            if (obj != null && !ogo.i(obj3, obj)) {
                return false;
            }
            if (ogo.i(obj3, obj2)) {
                return true;
            }
            this.a.c(obj2);
            int i2 = this.b;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.b = i3;
                opm[] opmVarArr2 = this.d;
                while (true) {
                    opg[] opgVarArr = (opg[]) opmVarArr2;
                    if (opgVarArr != null) {
                        for (opg opgVar : opgVarArr) {
                            if (opgVar != null) {
                                while (true) {
                                    Object obj4 = opgVar.a.get();
                                    if (obj4 != null && obj4 != (orrVar = opf.b)) {
                                        orr orrVar2 = opf.a;
                                        if (obj4 == orrVar2) {
                                            if (a.s(opgVar.a, obj4, orrVar)) {
                                                break;
                                            }
                                        } else if (a.s(opgVar.a, obj4, orrVar2)) {
                                            ((CancellableContinuationImpl) obj4).bN(ocn.a);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    synchronized (this) {
                        i = this.b;
                        if (i == i3) {
                            this.b = i3 + 1;
                            return true;
                        }
                        opmVarArr = this.d;
                    }
                    opmVarArr2 = opmVarArr;
                    i3 = i;
                }
            } else {
                this.b = i2 + 2;
                return true;
            }
        }
    }

    @Override // defpackage.opk
    public final /* bridge */ /* synthetic */ opm[] h() {
        return new opg[2];
    }
}
