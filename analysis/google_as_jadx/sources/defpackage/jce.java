package defpackage;
/* compiled from: PG */
/* renamed from: jce  reason: default package */
/* loaded from: classes.dex */
public enum jce implements mob {
    AUTOFILL_REQUEST(0),
    INPUT_FIELD_OBSERVED(1),
    INPUT_FIELD_TEXT_CHANGED(2),
    INPUT_FIELD_REMOVED(3),
    ACTIVITY_REMOVED(4),
    UNRECOGNIZED(-1);
    
    private final int h;

    jce(int i) {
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
