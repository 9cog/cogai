package defpackage;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fgi  reason: default package */
/* loaded from: classes.dex */
public final class fgi implements Comparator {
    private final /* synthetic */ int a;

    public fgi(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int n;
        if (this.a == 0) {
            n = obr.n(Float.valueOf(((ewi) obj2).f), Float.valueOf(((ewi) obj).f));
            return n;
        }
        return obr.n(Integer.valueOf(((Set) ((Map.Entry) obj2).getValue()).size()), Integer.valueOf(((Set) ((Map.Entry) obj).getValue()).size()));
    }
}
