package androidx.camera.core.impl;

import androidx.camera.core.w;
import java.util.Collection;
/* loaded from: classes.dex */
public interface h0 extends x.i, w.d {

    /* loaded from: classes.dex */
    public enum a {
        PENDING_OPEN(false),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true),
        CLOSING(true),
        CLOSED(false),
        RELEASING(true),
        RELEASED(false);
        
        private final boolean mHoldsCameraSlot;

        a(boolean z9) {
            this.mHoldsCameraSlot = z9;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean i() {
            return this.mHoldsCameraSlot;
        }
    }

    @Override // x.i
    x.p a();

    boolean d();

    void f(w wVar);

    b0 h();

    w i();

    void j(boolean z9);

    void k(Collection<androidx.camera.core.w> collection);

    void l(Collection<androidx.camera.core.w> collection);

    boolean m();

    f0 n();
}
