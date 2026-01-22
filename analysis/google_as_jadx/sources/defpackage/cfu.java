package defpackage;

import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Optional;
import java.util.function.ToIntFunction;
/* compiled from: PG */
/* renamed from: cfu  reason: default package */
/* loaded from: classes.dex */
final class cfu {
    public final int a;
    public final lgq b;

    public cfu() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Optional a() {
        return Collection.EL.stream(this.b).max(Comparator.CC.comparingInt(new ToIntFunction() { // from class: cfs
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((cfr) obj).e.d;
            }
        }));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cfu) {
            cfu cfuVar = (cfu) obj;
            if (this.a == cfuVar.a && hie.T(this.b, cfuVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return this.b.hashCode() ^ ((i ^ 1000003) * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.b);
        return "PlaybackStreamInfoSet{state=" + this.a + ", playbackStreamInfoList=" + valueOf + "}";
    }

    public cfu(int i, lgq lgqVar) {
        this.a = i;
        this.b = lgqVar;
    }
}
