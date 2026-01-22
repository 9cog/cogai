package j$.util.concurrent;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class g extends l {
    final l[] e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(l[] lVarArr) {
        super(-1, null, null);
        this.e = lVarArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0025, code lost:
        if ((r0 instanceof j$.util.concurrent.g) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0030, code lost:
        return r0.a(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0035, code lost:
        return null;
     */
    @Override // j$.util.concurrent.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l a(int i, Object obj) {
        l k;
        Object obj2;
        l[] lVarArr = this.e;
        loop0: while (true) {
            int length = lVarArr.length;
            if (length != 0 && (k = ConcurrentHashMap.k(lVarArr, (length - 1) & i)) != null) {
                while (true) {
                    int i2 = k.a;
                    if (i2 != i || ((obj2 = k.b) != obj && (obj2 == null || !obj.equals(obj2)))) {
                        if (i2 >= 0) {
                            k = k.d;
                            if (k == null) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    }
                }
            } else {
                break;
            }
            lVarArr = ((g) k).e;
        }
        return k;
    }
}
