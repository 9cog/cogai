package defpackage;
/* compiled from: PG */
/* renamed from: eoz  reason: default package */
/* loaded from: classes.dex */
final class eoz implements edl {
    @Override // defpackage.edl
    public final /* synthetic */ Object a(Object obj) {
        nfk nfkVar = (nfk) obj;
        eow eowVar = new eow();
        eowVar.a(true);
        eowVar.e(true);
        eowVar.c(false);
        eowVar.d(false);
        eowVar.b(false);
        eowVar.f(false);
        eowVar.g(false);
        eowVar.h(false);
        eowVar.a(nfkVar.a);
        eowVar.e(nfkVar.e);
        eowVar.c(nfkVar.c);
        eowVar.d(nfkVar.d);
        eowVar.b(nfkVar.b);
        int i = us.a;
        eowVar.f(true);
        eowVar.g(true);
        eowVar.h(nfkVar.h);
        if (eowVar.i != -1) {
            StringBuilder sb = new StringBuilder();
            if ((1 & eowVar.i) == 0) {
                sb.append(" downloadJobEnabled");
            }
            if ((eowVar.i & 2) == 0) {
                sb.append(" requireWifiByDefault");
            }
            if ((eowVar.i & 4) == 0) {
                sb.append(" requireChargingByDefault");
            }
            if ((eowVar.i & 8) == 0) {
                sb.append(" requireIdleByDefault");
            }
            if ((eowVar.i & 16) == 0) {
                sb.append(" requireBatteryNotLowByDefault");
            }
            if ((eowVar.i & 32) == 0) {
                sb.append(" useAstreaHttpDownloaderTransport");
            }
            if ((eowVar.i & 64) == 0) {
                sb.append(" useAstreaPirDownloaderTransport");
            }
            if ((eowVar.i & 128) == 0) {
                sb.append(" useLoggingListener");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new eox(eowVar.a, eowVar.b, eowVar.c, eowVar.d, eowVar.e, eowVar.f, eowVar.g, eowVar.h);
    }
}
