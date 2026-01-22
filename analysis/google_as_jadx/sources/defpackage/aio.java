package defpackage;
/* compiled from: PG */
/* renamed from: aio  reason: default package */
/* loaded from: classes.dex */
public final class aio extends ofb implements ofx {
    Object a;
    int b;
    /* synthetic */ Object c;
    final /* synthetic */ agp d;
    final /* synthetic */ oft e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aio(agp agpVar, oei oeiVar, oft oftVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.d = agpVar;
        this.e = oftVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.f != 0) {
            return ((aio) c((aid) obj, (oei) obj2)).b(ocn.a);
        }
        return ((aio) c((aid) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
        if (r10.a(r9) == r0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0107, code lost:
        if (r10.a(r9) == r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0139  */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        aid aidVar;
        Object obj2;
        Object obj3;
        aid aidVar2;
        aid aidVar3;
        Object d;
        aid aidVar4;
        Object obj4;
        Object obj5;
        aid aidVar5;
        aid aidVar6;
        Object d2;
        if (this.f != 0) {
            Object obj6 = oeq.a;
            int i = this.b;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            obj6 = this.c;
                            obr.k(obj);
                            if (!((Boolean) obj).booleanValue()) {
                                this.d.b().b();
                            }
                            return obj6;
                        }
                        aidVar6 = (aid) this.c;
                        obr.k(obj);
                        this.c = obj;
                        this.b = 4;
                        d2 = aidVar6.d();
                        if (d2 != obj6) {
                            obj6 = obj;
                            obj = d2;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                        }
                        return obj6;
                    }
                    obj5 = this.a;
                    aidVar5 = (aid) this.c;
                    obr.k(obj);
                    ain ainVar = new ain(null, this.e, 1, null);
                    this.c = aidVar5;
                    this.a = null;
                    this.b = 3;
                    obj = aidVar5.c((ahd) obj5, ainVar, this);
                    if (obj != obj6) {
                        aidVar6 = aidVar5;
                        this.c = obj;
                        this.b = 4;
                        d2 = aidVar6.d();
                        if (d2 != obj6) {
                        }
                    }
                    return obj6;
                }
                obj4 = this.a;
                aidVar4 = (aid) this.c;
                obr.k(obj);
            } else {
                obr.k(obj);
                aidVar4 = (aid) this.c;
                ahd ahdVar = ahd.IMMEDIATE;
                this.c = aidVar4;
                this.a = ahdVar;
                this.b = 1;
                Object d3 = aidVar4.d();
                if (d3 != obj6) {
                    obj4 = ahdVar;
                    obj = d3;
                }
                return obj6;
            }
            if (!((Boolean) obj).booleanValue()) {
                agc b = this.d.b();
                this.c = aidVar4;
                this.a = obj4;
                this.b = 2;
            }
            obj5 = obj4;
            aidVar5 = aidVar4;
            ain ainVar2 = new ain(null, this.e, 1, null);
            this.c = aidVar5;
            this.a = null;
            this.b = 3;
            obj = aidVar5.c((ahd) obj5, ainVar2, this);
            if (obj != obj6) {
            }
            return obj6;
        }
        Object obj7 = oeq.a;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        obj7 = this.c;
                        obr.k(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            this.d.b().b();
                        }
                        return obj7;
                    }
                    aidVar3 = (aid) this.c;
                    obr.k(obj);
                    this.c = obj;
                    this.b = 4;
                    d = aidVar3.d();
                    if (d != obj7) {
                        obj7 = obj;
                        obj = d;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                    return obj7;
                }
                obj3 = this.a;
                aidVar2 = (aid) this.c;
                obr.k(obj);
                ain ainVar3 = new ain(null, this.e, 0);
                this.c = aidVar2;
                this.a = null;
                this.b = 3;
                obj = aidVar2.c((ahd) obj3, ainVar3, this);
                if (obj != obj7) {
                    aidVar3 = aidVar2;
                    this.c = obj;
                    this.b = 4;
                    d = aidVar3.d();
                    if (d != obj7) {
                    }
                }
                return obj7;
            }
            obj2 = this.a;
            aidVar = (aid) this.c;
            obr.k(obj);
        } else {
            obr.k(obj);
            aidVar = (aid) this.c;
            ahd ahdVar2 = ahd.IMMEDIATE;
            this.c = aidVar;
            this.a = ahdVar2;
            this.b = 1;
            Object d4 = aidVar.d();
            if (d4 != obj7) {
                obj2 = ahdVar2;
                obj = d4;
            }
            return obj7;
        }
        if (!((Boolean) obj).booleanValue()) {
            agc b2 = this.d.b();
            this.c = aidVar;
            this.a = obj2;
            this.b = 2;
        }
        obj3 = obj2;
        aidVar2 = aidVar;
        ain ainVar32 = new ain(null, this.e, 0);
        this.c = aidVar2;
        this.a = null;
        this.b = 3;
        obj = aidVar2.c((ahd) obj3, ainVar32, this);
        if (obj != obj7) {
        }
        return obj7;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.f != 0) {
            aio aioVar = new aio(this.d, oeiVar, this.e, 1, null);
            aioVar.c = obj;
            return aioVar;
        }
        aio aioVar2 = new aio(this.d, oeiVar, this.e, 0);
        aioVar2.c = obj;
        return aioVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aio(agp agpVar, oei oeiVar, oft oftVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.f = i;
        this.d = agpVar;
        this.e = oftVar;
    }
}
