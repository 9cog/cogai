package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: aja  reason: default package */
/* loaded from: classes.dex */
public final class aja implements Comparator {
    private final /* synthetic */ int a;

    public aja(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (this.a != 0) {
            return obr.n(((aiw) obj).a, ((aiw) obj2).a);
        }
        return obr.n(((aiy) obj).a, ((aiy) obj2).a);
    }
}
