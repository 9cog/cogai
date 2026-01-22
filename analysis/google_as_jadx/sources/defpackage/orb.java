package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: orb  reason: default package */
/* loaded from: classes.dex */
public final class orb {
    private static final int a = c(Throwable.class, -1);
    private static final oqv b;

    static {
        oqv oqvVar;
        try {
            if (orc.a) {
                oqvVar = osa.a;
            } else {
                oqvVar = oqq.a;
            }
        } catch (Throwable unused) {
            oqvVar = osa.a;
        }
        b = oqvVar;
    }

    public static final Throwable a(Throwable th) {
        Object j;
        if (th instanceof ojy) {
            try {
                j = ((ojy) th).a();
            } catch (Throwable th2) {
                j = obr.j(th2);
            }
            if (true == (j instanceof occ)) {
                j = null;
            }
            return (Throwable) j;
        }
        return (Throwable) b.a(th.getClass()).a(th);
    }

    public static final oft b(Class cls) {
        Object obj;
        oft oftVar;
        int i;
        ocb ocbVar;
        ora oraVar = ora.a;
        if (a == c(cls, 0)) {
            Constructor<?>[] constructors = cls.getConstructors();
            int length = constructors.length;
            ArrayList arrayList = new ArrayList(length);
            int i2 = 0;
            while (true) {
                obj = null;
                if (i2 >= length) {
                    break;
                }
                Constructor<?> constructor = constructors[i2];
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                int length2 = parameterTypes.length;
                if (length2 != 0) {
                    if (length2 != 1) {
                        if (length2 != 2) {
                            ocbVar = new ocb(null, -1);
                        } else if (ogo.i(parameterTypes[0], String.class) && ogo.i(parameterTypes[1], Throwable.class)) {
                            ocbVar = new ocb(new oqz(new oqz(constructor, 1), 4), 3);
                        } else {
                            ocbVar = new ocb(null, -1);
                        }
                    } else {
                        Class<?> cls2 = parameterTypes[0];
                        if (ogo.i(cls2, String.class)) {
                            ocbVar = new ocb(new oqz(new oqz(constructor, 0), 4), 2);
                        } else if (ogo.i(cls2, Throwable.class)) {
                            ocbVar = new ocb(new oqz(new oqz(constructor, 2), 4), 1);
                        } else {
                            ocbVar = new ocb(null, -1);
                        }
                    }
                } else {
                    ocbVar = new ocb(new oqz(new oqz(constructor, 3), 4), 0);
                }
                arrayList.add(ocbVar);
                i2++;
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                obj = it.next();
                if (it.hasNext()) {
                    int intValue = ((Number) ((ocb) obj).b).intValue();
                    while (true) {
                        Object next = it.next();
                        int intValue2 = ((Number) ((ocb) next).b).intValue();
                        if (intValue < intValue2) {
                            i = intValue2;
                        } else {
                            i = intValue;
                        }
                        if (intValue < intValue2) {
                            obj = next;
                        }
                        if (!it.hasNext()) {
                            break;
                        }
                        intValue = i;
                    }
                }
            }
            ocb ocbVar2 = (ocb) obj;
            if (ocbVar2 != null && (oftVar = (oft) ocbVar2.a) != null) {
                return oftVar;
            }
        }
        return oraVar;
    }

    private static final int c(Class cls, int i) {
        Object j;
        ogl.A(cls);
        int i2 = 0;
        do {
            try {
                int i3 = 0;
                for (Field field : cls.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        i3++;
                    }
                }
                i2 += i3;
                cls = cls.getSuperclass();
            } catch (Throwable th) {
                j = obr.j(th);
            }
        } while (cls != null);
        j = Integer.valueOf(i2);
        Object valueOf = Integer.valueOf(i);
        if (true == (j instanceof occ)) {
            j = valueOf;
        }
        return ((Number) j).intValue();
    }
}
