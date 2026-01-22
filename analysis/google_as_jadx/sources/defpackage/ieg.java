package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: ieg  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ieg implements lzc {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ ieg(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    hvy hvyVar = (hvy) obj;
                    if (hvyVar == null) {
                        iey.e("%s: Shared file not found, newFileKey = %s", "DownloaderCallbackImpl", this.a);
                        kob a = huu.a();
                        a.d = hut.SHARED_FILE_NOT_FOUND_ERROR;
                        return mgb.H(a.a());
                    }
                    return mgb.I(hvyVar);
                }
                Void r4 = (Void) obj;
                return mgb.H((Throwable) this.a);
            } else if (!((Boolean) obj).booleanValue()) {
                iey.e("%s: Unable to write back download info for file entry with %s", "DownloaderCallbackImpl", this.a);
                kob a2 = huu.a();
                a2.d = hut.UNABLE_TO_UPDATE_FILE_STATE_ERROR;
                return mgb.H(a2.a());
            } else {
                return mai.a;
            }
        }
        ((huu) this.a).addSuppressed((IOException) obj);
        return mai.a;
    }
}
