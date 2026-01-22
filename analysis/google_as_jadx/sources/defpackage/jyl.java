package defpackage;

import android.net.Uri;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: jyl  reason: default package */
/* loaded from: classes.dex */
public final class jyl implements jxh {
    /* JADX WARN: Type inference failed for: r0v0, types: [jyx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.jxh
    public final /* bridge */ /* synthetic */ Object a(mby mbyVar) {
        jxg jxgVar;
        OutputStream s = mbyVar.e.s((Uri) mbyVar.f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(s);
        if (!mbyVar.a.isEmpty()) {
            ?? r1 = mbyVar.a;
            Object obj = mbyVar.b;
            int i = jxg.a;
            ArrayList arrayList2 = new ArrayList();
            for (jzb jzbVar : r1) {
                jza a = jzbVar.a((Uri) obj);
                if (a != null) {
                    arrayList2.add(a);
                }
            }
            if (!arrayList2.isEmpty()) {
                jxgVar = new jxg(s, arrayList2);
            } else {
                jxgVar = null;
            }
            if (jxgVar != null) {
                arrayList.add(jxgVar);
            }
        }
        Iterator it = mbyVar.d.iterator();
        if (it.hasNext()) {
            hfc hfcVar = (hfc) it.next();
            OutputStream outputStream = (OutputStream) hgz.v(arrayList);
            if (outputStream != null) {
                outputStream.close();
            }
            throw new jxy("wrapForAppend not supported by compress");
        }
        Collections.reverse(arrayList);
        return (OutputStream) arrayList.get(0);
    }
}
