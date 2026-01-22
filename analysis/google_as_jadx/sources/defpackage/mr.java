package defpackage;

import android.util.SparseArray;
/* compiled from: PG */
/* renamed from: mr  reason: default package */
/* loaded from: classes.dex */
public final class mr implements mv {
    final SparseArray a = new SparseArray();
    int b = 0;

    @Override // defpackage.mv
    public final jjw a(int i) {
        jjw jjwVar = (jjw) this.a.get(i);
        if (jjwVar != null) {
            return jjwVar;
        }
        throw new IllegalArgumentException(a.ak(i, "Cannot find the wrapper for global view type "));
    }

    @Override // defpackage.mv
    public final mu b(jjw jjwVar) {
        return new mq(this, jjwVar);
    }
}
