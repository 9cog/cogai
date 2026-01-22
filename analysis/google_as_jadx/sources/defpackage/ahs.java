package defpackage;

import java.util.concurrent.locks.ReentrantLock;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ahs  reason: default package */
/* loaded from: classes.dex */
public final class ahs extends ofb implements ofx {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    int f;
    int g;
    final /* synthetic */ aht h;
    final /* synthetic */ aid i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahs(aht ahtVar, aid aidVar, oei oeiVar) {
        super(2, oeiVar);
        this.h = ahtVar;
        this.i = aidVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ahs) c((aib) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a7, code lost:
        if (((defpackage.aht) r6).d(r5, r4, r11) != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c1, code lost:
        if (((defpackage.aht) r6).c(r5, r4, r11) != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c6, code lost:
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c3 -> B:43:0x00c4). Please submit an issue!!! */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        int i;
        age[] ageVarArr;
        boolean z;
        age ageVar;
        Object obj2;
        Object obj3;
        int length;
        aid aidVar;
        int i2;
        Object obj4;
        Object obj5;
        aid aidVar2;
        oeq oeqVar = oeq.a;
        int i3 = this.g;
        if (i3 != 0) {
            if (i3 != 1) {
                length = this.f;
                i2 = this.e;
                i = this.d;
                aidVar2 = this.c;
                obj5 = this.b;
                obj4 = this.a;
            } else {
                length = this.f;
                i2 = this.e;
                i = this.d;
                aidVar2 = this.c;
                obj5 = this.b;
                obj4 = this.a;
            }
            obr.k(obj);
            aidVar = aidVar2;
            obj3 = obj5;
            obj2 = obj4;
            i2++;
            if (i2 < length) {
                int i4 = i + 1;
                int ordinal = ((age[]) obj2)[i2].ordinal();
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        this.a = obj2;
                        this.b = obj3;
                        this.c = aidVar;
                        this.d = i4;
                        this.e = i2;
                        this.f = length;
                        this.g = 2;
                        int i5 = aht.g;
                    }
                    i = i4;
                    aidVar = aidVar;
                    obj3 = obj3;
                    obj2 = obj2;
                } else {
                    this.a = obj2;
                    this.b = obj3;
                    this.c = aidVar;
                    this.d = i4;
                    this.e = i2;
                    this.f = length;
                    this.g = 1;
                    int i6 = aht.g;
                }
                i2++;
                if (i2 < length) {
                }
            }
            return ocn.a;
        }
        obr.k(obj);
        aht ahtVar = this.h;
        int i7 = aht.g;
        agf agfVar = ahtVar.d;
        ReentrantLock reentrantLock = agfVar.a;
        reentrantLock.lock();
        try {
            i = 0;
            if (!agfVar.d) {
                reentrantLock.unlock();
                ageVarArr = null;
            } else {
                agfVar.d = false;
                int length2 = agfVar.b.length;
                age[] ageVarArr2 = new age[length2];
                for (int i8 = 0; i8 < length2; i8++) {
                    if (agfVar.b[i8] > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean[] zArr = agfVar.c;
                    if (z != zArr[i8]) {
                        zArr[i8] = z;
                        if (z) {
                            ageVar = age.ADD;
                        } else {
                            ageVar = age.REMOVE;
                        }
                    } else {
                        ageVar = age.NO_OP;
                    }
                    ageVarArr2[i8] = ageVar;
                }
                reentrantLock.unlock();
                ageVarArr = ageVarArr2;
            }
            if (ageVarArr != null) {
                Object obj6 = this.h;
                aid aidVar3 = this.i;
                obj2 = ageVarArr;
                obj3 = obj6;
                length = ageVarArr.length;
                aidVar = aidVar3;
                i2 = 0;
                if (i2 < length) {
                }
            }
            return ocn.a;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new ahs(this.h, this.i, oeiVar);
    }
}
