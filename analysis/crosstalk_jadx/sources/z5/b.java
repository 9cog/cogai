package z5;

import b3.q;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f16809a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f16810b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f16811c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f16812a = 0;

        /* renamed from: b  reason: collision with root package name */
        private boolean f16813b;

        /* renamed from: c  reason: collision with root package name */
        private Executor f16814c;

        public b a() {
            return new b(this.f16812a, this.f16813b, this.f16814c, null, null);
        }

        public a b(int i10, int... iArr) {
            this.f16812a = i10;
            if (iArr != null) {
                for (int i11 : iArr) {
                    this.f16812a = i11 | this.f16812a;
                }
            }
            return this;
        }
    }

    /* synthetic */ b(int i10, boolean z9, Executor executor, d dVar, e eVar) {
        this.f16809a = i10;
        this.f16810b = z9;
        this.f16811c = executor;
    }

    public final int a() {
        return this.f16809a;
    }

    public final d b() {
        return null;
    }

    public final Executor c() {
        return this.f16811c;
    }

    public final boolean d() {
        return this.f16810b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return this.f16809a == bVar.f16809a && this.f16810b == bVar.f16810b && q.a(this.f16811c, bVar.f16811c) && q.a(null, null);
        }
        return false;
    }

    public int hashCode() {
        return q.b(Integer.valueOf(this.f16809a), Boolean.valueOf(this.f16810b), this.f16811c, null);
    }
}
