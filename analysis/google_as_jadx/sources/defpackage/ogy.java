package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.guava.ToContinuation;
/* compiled from: PG */
/* renamed from: ogy */
/* loaded from: classes.dex */
public final class ogy {
    public static boolean A(String str, String str2) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static int B(CharSequence charSequence, String str, int i) {
        ogo.e(charSequence, "<this>");
        ogo.e(str, "string");
        if (!(charSequence instanceof String)) {
            return C(charSequence, str, i, charSequence.length(), false);
        }
        return ((String) charSequence).indexOf(str, i);
    }

    public static int C(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z) {
        ohi ohiVar;
        if (!z) {
            ohiVar = new ohj(ogl.i(i, 0), ogl.j(i2, charSequence.length()));
        } else {
            ohiVar = new ohi(ogl.j(i, o(charSequence)), ogl.i(i2, 0), -1);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int i3 = ohiVar.a;
            int i4 = ohiVar.b;
            int i5 = ohiVar.c;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    String str = (String) charSequence2;
                    if (m(str, 0, (String) charSequence, i3, str.length(), false)) {
                        return i3;
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
        } else {
            int i6 = ohiVar.a;
            int i7 = ohiVar.b;
            int i8 = ohiVar.c;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (!K(charSequence2, 0, charSequence, i6, charSequence2.length())) {
                    if (i6 != i7) {
                        i6 += i8;
                    }
                }
                return i6;
            }
        }
        return -1;
    }

    public static /* synthetic */ int E(CharSequence charSequence, char c, int i, int i2) {
        ogo.e(charSequence, "<this>");
        boolean z = charSequence instanceof String;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if (!z) {
            char[] cArr = {c};
            ogo.e(charSequence, "<this>");
            int i3 = ogl.i(i, 0);
            int o = o(charSequence);
            if (i3 > o) {
                return -1;
            }
            while (!ogo.n(cArr[0], charSequence.charAt(i3))) {
                if (i3 == o) {
                    return -1;
                }
                i3++;
            }
            return i3;
        }
        return ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int F(CharSequence charSequence, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return B(charSequence, str, i);
    }

    public static /* synthetic */ int G(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = o(charSequence);
        }
        ogo.e(charSequence, "<this>");
        if (!(charSequence instanceof String)) {
            char[] cArr = {c};
            ogo.e(charSequence, "<this>");
            for (int j = ogl.j(i, o(charSequence)); j >= 0; j--) {
                if (ogo.n(cArr[0], charSequence.charAt(j))) {
                    return j;
                }
            }
            return -1;
        }
        return ((String) charSequence).lastIndexOf(c, i);
    }

