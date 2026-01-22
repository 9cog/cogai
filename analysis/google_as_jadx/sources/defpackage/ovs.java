package defpackage;

import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ovs  reason: default package */
/* loaded from: classes.dex */
public final class ovs {
    public static final ovp[] a = {new ovp(ovp.f, ""), new ovp(ovp.c, "GET"), new ovp(ovp.c, "POST"), new ovp(ovp.d, "/"), new ovp(ovp.d, "/index.html"), new ovp(ovp.e, "http"), new ovp(ovp.e, "https"), new ovp(ovp.b, "200"), new ovp(ovp.b, "204"), new ovp(ovp.b, "206"), new ovp(ovp.b, "304"), new ovp(ovp.b, "400"), new ovp(ovp.b, "404"), new ovp(ovp.b, "500"), new ovp("accept-charset", ""), new ovp("accept-encoding", "gzip, deflate"), new ovp("accept-language", ""), new ovp("accept-ranges", ""), new ovp("accept", ""), new ovp("access-control-allow-origin", ""), new ovp("age", ""), new ovp("allow", ""), new ovp("authorization", ""), new ovp("cache-control", ""), new ovp("content-disposition", ""), new ovp("content-encoding", ""), new ovp("content-language", ""), new ovp("content-length", ""), new ovp("content-location", ""), new ovp("content-range", ""), new ovp("content-type", ""), new ovp("cookie", ""), new ovp("date", ""), new ovp("etag", ""), new ovp("expect", ""), new ovp("expires", ""), new ovp("from", ""), new ovp("host", ""), new ovp("if-match", ""), new ovp("if-modified-since", ""), new ovp("if-none-match", ""), new ovp("if-range", ""), new ovp("if-unmodified-since", ""), new ovp("last-modified", ""), new ovp("link", ""), new ovp("location", ""), new ovp("max-forwards", ""), new ovp("proxy-authenticate", ""), new ovp("proxy-authorization", ""), new ovp("range", ""), new ovp("referer", ""), new ovp("refresh", ""), new ovp("retry-after", ""), new ovp("server", ""), new ovp("set-cookie", ""), new ovp("strict-transport-security", ""), new ovp("transfer-encoding", ""), new ovp("user-agent", ""), new ovp("vary", ""), new ovp("via", ""), new ovp("www-authenticate", "")};
    public static final Map b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            ovp[] ovpVarArr = a;
            if (!linkedHashMap.containsKey(ovpVarArr[i].g)) {
                linkedHashMap.put(ovpVarArr[i].g, Integer.valueOf(i));
            }
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        ogo.d(unmodifiableMap, "unmodifiableMap(...)");
        b = unmodifiableMap;
    }

    public static final void a(oym oymVar) {
        ogo.e(oymVar, "name");
        int b2 = oymVar.b();
        for (int i = 0; i < b2; i++) {
            byte a2 = oymVar.a(i);
            if (a2 >= 65 && a2 < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(oymVar.e()));
            }
        }
    }
}
