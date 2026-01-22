package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: e  reason: collision with root package name */
    public static final b f3359e = new b(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f3360a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3361b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3362c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3363d;

    /* loaded from: classes.dex */
    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private b(int i10, int i11, int i12, int i13) {
        this.f3360a = i10;
        this.f3361b = i11;
        this.f3362c = i12;
        this.f3363d = i13;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.f3360a, bVar2.f3360a), Math.max(bVar.f3361b, bVar2.f3361b), Math.max(bVar.f3362c, bVar2.f3362c), Math.max(bVar.f3363d, bVar2.f3363d));
    }

    public static b b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f3359e : new b(i10, i11, i12, i13);
    }

    public static b c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static b d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return a.a(this.f3360a, this.f3361b, this.f3362c, this.f3363d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f3363d == bVar.f3363d && this.f3360a == bVar.f3360a && this.f3362c == bVar.f3362c && this.f3361b == bVar.f3361b;
    }

    public int hashCode() {
        return (((((this.f3360a * 31) + this.f3361b) * 31) + this.f3362c) * 31) + this.f3363d;
    }

    public String toString() {
        return "Insets{left=" + this.f3360a + ", top=" + this.f3361b + ", right=" + this.f3362c + ", bottom=" + this.f3363d + '}';
    }
}
