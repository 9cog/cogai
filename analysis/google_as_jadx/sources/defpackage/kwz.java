package defpackage;
/* compiled from: PG */
/* renamed from: kwz  reason: default package */
/* loaded from: classes.dex */
public enum kwz implements mob {
    UNKNOWN(0),
    REALTIME(1),
    UPTIME(2);
    
    private final int e;

    kwz(int i) {
        this.e = i;
    }

    @Override // defpackage.mob
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.e);
    }
}
