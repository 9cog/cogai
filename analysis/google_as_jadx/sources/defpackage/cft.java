package defpackage;
/* compiled from: PG */
/* renamed from: cft  reason: default package */
/* loaded from: classes.dex */
final class cft {
    private int a;
    private lgq b;
    private byte c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final cfu a() {
        lgq lgqVar;
        if (this.c == 1 && (lgqVar = this.b) != null) {
            cfu cfuVar = new cfu(this.a, lgqVar);
            if (cfuVar.a == 0 && cfuVar.b.isEmpty()) {
                throw new IllegalStateException("PLAYING stream state should have at least one playback stream");
            }
            if (cfuVar.a == 3 && cfuVar.b.isEmpty()) {
                throw new IllegalStateException("OPTED_OUT stream state should have at least one playback stream");
            }
            lgq lgqVar2 = cfuVar.b;
            int i = 0;
            while (i < ((lmc) lgqVar2).c) {
                int i2 = ((cfr) lgqVar2.get(i)).b;
                i++;
                if (i2 != cfuVar.a) {
                    throw new IllegalStateException("Stream state must be identical for all elements");
                }
            }
            return cfuVar;
        }
        StringBuilder sb = new StringBuilder();
        if (this.c == 0) {
            sb.append(" state");
        }
        if (this.b == null) {
            sb.append(" playbackStreamInfoList");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(lgq lgqVar) {
        if (lgqVar != null) {
            this.b = lgqVar;
            return;
        }
        throw new NullPointerException("Null playbackStreamInfoList");
    }

    public final void c(int i) {
        this.a = i;
        this.c = (byte) 1;
    }
}
