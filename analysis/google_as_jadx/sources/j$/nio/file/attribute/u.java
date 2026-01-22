package j$.nio.file.attribute;

import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.UserPrincipal;
/* loaded from: classes2.dex */
public final /* synthetic */ class u implements FileOwnerAttributeView {
    public final /* synthetic */ v a;

    private /* synthetic */ u(v vVar) {
        this.a = vVar;
    }

    public static /* synthetic */ FileOwnerAttributeView a(v vVar) {
        if (vVar == null) {
            return null;
        }
        if (vVar instanceof t) {
            return ((t) vVar).a;
        }
        if (vVar instanceof C0003a) {
            return ((C0003a) vVar).a;
        }
        if (vVar instanceof z) {
            return ((z) vVar).a;
        }
        return new u(vVar);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        v vVar = this.a;
        if (obj instanceof u) {
            obj = ((u) obj).a;
        }
        return vVar.equals(obj);
    }

    @Override // java.nio.file.attribute.FileOwnerAttributeView
    public final /* synthetic */ UserPrincipal getOwner() {
        return E.a(this.a.getOwner());
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.nio.file.attribute.FileOwnerAttributeView, java.nio.file.attribute.AttributeView
    public final /* synthetic */ String name() {
        return this.a.name();
    }

    @Override // java.nio.file.attribute.FileOwnerAttributeView
    public final /* synthetic */ void setOwner(UserPrincipal userPrincipal) {
        this.a.b(D.a(userPrincipal));
    }
}
