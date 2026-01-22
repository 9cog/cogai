package j$.nio.file.attribute;

import java.nio.file.attribute.BasicFileAttributeView;
/* renamed from: j$.nio.file.attribute.c  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0005c implements InterfaceC0007e {
    public final /* synthetic */ BasicFileAttributeView a;

    private /* synthetic */ C0005c(BasicFileAttributeView basicFileAttributeView) {
        this.a = basicFileAttributeView;
    }

    public static /* synthetic */ InterfaceC0007e c(BasicFileAttributeView basicFileAttributeView) {
        if (basicFileAttributeView == null) {
            return null;
        }
        return basicFileAttributeView instanceof C0006d ? ((C0006d) basicFileAttributeView).a : j$.nio.file.A.r(basicFileAttributeView) ? C0010h.c(j$.nio.file.A.i(basicFileAttributeView)) : j$.nio.file.A.v(basicFileAttributeView) ? z.c(AbstractC0004b.o(basicFileAttributeView)) : new C0005c(basicFileAttributeView);
    }

    @Override // j$.nio.file.attribute.InterfaceC0007e
    public final /* synthetic */ void a(x xVar, x xVar2, x xVar3) {
        this.a.setTimes(p.d(xVar), p.d(xVar2), p.d(xVar3));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        BasicFileAttributeView basicFileAttributeView = this.a;
        if (obj instanceof C0005c) {
            obj = ((C0005c) obj).a;
        }
        return basicFileAttributeView.equals(obj);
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

    @Override // j$.nio.file.attribute.InterfaceC0007e
    public final /* synthetic */ BasicFileAttributes readAttributes() {
        java.nio.file.attribute.BasicFileAttributes readAttributes;
        readAttributes = this.a.readAttributes();
        return C0008f.a(readAttributes);
    }
}
