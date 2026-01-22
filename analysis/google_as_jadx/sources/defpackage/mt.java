package defpackage;

import android.util.SparseArray;
import java.util.List;
/* compiled from: PG */
/* renamed from: mt  reason: default package */
/* loaded from: classes.dex */
public final class mt implements mv {
    final SparseArray a = new SparseArray();

    @Override // defpackage.mv
    public final jjw a(int i) {
        List list = (List) this.a.get(i);
        if (list != null && !list.isEmpty()) {
            return (jjw) list.get(0);
        }
        throw new IllegalArgumentException(a.ak(i, "Cannot find the wrapper for global view type "));
    }

    @Override // defpackage.mv
    public final mu b(jjw jjwVar) {
        return new ms(this, jjwVar);
    }
}
