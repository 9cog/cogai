package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.time.Instant;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: ewp  reason: default package */
/* loaded from: classes.dex */
public final class ewp implements ewm {
    @Override // defpackage.ewm
    public final /* bridge */ /* synthetic */ ewl b(Context context, byte[] bArr, fau fauVar) {
        ewi r;
        ewz ewzVar;
        ogo.e(context, "context");
        ogo.e(bArr, "blob");
        fgy fgyVar = (fgy) mnz.parseFrom(fgy.a, bArr);
        ogo.d(fgyVar, "parseFrom(...)");
        fgl fglVar = fgyVar.c;
        if (fglVar == null) {
            fglVar = fgl.a;
        }
        ogo.d(fglVar, "getDestinationAppTarget(...)");
        r = fha.r(context, fglVar, null);
        String str = fgyVar.f;
        moo<String> mooVar = fgyVar.g;
        ogo.d(mooVar, "getContentUriList(...)");
        ArrayList arrayList = new ArrayList(obr.aC(mooVar));
        for (String str2 : mooVar) {
            arrayList.add(Uri.parse(str2));
        }
        lgq j = lgq.j(arrayList);
        ogo.d(j, "copyOf(...)");
        lgq j2 = lgq.j(fgyVar.h);
        ogo.d(j2, "copyOf(...)");
        int i = fgyVar.d;
        ewz[] values = ewz.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                ewzVar = values[i2];
                if (ewzVar.d == i) {
                    break;
                }
                i2++;
            } else {
                ewzVar = null;
                break;
            }
        }
        if (ewzVar == null) {
            ewzVar = ewz.a;
        }
        Instant ofEpochMilli = Instant.ofEpochMilli(fgyVar.e);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        return new ewq(r, str, j, j2, ewzVar, ofEpochMilli);
    }
}
