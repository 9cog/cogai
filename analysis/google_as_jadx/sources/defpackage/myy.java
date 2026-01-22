package defpackage;
/* compiled from: PG */
/* renamed from: myy  reason: default package */
/* loaded from: classes.dex */
public enum myy implements mob {
    DEFAULT_OPTIMIZE_QUALITY(0),
    OPTIMIZE_LATENCY(1);
    
    public final int c;

    myy(int i) {
        this.c = i;
    }

    @Override // defpackage.mob
    public final int a() {
        return this.c;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.c);
    }
}
