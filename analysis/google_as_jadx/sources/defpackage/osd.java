package defpackage;
/* compiled from: PG */
/* renamed from: osd  reason: default package */
/* loaded from: classes.dex */
public final class osd extends ose {
    public static final osd a = new osd();

    private osd() {
        super(osf.c, osf.d, osf.e, osf.a);
    }

    @Override // defpackage.ose, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.okd
    public final String toString() {
        return "Dispatchers.Default";
    }
}
