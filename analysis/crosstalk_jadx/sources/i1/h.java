package i1;

import f1.k;
import h1.f;
import h1.h;
import i1.d;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o7.i;
import o7.r;
import p7.v;
/* loaded from: classes.dex */
public final class h implements k<d> {

    /* renamed from: a  reason: collision with root package name */
    public static final h f9680a = new h();

    /* renamed from: b  reason: collision with root package name */
    private static final String f9681b = "preferences_pb";

    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9682a;

        static {
            int[] iArr = new int[h.b.values().length];
            iArr[h.b.BOOLEAN.ordinal()] = 1;
            iArr[h.b.FLOAT.ordinal()] = 2;
            iArr[h.b.DOUBLE.ordinal()] = 3;
            iArr[h.b.INTEGER.ordinal()] = 4;
            iArr[h.b.LONG.ordinal()] = 5;
            iArr[h.b.STRING.ordinal()] = 6;
            iArr[h.b.STRING_SET.ordinal()] = 7;
            iArr[h.b.VALUE_NOT_SET.ordinal()] = 8;
            f9682a = iArr;
        }
    }

    private h() {
    }

    private final void d(String str, h1.h hVar, i1.a aVar) {
        Object a10;
        Object valueOf;
        h.b a02 = hVar.a0();
        switch (a02 == null ? -1 : a.f9682a[a02.ordinal()]) {
            case androidx.swiperefreshlayout.widget.c.DEFAULT_SLINGSHOT_DISTANCE /* -1 */:
                throw new f1.a("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new i();
            case 1:
                a10 = f.a(str);
                valueOf = Boolean.valueOf(hVar.S());
                break;
            case 2:
                a10 = f.c(str);
                valueOf = Float.valueOf(hVar.V());
                break;
            case 3:
                a10 = f.b(str);
                valueOf = Double.valueOf(hVar.U());
                break;
            case 4:
                a10 = f.d(str);
                valueOf = Integer.valueOf(hVar.W());
                break;
            case 5:
                a10 = f.e(str);
                valueOf = Long.valueOf(hVar.X());
                break;
            case 6:
                a10 = f.f(str);
                valueOf = hVar.Y();
                kotlin.jvm.internal.k.d(valueOf, "value.string");
                break;
            case 7:
                a10 = f.g(str);
                List<String> P = hVar.Z().P();
                kotlin.jvm.internal.k.d(P, "value.stringSet.stringsList");
                valueOf = v.J(P);
                break;
            case 8:
                throw new f1.a("Value not set.", null, 2, null);
        }
        aVar.j(a10, valueOf);
    }

    private final h1.h g(Object obj) {
        h1.h build;
        String str;
        if (obj instanceof Boolean) {
            build = h1.h.b0().B(((Boolean) obj).booleanValue()).build();
            str = "newBuilder().setBoolean(value).build()";
        } else if (obj instanceof Float) {
            build = h1.h.b0().D(((Number) obj).floatValue()).build();
            str = "newBuilder().setFloat(value).build()";
        } else if (obj instanceof Double) {
            build = h1.h.b0().C(((Number) obj).doubleValue()).build();
            str = "newBuilder().setDouble(value).build()";
        } else if (obj instanceof Integer) {
            build = h1.h.b0().E(((Number) obj).intValue()).build();
            str = "newBuilder().setInteger(value).build()";
        } else if (obj instanceof Long) {
            build = h1.h.b0().F(((Number) obj).longValue()).build();
            str = "newBuilder().setLong(value).build()";
        } else if (obj instanceof String) {
            build = h1.h.b0().G((String) obj).build();
            str = "newBuilder().setString(value).build()";
        } else if (!(obj instanceof Set)) {
            throw new IllegalStateException(kotlin.jvm.internal.k.j("PreferencesSerializer does not support type: ", obj.getClass().getName()));
        } else {
            build = h1.h.b0().H(h1.g.Q().B((Set) obj)).build();
            str = "newBuilder().setStringSet(\n                    StringSet.newBuilder().addAllStrings(value as Set<String>)\n                ).build()";
        }
        kotlin.jvm.internal.k.d(build, str);
        return build;
    }

    @Override // f1.k
    public Object c(InputStream inputStream, q7.d<? super d> dVar) {
        h1.f a10 = h1.d.f9564a.a(inputStream);
        i1.a b10 = e.b(new d.b[0]);
        Map<String, h1.h> N = a10.N();
        kotlin.jvm.internal.k.d(N, "preferencesProto.preferencesMap");
        for (Map.Entry<String, h1.h> entry : N.entrySet()) {
            String name = entry.getKey();
            h1.h value = entry.getValue();
            h hVar = f9680a;
            kotlin.jvm.internal.k.d(name, "name");
            kotlin.jvm.internal.k.d(value, "value");
            hVar.d(name, value, b10);
        }
        return b10.d();
    }

    @Override // f1.k
    /* renamed from: e */
    public d a() {
        return e.a();
    }

    public final String f() {
        return f9681b;
    }

    @Override // f1.k
    /* renamed from: h */
    public Object b(d dVar, OutputStream outputStream, q7.d<? super r> dVar2) {
        Map<d.a<?>, Object> a10 = dVar.a();
        f.a Q = h1.f.Q();
        for (Map.Entry<d.a<?>, Object> entry : a10.entrySet()) {
            Q.B(entry.getKey().a(), g(entry.getValue()));
        }
        Q.build().q(outputStream);
        return r.f12379a;
    }
}
