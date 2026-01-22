package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: ibz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ibz implements lzc {
    private final /* synthetic */ int a;

    public /* synthetic */ ibz(int i) {
        this.a = i;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    icc iccVar = new icc();
                    if (!((Boolean) obj).booleanValue()) {
                        throw new IOException("failed to save sharedFilesMetadata", iccVar);
                    }
                    throw iccVar;
                }
                hvr b = hvr.b(((hvy) obj).d);
                if (b == null) {
                    b = hvr.NONE;
                }
                return mgb.I(b);
            }
            hvj hvjVar = (hvj) obj;
            if (hvjVar == null) {
                hvjVar = hvj.a;
            }
            return mgb.I(hvjVar);
        }
        Boolean bool = (Boolean) obj;
        return mai.a;
    }
}
