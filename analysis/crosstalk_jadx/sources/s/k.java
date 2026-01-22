package s;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k extends h {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final OutputConfiguration f15209a;

        /* renamed from: b  reason: collision with root package name */
        String f15210b;

        /* renamed from: c  reason: collision with root package name */
        long f15211c = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f15209a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                return Objects.equals(this.f15209a, aVar.f15209a) && this.f15211c == aVar.f15211c && Objects.equals(this.f15210b, aVar.f15210b);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.f15209a.hashCode() ^ 31;
            int i10 = (hashCode << 5) - hashCode;
            String str = this.f15210b;
            int hashCode2 = (str == null ? 0 : str.hashCode()) ^ i10;
            return g.a(this.f15211c) ^ ((hashCode2 << 5) - hashCode2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Object obj) {
        super(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k j(OutputConfiguration outputConfiguration) {
        return new k(new a(outputConfiguration));
    }

    @Override // s.o, s.f.a
    public void b(Surface surface) {
        ((OutputConfiguration) g()).addSurface(surface);
    }

    @Override // s.h, s.o, s.f.a
    public void c(long j10) {
        ((a) this.f15214a).f15211c = j10;
    }

    @Override // s.h, s.o, s.f.a
    public String d() {
        return ((a) this.f15214a).f15210b;
    }

    @Override // s.h, s.o, s.f.a
    public void e() {
        ((OutputConfiguration) g()).enableSurfaceSharing();
    }

    @Override // s.h, s.o, s.f.a
    public void f(String str) {
        ((a) this.f15214a).f15210b = str;
    }

    @Override // s.h, s.o, s.f.a
    public Object g() {
        w0.h.a(this.f15214a instanceof a);
        return ((a) this.f15214a).f15209a;
    }

    @Override // s.h, s.o
    final boolean h() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }
}
