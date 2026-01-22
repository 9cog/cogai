package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: bmr  reason: default package */
/* loaded from: classes.dex */
public final class bmr implements Comparator {
    private final /* synthetic */ int a;

    public bmr(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (this.a != 0) {
            return obr.n(Long.valueOf(((bmb) obj2).b), Long.valueOf(((bmb) obj).b));
        }
        return obr.n(Long.valueOf(((bmb) ((ocb) obj).b).b), Long.valueOf(((bmb) ((ocb) obj2).b).b));
    }
}
