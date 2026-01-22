package j$.nio.file.attribute;
/* loaded from: classes2.dex */
public final /* synthetic */ class s implements java.nio.file.attribute.FileAttributeView {
    public final /* synthetic */ FileAttributeView a;

    private /* synthetic */ s(FileAttributeView fileAttributeView) {
        this.a = fileAttributeView;
    }

    public static /* synthetic */ java.nio.file.attribute.FileAttributeView a(FileAttributeView fileAttributeView) {
        if (fileAttributeView == null) {
            return null;
        }
        if (fileAttributeView instanceof r) {
            return ((r) fileAttributeView).a;
        }
        if (fileAttributeView instanceof InterfaceC0007e) {
            return C0006d.a((InterfaceC0007e) fileAttributeView);
        }
        if (fileAttributeView instanceof v) {
            return u.a((v) fileAttributeView);
        }
        if (fileAttributeView instanceof C) {
            return ((C) fileAttributeView).a;
        }
        return new s(fileAttributeView);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        FileAttributeView fileAttributeView = this.a;
        if (obj instanceof s) {
            obj = ((s) obj).a;
        }
        return fileAttributeView.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.nio.file.attribute.AttributeView
    public final /* synthetic */ String name() {
        return this.a.name();
    }
}
