package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.nio.file.FileVisitResult;
import j$.nio.file.Path;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.tensorflow.lite.TensorFlowLite;
/* compiled from: PG */
/* renamed from: obr */
/* loaded from: classes.dex */
public final class obr {
    public static Set A(Set set, Object obj) {
        ogo.e(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(B(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    public static int B(int i) {
        if (i >= 0) {
            if (i < 3) {
                return i + 1;
            }
            if (i >= 1073741824) {
                return Integer.MAX_VALUE;
            }
            return (int) ((i / 0.75f) + 1.0f);
        }
        return i;
    }

    public static Map C(Map map) {
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        ogo.d(singletonMap, "with(...)");
        return singletonMap;
    }

    public static Map D(ocb... ocbVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(B(ocbVarArr.length));
        J(linkedHashMap, ocbVarArr);
        return linkedHashMap;
    }

    public static Map E(Map map, ocb ocbVar) {
        ogo.e(map, "<this>");
        if (map.isEmpty()) {
            return D(ocbVar);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(ocbVar.a, ocbVar.b);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map F(Iterable iterable) {
        int size = iterable.size();
        if (size != 0) {
            if (size != 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(B(iterable.size()));
                I(linkedHashMap, iterable);
                return linkedHashMap;
            }
            return D((ocb) iterable.get(0));
        }
        return odd.a;
    }

    public static Map G(Map map) {
        int size = map.size();
        if (size != 0) {
            if (size != 1) {
                return H(map);
            }
            return C(map);
        }
        return odd.a;
    }

    public static Map H(Map map) {
        ogo.e(map, "<this>");
        return new LinkedHashMap(map);
    }

    public static void I(Map map, Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ocb ocbVar = (ocb) it.next();
            map.put(ocbVar.a, ocbVar.b);
        }
    }

    public static void J(Map map, ocb[] ocbVarArr) {
        for (ocb ocbVar : ocbVarArr) {
            map.put(ocbVar.a, ocbVar.b);
        }
    }

    public static List K(Map map) {
        if (map.size() != 0) {
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!it.hasNext()) {
                    return P(new ocb(entry.getKey(), entry.getValue()));
                }
                ArrayList arrayList = new ArrayList(map.size());
                arrayList.add(new ocb(entry.getKey(), entry.getValue()));
                do {
                    Map.Entry entry2 = (Map.Entry) it.next();
                    arrayList.add(new ocb(entry2.getKey(), entry2.getValue()));
                } while (it.hasNext());
                return arrayList;
            }
        }
        return odc.a;
    }

    public static final Map L(odf odfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator b = odfVar.b();
        while (b.hasNext()) {
            Object a = odfVar.a(b.next());
            Object obj = linkedHashMap.get(a);
            if (obj == null && !linkedHashMap.containsKey(a)) {
                obj = new ogu();
            }
            ogu oguVar = (ogu) obj;
            oguVar.a++;
            linkedHashMap.put(a, oguVar);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ogo.c(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace>");
            if ((entry instanceof ogz) && !(entry instanceof odq)) {
                ogy.a(entry, "kotlin.collections.MutableMap.MutableEntry");
            }
            entry.setValue(Integer.valueOf(((ogu) entry.getValue()).a));
        }
        return linkedHashMap;
    }

    public static final List M(List list) {
        odo odoVar = (odo) list;
        odoVar.h();
        odoVar.d = true;
        if (odoVar.c > 0) {
            return list;
        }
        return odo.a;
    }

    public static final List N(Object obj) {
        List singletonList = Collections.singletonList(obj);
        ogo.d(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static int O(List list) {
        ogo.e(list, "<this>");
        return list.size() - 1;
    }

    public static List P(Object... objArr) {
        ogo.e(objArr, "elements");
        if (objArr.length > 0) {
            return aO(objArr);
        }
        return odc.a;
    }

    public static List Q(Object... objArr) {
        return new ArrayList(new ocy(objArr, true));
    }

    public static List R(List list) {
        int size = list.size();
        if (size != 0) {
            if (size != 1) {
                return list;
            }
            return P(list.get(0));
        }
        return odc.a;
    }

    public static void S() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void T() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static List U(Iterable iterable) {
        ogo.e(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            aA(arrayList, (Iterable) it.next());
        }
        return arrayList;
    }

    public static void V(List list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static void W(List list, Comparator comparator) {
        ogo.e(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }

    public static Object X(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    public static Object Y(List list) {
        if (!list.isEmpty()) {
            return list.remove(O(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Collection Z(Iterable iterable) {
        ogo.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return (Collection) iterable;
        }
        return as(iterable);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List, java.lang.Object] */
    public static final void a(String str, String str2, nzl nzlVar) {
        if (!str.isEmpty()) {
            int length = str.length();
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i2);
                if (charAt <= 31 || charAt >= 127) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i2), str));
                }
            }
            if (str2 != null) {
                for (int i3 = 0; i3 < str2.length(); i3++) {
                    char charAt2 = str2.charAt(i3);
                    if (charAt2 <= 31 || charAt2 >= 127) {
                        throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", Integer.valueOf(charAt2), Integer.valueOf(i3), str2));
                    }
                }
                while (i < nzlVar.a.size()) {
                    if (str.equalsIgnoreCase((String) nzlVar.a.get(i))) {
                        nzlVar.a.remove(i);
                        nzlVar.a.remove(i);
                        i -= 2;
                    }
                    i += 2;
                }
                nzlVar.a.add(str);
                nzlVar.a.add(str2.trim());
                return;
            }
            throw new IllegalArgumentException("value == null");
        }
        throw new IllegalArgumentException("name is empty");
    }

    public static void aA(Collection collection, Iterable iterable) {
        ogo.e(iterable, "elements");
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        for (Object obj : iterable) {
            collection.add(obj);
        }
    }

    public static void aB(Collection collection, Object[] objArr) {
        ogo.e(objArr, "elements");
        collection.addAll(aO(objArr));
    }

    public static int aC(Iterable iterable) {
        ogo.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }

    public static void aD(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, oft oftVar) {
        ogo.e(iterable, "<this>");
        ogo.e(charSequence, "separator");
        ogo.e(charSequence2, "prefix");
        ogo.e(charSequence3, "postfix");
        ogo.e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            ogy.j(appendable, obj, oftVar);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
    }

    public static /* synthetic */ String aE(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, oft oftVar, int i2) {
        CharSequence charSequence5;
        CharSequence charSequence6;
        ogo.e(iterable, "<this>");
        if (1 == (i2 & 1)) {
            charSequence = ", ";
        }
        CharSequence charSequence7 = charSequence;
        ogo.e(charSequence7, "separator");
        if ((i2 & 2) != 0) {
            charSequence5 = "";
        } else {
            charSequence5 = charSequence2;
        }
        ogo.e(charSequence5, "prefix");
        if ((i2 & 4) != 0) {
            charSequence6 = "";
        } else {
            charSequence6 = charSequence3;
        }
        ogo.e(charSequence6, "postfix");
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence8 = charSequence4;
        ogo.e(charSequence8, "truncated");
        StringBuilder sb = new StringBuilder();
        if ((i2 & 32) != 0) {
            oftVar = null;
        }
        oft oftVar2 = oftVar;
        if ((i2 & 8) != 0) {
            i = -1;
        }
        aD(iterable, sb, charSequence7, charSequence5, charSequence6, i, charSequence8, oftVar2);
        return sb.toString();
    }

    public static void aF(int i, int i2) {
        if (i2 >= 0) {
            if (i2 <= i) {
                return;
            }
            throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is greater than size (" + i + ").");
        }
        throw new IllegalArgumentException(a.ar(i2, "fromIndex (0) is greater than toIndex (", ")."));
    }

    public static void aG(Iterable iterable, oft oftVar) {
        ogo.e(iterable, "<this>");
        aa(iterable, oftVar, true);
    }

    public static void aH(List list, oft oftVar) {
        ogo.e(list, "<this>");
        bu(list, oftVar, false);
    }

    public static final void aI(int i, Object[] objArr) {
        ogo.e(objArr, "array");
        if (i < objArr.length) {
            objArr[i] = null;
        }
    }

    public static void aJ(Iterable iterable, Collection collection) {
        ogo.e(iterable, "<this>");
        for (Object obj : iterable) {
            collection.add(obj);
        }
    }

    public static void aL(List list, oft oftVar) {
        ogo.e(oftVar, "predicate");
        bu(list, oftVar, true);
    }

    public static final void aM(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    public static boolean aN(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        int length = objArr.length;
        if (length != objArr2.length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            Object obj2 = objArr2[i];
            if (obj != obj2) {
                if (obj == null || obj2 == null) {
                    return false;
                }
                if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                    if (!aN((Object[]) obj, (Object[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                    if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                    if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                    if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                    if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                    if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                    if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof och) && (obj2 instanceof och)) {
                    och ochVar = (och) obj;
                    throw null;
                } else if ((obj instanceof ocl) && (obj2 instanceof ocl)) {
                    ocl oclVar = (ocl) obj;
                    throw null;
                } else if ((obj instanceof oci) && (obj2 instanceof oci)) {
                    oci ociVar = (oci) obj;
                    throw null;
                } else if ((obj instanceof ocj) && (obj2 instanceof ocj)) {
                    ocj ocjVar = (ocj) obj;
                    throw null;
                } else if (!ogo.i(obj, obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static List aO(Object[] objArr) {
        ogo.e(objArr, "<this>");
        List asList = Arrays.asList(objArr);
        ogo.d(asList, "asList(...)");
        return asList;
    }

    public static void aP(Object[] objArr, Object obj, int i, int i2) {
        ogo.e(objArr, "<this>");
        Arrays.fill(objArr, i, i2, obj);
    }

    public static Object[] aQ(Object[] objArr, int i, int i2) {
        ogo.e(objArr, "<this>");
        aM(i2, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i, i2);
        ogo.d(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static int aR(Object[] objArr) {
        ogo.e(objArr, "<this>");
        return objArr.length - 1;
    }

    public static Object aS(Object[] objArr, int i) {
        ogo.e(objArr, "<this>");
        if (i >= 0 && i < objArr.length) {
            return objArr[i];
        }
        return null;
    }

    public static List aT(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static List aU(Object[] objArr) {
        ogo.e(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            if (length != 1) {
                return aV(objArr);
            }
            return P(objArr[0]);
        }
        return odc.a;
    }

    public static List aV(Object[] objArr) {
        ogo.e(objArr, "<this>");
        ogo.e(objArr, "<this>");
        return new ArrayList(new ocy(objArr, false));
    }

    public static Set aW(Object[] objArr) {
        ogo.e(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return ode.a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(B(length));
        bh(objArr, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0026 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x002b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean aX(Object[] objArr, Object obj) {
        int i;
        ogo.e(objArr, "<this>");
        ogo.e(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length;
            i = 0;
            while (i < length) {
                if (objArr[i] != null) {
                    i++;
                } else if (i >= 0) {
                    return false;
                } else {
                    return true;
                }
            }
            return false;
        }
        int length2 = objArr.length;
        for (int i2 = 0; i2 < length2; i2++) {
            if (ogo.i(obj, objArr[i2])) {
                i = i2;
                if (i >= 0) {
                }
            }
        }
        return false;
    }

    public static void aY(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        ogo.e(bArr, "<this>");
        ogo.e(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void aZ(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        ogo.e(iArr, "<this>");
        ogo.e(iArr2, "destination");
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static boolean aa(Iterable iterable, oft oftVar, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) oftVar.a(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    public static int ab(List list, int i) {
        return O(list) - i;
    }

    public static float ac(Iterable iterable) {
        ogo.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            f += ((Number) it.next()).floatValue();
        }
        return f;
    }

    public static int ad(List list, Object obj) {
        ogo.e(list, "<this>");
        return list.indexOf(obj);
    }

    public static int ae(Iterable iterable) {
        Iterator it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((Number) it.next()).intValue();
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object af(Iterable iterable) {
        ogo.e(iterable, "<this>");
        if (iterable instanceof List) {
            return ag(iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object ag(List list) {
        ogo.e(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object ah(Iterable iterable) {
        ogo.e(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (!list.isEmpty()) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object ai(List list) {
        ogo.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object aj(List list) {
        ogo.e(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(O(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static List ak(Iterable iterable) {
        ogo.e(iterable, "<this>");
        return as(aw(iterable));
    }

    public static List al(Iterable iterable, Iterable iterable2) {
        ogo.e(iterable, "<this>");
        ogo.e(iterable2, "elements");
        Collection Z = Z(iterable2);
        if (Z.isEmpty()) {
            return as(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!Z.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static List am(Collection collection, Iterable iterable) {
        ogo.e(collection, "<this>");
        ogo.e(iterable, "elements");
        if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection.size() + collection2.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        aA(arrayList2, iterable);
        return arrayList2;
    }

    public static List an(Collection collection, Object obj) {
        ogo.e(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List ao(Iterable iterable) {
        ogo.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            if (iterable.size() <= 1) {
                return as(iterable);
            }
            Object[] array = iterable.toArray(new Comparable[0]);
            Comparable[] comparableArr = (Comparable[]) array;
            ogo.e(comparableArr, "<this>");
            if (comparableArr.length > 1) {
                Arrays.sort(comparableArr);
            }
            return aO(array);
        }
        List at = at(iterable);
        V(at);
        return at;
    }

    public static List ap(Iterable iterable, Comparator comparator) {
        ogo.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return as(iterable);
            }
            Object[] array = collection.toArray(new Object[0]);
            ogo.e(array, "<this>");
            if (array.length > 1) {
                Arrays.sort(array, comparator);
            }
            return aO(array);
        }
        List at = at(iterable);
        W(at, comparator);
        return at;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List aq(Iterable iterable, int i) {
        ogo.e(iterable, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return odc.a;
            }
            if (iterable instanceof Collection) {
                if (i >= iterable.size()) {
                    return as(iterable);
                }
                if (i == 1) {
                    return P(af(iterable));
                }
            }
            ArrayList arrayList = new ArrayList(i);
            int i2 = 0;
            for (Object obj : iterable) {
                arrayList.add(obj);
                i2++;
                if (i2 == i) {
                    break;
                }
            }
            return R(arrayList);
        }
        throw new IllegalArgumentException(a.ar(i, "Requested element count ", " is less than zero."));
    }

    public static List ar(List list, int i) {
        if (i >= 0) {
            if (i == 0) {
                return odc.a;
            }
            int size = list.size();
            if (i >= size) {
                return as(list);
            }
            if (i == 1) {
                return P(aj(list));
            }
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
            return arrayList;
        }
        throw new IllegalArgumentException(a.ar(i, "Requested element count ", " is less than zero."));
    }

    public static List as(Iterable iterable) {
        Object next;
        ogo.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return au(collection);
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                return P(next);
            }
            return odc.a;
        }
        return R(at(iterable));
    }

    public static List at(Iterable iterable) {
        ogo.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return au((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        aJ(iterable, arrayList);
        return arrayList;
    }

    public static List au(Collection collection) {
        ogo.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static List av(Iterable iterable, Iterable iterable2) {
        ogo.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(aC(iterable), aC(iterable2)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new ocb(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static Set aw(Iterable iterable) {
        ogo.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        aJ(iterable, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Set ax(Iterable iterable) {
        Object next;
        ogo.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            int size = iterable.size();
            if (size != 0) {
                if (size != 1) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(B(iterable.size()));
                    aJ(iterable, linkedHashSet);
                    return linkedHashSet;
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = iterable.iterator().next();
                }
                return aW(new Object[]{next});
            }
            return ode.a;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        aJ(iterable, linkedHashSet2);
        int size2 = linkedHashSet2.size();
        if (size2 != 0) {
            if (size2 != 1) {
                return linkedHashSet2;
            }
            return aW(new Object[]{linkedHashSet2.iterator().next()});
        }
        return ode.a;
    }

    public static oib ay(Iterable iterable) {
        ogo.e(iterable, "<this>");
        return new oda(iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean az(Iterable iterable, Object obj) {
        int i;
        ogo.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            ogo.e(iterable, "<this>");
            if (iterable instanceof List) {
                i = ((List) iterable).indexOf(obj);
            } else {
                int i2 = 0;
                for (Object obj2 : iterable) {
                    if (i2 < 0) {
                        T();
                    }
                    if (!ogo.i(obj, obj2)) {
                        i2++;
                    } else {
                        i = i2;
                    }
                }
                return false;
            }
            if (i < 0) {
                return false;
            }
            return true;
        }
        return iterable.contains(obj);
    }

    public static final int b(String[] strArr) {
        return strArr.length >> 1;
    }

    public static void ba(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        ogo.e(objArr, "<this>");
        ogo.e(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static /* synthetic */ void bd(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        if ((i3 & 4) != 0) {
            i = 0;
        }
        ba(objArr, objArr2, 0, i, i2);
    }

    public static byte[] be(byte[] bArr, int i) {
        ogo.e(bArr, "<this>");
        aM(i, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, i);
        ogo.d(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static /* synthetic */ String bg(Object[] objArr) {
        ogo.e(objArr, "<this>");
        StringBuilder sb = new StringBuilder();
        ogo.e(objArr, "<this>");
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            ogy.j(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static void bh(Object[] objArr, Collection collection) {
        ogo.e(objArr, "<this>");
        for (Object obj : objArr) {
            collection.add(obj);
        }
    }

    public static paq bi(ByteBuffer byteBuffer, pap papVar) {
        pap papVar2;
        Logger logger = TensorFlowLite.a;
        if (pas.a.b != null) {
            if (!TensorFlowLite.b[0].getAndSet(true)) {
                TensorFlowLite.a.logp(Level.INFO, "org.tensorflow.lite.TensorFlowLite", "getFactory", String.format("TfLiteRuntime.%s: Using application TF Lite runtime client from org.tensorflow.lite", "FROM_APPLICATION_ONLY"));
            }
            Object obj = pas.a.b;
            if (papVar == null) {
                papVar2 = null;
            } else {
                papVar2 = new pap(papVar);
            }
            return new paq(byteBuffer, papVar2);
        }
        throw new IllegalStateException("Couldn't find TensorFlow Lite runtime's InterpreterFactoryImpl class -- make sure your app links in the right TensorFlow Lite runtime. ".concat(String.valueOf(String.format("You should declare a build dependency on org.tensorflow.lite:tensorflow-lite, or call .%s with a value other than TfLiteRuntime.FROM_APPLICATION_ONLY (see docs for %s#%s(TfLiteRuntime)).", "setRuntime", "org.tensorflow.lite.InterpreterApi.Options", "setRuntime"))), (Throwable) pas.a.a);
    }

    public static String bj(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 5) {
                            if (i2 != 6) {
                                if (i2 != 7) {
                                    return "string";
                                }
                                return "byte";
                            }
                            return "short";
                        }
                        return "bool";
                    }
                    return "long";
                }
                return "byte";
            }
            return "int";
        }
        return "float";
    }

    public static /* synthetic */ String bk(int i) {
        switch (i) {
            case 1:
                return "FLOAT32";
            case 2:
                return "INT32";
            case 3:
                return "UINT8";
            case 4:
                return "INT64";
            case Barcode.PRODUCT /* 5 */:
                return "STRING";
            case Barcode.SMS /* 6 */:
                return "BOOL";
            case Barcode.TEXT /* 7 */:
                return "INT16";
            default:
                return "INT8";
        }
    }

    public static int bl(int i) {
        int i2 = i - 1;
        if (i2 == 0 || i2 == 1) {
            return 4;
        }
        if (i2 != 3) {
            if (i2 == 4 || i2 == 5) {
                return -1;
            }
            if (i2 != 6) {
                return 1;
            }
            return 2;
        }
        return 8;
    }

    public static boolean bm(pah pahVar, Path path) {
        if (pahVar.a(path) != FileVisitResult.TERMINATE) {
            return true;
        }
        return false;
    }

    public static final int bn(ozf ozfVar, int i) {
        int i2;
        int length = ozfVar.e.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 <= length) {
                int i4 = i + 1;
                i2 = (i3 + length) >>> 1;
                int i5 = ozfVar.f[i2];
                if (i5 < i4) {
                    i3 = i2 + 1;
                } else if (i5 <= i4) {
                    break;
                } else {
                    length = i2 - 1;
                }
            } else {
                i2 = (-i3) - 1;
                break;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }

    public static final String bo(byte[] bArr) {
        ogo.e(bArr, "<this>");
        return new String(bArr, oin.a);
    }

    public static final byte[] bp(String str) {
        ogo.e(str, "<this>");
        byte[] bytes = str.getBytes(oin.a);
        ogo.d(bytes, "getBytes(...)");
        return bytes;
    }

    public static final oyk br(ozg ozgVar) {
        ogo.e(ozgVar, "<this>");
        return new oza(ozgVar);
    }

    public static final oym bs(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i + i;
                bArr[i] = (byte) ((ozm.a(str.charAt(i2)) << 4) + ozm.a(str.charAt(i2 + 1)));
            }
            return new oym(bArr);
        }
        throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
    }

    public static final oym bt(String str) {
        ogo.e(str, "<this>");
        oym oymVar = new oym(bp(str));
        oymVar.d = str;
        return oymVar;
    }

    private static boolean bu(List list, oft oftVar, boolean z) {
        int i;
        if (!(list instanceof RandomAccess)) {
            ogo.c(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            if ((list instanceof ogz) && !(list instanceof oha)) {
                ogy.a(list, "kotlin.collections.MutableIterable");
            }
            return aa(list, oftVar, z);
        }
        int O = O(list);
        if (O >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                Object obj = list.get(i2);
                if (((Boolean) oftVar.a(obj)).booleanValue() != z) {
                    if (i != i2) {
                        list.set(i, obj);
                    }
                    i++;
                }
                if (i2 == O) {
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
        }
        if (i >= list.size()) {
            return false;
        }
        int O2 = O(list);
        if (i > O2) {
            return true;
        }
        while (true) {
            list.remove(O2);
            if (O2 != i) {
                O2--;
            } else {
                return true;
            }
        }
    }

    private final void bv(long j, oyj oyjVar, int i, List list, int i2, int i3, List list2) {
        int i4;
        int i5;
        int i6;
        long j2;
        int i7;
        oyj oyjVar2;
        int i8;
        int i9 = i;
        if (i2 < i3) {
            for (int i10 = i2; i10 < i3; i10++) {
                if (((oym) list.get(i10)).b() < i9) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            oym oymVar = (oym) list.get(i2);
            oym oymVar2 = (oym) list.get(i3 - 1);
            if (i9 == oymVar.b()) {
                int i11 = i2 + 1;
                i5 = i11;
                i4 = ((Number) list2.get(i2)).intValue();
                oymVar = (oym) list.get(i11);
            } else {
                i4 = -1;
                i5 = i2;
            }
            int i12 = i5 + 1;
            if (oymVar.a(i9) != oymVar2.a(i9)) {
                int i13 = 1;
                while (i12 < i3) {
                    if (((oym) list.get(i12 - 1)).a(i9) != ((oym) list.get(i12)).a(i9)) {
                        i13++;
                    }
                    i12++;
                }
                long bw = j + bw(oyjVar) + 2;
                int i14 = i13 + i13;
                oyjVar.K(i13);
                oyjVar.K(i4);
                for (int i15 = i5; i15 < i3; i15++) {
                    byte a = ((oym) list.get(i15)).a(i9);
                    if (i15 == i5 || a != ((oym) list.get(i15 - 1)).a(i9)) {
                        oyjVar.K(a & 255);
                    }
                }
                oyj oyjVar3 = new oyj();
                int i16 = i5;
                while (i16 < i3) {
                    int i17 = i9 + 1;
                    byte a2 = ((oym) list.get(i16)).a(i9);
                    int i18 = i16 + 1;
                    int i19 = i18;
                    while (true) {
                        if (i19 < i3) {
                            if (a2 != ((oym) list.get(i19)).a(i9)) {
                                i6 = i19;
                                break;
                            }
                            i19++;
                        } else {
                            i6 = i3;
                            break;
                        }
                    }
                    if (i18 == i6 && i17 == ((oym) list.get(i16)).b()) {
                        oyjVar.K(((Number) list2.get(i16)).intValue());
                        i8 = i14;
                        j2 = bw;
                        i7 = i6;
                        oyjVar2 = oyjVar3;
                    } else {
                        long j3 = bw + i14;
                        j2 = bw;
                        oyjVar.K(-((int) (j3 + bw(oyjVar3))));
                        i7 = i6;
                        oyjVar2 = oyjVar3;
                        i8 = i14;
                        bv(j3, oyjVar3, i17, list, i16, i7, list2);
                    }
                    i16 = i7;
                    oyjVar3 = oyjVar2;
                    i14 = i8;
                    bw = j2;
                }
                oyjVar.H(oyjVar3);
                return;
            }
            int min = Math.min(oymVar.b(), oymVar2.b());
            int i20 = 0;
            for (int i21 = i9; i21 < min && oymVar.a(i21) == oymVar2.a(i21); i21++) {
                i20++;
            }
            long bw2 = j + bw(oyjVar) + 2;
            long j4 = i20;
            oyjVar.K(-i20);
            oyjVar.K(i4);
            int i22 = i9 + i20;
            while (i9 < i22) {
                oyjVar.K(oymVar.a(i9) & 255);
                i9++;
            }
            if (i12 == i3) {
                if (i22 == ((oym) list.get(i5)).b()) {
                    oyjVar.K(((Number) list2.get(i5)).intValue());
                    return;
                }
                throw new IllegalStateException("Check failed.");
            }
            long j5 = bw2 + j4 + 1;
            oyj oyjVar4 = new oyj();
            oyjVar.K(-((int) (bw(oyjVar4) + j5)));
            bv(j5, oyjVar4, i22, list, i5, i3, list2);
            oyjVar.H(oyjVar4);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    private static final long bw(oyj oyjVar) {
        return oyjVar.b / 4;
    }

    public static final String c(int i, String[] strArr) {
        int i2 = i + i;
        if (i2 >= 0 && i2 < strArr.length) {
            return strArr[i2];
        }
        return null;
    }

    public static final String d(int i, String[] strArr) {
        int i2 = i + i + 1;
        if (i2 >= 0 && i2 < strArr.length) {
            return strArr[i2];
        }
        return null;
    }

    public static final nza e(int i) {
        return new nza(new oyj(), Math.min(1048576, Math.max(4096, i)));
    }

    public static final void f(int i, int i2) {
        if (i >= 0 && i < i2) {
            return;
        }
        throw new IndexOutOfBoundsException(bfn.d(i2, i, "index: ", ", size: "));
    }

    public static final void g(int i, int i2) {
        if (i >= 0 && i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException(bfn.d(i2, i, "index: ", ", size: "));
    }

    public static final void h(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i <= i2) {
                return;
            }
            throw new IllegalArgumentException(bfn.d(i2, i, "fromIndex: ", " > toIndex: "));
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
    }

    public static final int i(int i, int i2) {
        int i3 = i + (i >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if ((-2147483639) + i3 > 0) {
            if (i2 <= 2147483639) {
                return 2147483639;
            }
            return Integer.MAX_VALUE;
        }
        return i3;
    }

    public static final Object j(Throwable th) {
        ogo.e(th, "exception");
        return new occ(th);
    }

    public static final void k(Object obj) {
        if (!(obj instanceof occ)) {
            return;
        }
        throw ((occ) obj).a;
    }

    public static final obx l(oby obyVar, ofi ofiVar) {
        ogo.e(obyVar, "mode");
        int ordinal = obyVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return new oco(ofiVar);
                }
                throw new obz();
            }
            return new oce(ofiVar);
        }
        return new ocf(ofiVar);
    }

    public static final void m(Throwable th, Throwable th2) {
        ogo.e(th, "<this>");
        ogo.e(th2, "exception");
        if (th != th2) {
            ogo.e(th, "cause");
            ogo.e(th2, "exception");
            if (off.a != null && off.a.intValue() < 19) {
                ogo.e(th, "cause");
                ogo.e(th2, "exception");
                Method method = ofe.a;
                if (method != null) {
                    method.invoke(th, th2);
                    return;
                }
                return;
            }
            th.addSuppressed(th2);
        }
    }

    public static final int n(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final int o(int i) {
        return Integer.highestOneBit(ogl.i(i, 1) * 3);
    }

    public static final int p(int i) {
        return Integer.numberOfLeadingZeros(i) + 1;
    }

    public static final int q(Object[] objArr, int i, int i2) {
        int i3;
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            Object obj = objArr[i + i5];
            int i6 = i4 * 31;
            if (obj != null) {
                i3 = obj.hashCode();
            } else {
                i3 = 0;
            }
            i4 = i6 + i3;
        }
        return i4;
    }

    public static final String r(Object[] objArr, int i, int i2, Collection collection) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == collection) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final void s(Object[] objArr, int i) {
        ogo.e(objArr, "<this>");
        objArr[i] = null;
    }

    public static final void t(Object[] objArr, int i, int i2) {
        ogo.e(objArr, "<this>");
        while (i < i2) {
            s(objArr, i);
            i++;
        }
    }

    public static final boolean u(Object[] objArr, int i, int i2, List list) {
        if (i2 != list.size()) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (!ogo.i(objArr[i + i3], list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public static final Object[] v(int i) {
        if (i >= 0) {
            return new Object[i];
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    public static final Object[] w(Object[] objArr, int i) {
        ogo.e(objArr, "<this>");
        Object[] copyOf = Arrays.copyOf(objArr, i);
        ogo.d(copyOf, "copyOf(...)");
        return copyOf;
    }

    public static final Set x(Set set) {
        ((ody) set).b.e();
        if (((ocx) set).a() > 0) {
            return set;
        }
        return ody.a;
    }

    public static final Set y(Object obj) {
        Set singleton = Collections.singleton(obj);
        ogo.d(singleton, "singleton(...)");
        return singleton;
    }

    public static Set z(Set set, Iterable iterable) {
        Integer num;
        int i;
        ogo.e(set, "<this>");
        ogo.e(iterable, "elements");
        ogo.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            num = Integer.valueOf(((Collection) iterable).size());
        } else {
            num = null;
        }
        if (num != null) {
            i = set.size() + num.intValue();
        } else {
            int size = set.size();
            i = size + size;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(B(i));
        linkedHashSet.addAll(set);
        aA(linkedHashSet, iterable);
        return linkedHashSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x00ce, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oyu bq(oym... oymVarArr) {
        int i;
        List aV = aV(oymVarArr);
        V(aV);
        int size = aV.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(-1);
        }
        int length = oymVarArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            oym oymVar = oymVarArr[i3];
            int i5 = i4 + 1;
            int size2 = aV.size();
            aF(aV.size(), size2);
            int i6 = size2 - 1;
            int i7 = 0;
            while (true) {
                if (i7 <= i6) {
                    i = (i7 + i6) >>> 1;
                    int n = n((Comparable) aV.get(i), oymVar);
                    if (n < 0) {
                        i7 = i + 1;
                    } else if (n > 0) {
                        i6 = i - 1;
                    }
                } else {
                    i = -(i7 + 1);
                    break;
                }
            }
            arrayList.set(i, Integer.valueOf(i4));
            i3++;
            i4 = i5;
        }
        if (((oym) aV.get(0)).b() > 0) {
            int i8 = 0;
            while (i8 < aV.size()) {
                oym oymVar2 = (oym) aV.get(i8);
                int i9 = i8 + 1;
                int i10 = i9;
                while (i10 < aV.size()) {
                    oym oymVar3 = (oym) aV.get(i10);
                    if (oymVar3.i(oymVar2)) {
                        if (oymVar3.b() != oymVar2.b()) {
                            if (((Number) arrayList.get(i10)).intValue() > ((Number) arrayList.get(i8)).intValue()) {
                                aV.remove(i10);
                                ((Number) arrayList.remove(i10)).intValue();
                            } else {
                                i10++;
                            }
                        } else {
                            Objects.toString(oymVar3);
                            throw new IllegalArgumentException("duplicate option: ".concat(String.valueOf(oymVar3)));
                        }
                    }
                }
                i8 = i9;
            }
            oyj oyjVar = new oyj();
            bv(0L, oyjVar, 0, aV, 0, aV.size(), arrayList);
            int bw = (int) bw(oyjVar);
            int[] iArr = new int[bw];
            for (int i11 = 0; i11 < bw; i11++) {
                iArr[i11] = oyjVar.f();
            }
            Object[] copyOf = Arrays.copyOf(oymVarArr, oymVarArr.length);
            ogo.d(copyOf, "copyOf(...)");
            return new oyu((oym[]) copyOf, iArr);
        }
        throw new IllegalArgumentException("the empty byte string is not a supported option");
    }
}
