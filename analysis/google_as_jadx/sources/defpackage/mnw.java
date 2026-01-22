package defpackage;
/* compiled from: PG */
/* renamed from: mnw  reason: default package */
/* loaded from: classes.dex */
public final class mnw implements Comparable {
    public final int a;
    public final mqr b;
    public final boolean c;
    public final boolean d = false;

    public mnw(int i, mqr mqrVar, boolean z) {
        this.a = i;
        this.b = mqrVar;
        this.c = z;
    }

    public final mqs a() {
        return this.b.s;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.a - ((mnw) obj).a;
    }
}
