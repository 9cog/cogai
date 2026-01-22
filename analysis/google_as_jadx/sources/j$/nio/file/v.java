package j$.nio.file;

import java.nio.file.OpenOption;
/* loaded from: classes2.dex */
public final /* synthetic */ class v implements x {
    public final /* synthetic */ OpenOption a;

    private /* synthetic */ v(OpenOption openOption) {
        this.a = openOption;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.nio.file.StandardOpenOption, j$.nio.file.x] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.nio.file.LinkOption, j$.nio.file.x] */
    public static /* synthetic */ x a(OpenOption openOption) {
        ?? r1;
        if (openOption == null) {
            return null;
        }
        if (openOption instanceof w) {
            return ((w) openOption).a;
        }
        if (openOption instanceof LinkOption) {
            LinkOption linkOption = (LinkOption) openOption;
            r1 = java.nio.file.LinkOption.NOFOLLOW_LINKS;
            return r1;
        } else if (openOption instanceof StandardOpenOption) {
            return AbstractC0022m.a((StandardOpenOption) openOption);
        } else {
            return new v(openOption);
        }
    }

    public final /* synthetic */ boolean equals(Object obj) {
        OpenOption openOption = this.a;
        if (obj instanceof v) {
            obj = ((v) obj).a;
        }
        return openOption.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }
}
