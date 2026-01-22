package defpackage;
/* compiled from: PG */
/* renamed from: mfj  reason: default package */
/* loaded from: classes.dex */
public enum mfj implements mob {
    UNKNOWN(0),
    SINGLE_VIEW(1),
    SPLIT_VIEW(2);
    
    private final int e;

    mfj(int i) {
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
