package defpackage;
/* compiled from: PG */
/* renamed from: ejs  reason: default package */
/* loaded from: classes.dex */
public final class ejs extends kyv {
    @Override // defpackage.kyv
    protected final /* bridge */ /* synthetic */ Object b(Object obj) {
        lvt lvtVar = (lvt) obj;
        int ordinal = lvtVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal == 4) {
                            return mst.STREAM_STATUS_STREAM_COMPLETED_RECEIVED;
                        }
                        throw new IllegalArgumentException("unknown enum value: ".concat(lvtVar.toString()));
                    }
                    return mst.STREAM_STATUS_STREAM_ERROR_RECEIVED;
                }
                return mst.STREAM_STATUS_STREAM_COMPLETED_SENT;
            }
            return mst.STREAM_STATUS_STREAM_ERROR_SENT;
        }
        return mst.STREAM_STATUS_UNKNOWN;
    }
}
