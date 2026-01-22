package j$.nio.file;

import java.nio.file.WatchEvent;
/* loaded from: classes2.dex */
public final /* synthetic */ class P {
    public final /* synthetic */ WatchEvent.Modifier a;

    private /* synthetic */ P(WatchEvent.Modifier modifier) {
        this.a = modifier;
    }

    public static /* synthetic */ P a(WatchEvent.Modifier modifier) {
        if (modifier == null) {
            return null;
        }
        return new P(modifier);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        WatchEvent.Modifier modifier = this.a;
        if (obj instanceof P) {
            obj = ((P) obj).a;
        }
        return modifier.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }
}
