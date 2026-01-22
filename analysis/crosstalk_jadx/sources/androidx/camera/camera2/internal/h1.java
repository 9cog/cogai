package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.w1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class h1 implements androidx.camera.core.impl.e2 {

    /* renamed from: a  reason: collision with root package name */
    private final w1 f1877a;

    /* renamed from: b  reason: collision with root package name */
    private final List<androidx.camera.core.impl.j2> f1878b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f1879c = false;

    /* renamed from: d  reason: collision with root package name */
    private volatile androidx.camera.core.impl.h2 f1880d;

    public h1(w1 w1Var, List<androidx.camera.core.impl.j2> list) {
        boolean z9 = w1Var.f2156l == w1.e.OPENED;
        w0.h.b(z9, "CaptureSession state must be OPENED. Current state:" + w1Var.f2156l);
        this.f1877a = w1Var;
        this.f1878b = Collections.unmodifiableList(new ArrayList(list));
    }

    public void a() {
        this.f1879c = true;
    }

    public void b(androidx.camera.core.impl.h2 h2Var) {
        this.f1880d = h2Var;
    }
}
