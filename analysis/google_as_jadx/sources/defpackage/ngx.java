package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ngx  reason: default package */
/* loaded from: classes.dex */
public final class ngx {
    static final kze a = kze.b(',');
    public static final ngx b = new ngx(ngd.a, false, new ngx(new ngd(1), true, new ngx()));
    public final byte[] c;
    private final Map d;

    public ngx() {
        this.d = new LinkedHashMap(0);
        this.c = new byte[0];
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, ngv] */
    public final ngv a(String str) {
        ngw ngwVar = (ngw) this.d.get(str);
        if (ngwVar != null) {
            return ngwVar.b;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, ngv] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, ngv] */
    private ngx(ngv ngvVar, boolean z, ngx ngxVar) {
        String b2 = ngvVar.b();
        hgz.ab(!b2.contains(","), "Comma is currently not allowed in message encoding");
        int size = ngxVar.d.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(ngxVar.d.containsKey(ngvVar.b()) ? size : size + 1);
        for (ngw ngwVar : ngxVar.d.values()) {
            String b3 = ngwVar.b.b();
            if (!b3.equals(b2)) {
                linkedHashMap.put(b3, new ngw((ngv) ngwVar.b, ngwVar.a));
            }
        }
        linkedHashMap.put(b2, new ngw(ngvVar, z));
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        this.d = unmodifiableMap;
        kze kzeVar = a;
        HashSet hashSet = new HashSet(unmodifiableMap.size());
        for (Map.Entry entry : unmodifiableMap.entrySet()) {
            if (((ngw) entry.getValue()).a) {
                hashSet.add((String) entry.getKey());
            }
        }
        this.c = kzeVar.c(DesugarCollections.unmodifiableSet(hashSet)).getBytes(Charset.forName("US-ASCII"));
    }
}
