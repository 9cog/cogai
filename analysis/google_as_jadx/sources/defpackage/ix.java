package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ix  reason: default package */
/* loaded from: classes.dex */
public final class ix {
    public lk a;
    public lk b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public ix(lk lkVar, lk lkVar2, int i, int i2, int i3, int i4) {
        this.a = lkVar;
        this.b = lkVar2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public final String toString() {
        return "ChangeInfo{oldHolder=" + this.a + ", newHolder=" + this.b + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
    }
}
