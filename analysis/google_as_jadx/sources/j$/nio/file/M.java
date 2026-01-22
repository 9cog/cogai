package j$.nio.file;

import java.nio.file.WatchEvent;
/* loaded from: classes2.dex */
public final /* synthetic */ class M implements O {
    public final /* synthetic */ WatchEvent.Kind a;

    private /* synthetic */ M(WatchEvent.Kind kind) {
        this.a = kind;
    }

    public static /* synthetic */ O a(WatchEvent.Kind kind) {
        if (kind == null) {
            return null;
        }
        return kind instanceof N ? ((N) kind).a : new M(kind);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        WatchEvent.Kind kind = this.a;
        if (obj instanceof M) {
            obj = ((M) obj).a;
        }
        return kind.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.nio.file.O
    public final /* synthetic */ String name() {
        String name;
        name = this.a.name();
        return name;
    }

    @Override // j$.nio.file.O
    public final /* synthetic */ Class type() {
        Class type;
        type = this.a.type();
        return type;
    }
}
