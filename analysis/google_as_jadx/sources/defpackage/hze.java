package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: hze  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hze implements lzc {
    private final /* synthetic */ int a;

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                Boolean bool = (Boolean) obj;
                return mai.a;
            }
            Boolean bool2 = (Boolean) obj;
            return mai.a;
        }
        kob a = huu.a();
        a.d = hut.UNABLE_TO_UPDATE_GROUP_METADATA_ERROR;
        a.b = (IOException) obj;
        return mgb.H(a.a());
    }
}
