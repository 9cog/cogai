package defpackage;
/* compiled from: PG */
/* renamed from: itt  reason: default package */
/* loaded from: classes.dex */
public enum itt implements mob {
    UNKNOWN(0),
    DOWNLOAD_SCHEDULED(1),
    DOWNLOAD_CANCELLED(2),
    DOWNLOAD_STARTED(3),
    DOWNLOAD_COMPLETED(4),
    DOWNLOAD_PAUSED(5),
    DOWNLOAD_RESUMED(6),
    DOWNLOAD_FAILED(7),
    PACK_USED(8),
    PACK_DELETED(9),
    URL_PARSING_FAILURE(10),
    MANIFEST_PARSING_FAILURE(11),
    VALIDATION_FAILURE(12),
    UNPACKING_FAILURE(13),
    SUPERPACK_CANCELLED(14),
    DOWNLOAD_SCHEDULING_FAILURE(15),
    SUPERPACK_RELEASED(16),
    SUPERPACK_RELEASE_FAILURE(17),
    UNRECOGNIZED(-1);
    
    private final int u;

    itt(int i) {
        this.u = i;
    }

    @Override // defpackage.mob
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.u;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(a());
    }
}
