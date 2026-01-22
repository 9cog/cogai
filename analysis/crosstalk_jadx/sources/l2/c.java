package l2;

import android.content.Context;
/* loaded from: classes.dex */
final class c extends h {

    /* renamed from: a  reason: collision with root package name */
    private final Context f11557a;

    /* renamed from: b  reason: collision with root package name */
    private final u2.a f11558b;

    /* renamed from: c  reason: collision with root package name */
    private final u2.a f11559c;

    /* renamed from: d  reason: collision with root package name */
    private final String f11560d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, u2.a aVar, u2.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f11557a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f11558b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f11559c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f11560d = str;
    }

    @Override // l2.h
    public Context b() {
        return this.f11557a;
    }

    @Override // l2.h
    public String c() {
        return this.f11560d;
    }

    @Override // l2.h
    public u2.a d() {
        return this.f11559c;
    }

    @Override // l2.h
    public u2.a e() {
        return this.f11558b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return this.f11557a.equals(hVar.b()) && this.f11558b.equals(hVar.e()) && this.f11559c.equals(hVar.d()) && this.f11560d.equals(hVar.c());
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f11557a.hashCode() ^ 1000003) * 1000003) ^ this.f11558b.hashCode()) * 1000003) ^ this.f11559c.hashCode()) * 1000003) ^ this.f11560d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f11557a + ", wallClock=" + this.f11558b + ", monotonicClock=" + this.f11559c + ", backendName=" + this.f11560d + "}";
    }
}
