package defpackage;
/* compiled from: PG */
/* renamed from: hup  reason: default package */
/* loaded from: classes.dex */
public enum hup implements mob {
    BLOCK_DOWNLOAD_IN_LOW_STORAGE(0),
    BLOCK_DOWNLOAD_LOWER_THRESHOLD(1),
    EXTREMELY_LOW_THRESHOLD(2);
    
    public final int d;

    hup(int i) {
        this.d = i;
    }

    @Override // defpackage.mob
    public final int a() {
        return this.d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.d);
    }
}
