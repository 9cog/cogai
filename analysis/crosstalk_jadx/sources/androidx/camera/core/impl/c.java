package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
final class c extends n0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f2272a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f2273b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f2272a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f2273b = handler;
    }

    @Override // androidx.camera.core.impl.n0
    public Executor b() {
        return this.f2272a;
    }

    @Override // androidx.camera.core.impl.n0
    public Handler c() {
        return this.f2273b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            return this.f2272a.equals(n0Var.b()) && this.f2273b.equals(n0Var.c());
        }
        return false;
    }

    public int hashCode() {
        return ((this.f2272a.hashCode() ^ 1000003) * 1000003) ^ this.f2273b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f2272a + ", schedulerHandler=" + this.f2273b + "}";
    }
}
