package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: hie  reason: default package */
/* loaded from: classes.dex */
public class hie {
    public static volatile njc a;
    public static volatile njc b;

    public hie() {
    }

    public static Object[] A(Object[] objArr, int i) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, 0);
        }
        return Arrays.copyOf(objArr, i);
    }

    public static void B(Object obj, int i) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(a.ak(i, "at index "));
    }

    public static void C(Object... objArr) {
        D(objArr, objArr.length);
    }

    public static void D(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            B(objArr[i2], i2);
        }
    }

    public static boolean E(lln llnVar, Object obj) {
        if (obj == llnVar) {
            return true;
        }
        if (obj instanceof lln) {
            lln llnVar2 = (lln) obj;
            if (llnVar.size() == llnVar2.size() && llnVar.f().size() == llnVar2.f().size()) {
                for (llm llmVar : llnVar2.f()) {
                    if (llnVar.a(llmVar.b()) != llmVar.a()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    static int F(int i) {
        if (i < 3) {
            hgz.S(i, "expectedSize");
            return i + 1;
        } else if (i < 1073741824) {
            return (int) Math.ceil(i / 0.75d);
        } else {
            return Integer.MAX_VALUE;
        }
    }

    public static lgy G(Collection collection) {
        lgu lguVar = new lgu(collection.size());
        int i = 0;
        for (Object obj : collection) {
            lguVar.h(obj, Integer.valueOf(i));
            i++;
        }
        return lguVar.b();
    }

    public static Object H(Map map, Object obj) {
        hgz.at(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static Object I(Map map, Object obj) {
        hgz.at(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static String J(Map map) {
        int size = map.size();
        hgz.S(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    public static LinkedHashMap K(int i) {
        return new LinkedHashMap(F(i));
    }

    public static boolean L(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static boolean M(Map map, Object obj) {
        hgz.at(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList N(Iterable iterable) {
        hgz.at(iterable);
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        return O(iterable.iterator());
    }

    public static ArrayList O(Iterator it) {
        ArrayList arrayList = new ArrayList();
        X(arrayList, it);
        return arrayList;
    }

    @SafeVarargs
    public static ArrayList P(Object... objArr) {
        int length = objArr.length;
        hgz.S(length, "arraySize");
        ArrayList arrayList = new ArrayList(mgb.Y(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static ArrayList Q(int i) {
        hgz.S(i, "initialArraySize");
        return new ArrayList(i);
    }

    public static List R(List list) {
        if (list instanceof lgq) {
            return ((lgq) list).bv();
        }
        if (list instanceof liw) {
            return ((liw) list).a;
        }
        if (list instanceof RandomAccess) {
            return new liu(list);
        }
        return new liw(list);
    }

    public static List S(List list, kza kzaVar) {
        if (list instanceof RandomAccess) {
            return new liy(list, kzaVar);
        }
        return new lja(list, kzaVar);
    }

    public static boolean T(List list, Object obj) {
        if (obj == list) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (list2 instanceof RandomAccess) {
            for (int i = 0; i < size; i++) {
                if (!a.m(list.get(i), list2.get(i))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = list.iterator();
        Iterator it2 = list2.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it2.hasNext()) {
                    if (!a.m(it.next(), it2.next())) {
                        break;
                    }
                } else {
                    break;
                }
            } else if (!it2.hasNext()) {
                return true;
            }
        }
        return false;
    }

    public static int U(Iterator it, int i) {
        hgz.at(it);
        hgz.ab(true, "numberToAdvance must be nonnegative");
        int i2 = 0;
        while (i2 < i && it.hasNext()) {
            it.next();
            i2++;
        }
        return i2;
    }

    public static Object V(Iterator it, Object obj) {
        if (it.hasNext()) {
            return it.next();
        }
        return obj;
    }

    public static void W(Iterator it) {
        hgz.at(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static boolean X(Collection collection, Iterator it) {
        hgz.at(collection);
        hgz.at(it);
        boolean z = false;
        while (it.hasNext()) {
            z |= collection.add(it.next());
        }
        return z;
    }

    public static nzl Y(Class cls, String str) {
        try {
            return new nzl(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e) {
            throw new AssertionError(e);
        }
    }

    public static oap a(nfx nfxVar) {
        return oap.c(new hid(), nfxVar);
    }

    public static Uri c(Context context, kzi kziVar) {
        String str;
        Pattern pattern = jxl.a;
        jxk jxkVar = new jxk(context);
        if (kziVar == null || !kziVar.e()) {
            str = "datadownload";
        } else {
            str = (String) kziVar.b();
        }
        jxkVar.c(str);
        if (kziVar != null && kziVar.e()) {
            jxkVar.d("datadownload");
        }
        return jxkVar.a();
    }

    public static Uri d(Context context, String str) {
        mjx mjxVar = jxm.a;
        return hfc.F(str, context.getPackageName(), 0L);
    }

    public static String e(String str, kzi kziVar) {
        if (kziVar != null && kziVar.e()) {
            str = str.concat((String) kziVar.b());
        }
        return str.concat(".pb");
    }

    public static String f(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 1) {
                return "public_3p";
            }
            return "private";
        }
        return "public";
    }

    public static Uri g(Context context, int i, String str, String str2, kzi kziVar, boolean z) {
        try {
            if (z) {
                return d(context, str2);
            }
            return c(context, kziVar).buildUpon().appendPath(f(i)).build().buildUpon().appendPath(str).build();
        } catch (Exception e) {
            iey.g(e, "%s: Unable to create mobstore uri for file %s.", "DirectoryUtil", str);
            return null;
        }
    }

    public static Uri h(Uri uri) {
        String uri2 = uri.toString();
        return Uri.parse(uri2.substring(0, uri2.lastIndexOf("_")));
    }

    public static String i(String str, String str2) {
        return a.ap(str2, str, "_");
    }

    public static icb j(ico icoVar, icw icwVar, neh nehVar, neh nehVar2, neh nehVar3, neh nehVar4, neh nehVar5, neh nehVar6, neh nehVar7, neh nehVar8, neh nehVar9, neh nehVar10, neh nehVar11, neh nehVar12, neh nehVar13) {
        hfc hfcVar = new hfc();
        ((kzi) icwVar.j).c(hfcVar);
        return new icb(icp.c(icoVar), (hgz) nehVar2.a(), (icd) nehVar7.a(), (nzn) nehVar5.a(), new ieq(icp.c(icoVar), (lab) nehVar8.a(), (nzn) nehVar5.a(), (ihb) nehVar9.a(), (kzi) nehVar10.a(), (iez) nehVar11.a(), (Executor) nehVar6.a(), (huz) nehVar4.a()), (kzi) nehVar12.a(), (kzi) nehVar10.a(), (iet) nehVar.a(), (huz) nehVar4.a(), (hzw) nehVar13.a(), (kzi) nehVar3.a(), (Executor) nehVar6.a(), hfcVar);
    }

    public static hzv k(ico icoVar, icw icwVar, neh nehVar, neh nehVar2, neh nehVar3, neh nehVar4, neh nehVar5, neh nehVar6, neh nehVar7, neh nehVar8, neh nehVar9, neh nehVar10, neh nehVar11, neh nehVar12, neh nehVar13, neh nehVar14, neh nehVar15, neh nehVar16, neh nehVar17) {
        hgz hgzVar = (hgz) nehVar2.a();
        kzi kziVar = (kzi) nehVar15.a();
        l(icwVar, nehVar4, nehVar6, nehVar14);
        return new hzv(icp.c(icoVar), (iet) nehVar.a(), (hzw) nehVar14.a(), j(icoVar, icwVar, nehVar, nehVar2, nehVar3, nehVar4, nehVar5, nehVar6, nehVar7, nehVar8, nehVar9, nehVar10, nehVar12, nehVar13, nehVar14), (hfc) nehVar11.a(), (Executor) nehVar6.a(), (kzi) nehVar3.a(), (nzn) nehVar5.a(), (kzi) nehVar16.a(), (huz) nehVar4.a(), (Executor) nehVar17.a());
    }

    public static hie l(icw icwVar, neh nehVar, neh nehVar2, neh nehVar3) {
        hzw hzwVar = (hzw) nehVar3.a();
        Object obj = icwVar.i;
        Executor executor = (Executor) nehVar2.a();
        huz huzVar = (huz) nehVar.a();
        return new hie();
    }

    public static izd m(String str, ohn ohnVar, oft oftVar) {
        izc izcVar = new izc(str, ohnVar);
        oftVar.a(izcVar);
        return izcVar.a();
    }

    public static boolean n(Class cls) {
        ogo.e(cls, "<this>");
        return jae.class.isAssignableFrom(cls);
    }

    public static iyt o(iyw iywVar, iyx iyxVar) {
        iyt a2 = iywVar.a(iyxVar);
        if (true != (a2 instanceof iyt)) {
            a2 = null;
        }
        if (a2 != null) {
            return a2;
        }
        Objects.toString(iyxVar);
        throw new IllegalArgumentException("Returned connection could not be cast to ".concat(iyxVar.toString()));
    }

    public static hie p(Class cls) {
        ogo.e(cls, "clazz");
        if (n(cls)) {
            ogo.e(cls, "clazz");
            String cls2 = cls.toString();
            ogo.d(cls2, "toString(...)");
            return new iyu(new jac(cls2));
        }
        ogo.e(cls, "clazz");
        String cls3 = cls.toString();
        ogo.d(cls3, "toString(...)");
        return new iyv(new jac(cls3));
    }

    public static int q(Set set) {
        int i;
        int i2 = 0;
        for (Object obj : set) {
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i2 += i;
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static lhz r(Iterable iterable) {
        if (iterable instanceof Collection) {
            if (iterable.isEmpty()) {
                return lmi.a;
            }
            return lgk.a(EnumSet.copyOf((Collection) iterable));
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            EnumSet of = EnumSet.of((Enum) it.next());
            X(of, it);
            return lgk.a(of);
        }
        return lmi.a;
    }

    public static lmx s(Set set, Set set2) {
        a.x(set, "set1");
        a.x(set2, "set2");
        return new lmv(set, set2);
    }

    public static HashSet t(int i) {
        return new HashSet(F(i));
    }

    public static Set u() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static boolean v(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static boolean w(Set set, Collection collection) {
        hgz.at(collection);
        if (collection instanceof lln) {
            collection = ((lln) collection).e();
        }
        if ((collection instanceof Set) && collection.size() > set.size()) {
            Iterator it = set.iterator();
            hgz.at(collection);
            boolean z = false;
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        return x(set, collection.iterator());
    }

    public static boolean x(Set set, Iterator it) {
        boolean z = false;
        while (it.hasNext()) {
            z |= set.remove(it.next());
        }
        return z;
    }

    public static void y(llh llhVar, ObjectInputStream objectInputStream, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            Collection b2 = llhVar.b(objectInputStream.readObject());
            int readInt = objectInputStream.readInt();
            for (int i3 = 0; i3 < readInt; i3++) {
                b2.add(objectInputStream.readObject());
            }
        }
    }

    public static void z(llh llhVar, ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(llhVar.u().size());
        for (Map.Entry entry : llhVar.u().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            for (Object obj : (Collection) entry.getValue()) {
                objectOutputStream.writeObject(obj);
            }
        }
    }

    @Deprecated
    public hjo b(Context context, Looper looper, hlq hlqVar, Object obj, hjs hjsVar, hjt hjtVar) {
        throw null;
    }

    public hie(byte[] bArr) {
    }
}
