package j$.nio.file.attribute;

import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.UserPrincipal;
/* loaded from: classes2.dex */
public final /* synthetic */ class z implements InterfaceC0007e, v {
    public final /* synthetic */ PosixFileAttributeView a;

    private /* synthetic */ z(PosixFileAttributeView posixFileAttributeView) {
        this.a = posixFileAttributeView;
    }

    public static /* synthetic */ z c(PosixFileAttributeView posixFileAttributeView) {
        if (posixFileAttributeView == null) {
            return null;
        }
        return new z(posixFileAttributeView);
    }

    @Override // j$.nio.file.attribute.InterfaceC0007e
    public final /* synthetic */ void a(x xVar, x xVar2, x xVar3) {
        this.a.setTimes(p.d(xVar), p.d(xVar2), p.d(xVar3));
    }

    @Override // j$.nio.file.attribute.v
    public final /* synthetic */ void b(F f) {
        this.a.setOwner(E.a(f));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PosixFileAttributeView posixFileAttributeView = this.a;
        if (obj instanceof z) {
            obj = ((z) obj).a;
        }
        return posixFileAttributeView.equals(obj);
    }

    @Override // j$.nio.file.attribute.v
    public final /* synthetic */ F getOwner() {
        UserPrincipal owner;
        owner = this.a.getOwner();
        return D.a(owner);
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
