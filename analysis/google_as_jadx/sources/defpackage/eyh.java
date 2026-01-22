package defpackage;

import android.content.Context;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: eyh  reason: default package */
/* loaded from: classes.dex */
public final class eyh implements ewm {
    @Override // defpackage.ewm
    public final /* bridge */ /* synthetic */ ewl b(Context context, byte[] bArr, fau fauVar) {
        ogo.e(context, "context");
        ogo.e(bArr, "blob");
        fgn fgnVar = (fgn) mnz.parseFrom(fgn.a, bArr);
        ogo.d(fgnVar, "parseFrom(...)");
        Instant ofEpochMilli = Instant.ofEpochMilli(fgnVar.e);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        if (fgnVar.c) {
            String str = fgnVar.d;
            ogo.d(str, "getDeviceAddress(...)");
            return new eyi(str, ofEpochMilli);
        }
        return new eyj(ofEpochMilli);
    }
}
