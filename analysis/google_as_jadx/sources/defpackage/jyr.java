package defpackage;

import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.zip.InflaterInputStream;
/* compiled from: PG */
/* renamed from: jyr  reason: default package */
/* loaded from: classes.dex */
public final class jyr implements jxh {
    public boolean a = false;

    /* JADX WARN: Type inference failed for: r0v0, types: [jyx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.jxh
    /* renamed from: b */
    public final InputStream a(mby mbyVar) {
        jxf jxfVar;
        InputStream e = mbyVar.e.e((Uri) mbyVar.f);
        if (this.a) {
            e = new BufferedInputStream(e);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(e);
        if (!mbyVar.a.isEmpty()) {
            ?? r1 = mbyVar.a;
            int i = jxf.a;
            ArrayList arrayList2 = new ArrayList();
            for (jzb jzbVar : r1) {
                jzbVar.f();
            }
            if (!arrayList2.isEmpty()) {
                jxfVar = new jxf(e, arrayList2);
            } else {
                jxfVar = null;
            }
            if (jxfVar != null) {
                arrayList.add(jxfVar);
            }
        }
        for (hfc hfcVar : mbyVar.d) {
            arrayList.add(new InflaterInputStream((InputStream) hgz.v(arrayList)));
        }
        Collections.reverse(arrayList);
        return (InputStream) arrayList.get(0);
    }
}
