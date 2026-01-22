package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: mnn  reason: default package */
/* loaded from: classes.dex */
public final class mnn {
    public static final mnn a = new mnn(null);
    final mqe b = new mqe();
    public boolean c;
    private boolean d;

    private mnn() {
    }

    public static int a(mqr mqrVar, int i, Object obj) {
        int Y = mnh.Y(i);
        if (mqrVar == mqr.GROUP) {
            mop.d((mpk) obj);
            Y += Y;
        }
        mqs mqsVar = mqs.INT;
        int i2 = 4;
        switch (mqrVar.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                i2 = 8;
                break;
            case 1:
                ((Float) obj).floatValue();
                break;
            case 2:
                i2 = mnh.ac(((Long) obj).longValue());
                break;
            case 3:
                i2 = mnh.ac(((Long) obj).longValue());
                break;
            case 4:
                i2 = mnh.L(((Integer) obj).intValue());
                break;
            case Barcode.PRODUCT /* 5 */:
                ((Long) obj).longValue();
                i2 = 8;
                break;
            case Barcode.SMS /* 6 */:
                ((Integer) obj).intValue();
                break;
            case Barcode.TEXT /* 7 */:
                ((Boolean) obj).booleanValue();
                i2 = 1;
                break;
            case 8:
                if (obj instanceof mmy) {
                    i2 = mnh.H((mmy) obj);
                    break;
                } else {
                    i2 = mnh.X((String) obj);
                    break;
                }
            case Barcode.WIFI /* 9 */:
                i2 = ((mpk) obj).getSerializedSize();
                break;
            case Barcode.GEO /* 10 */:
                if (obj instanceof mow) {
                    i2 = mnh.O((mow) obj);
                    break;
                } else {
                    i2 = mnh.Q((mpk) obj);
                    break;
                }
            case Barcode.CALENDAR_EVENT /* 11 */:
                if (obj instanceof mmy) {
                    i2 = mnh.H((mmy) obj);
                    break;
                } else {
                    i2 = mnh.P(((byte[]) obj).length);
                    break;
                }
            case Barcode.DRIVER_LICENSE /* 12 */:
                i2 = mnh.aa(((Integer) obj).intValue());
                break;
            case Barcode.BOARDING_PASS /* 13 */:
                if (obj instanceof mob) {
                    i2 = mnh.L(((mob) obj).a());
                    break;
                } else {
                    i2 = mnh.L(((Integer) obj).intValue());
                    break;
                }
            case 14:
                ((Integer) obj).intValue();
                break;
            case 15:
                ((Long) obj).longValue();
                i2 = 8;
                break;
            case 16:
                i2 = mnh.T(((Integer) obj).intValue());
                break;
            case 17:
                i2 = mnh.V(((Long) obj).longValue());
                break;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return Y + i2;
    }

    public static void g(mnh mnhVar, mqr mqrVar, int i, Object obj) {
        if (mqrVar != mqr.GROUP) {
            mnhVar.A(i, mqrVar.t);
            mqs mqsVar = mqs.INT;
            switch (mqrVar.ordinal()) {
                case 0:
                    mnhVar.aj(((Double) obj).doubleValue());
                    return;
                case 1:
                    mnhVar.al(((Float) obj).floatValue());
                    return;
                case 2:
                    mnhVar.E(((Long) obj).longValue());
                    return;
                case 3:
                    mnhVar.E(((Long) obj).longValue());
                    return;
                case 4:
                    mnhVar.t(((Integer) obj).intValue());
                    return;
                case Barcode.PRODUCT /* 5 */:
                    mnhVar.r(((Long) obj).longValue());
                    return;
                case Barcode.SMS /* 6 */:
                    mnhVar.p(((Integer) obj).intValue());
                    return;
                case Barcode.TEXT /* 7 */:
                    mnhVar.j(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                    return;
                case 8:
                    if (obj instanceof mmy) {
                        mnhVar.n((mmy) obj);
                        return;
                    } else {
                        mnhVar.z((String) obj);
                        return;
                    }
                case Barcode.WIFI /* 9 */:
                    mnhVar.am((mpk) obj);
                    return;
                case Barcode.GEO /* 10 */:
                    mnhVar.v((mpk) obj);
                    return;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    if (obj instanceof mmy) {
                        mnhVar.n((mmy) obj);
                        return;
                    }
                    byte[] bArr = (byte[]) obj;
                    mnhVar.F(bArr, bArr.length);
                    return;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    mnhVar.C(((Integer) obj).intValue());
                    return;
                case Barcode.BOARDING_PASS /* 13 */:
                    if (obj instanceof mob) {
                        mnhVar.t(((mob) obj).a());
                        return;
                    } else {
                        mnhVar.t(((Integer) obj).intValue());
                        return;
                    }
                case 14:
                    mnhVar.p(((Integer) obj).intValue());
                    return;
                case 15:
                    mnhVar.r(((Long) obj).longValue());
                    return;
                case 16:
                    mnhVar.ao(((Integer) obj).intValue());
                    return;
                case 17:
                    mnhVar.aq(((Long) obj).longValue());
                    return;
                default:
                    return;
            }
        }
        mpk mpkVar = (mpk) obj;
        mop.d(mpkVar);
        mnhVar.A(i, 3);
        mnhVar.am(mpkVar);
        mnhVar.A(i, 4);
    }

    public static int j(mnw mnwVar, Object obj) {
        mqr mqrVar = mnwVar.b;
        int i = mnwVar.a;
        if (mnwVar.c) {
            List list = (List) obj;
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += a(mqrVar, i, list.get(i3));
            }
            return i2;
        }
        return a(mqrVar, i, obj);
    }

    private static Object o(Object obj) {
        if (obj instanceof mpp) {
            return ((mpp) obj).a();
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            return bArr2;
        }
        return obj;
    }

    private static boolean p(Map.Entry entry) {
        mnw mnwVar = (mnw) entry.getKey();
        if (mnwVar.a() == mqs.MESSAGE) {
            if (mnwVar.c) {
                List list = (List) entry.getValue();
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (!q(list.get(i))) {
                        return false;
                    }
                }
                return true;
            }
            return q(entry.getValue());
        }
        return true;
    }

