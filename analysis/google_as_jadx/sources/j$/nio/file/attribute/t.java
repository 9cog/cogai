package j$.nio.file.attribute;

import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.UserPrincipal;
/* loaded from: classes2.dex */
public final /* synthetic */ class t implements v {
    public final /* synthetic */ FileOwnerAttributeView a;

    private /* synthetic */ t(FileOwnerAttributeView fileOwnerAttributeView) {
        this.a = fileOwnerAttributeView;
    }

    public static /* synthetic */ v c(FileOwnerAttributeView fileOwnerAttributeView) {
        if (fileOwnerAttributeView == null) {
            return null;
        }
        return fileOwnerAttributeView instanceof u ? ((u) fileOwnerAttributeView).a : q.w(fileOwnerAttributeView) ? C0003a.c(q.g(fileOwnerAttributeView)) : j$.nio.file.A.v(fileOwnerAttributeView) ? z.c(AbstractC0004b.o(fileOwnerAttributeView)) : new t(fileOwnerAttributeView);
    }

    @Override // j$.nio.file.attribute.v
    public final /* synthetic */ void b(F f) {
        this.a.setOwner(E.a(f));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        FileOwnerAttributeView fileOwnerAttributeView = this.a;
        if (obj instanceof t) {
            obj = ((t) obj).a;
        }
        return fileOwnerAttributeView.equals(obj);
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
}
