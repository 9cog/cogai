package s;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
/* loaded from: classes.dex */
public class n extends m {
    /* JADX INFO: Access modifiers changed from: package-private */
    public n(int i10, Surface surface) {
        this(new OutputConfiguration(i10, surface));
    }

    n(Object obj) {
        super(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n l(OutputConfiguration outputConfiguration) {
        return new n(outputConfiguration);
    }

    @Override // s.o, s.f.a
    public void a(long j10) {
        if (j10 == -1) {
            return;
        }
        ((OutputConfiguration) g()).setStreamUseCase(j10);
    }

    @Override // s.k, s.o, s.f.a
    public /* bridge */ /* synthetic */ void b(Surface surface) {
        super.b(surface);
    }

    @Override // s.m, s.k, s.h, s.o, s.f.a
    public void c(long j10) {
        ((OutputConfiguration) g()).setDynamicRangeProfile(j10);
    }

    @Override // s.m, s.k, s.h, s.o, s.f.a
    public /* bridge */ /* synthetic */ String d() {
        return super.d();
    }

    @Override // s.k, s.h, s.o, s.f.a
    public /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    @Override // s.o
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // s.m, s.k, s.h, s.o, s.f.a
    public /* bridge */ /* synthetic */ void f(String str) {
        super.f(str);
    }

    @Override // s.m, s.k, s.h, s.o, s.f.a
    public Object g() {
        w0.h.a(this.f15214a instanceof OutputConfiguration);
        return this.f15214a;
    }

    @Override // s.h, s.o, s.f.a
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return super.getSurface();
    }

    @Override // s.o
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}
