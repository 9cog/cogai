package defpackage;
/* compiled from: PG */
/* renamed from: oyo  reason: default package */
/* loaded from: classes.dex */
public class oyo implements ozi {
    public final ozi b;

    public oyo(ozi oziVar) {
        ogo.e(oziVar, "delegate");
        this.b = oziVar;
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return this.b.a();
    }

    @Override // defpackage.ozi
    public long b(oyj oyjVar, long j) {
        throw null;
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    public final String toString() {
        String simpleName = getClass().getSimpleName();
        return simpleName + "(" + this.b + ")";
    }
}
