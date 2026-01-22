package x;

import android.graphics.Rect;
import android.util.Size;
import x.x0;
/* loaded from: classes.dex */
final class e extends x0.a {

    /* renamed from: a  reason: collision with root package name */
    private final Size f15928a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f15929b;

    /* renamed from: c  reason: collision with root package name */
    private final int f15930c;

    /* loaded from: classes.dex */
    static final class b extends x0.a.AbstractC0225a {

        /* renamed from: a  reason: collision with root package name */
        private Size f15931a;

        /* renamed from: b  reason: collision with root package name */
        private Rect f15932b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f15933c;

        @Override // x.x0.a.AbstractC0225a
        x0.a a() {
            String str = "";
            if (this.f15931a == null) {
                str = " resolution";
            }
            if (this.f15932b == null) {
                str = str + " cropRect";
            }
            if (this.f15933c == null) {
                str = str + " rotationDegrees";
            }
            if (str.isEmpty()) {
                return new e(this.f15931a, this.f15932b, this.f15933c.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // x.x0.a.AbstractC0225a
        x0.a.AbstractC0225a b(Rect rect) {
            if (rect != null) {
                this.f15932b = rect;
                return this;
            }
            throw new NullPointerException("Null cropRect");
        }

        @Override // x.x0.a.AbstractC0225a
        x0.a.AbstractC0225a c(int i10) {
            this.f15933c = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public x0.a.AbstractC0225a d(Size size) {
            if (size != null) {
                this.f15931a = size;
                return this;
            }
            throw new NullPointerException("Null resolution");
        }
    }

    private e(Size size, Rect rect, int i10) {
        this.f15928a = size;
        this.f15929b = rect;
        this.f15930c = i10;
    }

    @Override // x.x0.a
    Rect a() {
        return this.f15929b;
    }

    @Override // x.x0.a
    Size b() {
        return this.f15928a;
    }

    @Override // x.x0.a
    int c() {
        return this.f15930c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x0.a) {
            x0.a aVar = (x0.a) obj;
            return this.f15928a.equals(aVar.b()) && this.f15929b.equals(aVar.a()) && this.f15930c == aVar.c();
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f15928a.hashCode() ^ 1000003) * 1000003) ^ this.f15929b.hashCode()) * 1000003) ^ this.f15930c;
    }

    public String toString() {
        return "ResolutionInfoInternal{resolution=" + this.f15928a + ", cropRect=" + this.f15929b + ", rotationDegrees=" + this.f15930c + "}";
    }
}
