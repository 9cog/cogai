package p7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
/* loaded from: classes.dex */
public class v extends u {
    public static final <T> T A(List<? extends T> list) {
        kotlin.jvm.internal.k.e(list, "<this>");
        int size = list.size();
        if (size != 0) {
            if (size == 1) {
                return list.get(0);
            }
            throw new IllegalArgumentException("List has more than one element.");
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static <T extends Comparable<? super T>> List<T> B(Iterable<? extends T> iterable) {
        List<T> c10;
        List<T> F;
        kotlin.jvm.internal.k.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> G = G(iterable);
            r.j(G);
            return G;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            F = F(iterable);
            return F;
        }
        Object[] array = collection.toArray(new Comparable[0]);
        i.h((Comparable[]) array);
        c10 = i.c(array);
        return c10;
    }

    public static <T> List<T> C(Iterable<? extends T> iterable, int i10) {
        List<T> b10;
        List<T> F;
        List<T> d10;
        kotlin.jvm.internal.k.e(iterable, "<this>");
        int i11 = 0;
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        } else if (i10 == 0) {
            d10 = n.d();
            return d10;
        } else {
            if (iterable instanceof Collection) {
                if (i10 >= ((Collection) iterable).size()) {
                    F = F(iterable);
                    return F;
                } else if (i10 == 1) {
                    b10 = m.b(o(iterable));
                    return b10;
                }
            }
            ArrayList arrayList = new ArrayList(i10);
            for (T t9 : iterable) {
                arrayList.add(t9);
                i11++;
                if (i11 == i10) {
                    break;
                }
            }
            return n.g(arrayList);
        }
    }

    public static final <T, C extends Collection<? super T>> C D(Iterable<? extends T> iterable, C destination) {
        kotlin.jvm.internal.k.e(iterable, "<this>");
        kotlin.jvm.internal.k.e(destination, "destination");
        for (T t9 : iterable) {
            destination.add(t9);
        }
        return destination;
    }

    public static int[] E(Collection<Integer> collection) {
        kotlin.jvm.internal.k.e(collection, "<this>");
        int[] iArr = new int[collection.size()];
        int i10 = 0;
        for (Integer num : collection) {
            iArr[i10] = num.intValue();
            i10++;
        }
        return iArr;
    }

    public static <T> List<T> F(Iterable<? extends T> iterable) {
        List<T> d10;
        List<T> b10;
        List<T> H;
        kotlin.jvm.internal.k.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                d10 = n.d();
                return d10;
            } else if (size != 1) {
                H = H(collection);
                return H;
            } else {
                b10 = m.b(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
                return b10;
            }
        }
        return n.g(G(iterable));
    }

    public static final <T> List<T> G(Iterable<? extends T> iterable) {
        List<T> H;
        kotlin.jvm.internal.k.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            H = H((Collection) iterable);
            return H;
        }
        return (List) D(iterable, new ArrayList());
    }

    public static <T> List<T> H(Collection<? extends T> collection) {
        kotlin.jvm.internal.k.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static <T> Set<T> I(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.k.e(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) D(iterable, new LinkedHashSet());
    }

    public static <T> Set<T> J(Iterable<? extends T> iterable) {
        Set<T> b10;
        int a10;
        kotlin.jvm.internal.k.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                b10 = j0.b();
                return b10;
            } else if (size == 1) {
                return i0.a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
            } else {
                a10 = d0.a(collection.size());
                return (Set) D(iterable, new LinkedHashSet(a10));
            }
        }
        return j0.c((Set) D(iterable, new LinkedHashSet()));
    }

    public static <T, R> List<o7.j<T, R>> K(Iterable<? extends T> iterable, Iterable<? extends R> other) {
        int i10;
        int i11;
        kotlin.jvm.internal.k.e(iterable, "<this>");
        kotlin.jvm.internal.k.e(other, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = other.iterator();
        i10 = o.i(iterable, 10);
        i11 = o.i(other, 10);
        ArrayList arrayList = new ArrayList(Math.min(i10, i11));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(o7.o.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static <T> boolean n(Iterable<? extends T> iterable, T t9) {
        kotlin.jvm.internal.k.e(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(t9) : r(iterable, t9) >= 0;
    }

    public static final <T> T o(Iterable<? extends T> iterable) {
        Object p10;
        kotlin.jvm.internal.k.e(iterable, "<this>");
        if (iterable instanceof List) {
            p10 = p((List) iterable);
            return (T) p10;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T p(List<? extends T> list) {
        kotlin.jvm.internal.k.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static <T> T q(List<? extends T> list) {
        kotlin.jvm.internal.k.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static final <T> int r(Iterable<? extends T> iterable, T t9) {
        kotlin.jvm.internal.k.e(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t9);
        }
        int i10 = 0;
        for (T t10 : iterable) {
            if (i10 < 0) {
                n.h();
            }
            if (kotlin.jvm.internal.k.a(t9, t10)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final <T, A extends Appendable> A s(Iterable<? extends T> iterable, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, y7.l<? super T, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.k.e(iterable, "<this>");
        kotlin.jvm.internal.k.e(buffer, "buffer");
        kotlin.jvm.internal.k.e(separator, "separator");
        kotlin.jvm.internal.k.e(prefix, "prefix");
        kotlin.jvm.internal.k.e(postfix, "postfix");
        kotlin.jvm.internal.k.e(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (T t9 : iterable) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            h8.f.a(buffer, t9, lVar);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final <T> String u(Iterable<? extends T> iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, y7.l<? super T, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.k.e(iterable, "<this>");
        kotlin.jvm.internal.k.e(separator, "separator");
        kotlin.jvm.internal.k.e(prefix, "prefix");
        kotlin.jvm.internal.k.e(postfix, "postfix");
        kotlin.jvm.internal.k.e(truncated, "truncated");
        String sb = ((StringBuilder) s(iterable, new StringBuilder(), separator, prefix, postfix, i10, truncated, lVar)).toString();
        kotlin.jvm.internal.k.d(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }

    public static /* synthetic */ String v(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, y7.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        String str = (i11 & 2) != 0 ? "" : charSequence2;
        String str2 = (i11 & 4) == 0 ? charSequence3 : "";
        int i12 = (i11 & 8) != 0 ? -1 : i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence5 = charSequence4;
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        return u(iterable, charSequence, str, str2, i12, charSequence5, lVar);
    }

    public static <T> T w(List<? extends T> list) {
        int e10;
        kotlin.jvm.internal.k.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        e10 = n.e(list);
        return list.get(e10);
    }

    public static <T extends Comparable<? super T>> T x(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.k.e(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                T next2 = it.next();
                if (next.compareTo(next2) > 0) {
                    next = next2;
                }
            }
            return next;
        }
        return null;
    }

    public static <T> List<T> y(Collection<? extends T> collection, T t9) {
        kotlin.jvm.internal.k.e(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t9);
        return arrayList;
    }

    public static <T> T z(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.k.e(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) A((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            if (it.hasNext()) {
                throw new IllegalArgumentException("Collection has more than one element.");
            }
            return next;
        }
        throw new NoSuchElementException("Collection is empty.");
    }
}
