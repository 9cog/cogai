package o4;

import android.graphics.Typeface;
/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: a  reason: collision with root package name */
    private final Typeface f12335a;

    /* renamed from: b  reason: collision with root package name */
    private final InterfaceC0186a f12336b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f12337c;

    /* renamed from: o4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0186a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0186a interfaceC0186a, Typeface typeface) {
        this.f12335a = typeface;
        this.f12336b = interfaceC0186a;
    }

    private void d(Typeface typeface) {
        if (this.f12337c) {
            return;
        }
        this.f12336b.a(typeface);
    }

    @Override // o4.f
    public void a(int i10) {
        d(this.f12335a);
    }

    @Override // o4.f
    public void b(Typeface typeface, boolean z9) {
        d(typeface);
    }

    public void c() {
        this.f12337c = true;
    }
}
