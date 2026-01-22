package defpackage;
/* compiled from: PG */
/* renamed from: gju  reason: default package */
/* loaded from: classes.dex */
final class gju implements mod {
    static final mod a = new gju();

    private gju() {
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        gjv gjvVar;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            gjvVar = null;
                        } else {
                            gjvVar = gjv.DOWNLOAD_SUCCESSFUL;
                        }
                    } else {
                        gjvVar = gjv.DOWNLOAD_FAILED;
                    }
                } else {
                    gjvVar = gjv.DOWNLOAD_ENQUEUE_FAILED;
                }
            } else {
                gjvVar = gjv.DOWNLOAD_INVALID_REQUEST;
            }
        } else {
            gjvVar = gjv.DOWNLOAD_UNSPECIFIED;
        }
        if (gjvVar != null) {
            return true;
        }
        return false;
    }
}
