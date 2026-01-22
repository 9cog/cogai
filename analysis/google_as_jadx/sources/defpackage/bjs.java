package defpackage;
/* compiled from: PG */
/* renamed from: bjs  reason: default package */
/* loaded from: classes.dex */
public enum bjs implements mob {
    ENQUEUE_STATUS_FAIL(0),
    ENQUEUE_STATUS_ALREADY_DOWNLOADING(1),
    ENQUEUE_STATUS_SUCCESS(2),
    ENQUEUE_STATUS_NOT_DOWNLOADABLE(3),
    ENQUEUE_STATUS_ALREADY_INSTALLED(4);
    
    public final int f;

    bjs(int i) {
        this.f = i;
    }

    public static bjs b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return ENQUEUE_STATUS_ALREADY_INSTALLED;
                    }
                    return ENQUEUE_STATUS_NOT_DOWNLOADABLE;
                }
                return ENQUEUE_STATUS_SUCCESS;
            }
            return ENQUEUE_STATUS_ALREADY_DOWNLOADING;
        }
        return ENQUEUE_STATUS_FAIL;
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
