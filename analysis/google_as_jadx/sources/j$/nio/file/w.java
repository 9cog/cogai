package j$.nio.file;

import java.nio.file.OpenOption;
/* loaded from: classes2.dex */
public final /* synthetic */ class w implements OpenOption {
    public final /* synthetic */ x a;

    private /* synthetic */ w(x xVar) {
        this.a = xVar;
    }

    public static /* synthetic */ OpenOption a(x xVar) {
        java.nio.file.LinkOption linkOption;
        if (xVar == null) {
            return null;
        }
        if (xVar instanceof v) {
            return ((v) xVar).a;
        }
        if (xVar instanceof LinkOption) {
            LinkOption linkOption2 = (LinkOption) xVar;
            linkOption = java.nio.file.LinkOption.NOFOLLOW_LINKS;
            return linkOption;
        } else if (xVar instanceof StandardOpenOption) {
            return AbstractC0022m.a((StandardOpenOption) xVar);
        } else {
            return new w(xVar);
        }
    }

    public final /* synthetic */ boolean equals(Object obj) {
        x xVar = this.a;
        if (obj instanceof w) {
            obj = ((w) obj).a;
        }
        return xVar.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }
}
