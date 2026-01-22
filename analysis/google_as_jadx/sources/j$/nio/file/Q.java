package j$.nio.file;

import java.nio.file.WatchKey;
/* loaded from: classes2.dex */
public final /* synthetic */ class Q {
    public final /* synthetic */ WatchKey a;

    private /* synthetic */ Q(WatchKey watchKey) {
        this.a = watchKey;
    }

    public static /* synthetic */ Q a(WatchKey watchKey) {
        if (watchKey == null) {
            return null;
        }
        return new Q(watchKey);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        WatchKey watchKey = this.a;
        if (obj instanceof Q) {
            obj = ((Q) obj).a;
        }
        return watchKey.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }
}
