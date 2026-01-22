package defpackage;
/* compiled from: PG */
/* renamed from: nny  reason: default package */
/* loaded from: classes.dex */
public abstract class nny implements nux {
    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(int i) {
        if (f() >= i) {
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // defpackage.nux
    public void c() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.nux
    public boolean d() {
        return false;
    }

    @Override // defpackage.nux
    public void b() {
    }

    @Override // defpackage.nux, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
