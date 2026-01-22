package defpackage;

import android.content.Context;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: eyn  reason: default package */
/* loaded from: classes.dex */
public final class eyn implements ewm {
    @Override // defpackage.ewm
    public final /* bridge */ /* synthetic */ ewl b(Context context, byte[] bArr, fau fauVar) {
        ewi r;
        ogo.e(context, "context");
        ogo.e(bArr, "blob");
        fgo fgoVar = (fgo) mnz.parseFrom(fgo.a, bArr);
        ogo.d(fgoVar, "parseFrom(...)");
        fgl fglVar = fgoVar.c;
        if (fglVar == null) {
            fglVar = fgl.a;
        }
        ogo.d(fglVar, "getAppTarget(...)");
        r = fha.r(context, fglVar, null);
        Instant ofEpochMilli = Instant.ofEpochMilli(fgoVar.d);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        return new eyo(r, ofEpochMilli);
    }
}
