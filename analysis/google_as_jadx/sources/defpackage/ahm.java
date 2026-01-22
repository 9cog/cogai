package defpackage;

import android.database.SQLException;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ahm  reason: default package */
/* loaded from: classes.dex */
public final class ahm extends ofb implements ofx {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ aht c;
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahm(aht ahtVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.d = i;
        this.c = ahtVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                return ((ahm) c((aid) obj, (oei) obj2)).b(ocn.a);
            }
            return ((ahm) c((aib) obj, (oei) obj2)).b(ocn.a);
        }
        return ((ahm) c((aid) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        if (r3.c(r4, r5, r8) == r0) goto L16;
     */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        aid aidVar;
        aid aidVar2;
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                oeq oeqVar = oeq.a;
                int i2 = this.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        obr.k(obj);
                        return ocn.a;
                    }
                    aidVar2 = (aid) this.b;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    aid aidVar3 = (aid) this.b;
                    this.b = aidVar3;
                    this.a = 1;
                    Object d = aidVar3.d();
                    if (d != oeqVar) {
                        aidVar2 = aidVar3;
                        obj = d;
                    }
                    return oeqVar;
                }
                if (!((Boolean) obj).booleanValue()) {
                    aht ahtVar = this.c;
                    ahd ahdVar = ahd.IMMEDIATE;
                    ahs ahsVar = new ahs(ahtVar, aidVar2, null);
                    this.b = null;
                    this.a = 2;
                }
                return ocn.a;
            }
            oeq oeqVar2 = oeq.a;
            if (this.a != 0) {
                obr.k(obj);
            } else {
                obr.k(obj);
                aht ahtVar2 = this.c;
                this.a = 1;
                obj = ahtVar2.a((aib) this.b, this);
                if (obj == oeqVar2) {
                    return oeqVar2;
                }
            }
            return obj;
        }
        oeq oeqVar3 = oeq.a;
        int i3 = this.a;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    obr.k(obj);
                    return (Set) obj;
                }
                aidVar = (aid) this.b;
                obr.k(obj);
            } else {
                obr.k(obj);
                aidVar = (aid) this.b;
                this.b = aidVar;
                this.a = 1;
                obj = aidVar.d();
                if (obj == oeqVar3) {
                    return oeqVar3;
                }
            }
            if (((Boolean) obj).booleanValue()) {
                return ode.a;
            }
            ahd ahdVar2 = ahd.IMMEDIATE;
            ahm ahmVar = new ahm(this.c, (oei) null, 1, (byte[]) null);
            this.b = null;
            this.a = 2;
            obj = aidVar.c(ahdVar2, ahmVar, this);
            if (obj == oeqVar3) {
                return oeqVar3;
            }
            return (Set) obj;
        } catch (SQLException unused) {
            return ode.a;
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                ahm ahmVar = new ahm(this.c, oeiVar, 2, (char[]) null);
                ahmVar.b = obj;
                return ahmVar;
            }
            ahm ahmVar2 = new ahm(this.c, oeiVar, 1, (byte[]) null);
            ahmVar2.b = obj;
            return ahmVar2;
        }
        ahm ahmVar3 = new ahm(this.c, oeiVar, 0);
        ahmVar3.b = obj;
        return ahmVar3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahm(aht ahtVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.d = i;
        this.c = ahtVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahm(aht ahtVar, oei oeiVar, int i, char[] cArr) {
        super(2, oeiVar);
        this.d = i;
        this.c = ahtVar;
    }
}
