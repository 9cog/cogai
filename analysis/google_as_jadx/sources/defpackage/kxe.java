package defpackage;
/* compiled from: PG */
/* renamed from: kxe  reason: default package */
/* loaded from: classes.dex */
public enum kxe implements mob {
    UNDEFINED_CATEGORY(0),
    MUSIC(1),
    VIDEO(2),
    AUDIOBOOKS(3),
    PODCASTS(4);
    
    private final int g;

    kxe(int i) {
        this.g = i;
    }

    @Override // defpackage.mob
    public final int a() {
        return this.g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.g);
    }
}
