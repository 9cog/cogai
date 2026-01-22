package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import j$.util.Optional;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hmg  reason: default package */
/* loaded from: classes.dex */
public final class hmg {
    public final Object a;
    public Object b;

    public hmg(byte[] bArr) {
        this.a = new lfn();
        this.b = new ftf();
    }

    public final void a() {
        synchronized (this.a) {
            ((SparseIntArray) this.a).clear();
        }
    }

    public final synchronized String b() {
        if (((Optional) this.b).isEmpty()) {
            this.b = Optional.of(kgj.a((Context) this.a, "photo-ocr"));
        }
        return (String) ((Optional) this.b).get();
    }

    public final synchronized Object c() {
        return this.b;
    }

    public final synchronized Object d(Object obj) {
        if (this.b == null) {
            this.b = obj;
        }
        return this.b;
    }

    public final void e(hel helVar) {
        ((CopyOnWriteArrayList) this.a).add(helVar);
    }

    public final void f(Object obj) {
        Object obj2;
        synchronized (this) {
            obj2 = this.b;
            this.b = obj;
        }
        if (obj2 != null && !obj.equals(obj2)) {
            Iterator it = ((CopyOnWriteArrayList) this.a).iterator();
            while (it.hasNext()) {
                ((hel) it.next()).m(obj, obj2);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.Collection, java.lang.Object] */
    public final void g(PrintWriter printWriter) {
        ArrayList arrayList = new ArrayList((Collection) this.a);
        int size = arrayList.size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            ftg ftgVar = (ftg) arrayList.get(i2);
            printWriter.printf("-------- REQUEST %d ----------\n\n", Integer.valueOf(i));
            printWriter.printf("BITMAP OBTAINED @ %d MS\n", ftgVar.a);
            printWriter.printf("CONTENT GROUPS: %d\nSELECTIONS: %d\nENTITIES: %d\n\n", null, null, ftgVar.b);
            printWriter.printf("----- SYSTEM HEALTH METRICS:\n\n", new Object[0]);
            printWriter.printf("METRICS CLOCKS:\n\n", new Object[0]);
            lgy lgyVar = ftgVar.c;
            if (lgyVar != null) {
                lnq it = lgyVar.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    printWriter.printf("%s took %d MS\n", entry.getKey(), Long.valueOf(((eil) entry.getValue()).a(TimeUnit.MILLISECONDS)));
                }
            }
            lgy lgyVar2 = ftgVar.d;
            i++;
            printWriter.printf("\n\n---------------------------------------------------------------------------\n\n", new Object[0]);
        }
    }

    public final synchronized Object h(pac pacVar) {
        if (this.b == null) {
            this.b = ((hdv) pacVar.a).a();
        }
        return this.b;
    }

    public hmg(Context context) {
        this.b = Optional.empty();
        this.a = context;
    }

    public hmg(Object obj) {
        this.a = new CopyOnWriteArrayList();
        this.b = obj;
    }

    public hmg() {
        this((hiz) hiy.a);
    }

    public hmg(hiz hizVar) {
        this.a = new SparseIntArray();
        grx.n(hizVar);
        this.b = hizVar;
    }
}
