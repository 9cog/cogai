package defpackage;
/* compiled from: PG */
/* renamed from: lfq  reason: default package */
/* loaded from: classes.dex */
public abstract class lfq implements Iterable {
    private final kzi a = kyi.a;

    public static lfq a(Iterable iterable, Iterable iterable2, Iterable iterable3) {
        Iterable[] iterableArr = {iterable, iterable2, iterable3};
        for (int i = 0; i < 3; i++) {
            hgz.at(iterableArr[i]);
        }
        return new lfp(iterableArr);
    }

    public final String toString() {
        this.a.c(this);
        return hgz.x(this);
    }
}
