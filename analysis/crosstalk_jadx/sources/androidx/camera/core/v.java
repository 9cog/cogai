package androidx.camera.core;

import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
final class v extends e {

    /* renamed from: h  reason: collision with root package name */
    private final AtomicBoolean f2579h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(o oVar) {
        super(oVar);
        this.f2579h = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.o, java.lang.AutoCloseable
    public void close() {
        if (this.f2579h.getAndSet(true)) {
            return;
        }
        super.close();
    }
}
