package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import java.io.Closeable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: ogl */
/* loaded from: classes.dex */
public class ogl {
    private static ogl a;
    public static Thread t;

    public ogl() {
    }

    public static ohn A(Class cls) {
        ogo.e(cls, "<this>");
        int i = ogx.a;
        return new ogj(cls);
    }

    public static void B(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                obr.m(th, th2);
            }
        }
    }

    public static int C(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                return i2 - f(i2, i, i3);
            }
        } else if (i3 < 0) {
            if (i > i2) {
                return i2 + f(i, i2, -i3);
            }
        } else {
            throw new IllegalArgumentException("Step is zero.");
        }
        return i2;
    }

    public static ofc D(Enum[] enumArr) {
        ogo.e(enumArr, "entries");
        return new ofc(enumArr);
    }

    public static void E(oei oeiVar) {
        ogo.e(oeiVar, "frame");
    }

    public static void F(oei oeiVar) {
        ogo.e(oeiVar, "frame");
    }

    public static Object G(ofx ofxVar, Object obj, oei oeiVar) {
        Object oeuVar;
        oeo e = oeiVar.e();
        if (e == oep.a) {
            oeuVar = new oet(oeiVar);
        } else {
            oeuVar = new oeu(oeiVar, e);
        }
        ogy.c(ofxVar, 2);
        return ofxVar.a(obj, oeuVar);
    }

    public static oei H(ofx ofxVar, Object obj, oei oeiVar) {
        if (ofxVar instanceof oev) {
            return ((oev) ofxVar).c(obj, oeiVar);
        }
        oeo e = oeiVar.e();
        if (e == oep.a) {
            return new oer(oeiVar, ofxVar, obj);
        }
        return new oes(oeiVar, e, ofxVar, obj);
    }

    public static oei I(oei oeiVar) {
        oex oexVar;
        ogo.e(oeiVar, "<this>");
        if (oeiVar instanceof oex) {
            oexVar = (oex) oeiVar;
        } else {
            oexVar = null;
        }
        if (oexVar != null && (oeiVar = oexVar.m) == null) {
            oek oekVar = (oek) oexVar.e().get(oek.b);
            if (oekVar != null) {
                oeiVar = oekVar.bE(oexVar);
            } else {
                oeiVar = oexVar;
            }
            oexVar.m = oeiVar;
        }
        return oeiVar;
    }

    public static Object J(oel oelVar, Object obj, ofx ofxVar) {
        ogo.e(ofxVar, "operation");
        return ofxVar.a(obj, oelVar);
    }

    public static oel K(oel oelVar, oem oemVar) {
        ogo.e(oemVar, "key");
        if (ogo.i(oelVar.getKey(), oemVar)) {
            return oelVar;
        }
        return null;
    }

    public static oeo L(oel oelVar, oem oemVar) {
        ogo.e(oemVar, "key");
        if (ogo.i(oelVar.getKey(), oemVar)) {
            return oep.a;
        }
        return oelVar;
    }

    public static oeo M(oel oelVar, oeo oeoVar) {
        ogo.e(oeoVar, "context");
        return N(oelVar, oeoVar);
    }

    public static oeo N(oeo oeoVar, oeo oeoVar2) {
        ogo.e(oeoVar2, "context");
        if (oeoVar2 == oep.a) {
            return oeoVar;
        }
        return (oeo) oeoVar2.fold(oeoVar, oen.a);
    }

    public static synchronized void O() {
        synchronized (ogl.class) {
            if (a == null) {
                a = new ogl(null, null);
            }
        }
    }

    public static void P() {
        nzl.f().c();
    }

    public static void Q() {
        for (ngh nghVar : nzl.f().b()) {
            nghVar.a();
        }
    }

    public static nkf R(ngt ngtVar) {
        a.x(ngtVar, "context must not be null");
        if (!ngtVar.i()) {
            return null;
        }
        Throwable c = ngtVar.c();
        if (c == null) {
            return nkf.c.f("io.grpc.Context was cancelled without error");
        }
        if (c instanceof TimeoutException) {
            return nkf.e.f(c.getMessage()).e(c);
        }
        nkf d = nkf.d(c);
        if (nkc.UNKNOWN.equals(d.n) && d.p == c) {
            return nkf.c.f("Context cancelled").e(c);
        }
        return d.e(c);
    }

    public static nfx S(nfx nfxVar, List list) {
        a.x(nfxVar, "channel");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nfxVar = new ngb(nfxVar, (nga) it.next());
        }
        return nfxVar;
    }

    public static void T(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
    }

    public static void U(Object obj) {
        obj.getClass();
    }

    public static void V(Object obj) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public static void W(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        throw new IllegalStateException(String.format(str, objArr));
    }

    public static void X(Object obj) {
        obj.getClass();
    }

    public static Object Y(Context context) {
        Application ab = ab(context.getApplicationContext());
        boolean z = ab instanceof ndx;
        Object[] objArr = {ab.getClass()};
        if (z) {
            return ((ndx) ab).bh();
        }
        throw new IllegalArgumentException(String.format("Hilt BroadcastReceiver must be attached to an @HiltAndroidApp Application. Found: %s", objArr));
    }

    public static acg Z(ni niVar, acg acgVar) {
        return ((ncs) mic.H(niVar, ncs.class)).f().k(acgVar);
    }

    public static acg aa(ac acVar, acg acgVar) {
        return ((nct) mic.H(acVar, nct.class)).b().k(acgVar);
    }

    public static Application ab(Context context) {
        if (!(context instanceof Application)) {
            Context context2 = context;
            while (context2 instanceof ContextWrapper) {
                context2 = ((ContextWrapper) context2).getBaseContext();
                if (context2 instanceof Application) {
                    return (Application) context2;
                }
            }
            throw new IllegalStateException("Could not find an Application in the given context: ".concat(String.valueOf(String.valueOf(context))));
        }
        return (Application) context;
    }

    private static int ac(int i, int i2) {
        int i3 = i % i2;
        if (i3 >= 0) {
            return i3;
        }
        return i3 + i2;
    }

    private static int f(int i, int i2, int i3) {
        return ac(ac(i, i3) - ac(i2, i3), i3);
    }

    public static Iterator g(Object[] objArr) {
        ogo.e(objArr, "array");
        return new ogf(objArr);
    }

    public static double h(double d, double d2) {
        if (d > d2) {
            return d2;
        }
        return d;
    }

    public static int i(int i, int i2) {
        if (i < i2) {
            return i2;
        }
        return i;
    }

    public static int j(int i, int i2) {
        if (i > i2) {
            return i2;
        }
        return i;
    }

    public static long k(long j, long j2) {
        if (j < j2) {
            return j2;
        }
        return j;
    }

    public static long l(long j, long j2) {
        if (j > j2) {
            return j2;
        }
        return j;
    }

    public static long m(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            if (j > j3) {
                return j3;
            }
            return j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + ".");
    }

    public static ohi n(ohi ohiVar, int i) {
        ogo.e(ohiVar, "<this>");
        if (ohiVar.c <= 0) {
            i = -i;
        }
        return new ohi(ohiVar.a, ohiVar.b, i);
    }

    public static ohj o(int i, int i2) {
        if (i2 <= Integer.MIN_VALUE) {
            return ohj.d;
        }
        return new ohj(i, i2 - 1);
    }

    public static int p(int i, int i2) {
        if (i2 >= 0) {
            if (i > i2) {
                return i2;
            }
            return i;
        }
        throw new IllegalArgumentException(a.ar(i2, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
    }

    public static int q(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static /* synthetic */ okn r(okh okhVar, ofx ofxVar) {
        oje ojeVar;
        oep oepVar = oep.a;
        oki okiVar = oki.a;
        oeo b = okb.b(okhVar, oepVar);
        if (okiVar.b()) {
            ojeVar = new olv(b, ofxVar);
        } else {
            ojeVar = new oje(b, true);
        }
        okiVar.a(ofxVar, ojeVar, ojeVar);
        return ojeVar;
    }

    public static /* synthetic */ olm s(okh okhVar, oeo oeoVar, oki okiVar, ofx ofxVar, int i) {
        oje omdVar;
        if ((i & 1) != 0) {
            oeoVar = oep.a;
        }
        if ((i & 2) != 0) {
            okiVar = oki.a;
        }
        oeo b = okb.b(okhVar, oeoVar);
        if (okiVar.b()) {
            omdVar = new olw(b, ofxVar);
        } else {
            omdVar = new omd(b, true);
        }
        okiVar.a(ofxVar, omdVar, omdVar);
        return omdVar;
    }

    public static Object u(Collection collection, oei oeiVar) {
        oku j;
        if (collection.isEmpty()) {
            return odc.a;
        }
        par parVar = new par((okn[]) collection.toArray(new okn[0]));
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(I(oeiVar), 1);
        cancellableContinuationImpl.q();
        int length = ((okn[]) parVar.b).length;
        ojg[] ojgVarArr = new ojg[length];
        for (int i = 0; i < length; i++) {
            okn oknVar = ((okn[]) parVar.b)[i];
            oknVar.w();
            ojg ojgVar = new ojg(parVar, cancellableContinuationImpl);
            j = okl.j(oknVar, true, ojgVar);
            ojgVar.a = j;
            ojgVarArr[i] = ojgVar;
        }
        ojh ojhVar = new ojh(ojgVarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ojgVarArr[i2].b.c(ojhVar);
        }
        if (cancellableContinuationImpl.v()) {
            ojhVar.a();
        } else {
            cancellableContinuationImpl.s(ojhVar);
        }
        Object a2 = cancellableContinuationImpl.a();
        if (a2 == oeq.a) {
            F(oeiVar);
        }
        return a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object v(Collection collection, oei oeiVar) {
        oji ojiVar;
        int i;
        Iterator it;
        if (oeiVar instanceof oji) {
            ojiVar = (oji) oeiVar;
            int i2 = ojiVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ojiVar.c = i2 - Integer.MIN_VALUE;
                Object obj = ojiVar.b;
                oeq oeqVar = oeq.a;
                i = ojiVar.c;
                if (i == 0) {
                    if (i == 1) {
                        Object obj2 = ojiVar.a;
                        obr.k(obj);
                        it = obj2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    it = collection.iterator();
                }
                while (it.hasNext()) {
                    ojiVar.a = it;
                    ojiVar.c = 1;
                    if (((olm) it.next()).bP(ojiVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                return ocn.a;
            }
        }
        ojiVar = new oji(oeiVar);
        Object obj3 = ojiVar.b;
        oeq oeqVar2 = oeq.a;
        i = ojiVar.c;
        if (i == 0) {
        }
        while (it.hasNext()) {
        }
        return ocn.a;
    }

    public static long w(long j, oiy oiyVar, oiy oiyVar2) {
        ogo.e(oiyVar, "sourceUnit");
        ogo.e(oiyVar2, "targetUnit");
        return oiyVar2.h.convert(j, oiyVar.h);
    }

    public static long x(long j, oiy oiyVar, oiy oiyVar2) {
        ogo.e(oiyVar, "sourceUnit");
        ogo.e(oiyVar2, "targetUnit");
        return oiyVar2.h.convert(j, oiyVar.h);
    }

    public static Class y(ohn ohnVar) {
        ogo.e(ohnVar, "<this>");
        Class a2 = ((ogi) ohnVar).a();
        ogo.c(a2, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return a2;
    }

    public static Class z(ohn ohnVar) {
        ogo.e(ohnVar, "<this>");
        Class a2 = ((ogi) ohnVar).a();
        if (!a2.isPrimitive()) {
            ogo.c(a2, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return a2;
        }
        String name = a2.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        a2 = Double.class;
                        break;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        a2 = Integer.class;
                        break;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        a2 = Byte.class;
                        break;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        a2 = Character.class;
                        break;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        a2 = Long.class;
                        break;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        a2 = Void.class;
                        break;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        a2 = Boolean.class;
                        break;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        a2 = Float.class;
                        break;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        a2 = Short.class;
                        break;
                    }
                    break;
            }
        }
        ogo.c(a2, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return a2;
    }

    public void ad(nkf nkfVar, niy niyVar) {
        throw null;
    }

    public void ae(niy niyVar) {
        throw null;
    }

    public void af(Object obj) {
        throw null;
    }

    public ngc e() {
        throw null;
    }

    public ogl(char[] cArr) {
    }

    public ogl(byte[] bArr, byte[] bArr2) {
        new HashSet();
    }

    public void ag() {
    }
}
