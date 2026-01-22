package defpackage;

import android.util.SparseIntArray;
/* compiled from: PG */
/* renamed from: mq  reason: default package */
/* loaded from: classes.dex */
final class mq implements mu {
    final /* synthetic */ mr a;
    final jjw b;
    private final SparseIntArray c = new SparseIntArray(1);
    private final SparseIntArray d = new SparseIntArray(1);

    public mq(mr mrVar, jjw jjwVar) {
        this.a = mrVar;
        this.b = jjwVar;
    }

    @Override // defpackage.mu
    public final int a(int i) {
        int indexOfKey = this.d.indexOfKey(i);
        if (indexOfKey >= 0) {
            return this.d.valueAt(indexOfKey);
        }
        throw new IllegalStateException("requested global type " + i + " does not belong to the adapter:" + this.b.a);
    }

    @Override // defpackage.mu
    public final int b(int i) {
        int indexOfKey = this.c.indexOfKey(i);
        if (indexOfKey >= 0) {
            return this.c.valueAt(indexOfKey);
        }
        mr mrVar = this.a;
        jjw jjwVar = this.b;
        int i2 = mrVar.b;
        mrVar.b = i2 + 1;
        mrVar.a.put(i2, jjwVar);
        this.c.put(i, i2);
        this.d.put(i2, i);
        return i2;
    }
}
