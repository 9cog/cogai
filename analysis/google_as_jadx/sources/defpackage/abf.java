package defpackage;

import androidx.lifecycle.OnLifecycleEvent;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: abf  reason: default package */
/* loaded from: classes.dex */
public final class abf {
    public static final abf a = new abf();
    private static final Map c = new HashMap();
    public static final Map b = new HashMap();

    private abf() {
    }

    public static final aas b(Constructor constructor, Object obj) {
        try {
            Object newInstance = constructor.newInstance(obj);
            ogo.d(newInstance, "{\n            constructo…tance(`object`)\n        }");
            return (aas) newInstance;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    private static final boolean c(Class cls) {
        if (cls != null && abb.class.isAssignableFrom(cls)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bd, code lost:
        if (r4.booleanValue() != false) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Class cls) {
        Constructor<?> constructor;
        String str;
        Integer num = (Integer) c.get(cls);
        if (num == null) {
            int i = 1;
            if (cls.getCanonicalName() != null) {
                ArrayList arrayList = null;
                try {
                    Package r2 = cls.getPackage();
                    String canonicalName = cls.getCanonicalName();
                    if (r2 != null) {
                        str = r2.getName();
                    } else {
                        str = "";
                    }
                    ogo.d(str, "fullPackage");
                    if (str.length() != 0) {
                        ogo.d(canonicalName, "name");
                        canonicalName = canonicalName.substring(str.length() + 1);
                        ogo.d(canonicalName, "this as java.lang.String).substring(startIndex)");
                    }
                    ogo.d(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                    ogo.e(canonicalName, "className");
                    String concat = String.valueOf(ogy.M(canonicalName, ".", "_")).concat("_LifecycleAdapter");
                    if (str.length() != 0) {
                        concat = str + '.' + concat;
                    }
                    Class<?> cls2 = Class.forName(concat);
                    ogo.c(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
                    constructor = cls2.getDeclaredConstructor(cls);
                    if (!constructor.isAccessible()) {
                        constructor.setAccessible(true);
                    }
                } catch (ClassNotFoundException unused) {
                    constructor = null;
                } catch (NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
                if (constructor != null) {
                    b.put(cls, obr.N(constructor));
                } else {
                    aao aaoVar = aao.a;
                    Boolean bool = (Boolean) aaoVar.b.get(cls);
                    int i2 = 0;
                    if (bool == null) {
                        Method[] c2 = aaoVar.c(cls);
                        for (Method method : c2) {
                            if (((OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class)) != null) {
                                aaoVar.a(cls, c2);
                                break;
                            }
                        }
                        aaoVar.b.put(cls, false);
                        Class superclass = cls.getSuperclass();
                        if (c(superclass)) {
                            ogo.d(superclass, "superclass");
                            if (a(superclass) != 1) {
                                Object obj = b.get(superclass);
                                ogo.b(obj);
                                arrayList = new ArrayList((Collection) obj);
                            }
                        }
                        Class<?>[] interfaces = cls.getInterfaces();
                        ogo.d(interfaces, "klass.interfaces");
                        int length = interfaces.length;
                        while (true) {
                            if (i2 < length) {
                                Class<?> cls3 = interfaces[i2];
                                if (c(cls3)) {
                                    ogo.d(cls3, "intrface");
                                    if (a(cls3) == 1) {
                                        break;
                                    }
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    Object obj2 = b.get(cls3);
                                    ogo.b(obj2);
                                    arrayList.addAll((Collection) obj2);
                                }
                                i2++;
                            } else if (arrayList != null) {
                                b.put(cls, arrayList);
                            }
                        }
                    }
                }
                i = 2;
            }
            c.put(cls, Integer.valueOf(i));
            return i;
        }
        return num.intValue();
    }
}
