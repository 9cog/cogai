package defpackage;

import android.content.Context;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: ewn  reason: default package */
/* loaded from: classes.dex */
public final class ewn implements ewm {
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0053, code lost:
        if (r2 == null) goto L19;
     */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, hdy] */
    @Override // defpackage.ewm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ ewl b(Context context, byte[] bArr, fau fauVar) {
        ewf ewfVar;
        String str;
        ogo.e(context, "context");
        ogo.e(bArr, "blob");
        fgv fgvVar = (fgv) mnz.parseFrom(fgv.a, bArr);
        ogo.d(fgvVar, "parseFrom(...)");
        if ((fgvVar.b & 32) != 0) {
            fgu fguVar = fgvVar.h;
            if (fguVar == null) {
                fguVar = fgu.a;
            }
            ogo.d(fguVar, "getConversationMetadata(...)");
            if (fauVar != null) {
                str = fguVar.c;
                ogo.d(str, "getShortcutId(...)");
                ogo.e(str, "str");
                if (((exb) fauVar.a.f()).B) {
                    Object k = ((bdy) fauVar.c).k(str);
                    ogo.d(k, "intern(...)");
                    str = (String) k;
                }
            }
            str = fguVar.c;
            ogo.d(str, "getShortcutId(...)");
            ewfVar = new ewf(str);
        } else {
            ewfVar = null;
        }
        ewf ewfVar2 = ewfVar;
        fgl fglVar = fgvVar.c;
        if (fglVar == null) {
            fglVar = fgl.a;
        }
        ogo.d(fglVar, "getAppTarget(...)");
        ewi r = fha.r(context, fglVar, fauVar);
        ewv n = fha.n(fgvVar.e);
        int i = fgvVar.f;
        int i2 = fgvVar.g;
        Instant ofEpochMilli = Instant.ofEpochMilli(fgvVar.d);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        return new ewo(r, n, i, i2, ewfVar2, ofEpochMilli);
    }
}
