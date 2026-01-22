package defpackage;
/* compiled from: PG */
/* renamed from: hve  reason: default package */
/* loaded from: classes.dex */
public enum hve implements mob {
    UNDEFINED(0),
    SHARED_PREFERENCES_ONLY(1),
    SHARED_PREFERENCES_AND_PROTOSTORE(2),
    PROTOSTORE_ONLY(3);
    
    private final int f;

    hve(int i) {
        this.f = i;
    }

    @Override // defpackage.mob
    public final int a() {
        return this.f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f);
    }
}
