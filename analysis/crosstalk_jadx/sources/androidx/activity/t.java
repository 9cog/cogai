package androidx.activity;

import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    private boolean f311a;

    /* renamed from: b  reason: collision with root package name */
    private final CopyOnWriteArrayList<c> f312b = new CopyOnWriteArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private y7.a<o7.r> f313c;

    public t(boolean z9) {
        this.f311a = z9;
    }

    public final void a(c cancellable) {
        kotlin.jvm.internal.k.e(cancellable, "cancellable");
        this.f312b.add(cancellable);
    }

    public final y7.a<o7.r> b() {
        return this.f313c;
    }

    public void c() {
    }

    public abstract void d();

    public void e(b backEvent) {
        kotlin.jvm.internal.k.e(backEvent, "backEvent");
    }

    public void f(b backEvent) {
        kotlin.jvm.internal.k.e(backEvent, "backEvent");
    }

    public final boolean g() {
        return this.f311a;
    }

    public final void h() {
        for (c cVar : this.f312b) {
            cVar.cancel();
        }
    }

    public final void i(c cancellable) {
        kotlin.jvm.internal.k.e(cancellable, "cancellable");
        this.f312b.remove(cancellable);
    }

    public final void j(boolean z9) {
        this.f311a = z9;
        y7.a<o7.r> aVar = this.f313c;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void k(y7.a<o7.r> aVar) {
        this.f313c = aVar;
    }
}
