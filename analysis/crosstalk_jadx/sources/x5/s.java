package x5;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
import x5.a;
/* loaded from: classes.dex */
final class s extends PhantomReference implements a.InterfaceC0226a {

    /* renamed from: a  reason: collision with root package name */
    private final Set f16397a;

    /* renamed from: b  reason: collision with root package name */
    private final Runnable f16398b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ s(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, r rVar) {
        super(obj, referenceQueue);
        this.f16397a = set;
        this.f16398b = runnable;
    }

    @Override // x5.a.InterfaceC0226a
    public final void a() {
        if (this.f16397a.remove(this)) {
            clear();
            this.f16398b.run();
        }
    }
}
