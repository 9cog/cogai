package androidx.activity;

import android.window.BackEvent;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: e  reason: collision with root package name */
    public static final a f276e = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final float f277a;

    /* renamed from: b  reason: collision with root package name */
    private final float f278b;

    /* renamed from: c  reason: collision with root package name */
    private final float f279c;

    /* renamed from: d  reason: collision with root package name */
    private final int f280d;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public b(float f10, float f11, float f12, int i10) {
        this.f277a = f10;
        this.f278b = f11;
        this.f279c = f12;
        this.f280d = i10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(BackEvent backEvent) {
        this(r0.d(backEvent), r0.e(backEvent), r0.b(backEvent), r0.c(backEvent));
        kotlin.jvm.internal.k.e(backEvent, "backEvent");
        androidx.activity.a aVar = androidx.activity.a.f275a;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f277a + ", touchY=" + this.f278b + ", progress=" + this.f279c + ", swipeEdge=" + this.f280d + '}';
    }
}
