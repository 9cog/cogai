package n6;

import android.graphics.Point;
import b6.a;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLCredentialContract;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class c0 {
    private static final Map<String, Double> a(Point point) {
        Map<String, Double> f10;
        f10 = p7.e0.f(o7.o.a("x", Double.valueOf(point.x)), o7.o.a("y", Double.valueOf(point.y)));
        return f10;
    }

    private static final Map<String, Object> b(a.C0077a c0077a) {
        Map<String, Object> f10;
        o7.j[] jVarArr = new o7.j[2];
        String[] a10 = c0077a.a();
        kotlin.jvm.internal.k.d(a10, "getAddressLines(...)");
        ArrayList arrayList = new ArrayList(a10.length);
        for (String str : a10) {
            arrayList.add(str.toString());
        }
        jVarArr[0] = o7.o.a("addressLines", arrayList);
        jVarArr[1] = o7.o.a("type", Integer.valueOf(c0077a.b()));
        f10 = p7.e0.f(jVarArr);
        return f10;
    }

    private static final Map<String, Object> c(a.c cVar) {
        Map<String, Object> f10;
        o7.j[] jVarArr = new o7.j[7];
        jVarArr[0] = o7.o.a("description", cVar.a());
        a.b b10 = cVar.b();
        jVarArr[1] = o7.o.a("end", b10 != null ? b10.a() : null);
        jVarArr[2] = o7.o.a("location", cVar.c());
        jVarArr[3] = o7.o.a("organizer", cVar.d());
        a.b e10 = cVar.e();
        jVarArr[4] = o7.o.a("start", e10 != null ? e10.a() : null);
        jVarArr[5] = o7.o.a("status", cVar.f());
        jVarArr[6] = o7.o.a("summary", cVar.g());
        f10 = p7.e0.f(jVarArr);
        return f10;
    }

    private static final Map<String, Object> d(a.d dVar) {
        int i10;
        int i11;
        int i12;
        Map<String, Object> f10;
        o7.j[] jVarArr = new o7.j[7];
        List<a.C0077a> a10 = dVar.a();
        kotlin.jvm.internal.k.d(a10, "getAddresses(...)");
        i10 = p7.o.i(a10, 10);
        ArrayList arrayList = new ArrayList(i10);
        for (a.C0077a c0077a : a10) {
            kotlin.jvm.internal.k.b(c0077a);
            arrayList.add(b(c0077a));
        }
        jVarArr[0] = o7.o.a("addresses", arrayList);
        List<a.f> b10 = dVar.b();
        kotlin.jvm.internal.k.d(b10, "getEmails(...)");
        i11 = p7.o.i(b10, 10);
        ArrayList arrayList2 = new ArrayList(i11);
        for (a.f fVar : b10) {
            kotlin.jvm.internal.k.b(fVar);
            arrayList2.add(f(fVar));
        }
        jVarArr[1] = o7.o.a("emails", arrayList2);
        a.h c10 = dVar.c();
        jVarArr[2] = o7.o.a("name", c10 != null ? h(c10) : null);
        jVarArr[3] = o7.o.a("organization", dVar.d());
        List<a.i> e10 = dVar.e();
        kotlin.jvm.internal.k.d(e10, "getPhones(...)");
        i12 = p7.o.i(e10, 10);
        ArrayList arrayList3 = new ArrayList(i12);
        for (a.i iVar : e10) {
            kotlin.jvm.internal.k.b(iVar);
            arrayList3.add(i(iVar));
        }
        jVarArr[4] = o7.o.a("phones", arrayList3);
        jVarArr[5] = o7.o.a("title", dVar.f());
        jVarArr[6] = o7.o.a("urls", dVar.g());
        f10 = p7.e0.f(jVarArr);
        return f10;
    }

    private static final Map<String, Object> e(a.e eVar) {
        Map<String, Object> f10;
        f10 = p7.e0.f(o7.o.a("addressCity", eVar.a()), o7.o.a("addressState", eVar.b()), o7.o.a("addressStreet", eVar.c()), o7.o.a("addressZip", eVar.d()), o7.o.a("birthDate", eVar.e()), o7.o.a("documentType", eVar.f()), o7.o.a("expiryDate", eVar.g()), o7.o.a("firstName", eVar.h()), o7.o.a("gender", eVar.i()), o7.o.a("issueDate", eVar.j()), o7.o.a("issuingCountry", eVar.k()), o7.o.a("lastName", eVar.l()), o7.o.a("licenseNumber", eVar.m()), o7.o.a("middleName", eVar.n()));
        return f10;
    }

    private static final Map<String, Object> f(a.f fVar) {
        Map<String, Object> f10;
        f10 = p7.e0.f(o7.o.a("address", fVar.a()), o7.o.a("body", fVar.b()), o7.o.a("subject", fVar.c()), o7.o.a("type", Integer.valueOf(fVar.d())));
        return f10;
    }

    private static final Map<String, Object> g(a.g gVar) {
        Map<String, Object> f10;
        f10 = p7.e0.f(o7.o.a("latitude", Double.valueOf(gVar.a())), o7.o.a("longitude", Double.valueOf(gVar.b())));
        return f10;
    }

    private static final Map<String, Object> h(a.h hVar) {
        Map<String, Object> f10;
        f10 = p7.e0.f(o7.o.a("first", hVar.a()), o7.o.a("formattedName", hVar.b()), o7.o.a("last", hVar.c()), o7.o.a("middle", hVar.d()), o7.o.a("prefix", hVar.e()), o7.o.a("pronunciation", hVar.f()), o7.o.a("suffix", hVar.g()));
        return f10;
    }

    private static final Map<String, Object> i(a.i iVar) {
        Map<String, Object> f10;
        f10 = p7.e0.f(o7.o.a("number", iVar.a()), o7.o.a("type", Integer.valueOf(iVar.b())));
        return f10;
    }

    private static final Map<String, Object> j(a.j jVar) {
        Map<String, Object> f10;
        f10 = p7.e0.f(o7.o.a("message", jVar.a()), o7.o.a("phoneNumber", jVar.b()));
        return f10;
    }

    private static final Map<String, Object> k(a.k kVar) {
        Map<String, Object> f10;
        f10 = p7.e0.f(o7.o.a("title", kVar.a()), o7.o.a("url", kVar.b()));
        return f10;
    }

    private static final Map<String, Object> l(a.l lVar) {
        Map<String, Object> f10;
        f10 = p7.e0.f(o7.o.a("encryptionType", Integer.valueOf(lVar.a())), o7.o.a(URLCredentialContract.FeedEntry.COLUMN_NAME_PASSWORD, lVar.b()), o7.o.a("ssid", lVar.c()));
        return f10;
    }

    public static final Map<String, Object> m(b6.a aVar) {
        ArrayList arrayList;
        Map<String, Object> f10;
        kotlin.jvm.internal.k.e(aVar, "<this>");
        o7.j[] jVarArr = new o7.j[15];
        Point[] d10 = aVar.d();
        if (d10 != null) {
            arrayList = new ArrayList(d10.length);
            for (Point point : d10) {
                kotlin.jvm.internal.k.b(point);
                arrayList.add(a(point));
            }
        } else {
            arrayList = null;
        }
        jVarArr[0] = o7.o.a("corners", arrayList);
        jVarArr[1] = o7.o.a("format", Integer.valueOf(aVar.h()));
        jVarArr[2] = o7.o.a("rawBytes", aVar.k());
        jVarArr[3] = o7.o.a("rawValue", aVar.l());
        jVarArr[4] = o7.o.a("type", Integer.valueOf(aVar.o()));
        a.c b10 = aVar.b();
        jVarArr[5] = o7.o.a("calendarEvent", b10 != null ? c(b10) : null);
        a.d c10 = aVar.c();
        jVarArr[6] = o7.o.a("contactInfo", c10 != null ? d(c10) : null);
        a.e f11 = aVar.f();
        jVarArr[7] = o7.o.a("driverLicense", f11 != null ? e(f11) : null);
        a.f g10 = aVar.g();
        jVarArr[8] = o7.o.a("email", g10 != null ? f(g10) : null);
        a.g i10 = aVar.i();
        jVarArr[9] = o7.o.a("geoPoint", i10 != null ? g(i10) : null);
        a.i j10 = aVar.j();
        jVarArr[10] = o7.o.a("phone", j10 != null ? i(j10) : null);
        a.j m10 = aVar.m();
        jVarArr[11] = o7.o.a("sms", m10 != null ? j(m10) : null);
        a.k n10 = aVar.n();
        jVarArr[12] = o7.o.a("url", n10 != null ? k(n10) : null);
        a.l p10 = aVar.p();
        jVarArr[13] = o7.o.a("wifi", p10 != null ? l(p10) : null);
        jVarArr[14] = o7.o.a("displayValue", aVar.e());
        f10 = p7.e0.f(jVarArr);
        return f10;
    }
}
