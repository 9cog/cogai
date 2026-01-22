package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ahj  reason: default package */
/* loaded from: classes.dex */
public final class ahj implements oob {
    final /* synthetic */ ogw a;
    final /* synthetic */ oob b;
    final /* synthetic */ String[] c;
    final /* synthetic */ int[] d;

    public ahj(ogw ogwVar, oob oobVar, String[] strArr, int[] iArr) {
        this.a = ogwVar;
        this.b = oobVar;
        this.c = strArr;
        this.d = iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
        if (r14.a(r2, r0) == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009e, code lost:
        if (r14.a(r2, r0) == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    @Override // defpackage.oob
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int[] iArr, oei oeiVar) {
        ahi ahiVar;
        int i;
        if (oeiVar instanceof ahi) {
            ahiVar = (ahi) oeiVar;
            int i2 = ahiVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ahiVar.c = i2 - Integer.MIN_VALUE;
                Object obj = ahiVar.a;
                oeq oeqVar = oeq.a;
                i = ahiVar.c;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            iArr = ahiVar.e;
                            this = ahiVar.d;
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        iArr = ahiVar.e;
                        this = ahiVar.d;
                    }
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    ogw ogwVar = this.a;
                    if (ogwVar.a == null) {
                        oob oobVar = this.b;
                        Set aW = obr.aW(this.c);
                        ahiVar.d = this;
                        ahiVar.e = iArr;
                        ahiVar.c = 1;
                    } else {
                        String[] strArr = this.c;
                        int[] iArr2 = this.d;
                        ArrayList arrayList = new ArrayList();
                        int length = strArr.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            String str = strArr[i3];
                            int i5 = i4 + 1;
                            Object obj2 = ogwVar.a;
                            if (obj2 != null) {
                                int i6 = iArr2[i4];
                                if (((int[]) obj2)[i6] != iArr[i6]) {
                                    arrayList.add(str);
                                }
                                i3++;
                                i4 = i5;
                            } else {
                                throw new IllegalStateException("Required value was null.");
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            oob oobVar2 = this.b;
                            Set ax = obr.ax(arrayList);
                            ahiVar.d = this;
                            ahiVar.e = iArr;
                            ahiVar.c = 2;
                        }
                    }
                }
                this.a.a = iArr;
                return ocn.a;
            }
        }
        ahiVar = new ahi(this, oeiVar);
        Object obj3 = ahiVar.a;
        oeq oeqVar2 = oeq.a;
        i = ahiVar.c;
        if (i == 0) {
        }
        this.a.a = iArr;
        return ocn.a;
    }
}
