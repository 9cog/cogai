package defpackage;
/* compiled from: PG */
/* renamed from: oon  reason: default package */
/* loaded from: classes.dex */
public final class oon implements ooa {
    final /* synthetic */ ooa a;
    final /* synthetic */ ofz b;

    public oon(ooa ooaVar, ofz ofzVar) {
        this.a = ooaVar;
        this.b = ofzVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9 A[RETURN] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008b -> B:24:0x008d). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009e -> B:31:0x009f). Please submit an issue!!! */
    @Override // defpackage.ooa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bU(oob oobVar, oei oeiVar) {
        oom oomVar;
        int i;
        long j;
        long j2;
        oon oonVar;
        Object obj;
        Object obj2;
        if (oeiVar instanceof oom) {
            oomVar = (oom) oeiVar;
            int i2 = oomVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oomVar.b = i2 - Integer.MIN_VALUE;
                Object obj3 = oomVar.a;
                oeq oeqVar = oeq.a;
                i = oomVar.b;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            j2 = oomVar.f;
                            obj2 = oomVar.e;
                            obj = oomVar.d;
                            oonVar = oomVar.g;
                            obr.k(obj3);
                            if (!((Boolean) obj3).booleanValue()) {
                                j2++;
                                boolean z = true;
                                oob oobVar2 = obj;
                                long j3 = j2;
                                oobVar = oobVar2;
                                this = oonVar;
                                j = j3;
                                if (!z) {
                                    return ocn.a;
                                }
                                ooa ooaVar = this.a;
                                oomVar.g = this;
                                oomVar.d = oobVar;
                                oomVar.e = null;
                                oomVar.f = j;
                                oomVar.b = 1;
                                obj3 = ogy.am(ooaVar, oobVar, oomVar);
                                if (obj3 != oeqVar) {
                                    long j4 = j;
                                    oonVar = this;
                                    obj = oobVar;
                                    j2 = j4;
                                    obj2 = (Throwable) obj3;
                                    if (obj2 == null) {
                                        ofz ofzVar = oonVar.b;
                                        Long l = new Long(j2);
                                        oomVar.g = oonVar;
                                        oomVar.d = obj;
                                        oomVar.e = obj2;
                                        oomVar.f = j2;
                                        oomVar.b = 2;
                                        long longValue = l.longValue();
                                        arr arrVar = new arr(oomVar);
                                        arrVar.b = obj2;
                                        arrVar.c = longValue;
                                        obj3 = arrVar.b(ocn.a);
                                        if (obj3 == oeqVar) {
                                            return oeqVar;
                                        }
                                        if (!((Boolean) obj3).booleanValue()) {
                                            throw ((Throwable) obj2);
                                        }
                                    } else {
                                        z = false;
                                        oobVar2 = obj;
                                        long j32 = j2;
                                        oobVar = oobVar2;
                                        this = oonVar;
                                        j = j32;
                                        if (!z) {
                                        }
                                        ooa ooaVar2 = this.a;
                                        oomVar.g = this;
                                        oomVar.d = oobVar;
                                        oomVar.e = null;
                                        oomVar.f = j;
                                        oomVar.b = 1;
                                        obj3 = ogy.am(ooaVar2, oobVar, oomVar);
                                        if (obj3 != oeqVar) {
                                            return oeqVar;
                                        }
                                    }
                                }
                            }
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        j2 = oomVar.f;
                        Object obj4 = oomVar.d;
                        oon oonVar2 = oomVar.g;
                        obr.k(obj3);
                        oonVar = oonVar2;
                        obj = obj4;
                        obj2 = (Throwable) obj3;
                        if (obj2 == null) {
                        }
                    }
                } else {
                    obr.k(obj3);
                    j = 0;
                    ooa ooaVar22 = this.a;
                    oomVar.g = this;
                    oomVar.d = oobVar;
                    oomVar.e = null;
                    oomVar.f = j;
                    oomVar.b = 1;
                    obj3 = ogy.am(ooaVar22, oobVar, oomVar);
                    if (obj3 != oeqVar) {
                    }
                }
            }
        }
        oomVar = new oom(this, oeiVar);
        Object obj32 = oomVar.a;
        oeq oeqVar2 = oeq.a;
        i = oomVar.b;
        if (i == 0) {
        }
    }
}
