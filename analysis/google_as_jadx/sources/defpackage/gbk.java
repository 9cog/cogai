package defpackage;
/* compiled from: PG */
/* renamed from: gbk  reason: default package */
/* loaded from: classes.dex */
public enum gbk implements mob {
    CLIENT_ID_UNSPECIFIED(0),
    DEFAULT(1),
    SMART_NOTIFICATION(2),
    RELATIONSHIP_REPLAY(3),
    SHARESHEET(4),
    UNRECOGNIZED(-1);
    
    private final int h;

    gbk(int i) {
        this.h = i;
    }

    @Override // defpackage.mob
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.h;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(a());
    }
}
