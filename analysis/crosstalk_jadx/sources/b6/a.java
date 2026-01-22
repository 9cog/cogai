package b6;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import b3.r;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final c6.a f5705a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f5706b;

    /* renamed from: c  reason: collision with root package name */
    private final Point[] f5707c;

    /* renamed from: b6.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0077a {

        /* renamed from: a  reason: collision with root package name */
        private final int f5708a;

        /* renamed from: b  reason: collision with root package name */
        private final String[] f5709b;

        public C0077a(int i10, String[] strArr) {
            this.f5708a = i10;
            this.f5709b = strArr;
        }

        public String[] a() {
            return this.f5709b;
        }

        public int b() {
            return this.f5708a;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f5710a;

        /* renamed from: b  reason: collision with root package name */
        private final int f5711b;

        /* renamed from: c  reason: collision with root package name */
        private final int f5712c;

        /* renamed from: d  reason: collision with root package name */
        private final int f5713d;

        /* renamed from: e  reason: collision with root package name */
        private final int f5714e;

        /* renamed from: f  reason: collision with root package name */
        private final int f5715f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f5716g;

        /* renamed from: h  reason: collision with root package name */
        private final String f5717h;

        public b(int i10, int i11, int i12, int i13, int i14, int i15, boolean z9, String str) {
            this.f5710a = i10;
            this.f5711b = i11;
            this.f5712c = i12;
            this.f5713d = i13;
            this.f5714e = i14;
            this.f5715f = i15;
            this.f5716g = z9;
            this.f5717h = str;
        }

        public String a() {
            return this.f5717h;
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final String f5718a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5719b;

        /* renamed from: c  reason: collision with root package name */
        private final String f5720c;

        /* renamed from: d  reason: collision with root package name */
        private final String f5721d;

        /* renamed from: e  reason: collision with root package name */
        private final String f5722e;

        /* renamed from: f  reason: collision with root package name */
        private final b f5723f;

        /* renamed from: g  reason: collision with root package name */
        private final b f5724g;

        public c(String str, String str2, String str3, String str4, String str5, b bVar, b bVar2) {
            this.f5718a = str;
            this.f5719b = str2;
            this.f5720c = str3;
            this.f5721d = str4;
            this.f5722e = str5;
            this.f5723f = bVar;
            this.f5724g = bVar2;
        }

        public String a() {
            return this.f5719b;
        }

        public b b() {
            return this.f5724g;
        }

        public String c() {
            return this.f5720c;
        }

        public String d() {
            return this.f5721d;
        }

        public b e() {
            return this.f5723f;
        }

        public String f() {
            return this.f5722e;
        }

        public String g() {
            return this.f5718a;
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final h f5725a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5726b;

        /* renamed from: c  reason: collision with root package name */
        private final String f5727c;

        /* renamed from: d  reason: collision with root package name */
        private final List f5728d;

        /* renamed from: e  reason: collision with root package name */
        private final List f5729e;

        /* renamed from: f  reason: collision with root package name */
        private final List f5730f;

        /* renamed from: g  reason: collision with root package name */
        private final List f5731g;

        public d(h hVar, String str, String str2, List<i> list, List<f> list2, List<String> list3, List<C0077a> list4) {
            this.f5725a = hVar;
            this.f5726b = str;
            this.f5727c = str2;
            this.f5728d = list;
            this.f5729e = list2;
            this.f5730f = list3;
            this.f5731g = list4;
        }

        public List<C0077a> a() {
            return this.f5731g;
        }

        public List<f> b() {
            return this.f5729e;
        }

        public h c() {
            return this.f5725a;
        }

        public String d() {
            return this.f5726b;
        }

        public List<i> e() {
            return this.f5728d;
        }

        public String f() {
            return this.f5727c;
        }

        public List<String> g() {
            return this.f5730f;
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final String f5732a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5733b;

        /* renamed from: c  reason: collision with root package name */
        private final String f5734c;

        /* renamed from: d  reason: collision with root package name */
        private final String f5735d;

        /* renamed from: e  reason: collision with root package name */
        private final String f5736e;

        /* renamed from: f  reason: collision with root package name */
        private final String f5737f;

        /* renamed from: g  reason: collision with root package name */
        private final String f5738g;

        /* renamed from: h  reason: collision with root package name */
        private final String f5739h;

        /* renamed from: i  reason: collision with root package name */
        private final String f5740i;

        /* renamed from: j  reason: collision with root package name */
        private final String f5741j;

        /* renamed from: k  reason: collision with root package name */
        private final String f5742k;

        /* renamed from: l  reason: collision with root package name */
        private final String f5743l;

        /* renamed from: m  reason: collision with root package name */
        private final String f5744m;

        /* renamed from: n  reason: collision with root package name */
        private final String f5745n;

        public e(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
            this.f5732a = str;
            this.f5733b = str2;
            this.f5734c = str3;
            this.f5735d = str4;
            this.f5736e = str5;
            this.f5737f = str6;
            this.f5738g = str7;
            this.f5739h = str8;
            this.f5740i = str9;
            this.f5741j = str10;
            this.f5742k = str11;
            this.f5743l = str12;
            this.f5744m = str13;
            this.f5745n = str14;
        }

        public String a() {
            return this.f5738g;
        }

        public String b() {
            return this.f5739h;
        }

        public String c() {
            return this.f5737f;
        }

        public String d() {
            return this.f5740i;
        }

        public String e() {
            return this.f5744m;
        }

        public String f() {
            return this.f5732a;
        }

        public String g() {
            return this.f5743l;
        }

        public String h() {
            return this.f5733b;
        }

        public String i() {
            return this.f5736e;
        }

        public String j() {
            return this.f5742k;
        }

        public String k() {
            return this.f5745n;
        }

        public String l() {
            return this.f5735d;
        }

        public String m() {
            return this.f5741j;
        }

        public String n() {
            return this.f5734c;
        }
    }

    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private final int f5746a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5747b;

        /* renamed from: c  reason: collision with root package name */
        private final String f5748c;

        /* renamed from: d  reason: collision with root package name */
        private final String f5749d;

        public f(int i10, String str, String str2, String str3) {
            this.f5746a = i10;
            this.f5747b = str;
            this.f5748c = str2;
            this.f5749d = str3;
        }

        public String a() {
            return this.f5747b;
        }

        public String b() {
            return this.f5749d;
        }

        public String c() {
            return this.f5748c;
        }

        public int d() {
            return this.f5746a;
        }
    }

    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        private final double f5750a;

        /* renamed from: b  reason: collision with root package name */
        private final double f5751b;

        public g(double d10, double d11) {
            this.f5750a = d10;
            this.f5751b = d11;
        }

        public double a() {
            return this.f5750a;
        }

        public double b() {
            return this.f5751b;
        }
    }

    /* loaded from: classes.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        private final String f5752a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5753b;

        /* renamed from: c  reason: collision with root package name */
        private final String f5754c;

        /* renamed from: d  reason: collision with root package name */
        private final String f5755d;

        /* renamed from: e  reason: collision with root package name */
        private final String f5756e;

        /* renamed from: f  reason: collision with root package name */
        private final String f5757f;

        /* renamed from: g  reason: collision with root package name */
        private final String f5758g;

        public h(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.f5752a = str;
            this.f5753b = str2;
            this.f5754c = str3;
            this.f5755d = str4;
            this.f5756e = str5;
            this.f5757f = str6;
            this.f5758g = str7;
        }

        public String a() {
            return this.f5755d;
        }

        public String b() {
            return this.f5752a;
        }

        public String c() {
            return this.f5757f;
        }

        public String d() {
            return this.f5756e;
        }

        public String e() {
            return this.f5754c;
        }

        public String f() {
            return this.f5753b;
        }

        public String g() {
            return this.f5758g;
        }
    }

    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        private final String f5759a;

        /* renamed from: b  reason: collision with root package name */
        private final int f5760b;

        public i(String str, int i10) {
            this.f5759a = str;
            this.f5760b = i10;
        }

        public String a() {
            return this.f5759a;
        }

        public int b() {
            return this.f5760b;
        }
    }

    /* loaded from: classes.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        private final String f5761a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5762b;

        public j(String str, String str2) {
            this.f5761a = str;
            this.f5762b = str2;
        }

        public String a() {
            return this.f5761a;
        }

        public String b() {
            return this.f5762b;
        }
    }

    /* loaded from: classes.dex */
    public static class k {

        /* renamed from: a  reason: collision with root package name */
        private final String f5763a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5764b;

        public k(String str, String str2) {
            this.f5763a = str;
            this.f5764b = str2;
        }

        public String a() {
            return this.f5763a;
        }

        public String b() {
            return this.f5764b;
        }
    }

    /* loaded from: classes.dex */
    public static class l {

        /* renamed from: a  reason: collision with root package name */
        private final String f5765a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5766b;

        /* renamed from: c  reason: collision with root package name */
        private final int f5767c;

        public l(String str, String str2, int i10) {
            this.f5765a = str;
            this.f5766b = str2;
            this.f5767c = i10;
        }

        public int a() {
            return this.f5767c;
        }

        public String b() {
            return this.f5766b;
        }

        public String c() {
            return this.f5765a;
        }
    }

    public a(c6.a aVar, Matrix matrix) {
        this.f5705a = (c6.a) r.k(aVar);
        Rect c10 = aVar.c();
        if (c10 != null && matrix != null) {
            f6.b.c(c10, matrix);
        }
        this.f5706b = c10;
        Point[] k10 = aVar.k();
        if (k10 != null && matrix != null) {
            f6.b.b(k10, matrix);
        }
        this.f5707c = k10;
    }

    public Rect a() {
        return this.f5706b;
    }

    public c b() {
        return this.f5705a.e();
    }

    public d c() {
        return this.f5705a.h();
    }

    public Point[] d() {
        return this.f5707c;
    }

    public String e() {
        return this.f5705a.i();
    }

    public e f() {
        return this.f5705a.b();
    }

    public f g() {
        return this.f5705a.l();
    }

    public int h() {
        int format = this.f5705a.getFormat();
        if (format > 4096 || format == 0) {
            return -1;
        }
        return format;
    }

    public g i() {
        return this.f5705a.m();
    }

    public i j() {
        return this.f5705a.a();
    }

    public byte[] k() {
        byte[] j10 = this.f5705a.j();
        if (j10 != null) {
            return Arrays.copyOf(j10, j10.length);
        }
        return null;
    }

    public String l() {
        return this.f5705a.d();
    }

    public j m() {
        return this.f5705a.g();
    }

    public k n() {
        return this.f5705a.getUrl();
    }

    public int o() {
        return this.f5705a.f();
    }

    public l p() {
        return this.f5705a.n();
    }
}
