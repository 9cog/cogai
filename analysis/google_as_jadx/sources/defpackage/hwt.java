package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: hwt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hwt implements lzc {
    private final /* synthetic */ int a;

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                icm icmVar = (icm) obj;
                return mgb.I(huk.SUCCESS);
            }
            iey.g((IOException) obj, "%s: IOException while adding group for download", "MobileDataDownload");
            return mgb.I(false);
        }
        kzi kziVar = (kzi) obj;
        if (kziVar.e()) {
            int i2 = iey.a;
            ((man) kziVar.b()).cancel(false);
        }
        return mai.a;
    }
}
