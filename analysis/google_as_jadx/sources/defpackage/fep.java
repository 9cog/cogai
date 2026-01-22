package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: fep  reason: default package */
/* loaded from: classes.dex */
public final class fep implements Comparator {
    private final /* synthetic */ int a;

    public fep(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int n;
        if (this.a == 0) {
            n = obr.n(Float.valueOf(((ewi) obj2).f), Float.valueOf(((ewi) obj).f));
            return n;
        }
        return obr.n(Float.valueOf(((Number) ((ocb) obj2).b).floatValue()), Float.valueOf(((Number) ((ocb) obj).b).floatValue()));
    }
}
