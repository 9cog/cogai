package defpackage;
/* compiled from: PG */
/* renamed from: huo  reason: default package */
/* loaded from: classes.dex */
final class huo implements mod {
    private final /* synthetic */ int c;
    static final mod b = new huo(1);
    static final mod a = new huo(0);

    private huo(int i) {
        this.c = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        mob mobVar = null;
        if (this.c != 0) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        mobVar = hun.DOWNLOAD_FIRST_ON_WIFI_THEN_ON_ANY_NETWORK;
                    }
                } else {
                    mobVar = hun.DOWNLOAD_ON_ANY_NETWORK;
                }
            } else {
                mobVar = hun.DOWNLOAD_ONLY_ON_WIFI;
            }
            if (mobVar == null) {
                return false;
            }
            return true;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    mobVar = hup.EXTREMELY_LOW_THRESHOLD;
                }
            } else {
                mobVar = hup.BLOCK_DOWNLOAD_LOWER_THRESHOLD;
            }
        } else {
            mobVar = hup.BLOCK_DOWNLOAD_IN_LOW_STORAGE;
        }
        if (mobVar == null) {
            return false;
        }
        return true;
    }
}
