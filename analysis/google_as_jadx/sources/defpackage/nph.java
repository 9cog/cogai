package defpackage;

import java.nio.ByteBuffer;
/* compiled from: PG */
/* renamed from: nph  reason: default package */
/* loaded from: classes.dex */
final class nph implements npj {
    private final /* synthetic */ int a;

    public nph(int i) {
        this.a = i;
    }

    @Override // defpackage.npk
    public final /* synthetic */ int a(nux nuxVar, int i, Object obj, int i2) {
        int i3 = this.a;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    ByteBuffer byteBuffer = (ByteBuffer) obj;
                    int limit = byteBuffer.limit();
                    byteBuffer.limit(byteBuffer.position() + i);
                    nuxVar.i(byteBuffer);
                    byteBuffer.limit(limit);
                    return 0;
                }
                nuxVar.k((byte[]) obj, i2, i);
                return i2 + i;
            }
            Void r5 = (Void) obj;
            return nuxVar.e();
        }
        Void r52 = (Void) obj;
        nuxVar.l(i);
        return 0;
    }
}
