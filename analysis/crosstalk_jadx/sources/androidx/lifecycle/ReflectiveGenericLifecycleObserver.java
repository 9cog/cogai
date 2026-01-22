package androidx.lifecycle;

import androidx.lifecycle.b;
import androidx.lifecycle.g;
/* JADX INFO: Access modifiers changed from: package-private */
@Deprecated
/* loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements j {

    /* renamed from: e  reason: collision with root package name */
    private final Object f4570e;

    /* renamed from: f  reason: collision with root package name */
    private final b.a f4571f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f4570e = obj;
        this.f4571f = b.f4581c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.j
    public void g(l lVar, g.a aVar) {
        this.f4571f.a(lVar, aVar, this.f4570e);
    }
}
