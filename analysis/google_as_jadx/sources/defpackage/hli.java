package defpackage;
/* compiled from: PG */
/* renamed from: hli  reason: default package */
/* loaded from: classes.dex */
public abstract class hli {
    public Object d;
    public boolean e = false;
    final /* synthetic */ hlo f;

    public hli(hlo hloVar, Object obj) {
        this.f = hloVar;
        this.d = obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void b();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void d();

    public final void e() {
        synchronized (this) {
            this.d = null;
        }
    }

    public final void f() {
        e();
        synchronized (this.f.g) {
            this.f.g.remove(this);
        }
    }
}
