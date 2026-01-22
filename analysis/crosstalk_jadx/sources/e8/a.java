package e8;

import kotlin.jvm.internal.g;
import p7.a0;
/* loaded from: classes.dex */
public class a implements Iterable<Integer>, z7.a {

    /* renamed from: h  reason: collision with root package name */
    public static final C0115a f8550h = new C0115a(null);

    /* renamed from: e  reason: collision with root package name */
    private final int f8551e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8552f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8553g;

    /* renamed from: e8.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0115a {
        private C0115a() {
        }

        public /* synthetic */ C0115a(g gVar) {
            this();
        }

        public final a a(int i10, int i11, int i12) {
            return new a(i10, i11, i12);
        }
    }

    public a(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f8551e = i10;
        this.f8552f = t7.c.b(i10, i11, i12);
        this.f8553g = i12;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f8551e != aVar.f8551e || this.f8552f != aVar.f8552f || this.f8553g != aVar.f8553g) {
                }
            }
            return true;
        }
        return false;
    }

    public final int g() {
        return this.f8551e;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f8551e * 31) + this.f8552f) * 31) + this.f8553g;
    }

    public boolean isEmpty() {
        if (this.f8553g > 0) {
            if (this.f8551e > this.f8552f) {
                return true;
            }
        } else if (this.f8551e < this.f8552f) {
            return true;
        }
        return false;
    }

    public final int m() {
        return this.f8552f;
    }

    public final int o() {
        return this.f8553g;
    }

    @Override // java.lang.Iterable
    /* renamed from: s */
    public a0 iterator() {
        return new b(this.f8551e, this.f8552f, this.f8553g);
    }

    public String toString() {
        StringBuilder sb;
        int i10;
        if (this.f8553g > 0) {
            sb = new StringBuilder();
            sb.append(this.f8551e);
            sb.append("..");
            sb.append(this.f8552f);
            sb.append(" step ");
            i10 = this.f8553g;
        } else {
            sb = new StringBuilder();
            sb.append(this.f8551e);
            sb.append(" downTo ");
            sb.append(this.f8552f);
            sb.append(" step ");
            i10 = -this.f8553g;
        }
        sb.append(i10);
        return sb.toString();
    }
}
