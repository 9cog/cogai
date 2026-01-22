package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fhe  reason: default package */
/* loaded from: classes.dex */
public final class fhe implements ewm {
    @Override // defpackage.ewm
    public final /* bridge */ /* synthetic */ ewl b(Context context, byte[] bArr, fau fauVar) {
        ogo.e(context, "context");
        ogo.e(bArr, "blob");
        fgw fgwVar = (fgw) mnz.parseFrom(fgw.a, bArr);
        ogo.d(fgwVar, "parseFrom(...)");
        Uri parse = Uri.parse(fgwVar.c);
        ogo.d(parse, "parse(...)");
        String str = fgwVar.d;
        ogo.d(str, "getPackageName(...)");
        int i = fgwVar.e;
        Instant ofEpochMilli = Instant.ofEpochMilli(fgwVar.f);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        return new fhf(parse, str, i, ofEpochMilli);
    }
}
