package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: ljg  reason: default package */
/* loaded from: classes.dex */
abstract class ljg extends WeakReference implements ljl {
    final int a;

    public ljg(ReferenceQueue referenceQueue, Object obj, int i) {
        super(obj, referenceQueue);
        this.a = i;
    }

    @Override // defpackage.ljl
    public final int a() {
        return this.a;
    }

    @Override // defpackage.ljl
    public ljl b() {
        return null;
    }

    @Override // defpackage.ljl
    public final Object c() {
        return get();
    }
}
