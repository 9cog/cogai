package s;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import java.util.Objects;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final c f15202a;

    /* loaded from: classes.dex */
    private static class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final InputConfiguration f15203a;

        a(Object obj) {
            this.f15203a = (InputConfiguration) obj;
        }

        @Override // s.e.c
        public Object a() {
            return this.f15203a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Objects.equals(this.f15203a, ((c) obj).a());
            }
            return false;
        }

        public int hashCode() {
            return this.f15203a.hashCode();
        }

        public String toString() {
            return this.f15203a.toString();
        }
    }

    /* loaded from: classes.dex */
    private static final class b extends a {
        b(Object obj) {
            super(obj);
        }
    }

    /* loaded from: classes.dex */
    private interface c {
        Object a();
    }

    private e(c cVar) {
        this.f15202a = cVar;
    }

    public static e b(Object obj) {
        int i10;
        if (obj != null && (i10 = Build.VERSION.SDK_INT) >= 23) {
            return i10 >= 31 ? new e(new b(obj)) : new e(new a(obj));
        }
        return null;
    }

    public Object a() {
        return this.f15202a.a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f15202a.equals(((e) obj).f15202a);
        }
        return false;
    }

    public int hashCode() {
        return this.f15202a.hashCode();
    }

    public String toString() {
        return this.f15202a.toString();
    }
}
