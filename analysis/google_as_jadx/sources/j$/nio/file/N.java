package j$.nio.file;

import java.nio.file.WatchEvent;
/* loaded from: classes2.dex */
public final /* synthetic */ class N implements WatchEvent.Kind {
    public final /* synthetic */ O a;

    private /* synthetic */ N(O o) {
        this.a = o;
    }

    public static /* synthetic */ WatchEvent.Kind a(O o) {
        if (o == null) {
            return null;
        }
        return o instanceof M ? ((M) o).a : new N(o);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        O o = this.a;
        if (obj instanceof N) {
            obj = ((N) obj).a;
        }
        return o.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.nio.file.WatchEvent.Kind
    public final /* synthetic */ String name() {
        return this.a.name();
    }

    @Override // java.nio.file.WatchEvent.Kind
    public final /* synthetic */ Class type() {
        return this.a.type();
    }
}
