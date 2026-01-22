package defpackage;
/* compiled from: PG */
/* renamed from: oyn  reason: default package */
/* loaded from: classes.dex */
public class oyn implements ozg {
    public final ozg b;

    public oyn(ozg ozgVar) {
        ogo.e(ozgVar, "delegate");
        this.b = ozgVar;
    }

    @Override // defpackage.ozg
    public final ozk a() {
        return this.b.a();
    }

    @Override // defpackage.ozg
    public void bV(oyj oyjVar, long j) {
        throw null;
    }

    @Override // defpackage.ozg, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    @Override // defpackage.ozg, java.io.Flushable
    public void flush() {
        this.b.flush();
    }

    public final String toString() {
        String simpleName = getClass().getSimpleName();
        return simpleName + "(" + this.b + ")";
    }
}
