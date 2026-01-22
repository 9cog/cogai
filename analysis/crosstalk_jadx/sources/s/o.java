package s;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import s.f;
import x.r0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class o implements f.a {

    /* renamed from: a  reason: collision with root package name */
    final Object f15214a;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final List<Surface> f15215a;

        /* renamed from: b  reason: collision with root package name */
        final Size f15216b;

        /* renamed from: c  reason: collision with root package name */
        final int f15217c;

        /* renamed from: d  reason: collision with root package name */
        final int f15218d;

        /* renamed from: e  reason: collision with root package name */
        String f15219e;

        /* renamed from: f  reason: collision with root package name */
        boolean f15220f = false;

        /* renamed from: g  reason: collision with root package name */
        long f15221g = 1;

        a(Surface surface) {
            w0.h.l(surface, "Surface must not be null");
            this.f15215a = Collections.singletonList(surface);
            this.f15216b = c(surface);
            this.f15217c = a(surface);
            this.f15218d = b(surface);
        }

        @SuppressLint({"BlockedPrivateApi", "BanUncheckedReflection"})
        private static int a(Surface surface) {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("detectSurfaceType", Surface.class);
                if (Build.VERSION.SDK_INT < 22) {
                    declaredMethod.setAccessible(true);
                }
                return ((Integer) declaredMethod.invoke(null, surface)).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                r0.d("OutputConfigCompat", "Unable to retrieve surface format.", e10);
                return 0;
            }
        }

        @SuppressLint({"SoonBlockedPrivateApi", "BlockedPrivateApi", "BanUncheckedReflection"})
        private static int b(Surface surface) {
            try {
                return ((Integer) Surface.class.getDeclaredMethod("getGenerationId", new Class[0]).invoke(surface, new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                r0.d("OutputConfigCompat", "Unable to retrieve surface generation id.", e10);
                return -1;
            }
        }

        @SuppressLint({"BlockedPrivateApi", "BanUncheckedReflection"})
        private static Size c(Surface surface) {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("getSurfaceSize", Surface.class);
                declaredMethod.setAccessible(true);
                return (Size) declaredMethod.invoke(null, surface);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                r0.d("OutputConfigCompat", "Unable to retrieve surface size.", e10);
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f15216b.equals(aVar.f15216b) && this.f15217c == aVar.f15217c && this.f15218d == aVar.f15218d && this.f15220f == aVar.f15220f && this.f15221g == aVar.f15221g && Objects.equals(this.f15219e, aVar.f15219e)) {
                    int min = Math.min(this.f15215a.size(), aVar.f15215a.size());
                    for (int i10 = 0; i10 < min; i10++) {
                        if (this.f15215a.get(i10) != aVar.f15215a.get(i10)) {
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.f15215a.hashCode() ^ 31;
            int i10 = this.f15218d ^ ((hashCode << 5) - hashCode);
            int hashCode2 = this.f15216b.hashCode() ^ ((i10 << 5) - i10);
            int i11 = this.f15217c ^ ((hashCode2 << 5) - hashCode2);
            int i12 = (this.f15220f ? 1 : 0) ^ ((i11 << 5) - i11);
            int i13 = (i12 << 5) - i12;
            String str = this.f15219e;
            int hashCode3 = (str == null ? 0 : str.hashCode()) ^ i13;
            return g.a(this.f15221g) ^ ((hashCode3 << 5) - hashCode3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Surface surface) {
        this.f15214a = new a(surface);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Object obj) {
        this.f15214a = obj;
    }

    @Override // s.f.a
    public void a(long j10) {
    }

    @Override // s.f.a
    public void b(Surface surface) {
        w0.h.l(surface, "Surface must not be null");
        if (getSurface() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!h()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    @Override // s.f.a
    public void c(long j10) {
        ((a) this.f15214a).f15221g = j10;
    }

    @Override // s.f.a
    public String d() {
        return ((a) this.f15214a).f15219e;
    }

    @Override // s.f.a
    public void e() {
        ((a) this.f15214a).f15220f = true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return Objects.equals(this.f15214a, ((o) obj).f15214a);
        }
        return false;
    }

    @Override // s.f.a
    public void f(String str) {
        ((a) this.f15214a).f15219e = str;
    }

    @Override // s.f.a
    public Object g() {
        return null;
    }

    @Override // s.f.a
    public Surface getSurface() {
        List<Surface> list = ((a) this.f15214a).f15215a;
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    boolean h() {
        return ((a) this.f15214a).f15220f;
    }

    public int hashCode() {
        return this.f15214a.hashCode();
    }
}
