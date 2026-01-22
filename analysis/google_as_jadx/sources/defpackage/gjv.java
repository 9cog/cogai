package defpackage;
/* compiled from: PG */
/* renamed from: gjv  reason: default package */
/* loaded from: classes.dex */
public enum gjv implements mob {
    DOWNLOAD_UNSPECIFIED(0),
    DOWNLOAD_INVALID_REQUEST(1),
    DOWNLOAD_ENQUEUE_FAILED(2),
    DOWNLOAD_FAILED(3),
    DOWNLOAD_SUCCESSFUL(4);
    
    public final int f;

    gjv(int i) {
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