    public static String H(String str, int i) {
        CharSequence charSequence;
        ogo.e(str, "<this>");
        ogo.e(str, "<this>");
        if (i <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            if (length > 0) {
                int i2 = 1;
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequence = sb;
        }
        return charSequence.toString();
    }

    static /* synthetic */ oib J(CharSequence charSequence, String[] strArr) {
        return new oip(charSequence, new oiu(obr.aO(strArr)));
    }

    public static boolean K(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3) {
        ogo.e(charSequence, "<this>");
        ogo.e(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!ogo.n(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4))) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ String L(String str, char c, char c2) {
        ogo.e(str, "<this>");
        String replace = str.replace(c, c2);
        ogo.d(replace, "replace(...)");
        return replace;
    }

    public static /* synthetic */ String M(String str, String str2, String str3) {
        ogo.e(str, "<this>");
        int i = 0;
        int B = B(str, str2, 0);
        if (B >= 0) {
            int length = str2.length();
            int length2 = (str.length() - length) + str3.length();
            if (length2 >= 0) {
                StringBuilder sb = new StringBuilder(length2);
                do {
                    sb.append((CharSequence) str, i, B);
                    sb.append(str3);
                    i = B + length;
                    if (B >= str.length()) {
                        break;
                    }
                    B = B(str, str2, B + ogl.i(length, 1));
                } while (B > 0);
                sb.append((CharSequence) str, i, str.length());
                return sb.toString();
            }
            throw new OutOfMemoryError();
        }
        return str;
    }

    public static /* synthetic */ List N(CharSequence charSequence, char[] cArr) {
        ogo.e(charSequence, "<this>");
        return aq(charSequence, String.valueOf(cArr[0]));
    }

    public static /* synthetic */ List O(CharSequence charSequence, String[] strArr) {
        ogo.e(charSequence, "<this>");
        String str = strArr[0];
        if (str.length() == 0) {
            oih<ohj> oihVar = new oih(J(charSequence, strArr));
            ArrayList arrayList = new ArrayList(obr.aC(oihVar));
            for (ohj ohjVar : oihVar) {
                arrayList.add(r(charSequence, ohjVar));
            }
            return arrayList;
        }
        return aq(charSequence, str);
    }

    public static /* synthetic */ boolean Q(String str, String str2) {
        ogo.e(str, "<this>");
        return str.startsWith(str2);
    }

    public static /* synthetic */ String R(String str) {
        ogo.e(str, "<this>");
        ogo.e(str, "missingDelimiterValue");
        int G = G(str, '.', 0, 6);
        if (G == -1) {
            return str;
        }
        String substring = str.substring(G + 1, str.length());
        ogo.d(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ String S(String str) {
        String str2;
        if (!v("|")) {
            List t = t(str);
            int length = str.length();
            t.size();
            oft ap = ap();
            int O = obr.O(t);
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : t) {
                int i2 = i + 1;
                if (i < 0) {
                    obr.T();
                }
                String str3 = (String) obj;
                String str4 = null;
                if ((i == 0 || i == O) && v(str3)) {
                    str3 = null;
                } else {
                    int length2 = str3.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 < length2) {
                            if (!ogo.l(str3.charAt(i3))) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 != -1 && n(str3, "|", i3, false)) {
                        ogo.c(str3, "null cannot be cast to non-null type java.lang.String");
                        str4 = str3.substring(i3 + 1);
                        ogo.d(str4, "substring(...)");
                    }
                    if (str4 != null && (str2 = (String) ap.a(str4)) != null) {
                        str3 = str2;
                    }
                }
                if (str3 != null) {
                    arrayList.add(str3);
                }
                i = i2;
            }
            StringBuilder sb = new StringBuilder(length);
            obr.aD(arrayList, sb, "\n", "", "", -1, "...", null);
            return sb.toString();
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.");
    }

    public static final Object T(ofx ofxVar, oei oeiVar) {
        oro oroVar = new oro(oeiVar.e(), oeiVar);
        Object v = okl.v(oroVar, oroVar, ofxVar);
        if (v == oeq.a) {
            ogl.F(oeiVar);
        }
        return v;
    }

    public static final okh U(oeo oeoVar) {
        if (oeoVar.get(olm.c) == null) {
            oeoVar = oeoVar.plus(new olo());
        }
        return new oqt(oeoVar);
    }

    public static final void V(okh okhVar, CancellationException cancellationException) {
        olm olmVar = (olm) okhVar.bJ().get(olm.c);
        if (olmVar != null) {
            olmVar.s(cancellationException);
        } else {
            Objects.toString(okhVar);
            throw new IllegalStateException("Scope cannot be cancelled because it does not have a job: ".concat(String.valueOf(okhVar)));
        }
    }

    public static final Throwable X(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        obr.m(runtimeException, th);
        return runtimeException;
    }

    public static final void Y(oeo oeoVar, Throwable th) {
        try {
            if (((CoroutineExceptionHandler) oeoVar.get(CoroutineExceptionHandler.a)) != null) {
                return;
            }
            af(oeoVar, th);
        } catch (Throwable th2) {
            af(oeoVar, X(th, th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object Z(Object obj, oei oeiVar) {
        if (obj instanceof ojv) {
            Throwable th = ((ojv) obj).b;
            if (okk.b && (oeiVar instanceof oey)) {
                th = orq.a(th, oeiVar);
            }
            return obr.j(th);
        }
        return obj;
    }

    public static void a(Object obj, String str) {
        String name;
        if (obj == null) {
            name = "null";
        } else {
            name = obj.getClass().getName();
        }
        ClassCastException classCastException = new ClassCastException(a.ap(str, name, " cannot be cast to "));
        ogo.j(classCastException, ogy.class.getName());
        throw classCastException;
    }

    public static final Object aa(Object obj) {
        Throwable a = ocd.a(obj);
        if (a == null) {
            return obj;
        }
        return new ojv(a);
    }

    public static final ojt ab(Object obj) {
        ojt ojtVar = new ojt();
        ojtVar.O(obj);
        return ojtVar;
    }

    public static final long ac(long j, long j2) {
        return j & (~j2);
    }

    public static final long ad(long j, int i) {
        return ac(j, 1073741823L) | i;
    }

    public static final void ae(int i) {
        if (i > 0) {
            return;
        }
        throw new IllegalArgumentException(a.ak(i, "Expected positive parallelism level, but got "));
    }

    public static final void af(oeo oeoVar, Throwable th) {
        for (CoroutineExceptionHandler coroutineExceptionHandler : oqu.a) {
            try {
                coroutineExceptionHandler.handleException(oeoVar, th);
            } catch (oqy unused) {
                return;
            } catch (Throwable th2) {
                oqu.a(X(th, th2));
            }
        }
        try {
            obr.m(th, new oqw(oeoVar));
        } catch (Throwable unused2) {
        }
        oqu.a(th);
    }

    public static final man ag(okn oknVar) {
        oqj oqjVar = new oqj(oknVar);
        oknVar.q(new oqn(oqjVar, oknVar));
        return oqjVar;
    }

    public static final Object ah(man manVar, oei oeiVar) {
        try {
            if (manVar.isDone()) {
                return a.i(manVar);
            }
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(oeiVar), 1);
            cancellableContinuationImpl.q();
            manVar.c(new ToContinuation(manVar, cancellableContinuationImpl), lzj.a);
            cancellableContinuationImpl.r(new oqo(manVar, 0));
            Object a = cancellableContinuationImpl.a();
            if (a == oeq.a) {
                ogl.F(oeiVar);
            }
            return a;
        } catch (ExecutionException e) {
            throw ai(e);
        }
    }

    public static final Throwable ai(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        ogo.b(cause);
        return cause;
    }

    public static final okn aj(man manVar) {
        ojt ojtVar;
        Throwable j;
        if ((manVar instanceof mbl) && (j = ((mbl) manVar).j()) != null) {
            ojt ojtVar2 = new ojt();
            ojtVar2.c(j);
            return ojtVar2;
        } else if (manVar.isDone()) {
            try {
                return ab(a.i(manVar));
            } catch (CancellationException e) {
                ojtVar = new ojt();
                ojtVar.s(e);
                return ojtVar;
            } catch (ExecutionException e2) {
                ojtVar = new ojt();
                ojtVar.c(ai(e2));
                return ojtVar;
            }
        } else {
            ojt ojtVar3 = new ojt();
            mgb.Q(manVar, new oql(ojtVar3), lzj.a);
            ojtVar3.q(new oqo(manVar, 1));
            return new oqm(ojtVar3);
        }
    }

    public static /* synthetic */ man ak(okh okhVar, ofx ofxVar) {
        oep oepVar = oep.a;
        oki okiVar = oki.a;
        if (!okiVar.b()) {
            oqk oqkVar = new oqk(okb.b(okhVar, oepVar));
            okiVar.a(ofxVar, oqkVar, oqkVar);
            return oqkVar.b;
        }
        Objects.toString(okiVar);
        throw new IllegalArgumentException(String.valueOf(okiVar).concat(" start is not supported"));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object al(ooa ooaVar, oei oeiVar) {
        oop oopVar;
        int i;
        ogw ogwVar;
        opj e;
        ooo oooVar;
        Object obj;
        if (oeiVar instanceof oop) {
            oopVar = (oop) oeiVar;
            int i2 = oopVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oopVar.b = i2 - Integer.MIN_VALUE;
                Object obj2 = oopVar.a;
                Object obj3 = oeq.a;
                i = oopVar.b;
                if (i == 0) {
                    if (i == 1) {
                        oooVar = oopVar.d;
                        ogwVar = oopVar.c;
                        try {
                            obr.k(obj2);
                        } catch (opj e2) {
                            e = e2;
                            if (e.a != oooVar) {
                                throw e;
                            }
                            obj = ogwVar.a;
                            if (obj == oqb.a) {
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj2);
                    ogw ogwVar2 = new ogw();
                    ogwVar2.a = oqb.a;
                    ooo oooVar2 = new ooo(ogwVar2);
                    try {
                        oopVar.c = ogwVar2;
                        oopVar.d = oooVar2;
                        oopVar.b = 1;
                        if (ooaVar.bU(oooVar2, oopVar) != obj3) {
                            ogwVar = ogwVar2;
                        } else {
                            return obj3;
                        }
                    } catch (opj e3) {
                        ogwVar = ogwVar2;
                        e = e3;
                        oooVar = oooVar2;
                        if (e.a != oooVar) {
                        }
                        obj = ogwVar.a;
                        if (obj == oqb.a) {
                        }
                    }
                }
                obj = ogwVar.a;
                if (obj == oqb.a) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        oopVar = new oop(oeiVar);
        Object obj22 = oopVar.a;
        Object obj32 = oeq.a;
        i = oopVar.b;
        if (i == 0) {
        }
        obj = ogwVar.a;
        if (obj == oqb.a) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object am(ooa ooaVar, oob oobVar, oei oeiVar) {
        ooj oojVar;
        int i;
        Throwable th;
        ogw ogwVar;
        Throwable th2;
        olm olmVar;
        if (oeiVar instanceof ooj) {
            oojVar = (ooj) oeiVar;
            int i2 = oojVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oojVar.b = i2 - Integer.MIN_VALUE;
                Object obj = oojVar.a;
                Object obj2 = oeq.a;
                i = oojVar.b;
                if (i == 0) {
                    if (i == 1) {
                        ogwVar = oojVar.c;
                        try {
                            obr.k(obj);
                            return null;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    ogw ogwVar2 = new ogw();
                    try {
                        oob oolVar = new ool(oobVar, ogwVar2);
                        oojVar.c = ogwVar2;
                        oojVar.b = 1;
                        if (ooaVar.bU(oolVar, oojVar) == obj2) {
                            return obj2;
                        }
                        return null;
                    } catch (Throwable th4) {
                        th = th4;
                        ogwVar = ogwVar2;
                    }
                }
                th2 = (Throwable) ogwVar.a;
                if (ar(th, th2) && ((olmVar = (olm) oojVar.e().get(olm.c)) == null || !olmVar.u() || !ar(th, olmVar.p()))) {
                    if (th2 == null) {
                        return th;
                    }
                    if (th instanceof CancellationException) {
                        obr.m(th2, th);
                        throw th2;
                    }
                    obr.m(th, th2);
                    throw th;
                }
                throw th;
            }
        }
        oojVar = new ooj(oeiVar);
        Object obj3 = oojVar.a;
        Object obj22 = oeq.a;
        i = oojVar.b;
        if (i == 0) {
        }
        th2 = (Throwable) ogwVar.a;
        if (ar(th, th2)) {
        }
        throw th;
    }

    public static final ooa an(ooa ooaVar) {
        if (ooaVar instanceof opy) {
            return ((opy) ooaVar).bT(oep.a);
        }
        return new opq(ooaVar, oep.a, 0, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ao(ooa ooaVar, Collection collection, oei oeiVar) {
        ooe ooeVar;
        int i;
        if (oeiVar instanceof ooe) {
            ooeVar = (ooe) oeiVar;
            int i2 = ooeVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ooeVar.c = i2 - Integer.MIN_VALUE;
                Object obj = ooeVar.b;
                Object obj2 = oeq.a;
                i = ooeVar.c;
                if (i == 0) {
                    if (i == 1) {
                        Object obj3 = ooeVar.a;
                        obr.k(obj);
                        return obj3;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obr.k(obj);
                oob oofVar = new oof(collection);
                ooeVar.a = collection;
                ooeVar.c = 1;
                if (ooaVar.bU(oofVar, ooeVar) == obj2) {
                    return obj2;
                }
                return collection;
            }
        }
        ooeVar = new ooe(oeiVar);
        Object obj4 = ooeVar.b;
        Object obj22 = oeq.a;
        i = ooeVar.c;
        if (i == 0) {
        }
    }

    private static oft ap() {
        if ("".length() == 0) {
            return ois.a;
        }
        return new oit(1, null);
    }

    private static List aq(CharSequence charSequence, String str) {
        int i = 0;
        int B = B(charSequence, str, 0);
        if (B != -1) {
            ArrayList arrayList = new ArrayList(10);
            do {
                arrayList.add(charSequence.subSequence(i, B).toString());
                i = str.length() + B;
                B = B(charSequence, str, i);
            } while (B != -1);
            arrayList.add(charSequence.subSequence(i, charSequence.length()).toString());
            return arrayList;
        }
        return obr.P(charSequence.toString());
    }

    private static final boolean ar(Throwable th, Throwable th2) {
        if (th2 != null) {
            if (okk.b) {
                th2 = orq.c(th2);
            }
            if (okk.b) {
                th = orq.c(th);
            }
            if (ogo.i(th2, th)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean b(Object obj, int i) {
        int i2;
        if (obj instanceof obu) {
            if (obj instanceof ogm) {
                i2 = ((ogm) obj).i();
            } else if (obj instanceof ofi) {
                i2 = 0;
            } else if (obj instanceof oft) {
                i2 = 1;
            } else if (obj instanceof ofx) {
                i2 = 2;
            } else if (obj instanceof ofy) {
                i2 = 3;
            } else if (obj instanceof ofz) {
                i2 = 4;
            } else if (obj instanceof oga) {
                i2 = 5;
            } else if (obj instanceof ogb) {
                i2 = 6;
            } else if (obj instanceof ogc) {
                i2 = 7;
            } else if (obj instanceof ogd) {
                i2 = 8;
            } else if (obj instanceof oge) {
                i2 = 9;
            } else if (obj instanceof ofj) {
                i2 = 10;
            } else if (obj instanceof ofk) {
                i2 = 11;
            } else if (obj instanceof ofl) {
                i2 = 12;
            } else if (obj instanceof ofm) {
                i2 = 13;
            } else if (obj instanceof ofn) {
                i2 = 14;
            } else if (obj instanceof ofo) {
                i2 = 15;
            } else if (obj instanceof ofp) {
                i2 = 16;
            } else if (obj instanceof ofq) {
                i2 = 17;
            } else if (obj instanceof ofr) {
                i2 = 18;
            } else if (obj instanceof ofs) {
                i2 = 19;
            } else if (obj instanceof ofu) {
                i2 = 20;
            } else if (obj instanceof ofv) {
                i2 = 21;
            } else if (obj instanceof ofw) {
                i2 = 22;
            } else {
                i2 = -1;
            }
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static void c(Object obj, int i) {
        if (!b(obj, i)) {
            a(obj, a.ak(i, "kotlin.jvm.functions.Function"));
        }
    }

    public static final Object d(Optional optional, Object obj) {
        ogo.e(optional, "<this>");
        if (optional.isPresent()) {
            return optional.get();
        }
        return obj;
    }

    public static final Object e(Optional optional) {
        ogo.e(optional, "<this>");
        return optional.orElse(null);
    }

    public static final long f(long j) {
        int i = oiw.b;
        int i2 = oix.a;
        return j + j + 1;
    }

    public static final long g(long j) {
        return j * 1000000;
    }

    public static final long h(long j) {
        return j / 1000000;
    }

    public static final long i(long j, oiy oiyVar) {
        ogo.e(oiyVar, "unit");
        long x = ogl.x(4611686018426999999L, oiy.a, oiyVar);
        if ((-x) <= j && j <= x) {
            long x2 = ogl.x(j, oiyVar, oiy.a);
            int i = oiw.b;
            int i2 = oix.a;
            return x2 + x2;
        }
        return f(ogl.m(ogl.w(j, oiyVar, oiy.c), -4611686018427387903L, 4611686018427387903L));
    }

    public static final void j(Appendable appendable, Object obj, oft oftVar) {
        if (oftVar != null) {
            appendable.append((CharSequence) oftVar.a(obj));
        } else if (obj != null && !(obj instanceof CharSequence)) {
            if (obj instanceof Character) {
                appendable.append(((Character) obj).charValue());
            } else {
                appendable.append(obj.toString());
            }
        } else {
            appendable.append((CharSequence) obj);
        }
    }

    public static String k(String str) {
        int i;
        Comparable comparable;
        int i2;
        String str2;
        List t = t(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : t) {
            if (!v((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            int length = str3.length();
            while (true) {
                if (i < length) {
                    if (!ogo.l(str3.charAt(i))) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                i = str3.length();
            }
            arrayList2.add(Integer.valueOf(i));
        }
        Iterator it2 = arrayList2.iterator();
        if (!it2.hasNext()) {
            comparable = null;
        } else {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        }
        Integer num = (Integer) comparable;
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        int length2 = str.length();
        t.size();
        oft ap = ap();
        int O = obr.O(t);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : t) {
            int i3 = i + 1;
            if (i < 0) {
                obr.T();
            }
            String str4 = (String) obj2;
            if ((i == 0 || i == O) && v(str4)) {
                str4 = null;
            } else {
                ogo.e(str4, "<this>");
                if (i2 >= 0) {
                    String substring = str4.substring(ogl.j(i2, str4.length()));
                    ogo.d(substring, "substring(...)");
                    if (substring != null && (str2 = (String) ap.a(substring)) != null) {
                        str4 = str2;
                    }
                } else {
                    throw new IllegalArgumentException(a.ar(i2, "Requested character count ", " is less than zero."));
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i = i3;
        }
        StringBuilder sb = new StringBuilder(length2);
        obr.aD(arrayList3, sb, "\n", "", "", -1, "...", null);
        return sb.toString();
    }

    public static Integer l(String str) {
        boolean z;
        int i;
        ogo.e(str, "<this>");
        ogo.e(str, "<this>");
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char charAt = str.charAt(0);
        int i3 = -2147483647;
        if (ogo.a(charAt, 48) < 0) {
            i = 1;
            if (length == 1) {
                return null;
            }
            if (charAt != '+') {
                if (charAt != '-') {
                    return null;
                }
                i3 = Integer.MIN_VALUE;
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
            i = 0;
        }
        int i4 = -59652323;
        while (i < length) {
            int m = ogo.m(str.charAt(i));
            if (m < 0) {
                return null;
            }
            if (i2 < i4) {
                if (i4 != -59652323) {
                    return null;
                }
                i4 = -214748364;
                if (i2 < -214748364) {
                    return null;
                }
            }
            int i5 = i2 * 10;
            if (i5 < i3 + m) {
                return null;
            }
            i2 = i5 - m;
            i++;
        }
        if (z) {
            return Integer.valueOf(i2);
        }
        return Integer.valueOf(-i2);
    }

    public static boolean m(String str, int i, String str2, int i2, int i3, boolean z) {
        ogo.e(str, "<this>");
        ogo.e(str2, "other");
        if (!z) {
            return str.regionMatches(i, str2, i2, i3);
        }
        return str.regionMatches(true, i, str2, i2, i3);
    }

    public static boolean n(String str, String str2, int i, boolean z) {
        ogo.e(str, "<this>");
        if (!z) {
            return str.startsWith(str2, i);
        }
        return m(str, i, str2, 0, str2.length(), true);
    }

    public static int o(CharSequence charSequence) {
        ogo.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static CharSequence p(CharSequence charSequence) {
        int i;
        ogo.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            if (true != z) {
                i = i2;
            } else {
                i = length;
            }
            boolean l = ogo.l(charSequence.charAt(i));
            if (!z) {
                if (!l) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!l) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i2, length + 1);
    }

    public static String q(String str, CharSequence charSequence) {
        boolean K;
        ogo.e(str, "<this>");
        ogo.e(str, "<this>");
        if (str instanceof String) {
            K = Q(str, (String) charSequence);
        } else {
            K = K(str, 0, charSequence, 0, charSequence.length());
        }
        if (K) {
            String substring = str.substring(charSequence.length());
            ogo.d(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static String r(CharSequence charSequence, ohj ohjVar) {
        ogo.e(charSequence, "<this>");
        ogo.e(ohjVar, "range");
        return charSequence.subSequence(ohjVar.c().intValue(), ohjVar.b().intValue() + 1).toString();
    }

    public static String s(String str, String str2, String str3) {
        ogo.e(str, "<this>");
        ogo.e(str3, "missingDelimiterValue");
        int F = F(str, str2, 0, 6);
        if (F == -1) {
            return str3;
        }
        String substring = str.substring(F + str2.length(), str.length());
        ogo.d(substring, "substring(...)");
        return substring;
    }

    public static List t(CharSequence charSequence) {
        return ogo.p(u(charSequence));
    }

    public static oib u(CharSequence charSequence) {
        return new oim(J(charSequence, new String[]{"\r\n", "\n", "\r"}), new oiv(charSequence));
    }

    public static boolean v(CharSequence charSequence) {
        ogo.e(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!ogo.l(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static String w(String str, int i) {
        ogo.e(str, "<this>");
        String substring = str.substring(0, ogl.j(i, str.length()));
        ogo.d(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ boolean x(CharSequence charSequence, char c) {
        if (E(charSequence, c, 0, 2) < 0) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ boolean y(CharSequence charSequence, CharSequence charSequence2) {
        ogo.e(charSequence, "<this>");
        ogo.e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (F(charSequence, (String) charSequence2, 0, 2) >= 0) {
                return true;
            }
        } else if (C(charSequence, charSequence2, 0, charSequence.length(), false) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean z(String str, String str2) {
        ogo.e(str, "<this>");
        ogo.e(str2, "suffix");
        return str.endsWith(str2);
    }
}
