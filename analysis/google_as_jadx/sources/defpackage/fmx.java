package defpackage;
/* compiled from: PG */
/* renamed from: fmx  reason: default package */
/* loaded from: classes.dex */
public enum fmx implements mob {
    UNKNOWN(0),
    SPACE(1),
    NEWLINE(2),
    EMPTY(3),
    HYPHEN(4);
    
    public final int f;

    fmx(int i) {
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
