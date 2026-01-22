package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: iab  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iab implements Comparator {
    private final /* synthetic */ int a;

    public /* synthetic */ iab(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (this.a != 0) {
            return gsc.v((hvs) obj).compareTo(gsc.v((hvs) obj2));
        }
        return gsc.v(((icm) obj).a).compareTo(gsc.v(((icm) obj2).a));
    }
}
