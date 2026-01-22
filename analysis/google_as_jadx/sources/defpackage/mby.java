package defpackage;

import android.net.Uri;
import j$.time.Duration;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.zip.DeflaterOutputStream;
/* compiled from: PG */
/* renamed from: mby  reason: default package */
/* loaded from: classes.dex */
public final class mby {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mby(nkv nkvVar, String str, Map map, obt obtVar, mpe mpeVar, kzi kziVar) {
        this.a = nkvVar;
        this.b = str;
        this.c = map;
        this.d = obtVar;
        this.f = mpeVar;
        this.e = kziVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List, java.lang.Object] */
    public final List a(OutputStream outputStream) {
        jxg jxgVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(outputStream);
        if (!this.a.isEmpty()) {
            ?? r1 = this.a;
            Object obj = this.b;
            int i = jxg.a;
            ArrayList arrayList2 = new ArrayList();
            for (jzb jzbVar : r1) {
                jza b = jzbVar.b((Uri) obj);
                if (b != null) {
                    arrayList2.add(b);
                }
            }
            if (!arrayList2.isEmpty()) {
                jxgVar = new jxg(outputStream, arrayList2);
            } else {
                jxgVar = null;
            }
            if (jxgVar != null) {
                arrayList.add(jxgVar);
            }
        }
        for (hfc hfcVar : this.d) {
            arrayList.add(new DeflaterOutputStream((OutputStream) hgz.v(arrayList)));
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    public final boolean b() {
        if (!this.d.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Set, java.lang.Object] */
    public final void c(jah jahVar) {
        ogo.e(jahVar, "trigger");
        ogo.e(jahVar, "<this>");
        this.e.add(new jbe("deletionTrigger", obr.D(new ocb("trigger", new jbf(jahVar.name())), new ocb("field", new jbf("packageName")))));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Set, java.lang.Object] */
    public final void d(String str, oft oftVar) {
        jbk jbkVar = new jbk(jbk.b.v(str, (izd) this.f), obr.N(str));
        oftVar.a(jbkVar);
        this.a.add(jbkVar.a());
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Set, java.lang.Object] */
    public final void e(jbc jbcVar) {
        ogo.e(jbcVar, "medium");
        this.d.add(new jba(jbcVar));
    }

    public mby(nlg nlgVar) {
        this.c = nlgVar.c;
        this.e = nlgVar.e;
        this.d = nlgVar.a;
        this.a = nlgVar.d;
        this.b = nlgVar.f;
        this.f = nlgVar.b;
    }

    public mby(izd izdVar, String str, Duration duration) {
        ogo.e(izdVar, "dataTypeDescriptor");
        ogo.e(duration, "maxAge");
        this.f = izdVar;
        this.c = str;
        this.b = duration;
        this.d = new LinkedHashSet();
        this.a = new LinkedHashSet();
        this.e = new LinkedHashSet();
    }
}
