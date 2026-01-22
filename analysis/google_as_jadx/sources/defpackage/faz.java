package defpackage;

import j$.time.Duration;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: faz  reason: default package */
/* loaded from: classes.dex */
final class faz extends ofb implements ofx {
    Object a;
    Object b;
    int c;
    final /* synthetic */ fbc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public faz(fbc fbcVar, oei oeiVar) {
        super(2, oeiVar);
        this.d = fbcVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((faz) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        if ((r9 instanceof defpackage.onf) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
        r8 = ((defpackage.onf) r9).a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
        if (r8 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
        java.util.Objects.toString(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
        throw new java.lang.IllegalStateException("Trying to call 'getOrThrow' on a failed channel result: ".concat(java.lang.String.valueOf(r9)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
        if (defpackage.okl.e(r5, r8) != r0) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[LOOP:0: B:15:0x0043->B:30:0x0086, LOOP_START] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0041 -> B:10:0x001e). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00b0 -> B:45:0x00c8). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c4 -> B:45:0x00c8). Please submit an issue!!! */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    obr.k(obj);
                    long millis = fbc.a.toMillis();
                    this.a = null;
                    this.b = null;
                    this.c = 3;
                }
            } else {
                Object obj2 = this.b;
                Object obj3 = this.a;
                obr.k(obj);
                ArrayList arrayList = obj2;
                ArrayList arrayList2 = obj3;
                arrayList.add(obj);
                Duration duration = fbc.a;
                if (this.d.e()) {
                    do {
                        fbc fbcVar = this.d;
                        Duration duration2 = fbc.a;
                        Object g = fbcVar.d.g();
                        if (onh.b(g)) {
                            if (g instanceof ong) {
                                break;
                            }
                            arrayList2.add(g);
                        }
                        if (!onh.b(g)) {
                            break;
                        }
                    } while (arrayList2.size() <= 50);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : arrayList2) {
                        ewo ewoVar = (ewo) obj4;
                        Duration duration3 = fbc.a;
                        if ((ewoVar instanceof ewo) && ewoVar.f != null) {
                            arrayList3.add(obj4);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        fbc fbcVar2 = this.d;
                        Duration duration4 = fbc.a;
                        this.a = null;
                        this.b = null;
                        this.c = 2;
                        if (erq.a(fbcVar2.e, arrayList3, 1750, this) == oeqVar) {
                            return oeqVar;
                        }
                    }
                    long millis2 = fbc.a.toMillis();
                    this.a = null;
                    this.b = null;
                    this.c = 3;
                }
                ArrayList arrayList4 = new ArrayList();
                Duration duration5 = fbc.a;
                this.a = arrayList4;
                this.b = arrayList4;
                this.c = 1;
                obj = this.d.d.c(this);
                if (obj != oeqVar) {
                    arrayList2 = arrayList4;
                    arrayList = arrayList4;
                    arrayList.add(obj);
                    Duration duration6 = fbc.a;
                    if (this.d.e()) {
                    }
                    ArrayList arrayList42 = new ArrayList();
                    Duration duration52 = fbc.a;
                    this.a = arrayList42;
                    this.b = arrayList42;
                    this.c = 1;
                    obj = this.d.d.c(this);
                    if (obj != oeqVar) {
                    }
                }
                return oeqVar;
            }
        }
        obr.k(obj);
        ArrayList arrayList422 = new ArrayList();
        Duration duration522 = fbc.a;
        this.a = arrayList422;
        this.b = arrayList422;
        this.c = 1;
        obj = this.d.d.c(this);
        if (obj != oeqVar) {
        }
        return oeqVar;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new faz(this.d, oeiVar);
    }
}
