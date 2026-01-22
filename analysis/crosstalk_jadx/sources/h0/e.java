package h0;

import android.graphics.Rect;
import android.util.Size;
import h0.w0;
import java.util.UUID;
/* loaded from: classes.dex */
final class e extends w0.d {

    /* renamed from: a  reason: collision with root package name */
    private final UUID f9422a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9423b;

    /* renamed from: c  reason: collision with root package name */
    private final int f9424c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f9425d;

    /* renamed from: e  reason: collision with root package name */
    private final Size f9426e;

    /* renamed from: f  reason: collision with root package name */
    private final int f9427f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f9428g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z9) {
        if (uuid == null) {
            throw new NullPointerException("Null uuid");
        }
        this.f9422a = uuid;
        this.f9423b = i10;
        this.f9424c = i11;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f9425d = rect;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f9426e = size;
        this.f9427f = i12;
        this.f9428g = z9;
    }

    @Override // h0.w0.d
    public Rect a() {
        return this.f9425d;
    }

    @Override // h0.w0.d
    public int b() {
        return this.f9424c;
    }

    @Override // h0.w0.d
    public boolean c() {
        return this.f9428g;
    }

    @Override // h0.w0.d
    public int d() {
        return this.f9427f;
    }

    @Override // h0.w0.d
    public Size e() {
        return this.f9426e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w0.d) {
            w0.d dVar = (w0.d) obj;
            return this.f9422a.equals(dVar.g()) && this.f9423b == dVar.f() && this.f9424c == dVar.b() && this.f9425d.equals(dVar.a()) && this.f9426e.equals(dVar.e()) && this.f9427f == dVar.d() && this.f9428g == dVar.c();
        }
        return false;
    }

    @Override // h0.w0.d
    public int f() {
        return this.f9423b;
    }

    @Override // h0.w0.d
    UUID g() {
        return this.f9422a;
    }

    public int hashCode() {
        return ((((((((((((this.f9422a.hashCode() ^ 1000003) * 1000003) ^ this.f9423b) * 1000003) ^ this.f9424c) * 1000003) ^ this.f9425d.hashCode()) * 1000003) ^ this.f9426e.hashCode()) * 1000003) ^ this.f9427f) * 1000003) ^ (this.f9428g ? 1231 : 1237);
    }

    public String toString() {
        return "OutConfig{uuid=" + this.f9422a + ", targets=" + this.f9423b + ", format=" + this.f9424c + ", cropRect=" + this.f9425d + ", size=" + this.f9426e + ", rotationDegrees=" + this.f9427f + ", mirroring=" + this.f9428g + "}";
    }
}
