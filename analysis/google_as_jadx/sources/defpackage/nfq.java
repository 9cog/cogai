package defpackage;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: nfq  reason: default package */
/* loaded from: classes.dex */
public final class nfq {
    public Object a;
    public Object b;

    public nfq(nfs nfsVar) {
        this.a = nfsVar;
    }

    public static String e(String str, boolean z) {
        if (!"VisibleUsingXml".equals(str) && !"Visible".equals(str) && !"Invisible".equals(str)) {
            throw new IllegalStateException("Illegal visibility state: ".concat(String.valueOf(str)));
        }
        if (z) {
            if ("Invisible".equals(str)) {
                return "Invisible_to_Visible";
            }
            return str;
        } else if ("VisibleUsingXml".equals(str)) {
            return "VisibleUsingXml_to_Invisible";
        } else {
            if ("Visible".equals(str)) {
                return "Visible_to_Invisible";
            }
            return str;
        }
    }

    public static final String h(boolean z, boolean z2) {
        if (z) {
            if (true != z2) {
                return "Visible";
            }
            return "VisibleUsingXml";
        }
        return "Invisible";
    }

    public final nfs a() {
        if (this.b != null) {
            Object obj = this.a;
            nfs nfsVar = nfs.a;
            for (Map.Entry entry : ((nfs) obj).b.entrySet()) {
                if (!((IdentityHashMap) this.b).containsKey(entry.getKey())) {
                    ((IdentityHashMap) this.b).put((nfr) entry.getKey(), entry.getValue());
                }
            }
            this.a = new nfs((IdentityHashMap) this.b);
            this.b = null;
        }
        return (nfs) this.a;
    }

    public final void b(nfr nfrVar, Object obj) {
        if (this.b == null) {
            this.b = new IdentityHashMap(1);
        }
        ((IdentityHashMap) this.b).put(nfrVar, obj);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List, java.lang.Object] */
    public final IllegalArgumentException c(boolean z) {
        StringBuilder sb = new StringBuilder("expected one element but was: <");
        sb.append(this.a);
        for (Object obj : this.b) {
            sb.append(", ");
            sb.append(obj);
        }
        if (z) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List, java.lang.Object] */
    public final void d(Object obj) {
        hgz.at(obj);
        if (this.a == null) {
            this.a = obj;
        } else if (this.b.isEmpty()) {
            ArrayList arrayList = new ArrayList(4);
            this.b = arrayList;
            arrayList.add(obj);
        } else if (this.b.size() < 4) {
            this.b.add(obj);
        } else {
            throw c(true);
        }
    }

    public final void f(boolean z, boolean z2) {
        Object obj;
        if (((String) this.a).equals("Unknown")) {
            obj = h(z, z2);
        } else {
            obj = this.a;
        }
        this.a = obj;
    }

    public final void g(boolean z, boolean z2) {
        Object obj;
        if (((String) this.b).equals("Unknown")) {
            obj = h(z, z2);
        } else {
            obj = this.b;
        }
        this.b = obj;
    }

    public final void i(List list) {
        OutputStream outputStream = (OutputStream) hgz.v(list);
        if (outputStream instanceof jya) {
            this.b = (jya) outputStream;
            this.a = (OutputStream) list.get(0);
        }
    }

    public final void j() {
        if (this.b != null) {
            ((OutputStream) this.a).flush();
            ((jya) this.b).a.getFD().sync();
            return;
        }
        throw new jxy("Cannot sync underlying stream");
    }

    public final void k(ivr ivrVar, kzk kzkVar) {
        if (this.b == null) {
            int i = lgq.d;
            this.b = new lgl();
        }
        ((lgl) this.b).h(new icq(ivrVar, kzkVar));
    }

    public nfq(byte[] bArr) {
        this.a = "Unknown";
        this.b = "Unknown";
    }

    public nfq(byte[] bArr, byte[] bArr2) {
    }

    public nfq() {
        this.a = null;
        this.b = Collections.emptyList();
    }
}
