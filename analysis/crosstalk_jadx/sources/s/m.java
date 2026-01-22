package s;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m extends k {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final OutputConfiguration f15212a;

        /* renamed from: b  reason: collision with root package name */
        long f15213b = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f15212a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                return Objects.equals(this.f15212a, aVar.f15212a) && this.f15213b == aVar.f15213b;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.f15212a.hashCode() ^ 31;
            return g.a(this.f15213b) ^ ((hashCode << 5) - hashCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Object obj) {
        super(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static m k(OutputConfiguration outputConfiguration) {
        return new m(new a(outputConfiguration));
    }

    @Override // s.k, s.h, s.o, s.f.a
    public void c(long j10) {
        ((a) this.f15214a).f15213b = j10;
    }

    @Override // s.k, s.h, s.o, s.f.a
    public String d() {
        return null;
    }

    @Override // s.k, s.h, s.o, s.f.a
    public void f(String str) {
        ((OutputConfiguration) g()).setPhysicalCameraId(str);
    }

    @Override // s.k, s.h, s.o, s.f.a
    public Object g() {
        w0.h.a(this.f15214a instanceof a);
        return ((a) this.f15214a).f15212a;
    }
}