    private static boolean q(Object obj) {
        if (obj instanceof mpl) {
            return ((mpl) obj).isInitialized();
        }
        if (obj instanceof mow) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void r(mnw mnwVar, Object obj) {
        boolean z;
        mop.b(obj);
        mqr mqrVar = mqr.DOUBLE;
        mqs mqsVar = mqs.INT;
        switch (mnwVar.b.s.ordinal()) {
            case 0:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(mnwVar.a), mnwVar.b.s, obj.getClass().getName()));
            case 1:
                z = obj instanceof Long;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(mnwVar.a), mnwVar.b.s, obj.getClass().getName()));
            case 2:
                z = obj instanceof Float;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(mnwVar.a), mnwVar.b.s, obj.getClass().getName()));
            case 3:
                z = obj instanceof Double;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(mnwVar.a), mnwVar.b.s, obj.getClass().getName()));
            case 4:
                z = obj instanceof Boolean;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(mnwVar.a), mnwVar.b.s, obj.getClass().getName()));
            case Barcode.PRODUCT /* 5 */:
                z = obj instanceof String;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(mnwVar.a), mnwVar.b.s, obj.getClass().getName()));
            case Barcode.SMS /* 6 */:
                if ((obj instanceof mmy) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(mnwVar.a), mnwVar.b.s, obj.getClass().getName()));
            case Barcode.TEXT /* 7 */:
                if ((obj instanceof Integer) || (obj instanceof mob)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(mnwVar.a), mnwVar.b.s, obj.getClass().getName()));
            case 8:
                if ((obj instanceof mpk) || (obj instanceof mow)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(mnwVar.a), mnwVar.b.s, obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(mnwVar.a), mnwVar.b.s, obj.getClass().getName()));
        }
    }

    public final int b(Map.Entry entry) {
        int Z;
        int Y;
        mnw mnwVar = (mnw) entry.getKey();
        Object value = entry.getValue();
        if (mnwVar.a() == mqs.MESSAGE && !mnwVar.c) {
            if (value instanceof mow) {
                int i = ((mnw) entry.getKey()).a;
                int Y2 = mnh.Y(1);
                Z = Y2 + Y2 + mnh.Z(2, i);
                Y = mnh.N(3, (mow) value);
            } else {
                int i2 = ((mnw) entry.getKey()).a;
                int Y3 = mnh.Y(1);
                Z = Y3 + Y3 + mnh.Z(2, i2);
                Y = mnh.Y(3) + mnh.Q((mpk) value);
            }
            return Z + Y;
        }
        return j(mnwVar, value);
    }

    /* renamed from: c */
    public final mnn clone() {
        mnn mnnVar = new mnn();
        int i = this.b.b;
        for (int i2 = 0; i2 < i; i2++) {
            mqb mqbVar = (mqb) this.b.d(i2);
            mnnVar.m((mnw) mqbVar.a, mqbVar.b);
        }
        for (Map.Entry entry : this.b.a()) {
            mnnVar.m((mnw) entry.getKey(), entry.getValue());
        }
        mnnVar.d = this.d;
        return mnnVar;
    }

    public final Iterator d() {
        if (h()) {
            return Collections.emptyIterator();
        }
        if (this.d) {
            return new mov(this.b.entrySet().iterator());
        }
        return this.b.entrySet().iterator();
    }

    public final void e() {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        if (this.c) {
            return;
        }
        int i = this.b.b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((mqb) this.b.d(i2)).b;
            if (obj instanceof mnz) {
                ((mnz) obj).makeImmutable();
            }
        }
        for (Map.Entry entry : this.b.a()) {
            Object value = entry.getValue();
            if (value instanceof mnz) {
                ((mnz) value).makeImmutable();
            }
        }
        mqe mqeVar = this.b;
        if (!mqeVar.d) {
            for (int i3 = 0; i3 < mqeVar.b; i3++) {
                Map.Entry d = mqeVar.d(i3);
                mqb mqbVar = (mqb) d;
                if (((mnw) mqbVar.a).c) {
                    d.setValue(DesugarCollections.unmodifiableList((List) mqbVar.b));
                }
            }
            for (Map.Entry entry2 : mqeVar.a()) {
                if (((mnw) entry2.getKey()).c) {
                    entry2.setValue(DesugarCollections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!mqeVar.d) {
            if (mqeVar.c.isEmpty()) {
                unmodifiableMap = Collections.emptyMap();
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(mqeVar.c);
            }
            mqeVar.c = unmodifiableMap;
            if (mqeVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.emptyMap();
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(mqeVar.e);
            }
            mqeVar.e = unmodifiableMap2;
            mqeVar.d = true;
        }
        this.c = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mnn)) {
            return false;
        }
        return this.b.equals(((mnn) obj).b);
    }

    public final void f(Map.Entry entry) {
        mnw mnwVar = (mnw) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof mow;
        if (mnwVar.c) {
            if (!z) {
                Object k = k(mnwVar);
                List list = (List) value;
                int size = list.size();
                if (k == null) {
                    k = new ArrayList(size);
                }
                List list2 = (List) k;
                for (int i = 0; i < size; i++) {
                    list2.add(o(list.get(i)));
                }
                this.b.put(mnwVar, k);
                return;
            }
            throw new IllegalStateException("Lazy fields can not be repeated");
        } else if (mnwVar.a() == mqs.MESSAGE) {
            Object k2 = k(mnwVar);
            if (k2 == null) {
                this.b.put(mnwVar, o(value));
                if (z) {
                    this.d = true;
                }
            } else if (!z) {
                if (!(k2 instanceof mpp)) {
                    mpj builder = ((mpk) k2).toBuilder();
                    ((mns) builder).q((mnz) ((mpk) value));
                    this.b.put(mnwVar, builder.m());
                    return;
                }
                mpp mppVar = (mpp) k2;
                mpp mppVar2 = (mpp) value;
                throw new UnsupportedOperationException();
            } else {
                mow mowVar = (mow) value;
                throw null;
            }
        } else if (!z) {
            this.b.put(mnwVar, o(value));
        } else {
            throw new IllegalStateException("Lazy fields must be message-valued");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean h() {
        return this.b.isEmpty();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final boolean i() {
        int i = this.b.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (!p(this.b.d(i2))) {
                return false;
            }
        }
        for (Map.Entry entry : this.b.a()) {
            if (!p(entry)) {
                return false;
            }
        }
        return true;
    }

    public final Object k(mnw mnwVar) {
        Object obj = this.b.get(mnwVar);
        if (!(obj instanceof mow)) {
            return obj;
        }
        mow mowVar = (mow) obj;
        throw null;
    }

    public final void l(mnw mnwVar, Object obj) {
        List list;
        if (mnwVar.c) {
            r(mnwVar, obj);
            Object k = k(mnwVar);
            if (k == null) {
                list = new ArrayList();
                this.b.put(mnwVar, list);
            } else {
                list = (List) k;
            }
            list.add(obj);
            return;
        }
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public final void m(mnw mnwVar, Object obj) {
        if (mnwVar.c) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Object obj2 = list.get(i);
                    r(mnwVar, obj2);
                    arrayList.add(obj2);
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            r(mnwVar, obj);
        }
        if (obj instanceof mow) {
            this.d = true;
        }
        this.b.put(mnwVar, obj);
    }

    public final boolean n(mnw mnwVar) {
        if (!mnwVar.c) {
            if (this.b.get(mnwVar) != null) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    private mnn(byte[] bArr) {
        e();
        e();
    }
}
