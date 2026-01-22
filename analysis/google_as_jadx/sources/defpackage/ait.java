package defpackage;
/* compiled from: PG */
/* renamed from: ait  reason: default package */
/* loaded from: classes.dex */
public final class ait extends ofb implements ofx {
    Object a;
    int b;
    /* synthetic */ Object c;
    final /* synthetic */ boolean d;
    final /* synthetic */ boolean e;
    final /* synthetic */ agp f;
    final /* synthetic */ oft g;
    private final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ait(boolean z, boolean z2, agp agpVar, oei oeiVar, oft oftVar, int i) {
        super(2, oeiVar);
        this.h = i;
        this.d = z;
        this.e = z2;
        this.f = agpVar;
        this.g = oftVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.h != 0) {
            return ((ait) c((aid) obj, (oei) obj2)).b(ocn.a);
        }
        return ((ait) c((aid) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        Object obj2;
        aid aidVar;
        aid aidVar2;
        Object obj3;
        Object obj4;
        aid aidVar3;
        Object obj5;
        Object obj6;
        aid aidVar4;
        Object obj7;
        if (this.h != 0) {
            oeq oeqVar = oeq.a;
            int i = this.b;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            obj7 = this.c;
                            obr.k(obj);
                            if (((Boolean) obj).booleanValue()) {
                                this.f.b().b();
                                return obj7;
                            }
                            return obj7;
                        }
                        aidVar4 = (aid) this.c;
                        obr.k(obj);
                        if (this.e) {
                            this.c = obj;
                            this.b = 4;
                            Object d = aidVar4.d();
                            if (d != oeqVar) {
                                obj7 = obj;
                                obj = d;
                                if (((Boolean) obj).booleanValue()) {
                                }
                            } else {
                                return oeqVar;
                            }
                        } else {
                            return obj;
                        }
                    } else {
                        Object obj8 = this.a;
                        obr.k(obj);
                        obj6 = obj8;
                        aidVar4 = (aid) this.c;
                        ais aisVar = new ais(null, this.g, 1, null);
                        this.c = aidVar4;
                        this.a = null;
                        this.b = 3;
                        obj = aidVar4.c((ahd) obj6, aisVar, this);
                        if (obj == oeqVar) {
                            return oeqVar;
                        }
                        if (this.e) {
                        }
                    }
                } else {
                    obj5 = this.a;
                    aidVar3 = (aid) this.c;
                    obr.k(obj);
                }
            } else {
                obr.k(obj);
                aidVar3 = (aid) this.c;
                if (this.d) {
                    boolean z = this.e;
                    if (z) {
                        obj5 = ahd.DEFERRED;
                    } else {
                        obj5 = ahd.IMMEDIATE;
                    }
                    if (!z) {
                        this.c = aidVar3;
                        this.a = obj5;
                        this.b = 1;
                        obj = aidVar3.d();
                        if (obj == oeqVar) {
                            return oeqVar;
                        }
                    }
                    obj6 = obj5;
                    aidVar4 = aidVar3;
                    ais aisVar2 = new ais(null, this.g, 1, null);
                    this.c = aidVar4;
                    this.a = null;
                    this.b = 3;
                    obj = aidVar4.c((ahd) obj6, aisVar2, this);
                    if (obj == oeqVar) {
                    }
                    if (this.e) {
                    }
                } else {
                    ogo.c(aidVar3, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.g.a(aidVar3.a);
                }
            }
            if (!((Boolean) obj).booleanValue()) {
                agc b = this.f.b();
                this.c = aidVar3;
                this.a = obj5;
                this.b = 2;
                if (b.a(this) == oeqVar) {
                    return oeqVar;
                }
            }
            obj6 = obj5;
            aidVar4 = aidVar3;
            ais aisVar22 = new ais(null, this.g, 1, null);
            this.c = aidVar4;
            this.a = null;
            this.b = 3;
            obj = aidVar4.c((ahd) obj6, aisVar22, this);
            if (obj == oeqVar) {
            }
            if (this.e) {
            }
        } else {
            oeq oeqVar2 = oeq.a;
            int i2 = this.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            obj4 = this.c;
                            obr.k(obj);
                        } else {
                            aidVar = (aid) this.c;
                            obr.k(obj);
                            if (!this.e) {
                                this.c = obj;
                                this.b = 4;
                                Object d2 = aidVar.d();
                                if (d2 != oeqVar2) {
                                    obj4 = obj;
                                    obj = d2;
                                } else {
                                    return oeqVar2;
                                }
                            } else {
                                return obj;
                            }
                        }
                    } else {
                        Object obj9 = this.a;
                        obr.k(obj);
                        obj2 = obj9;
                        aidVar = (aid) this.c;
                        ais aisVar3 = new ais(null, this.g, 0);
                        this.c = aidVar;
                        this.a = null;
                        this.b = 3;
                        obj = aidVar.c((ahd) obj2, aisVar3, this);
                        if (obj == oeqVar2) {
                            return oeqVar2;
                        }
                        if (!this.e) {
                        }
                    }
                } else {
                    Object obj10 = this.a;
                    aidVar2 = (aid) this.c;
                    obr.k(obj);
                    obj3 = obj10;
                    if (!((Boolean) obj).booleanValue()) {
                        agc b2 = this.f.b();
                        this.c = aidVar2;
                        this.a = obj3;
                        this.b = 2;
                        if (b2.a(this) == oeqVar2) {
                            return oeqVar2;
                        }
                    }
                    obj2 = obj3;
                    aidVar = aidVar2;
                    ais aisVar32 = new ais(null, this.g, 0);
                    this.c = aidVar;
                    this.a = null;
                    this.b = 3;
                    obj = aidVar.c((ahd) obj2, aisVar32, this);
                    if (obj == oeqVar2) {
                    }
                    if (!this.e) {
                    }
                }
            } else {
                obr.k(obj);
                aid aidVar5 = (aid) this.c;
                if (this.d) {
                    boolean z2 = this.e;
                    if (z2) {
                        obj2 = ahd.DEFERRED;
                    } else {
                        obj2 = ahd.IMMEDIATE;
                    }
                    if (!z2) {
                        this.c = aidVar5;
                        this.a = obj2;
                        this.b = 1;
                        Object d3 = aidVar5.d();
                        if (d3 != oeqVar2) {
                            aidVar2 = aidVar5;
                            obj = d3;
                            obj3 = obj2;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            obj2 = obj3;
                            aidVar = aidVar2;
                            ais aisVar322 = new ais(null, this.g, 0);
                            this.c = aidVar;
                            this.a = null;
                            this.b = 3;
                            obj = aidVar.c((ahd) obj2, aisVar322, this);
                            if (obj == oeqVar2) {
                            }
                            if (!this.e) {
                            }
                        } else {
                            return oeqVar2;
                        }
                    } else {
                        aidVar = aidVar5;
                        ais aisVar3222 = new ais(null, this.g, 0);
                        this.c = aidVar;
                        this.a = null;
                        this.b = 3;
                        obj = aidVar.c((ahd) obj2, aisVar3222, this);
                        if (obj == oeqVar2) {
                        }
                        if (!this.e) {
                        }
                    }
                } else {
                    ogo.c(aidVar5, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.g.a(aidVar5.a);
                }
            }
            if (!((Boolean) obj).booleanValue()) {
                this.f.b().b();
                return obj4;
            }
            return obj4;
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.h != 0) {
            ait aitVar = new ait(this.d, this.e, this.f, oeiVar, this.g, 1, null);
            aitVar.c = obj;
            return aitVar;
        }
        ait aitVar2 = new ait(this.d, this.e, this.f, oeiVar, this.g, 0);
        aitVar2.c = obj;
        return aitVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ait(boolean z, boolean z2, agp agpVar, oei oeiVar, oft oftVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.h = i;
        this.d = z;
        this.e = z2;
        this.f = agpVar;
        this.g = oftVar;
    }
}
