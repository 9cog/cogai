package defpackage;

import android.os.RemoteException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: iwk  reason: default package */
/* loaded from: classes.dex */
public final class iwk extends ofb implements ofx {
    int a;
    final /* synthetic */ ofx b;
    final /* synthetic */ Object c;
    final /* synthetic */ Object d;
    final /* synthetic */ Object e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwk(iwp iwpVar, inc incVar, imd imdVar, ofx ofxVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.c = iwpVar;
        this.d = incVar;
        this.e = imdVar;
        this.b = ofxVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return ((iwk) c((okh) obj, (oei) obj2)).b(ocn.a);
                }
                return ((iwk) c((okh) obj, (oei) obj2)).b(ocn.a);
            }
            return ((iwk) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((iwk) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    oeq oeqVar = oeq.a;
                    int i2 = this.a;
                    obr.k(obj);
                    if (i2 == 0) {
                        Object obj2 = this.d;
                        Object obj3 = this.c;
                        String str = (String) obj3;
                        iwp iwpVar = (iwp) obj2;
                        iwk iwkVar = new iwk(iwpVar, str, (ijf) this.e, this.b, (oei) null, 2);
                        this.a = 1;
                        if (ogo.D(iwkVar, this) == oeqVar) {
                            return oeqVar;
                        }
                    }
                    return ocn.a;
                }
                oeq oeqVar2 = oeq.a;
                try {
                    if (this.a != 0) {
                        obr.k(obj);
                    } else {
                        obr.k(obj);
                        okn oknVar = ((iwp) this.d).b;
                        this.a = 1;
                        obj = oknVar.l(this);
                        if (obj == oeqVar2) {
                            return oeqVar2;
                        }
                    }
                    Object obj4 = this.c;
                    String str2 = (String) obj4;
                    ((iwa) obj).p(str2, (ijf) this.e, new iwf(this.b));
                } catch (RemoteException e) {
                    this.b.a(null, e);
                }
                return ocn.a;
            }
            oeq oeqVar3 = oeq.a;
            try {
                if (this.a != 0) {
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    okn oknVar2 = ((iwp) this.c).b;
                    this.a = 1;
                    obj = oknVar2.l(this);
                    if (obj == oeqVar3) {
                        return oeqVar3;
                    }
                }
                Object obj5 = this.d;
                inc incVar = (inc) obj5;
                ((iwa) obj).j(incVar, (imd) this.e, new ivt(this.b));
            } catch (RemoteException e2) {
                this.b.a(null, e2);
            }
            return ocn.a;
        }
        oeq oeqVar4 = oeq.a;
        if (this.a != 0) {
            obr.k(obj);
        } else {
            obr.k(obj);
            Object obj6 = this.c;
            Object obj7 = this.d;
            inc incVar2 = (inc) obj7;
            iwp iwpVar2 = (iwp) obj6;
            iwk iwkVar2 = new iwk(iwpVar2, incVar2, (imd) this.e, this.b, (oei) null, 1, (byte[]) null);
            this.a = 1;
            if (ogo.D(iwkVar2, this) == oeqVar4) {
                return oeqVar4;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Object obj2 = this.d;
                    Object obj3 = this.c;
                    return new iwk((iwp) obj2, (String) obj3, (ijf) this.e, this.b, oeiVar, 3, (byte[]) null);
                }
                Object obj4 = this.d;
                Object obj5 = this.c;
                return new iwk((iwp) obj4, (String) obj5, (ijf) this.e, this.b, oeiVar, 2);
            }
            Object obj6 = this.c;
            Object obj7 = this.d;
            return new iwk((iwp) obj6, (inc) obj7, (imd) this.e, this.b, oeiVar, 1, (byte[]) null);
        }
        Object obj8 = this.c;
        Object obj9 = this.d;
        return new iwk((iwp) obj8, (inc) obj9, (imd) this.e, this.b, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwk(iwp iwpVar, inc incVar, imd imdVar, ofx ofxVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.f = i;
        this.c = iwpVar;
        this.d = incVar;
        this.e = imdVar;
        this.b = ofxVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwk(iwp iwpVar, String str, ijf ijfVar, ofx ofxVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.d = iwpVar;
        this.c = str;
        this.e = ijfVar;
        this.b = ofxVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwk(iwp iwpVar, String str, ijf ijfVar, ofx ofxVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.f = i;
        this.d = iwpVar;
        this.c = str;
        this.e = ijfVar;
        this.b = ofxVar;
    }
}
