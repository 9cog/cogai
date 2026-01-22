package defpackage;

import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: oab  reason: default package */
/* loaded from: classes.dex */
final class oab {
    public static final oym a;
    public static final nzy[] b;
    public static final Map c;

    static {
        oym oymVar = oym.a;
        a = obr.bt(":");
        int i = 0;
        b = new nzy[]{new nzy(nzy.e, ""), new nzy(nzy.b, "GET"), new nzy(nzy.b, "POST"), new nzy(nzy.c, "/"), new nzy(nzy.c, "/index.html"), new nzy(nzy.d, "http"), new nzy(nzy.d, "https"), new nzy(nzy.a, "200"), new nzy(nzy.a, "204"), new nzy(nzy.a, "206"), new nzy(nzy.a, "304"), new nzy(nzy.a, "400"), new nzy(nzy.a, "404"), new nzy(nzy.a, "500"), new nzy("accept-charset", ""), new nzy("accept-encoding", "gzip, deflate"), new nzy("accept-language", ""), new nzy("accept-ranges", ""), new nzy("accept", ""), new nzy("access-control-allow-origin", ""), new nzy("age", ""), new nzy("allow", ""), new nzy("authorization", ""), new nzy("cache-control", ""), new nzy("content-disposition", ""), new nzy("content-encoding", ""), new nzy("content-language", ""), new nzy("content-length", ""), new nzy("content-location", ""), new nzy("content-range", ""), new nzy("content-type", ""), new nzy("cookie", ""), new nzy("date", ""), new nzy("etag", ""), new nzy("expect", ""), new nzy("expires", ""), new nzy("from", ""), new nzy("host", ""), new nzy("if-match", ""), new nzy("if-modified-since", ""), new nzy("if-none-match", ""), new nzy("if-range", ""), new nzy("if-unmodified-since", ""), new nzy("last-modified", ""), new nzy("link", ""), new nzy("location", ""), new nzy("max-forwards", ""), new nzy("proxy-authenticate", ""), new nzy("proxy-authorization", ""), new nzy("range", ""), new nzy("referer", ""), new nzy("refresh", ""), new nzy("retry-after", ""), new nzy("server", ""), new nzy("set-cookie", ""), new nzy("strict-transport-security", ""), new nzy("transfer-encoding", ""), new nzy("user-agent", ""), new nzy("vary", ""), new nzy("via", ""), new nzy("www-authenticate", "")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        while (true) {
            nzy[] nzyVarArr = b;
            int length = nzyVarArr.length;
            if (i < 61) {
                if (!linkedHashMap.containsKey(nzyVarArr[i].f)) {
                    linkedHashMap.put(nzyVarArr[i].f, Integer.valueOf(i));
                }
                i++;
            } else {
                c = DesugarCollections.unmodifiableMap(linkedHashMap);
                return;
            }
        }
    }

    public static void a(oym oymVar) {
        int b2 = oymVar.b();
        for (int i = 0; i < b2; i++) {
            byte a2 = oymVar.a(i);
            if (a2 >= 65 && a2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(oymVar.e()));
            }
        }
    }
}
