package defpackage;

import j$.util.DesugarCollections;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
/* compiled from: PG */
/* renamed from: oyc  reason: default package */
/* loaded from: classes.dex */
public final class oyc implements URLStreamHandlerFactory, Cloneable {
    static final Set a = new LinkedHashSet(Arrays.asList("OPTIONS", "GET", "HEAD", "POST", "PUT", "DELETE", "TRACE", "PATCH"));
    static final TimeZone b = DesugarTimeZone.getTimeZone("GMT");
    static final ThreadLocal c = new oxr();
    static final Comparator d = new Comparator() { // from class: oxq
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            String str = (String) obj;
            String str2 = (String) obj2;
            int i = oyc.e;
            if (str == str2) {
                return 0;
            }
            if (str == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return str.compareToIgnoreCase(str2);
        }
    };
    public static final /* synthetic */ int e = 0;
    private final otm f;

    public oyc(otm otmVar) {
        this.f = otmVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IOException a(Throwable th) {
        if (!(th instanceof IOException)) {
            if (!(th instanceof Error)) {
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                throw new AssertionError();
            }
            throw ((Error) th);
        }
        throw ((IOException) th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(ots otsVar) {
        String str;
        otn otnVar = otsVar.b;
        otn otnVar2 = otn.a;
        StringBuilder sb = new StringBuilder();
        if (otnVar == otnVar2) {
            str = "HTTP/1.0";
        } else {
            str = "HTTP/1.1";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(otsVar.d);
        sb.append(" ");
        sb.append(otsVar.c);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map e(oth othVar, String str) {
        TreeMap treeMap = new TreeMap(d);
        int a2 = othVar.a();
        for (int i = 0; i < a2; i++) {
            String c2 = othVar.c(i);
            String d2 = othVar.d(i);
            ArrayList arrayList = new ArrayList();
            List list = (List) treeMap.get(c2);
            if (list != null) {
                arrayList.addAll(list);
            }
            arrayList.add(d2);
            treeMap.put(c2, DesugarCollections.unmodifiableList(arrayList));
        }
        if (str != null) {
            treeMap.put(null, DesugarCollections.unmodifiableList(Collections.singletonList(str)));
        }
        return DesugarCollections.unmodifiableMap(treeMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f(String str) {
        if (!str.equals("GET") && !str.equals("HEAD")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String g() {
        try {
            String property = System.getProperty("http.agent");
            if (property != null) {
                return property;
            }
            return null;
        } catch (AccessControlException unused) {
            return null;
        }
    }

    public final HttpURLConnection c(URL url) {
        return d(url, this.f.k);
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        return new oyc(this.f);
    }

    @Override // java.net.URLStreamHandlerFactory
    public final URLStreamHandler createURLStreamHandler(String str) {
        if (!str.equals("http") && !str.equals("https")) {
            return null;
        }
        return new oxs(this, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final HttpURLConnection d(URL url, Proxy proxy) {
        String protocol = url.getProtocol();
        otl otlVar = new otl(this.f);
        if (!ogo.i(proxy, otlVar.i)) {
            otlVar.x = null;
        }
        otlVar.i = proxy;
        otm otmVar = new otm(otlVar);
        if (protocol.equals("http")) {
            return new oxw(url, otmVar);
        }
        if (protocol.equals("https")) {
            return new oxu(url, otmVar);
        }
        throw new IllegalArgumentException("Unexpected protocol: ".concat(String.valueOf(protocol)));
    }
}
