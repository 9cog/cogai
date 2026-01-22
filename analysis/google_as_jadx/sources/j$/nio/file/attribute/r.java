package j$.nio.file.attribute;
/* loaded from: classes2.dex */
public final /* synthetic */ class r implements FileAttributeView {
    public final /* synthetic */ java.nio.file.attribute.FileAttributeView a;

    private /* synthetic */ r(java.nio.file.attribute.FileAttributeView fileAttributeView) {
        this.a = fileAttributeView;
    }

    public static /* synthetic */ FileAttributeView c(java.nio.file.attribute.FileAttributeView fileAttributeView) {
        if (fileAttributeView == null) {
            return null;
        }
        return fileAttributeView instanceof s ? ((s) fileAttributeView).a : AbstractC0004b.A(fileAttributeView) ? C0005c.c(AbstractC0004b.h(fileAttributeView)) : q.q(fileAttributeView) ? t.c(q.i(fileAttributeView)) : q.u(fileAttributeView) ? C.c(q.m(fileAttributeView)) : new r(fileAttributeView);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        java.nio.file.attribute.FileAttributeView fileAttributeView = this.a;
        if (obj instanceof r) {
            obj = ((r) obj).a;
        }
        return fileAttributeView.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.nio.file.attribute.FileAttributeView
    public final /* synthetic */ String name() {
        String name;
        name = this.a.name();
        return name;
    }
}
