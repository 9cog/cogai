package s;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h extends o {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final OutputConfiguration f15205a;

        /* renamed from: b  reason: collision with root package name */
        String f15206b;

        /* renamed from: c  reason: collision with root package name */
        boolean f15207c;

        /* renamed from: d  reason: collision with root package name */
        long f15208d = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f15205a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                return Objects.equals(this.f15205a, aVar.f15205a) && this.f15207c == aVar.f15207c && this.f15208d == aVar.f15208d && Objects.equals(this.f15206b, aVar.f15206b);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.f15205a.hashCode() ^ 31;
            int i10 = (this.f15207c ? 1 : 0) ^ ((hashCode << 5) - hashCode);
            int i11 = (i10 << 5) - i10;
            String str = this.f15206b;
            int hashCode2 = (str == null ? 0 : str.hashCode()) ^ i11;
            return g.a(this.f15208d) ^ ((hashCode2 << 5) - hashCode2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Object obj) {
        super(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h i(OutputConfiguration outputConfiguration) {
        return new h(new a(outputConfiguration));
    }

    @Override // s.o, s.f.a
    public void c(long j10) {
        ((a) this.f15214a).f15208d = j10;
    }

    @Override // s.o, s.f.a
    public String d() {
        return ((a) this.f15214a).f15206b;
    }

    @Override // s.o, s.f.a
    public void e() {
        ((a) this.f15214a).f15207c = true;
    }

    @Override // s.o, s.f.a
    public void f(String str) {
        ((a) this.f15214a).f15206b = str;
    }

    @Override // s.o, s.f.a
    public Object g() {
        w0.h.a(this.f15214a instanceof a);
        return ((a) this.f15214a).f15205a;
    }

    @Override // s.o, s.f.a
    public Surface getSurface() {
        return ((OutputConfiguration) g()).getSurface();
    }

    @Override // s.o
    boolean h() {
        return ((a) this.f15214a).f15207c;
    }
}
