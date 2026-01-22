package defpackage;
/* compiled from: PG */
/* renamed from: hfm  reason: default package */
/* loaded from: classes.dex */
public final class hfm extends hdv {
    static final heb a = new heb("PcsHttp__enable_on_ready_handler", true);
    static final hee b = new hee("PcsHttp__ipc_streaming_throttle_ms", 4000);
    static final heb c;
    public final hei d;

    static {
        int i = us.a;
        c = new heb("PcsHttp__write_to_pfd", true);
    }

    public hfm(hei heiVar) {
        this.d = heiVar;
    }

    @Override // defpackage.hdv
    public final /* synthetic */ Object a() {
        hfj hfjVar = new hfj();
        hfjVar.b(true);
        hfjVar.a(4000);
        hfjVar.c(false);
        hfjVar.b(hfc.c(this.d, a).booleanValue());
        hfjVar.a(hfc.e(this.d, b).intValue());
        hfjVar.c(hfc.c(this.d, c).booleanValue());
        if (hfjVar.d != 7) {
            StringBuilder sb = new StringBuilder();
            if ((1 & hfjVar.d) == 0) {
                sb.append(" onReadyHandlerEnabled");
            }
            if ((hfjVar.d & 2) == 0) {
                sb.append(" ipcStreamingThrottleMs");
            }
            if ((hfjVar.d & 4) == 0) {
                sb.append(" writeToPfd");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new hfk(hfjVar.a, hfjVar.b, hfjVar.c);
    }
}
