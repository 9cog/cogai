package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
/* compiled from: PG */
/* renamed from: mqa */
/* loaded from: classes.dex */
public final class mqa {
    public static final mqi a;

    static {
        mpt mptVar = mpt.a;
        a = new mqi();
    }

    public static void A(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof mpa) {
                mpa mpaVar = (mpa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < mpaVar.c; i4++) {
                        mpaVar.a(i4);
                        i3 += 8;
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < mpaVar.c) {
                        ((mnh) nzlVar.a).r(mpaVar.a(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < mpaVar.c) {
                    ((mnh) nzlVar.a).q(i, mpaVar.a(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Long) list.get(i6)).longValue();
                    i5 += 8;
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).r(((Long) list.get(i2)).longValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).q(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
            }
        }
    }

    public static void B(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof moa) {
                moa moaVar = (moa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < moaVar.c; i4++) {
                        i3 += mnh.T(moaVar.e(i4));
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < moaVar.c) {
                        ((mnh) nzlVar.a).ao(moaVar.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < moaVar.c) {
                    ((mnh) nzlVar.a).an(i, moaVar.e(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += mnh.T(((Integer) list.get(i6)).intValue());
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).ao(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).an(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void C(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof mpa) {
                mpa mpaVar = (mpa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < mpaVar.c; i4++) {
                        i3 += mnh.V(mpaVar.a(i4));
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < mpaVar.c) {
                        ((mnh) nzlVar.a).aq(mpaVar.a(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < mpaVar.c) {
                    ((mnh) nzlVar.a).ap(i, mpaVar.a(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += mnh.V(((Long) list.get(i6)).longValue());
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).aq(((Long) list.get(i2)).longValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).ap(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
            }
        }
    }

    public static void D(int i, List list, nzl nzlVar) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof moy) {
                moy moyVar = (moy) list;
                while (i2 < list.size()) {
                    Object c = moyVar.c();
                    if (c instanceof String) {
                        ((mnh) nzlVar.a).y(i, (String) c);
                    } else {
                        ((mnh) nzlVar.a).m(i, (mmy) c);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ((mnh) nzlVar.a).y(i, (String) list.get(i2));
                i2++;
            }
        }
    }

    public static void E(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof moa) {
                moa moaVar = (moa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < moaVar.c; i4++) {
                        i3 += mnh.aa(moaVar.e(i4));
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < moaVar.c) {
                        ((mnh) nzlVar.a).C(moaVar.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < moaVar.c) {
                    ((mnh) nzlVar.a).B(i, moaVar.e(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += mnh.aa(((Integer) list.get(i6)).intValue());
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).C(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void F(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof mpa) {
                mpa mpaVar = (mpa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < mpaVar.c; i4++) {
                        i3 += mnh.ac(mpaVar.a(i4));
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < mpaVar.c) {
                        ((mnh) nzlVar.a).E(mpaVar.a(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < mpaVar.c) {
                    ((mnh) nzlVar.a).D(i, mpaVar.a(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += mnh.ac(((Long) list.get(i6)).longValue());
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).E(((Long) list.get(i2)).longValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
            }
        }
    }

    public static int a(List list) {
        return list.size() * 4;
    }

    public static int b(List list) {
        return list.size() * 8;
    }

    public static int c(int i, Object obj, mpz mpzVar) {
        if (obj instanceof mox) {
            return mnh.N(i, (mox) obj);
        }
        return mnh.Y(i) + mnh.R((mpk) obj, mpzVar);
    }

    public static int d(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof moa) {
            moa moaVar = (moa) list;
            i = 0;
            while (i2 < size) {
                i += mnh.T(moaVar.e(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += mnh.T(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int e(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof mpa) {
            mpa mpaVar = (mpa) list;
            i = 0;
            while (i2 < size) {
                i += mnh.V(mpaVar.a(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += mnh.V(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    public static int f(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof moa) {
            moa moaVar = (moa) list;
            i = 0;
            while (i2 < size) {
                i += mnh.aa(moaVar.e(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += mnh.aa(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    public static Object g(Object obj, int i, List list, mod modVar, Object obj2, mqi mqiVar) {
        if (modVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = (Integer) list.get(i3);
                int intValue = num.intValue();
                if (modVar.a(intValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    obj2 = h(obj, i, intValue, obj2, mqiVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = ((Integer) it.next()).intValue();
                if (!modVar.a(intValue2)) {
                    obj2 = h(obj, i, intValue2, obj2, mqiVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    public static Object h(Object obj, int i, int i2, Object obj2, mqi mqiVar) {
        if (obj2 == null) {
            obj2 = mqiVar.b(obj);
        }
        mqiVar.d(obj2, i, i2);
        return obj2;
    }

    public static int i(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * mnh.at(i);
    }

    public static int j(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * mnh.au(i);
    }

    public static /* synthetic */ int k(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof moa) {
            moa moaVar = (moa) list;
            i = 0;
            while (i2 < size) {
                i += mnh.L(moaVar.e(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += mnh.L(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    public static /* synthetic */ int l(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof mpa) {
            mpa mpaVar = (mpa) list;
            i = 0;
            while (i2 < size) {
                i += mnh.ac(mpaVar.a(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += mnh.ac(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    public static void m(Object obj, Object obj2) {
        mnn u = mic.u(obj2);
        if (!u.h()) {
            mnn v = mic.v(obj);
            int i = u.b.b;
            for (int i2 = 0; i2 < i; i2++) {
                v.f(u.b.d(i2));
            }
            for (Map.Entry entry : u.b.a()) {
                v.f(entry);
            }
        }
    }

    public static void n(Object obj, Object obj2) {
        mqj f = mqi.f(obj);
        mqj f2 = mqi.f(obj2);
        if (!mqj.a.equals(f2)) {
            if (mqj.a.equals(f)) {
                int i = f.b + f2.b;
                int[] copyOf = Arrays.copyOf(f.c, i);
                System.arraycopy(f2.c, 0, copyOf, f.b, f2.b);
                Object[] copyOf2 = Arrays.copyOf(f.d, i);
                System.arraycopy(f2.d, 0, copyOf2, f.b, f2.b);
                f = new mqj(i, copyOf, copyOf2, true);
            } else if (!f2.equals(mqj.a)) {
                f.b();
                int i2 = f.b + f2.b;
                f.c(i2);
                System.arraycopy(f2.c, 0, f.c, f.b, f2.b);
                System.arraycopy(f2.d, 0, f.d, f.b, f2.b);
                f.b = i2;
            }
        }
        mqi.g(obj, f);
    }

    public static void o(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof mmq) {
                mmq mmqVar = (mmq) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < mmqVar.b; i4++) {
                        mmqVar.f(i4);
                        i3++;
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < mmqVar.b) {
                        ((mnh) nzlVar.a).j(mmqVar.f(i2) ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < mmqVar.b) {
                    ((mnh) nzlVar.a).l(i, mmqVar.f(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Boolean) list.get(i6)).booleanValue();
                    i5++;
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).j(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).l(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
            }
        }
    }

    public static void p(int i, List list, nzl nzlVar) {
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                ((mnh) nzlVar.a).m(i, (mmy) list.get(i2));
            }
        }
    }

    public static void q(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof mni) {
                mni mniVar = (mni) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < mniVar.c; i4++) {
                        mniVar.e(i4);
                        i3 += 8;
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < mniVar.c) {
                        ((mnh) nzlVar.a).aj(mniVar.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < mniVar.c) {
                    ((mnh) nzlVar.a).ai(i, mniVar.e(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Double) list.get(i6)).doubleValue();
                    i5 += 8;
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).aj(((Double) list.get(i2)).doubleValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).ai(i, ((Double) list.get(i2)).doubleValue());
                    i2++;
                }
            }
        }
    }

    public static void r(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof moa) {
                moa moaVar = (moa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < moaVar.c; i4++) {
                        i3 += mnh.L(moaVar.e(i4));
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < moaVar.c) {
                        ((mnh) nzlVar.a).t(moaVar.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < moaVar.c) {
                    ((mnh) nzlVar.a).s(i, moaVar.e(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += mnh.L(((Integer) list.get(i6)).intValue());
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).t(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).s(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof moa) {
                moa moaVar = (moa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < moaVar.c; i4++) {
                        moaVar.e(i4);
                        i3 += 4;
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < moaVar.c) {
                        ((mnh) nzlVar.a).p(moaVar.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < moaVar.c) {
                    ((mnh) nzlVar.a).o(i, moaVar.e(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).intValue();
                    i5 += 4;
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).p(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).o(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof mpa) {
                mpa mpaVar = (mpa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < mpaVar.c; i4++) {
                        mpaVar.a(i4);
                        i3 += 8;
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < mpaVar.c) {
                        ((mnh) nzlVar.a).r(mpaVar.a(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < mpaVar.c) {
                    ((mnh) nzlVar.a).q(i, mpaVar.a(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Long) list.get(i6)).longValue();
                    i5 += 8;
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).r(((Long) list.get(i2)).longValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).q(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
            }
        }
    }

    public static void u(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof mnp) {
                mnp mnpVar = (mnp) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < mnpVar.d; i4++) {
                        mnpVar.e(i4);
                        i3 += 4;
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < mnpVar.d) {
                        ((mnh) nzlVar.a).al(mnpVar.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < mnpVar.d) {
                    ((mnh) nzlVar.a).ak(i, mnpVar.e(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Float) list.get(i6)).floatValue();
                    i5 += 4;
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).al(((Float) list.get(i2)).floatValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).ak(i, ((Float) list.get(i2)).floatValue());
                    i2++;
                }
            }
        }
    }

    public static void v(int i, List list, nzl nzlVar, mpz mpzVar) {
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                nzlVar.n(i, list.get(i2), mpzVar);
            }
        }
    }

    public static void w(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof moa) {
                moa moaVar = (moa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < moaVar.c; i4++) {
                        i3 += mnh.L(moaVar.e(i4));
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < moaVar.c) {
                        ((mnh) nzlVar.a).t(moaVar.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < moaVar.c) {
                    ((mnh) nzlVar.a).s(i, moaVar.e(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += mnh.L(((Integer) list.get(i6)).intValue());
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).t(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).s(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void x(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof mpa) {
                mpa mpaVar = (mpa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < mpaVar.c; i4++) {
                        i3 += mnh.ac(mpaVar.a(i4));
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < mpaVar.c) {
                        ((mnh) nzlVar.a).E(mpaVar.a(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < mpaVar.c) {
                    ((mnh) nzlVar.a).D(i, mpaVar.a(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += mnh.ac(((Long) list.get(i6)).longValue());
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).E(((Long) list.get(i2)).longValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, nzl nzlVar, mpz mpzVar) {
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                nzlVar.q(i, list.get(i2), mpzVar);
            }
        }
    }

    public static void z(int i, List list, nzl nzlVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            if (list instanceof moa) {
                moa moaVar = (moa) list;
                if (z) {
                    ((mnh) nzlVar.a).A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < moaVar.c; i4++) {
                        moaVar.e(i4);
                        i3 += 4;
                    }
                    ((mnh) nzlVar.a).C(i3);
                    while (i2 < moaVar.c) {
                        ((mnh) nzlVar.a).p(moaVar.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < moaVar.c) {
                    ((mnh) nzlVar.a).o(i, moaVar.e(i2));
                    i2++;
                }
            } else if (z) {
                ((mnh) nzlVar.a).A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).intValue();
                    i5 += 4;
                }
                ((mnh) nzlVar.a).C(i5);
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).p(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ((mnh) nzlVar.a).o(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }
}
