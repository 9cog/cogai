package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: owz  reason: default package */
/* loaded from: classes.dex */
final class owz implements InvocationHandler {
    public boolean a;
    public String b;
    private final List c;

    public owz(List list) {
        this.c = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        ogo.e(obj, "proxy");
        ogo.e(method, "method");
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (ogo.i(name, "supports") && ogo.i(Boolean.TYPE, returnType)) {
            return true;
        }
        if (ogo.i(name, "unsupported") && ogo.i(Void.TYPE, returnType)) {
            this.a = true;
            return null;
        } else if (ogo.i(name, "protocols") && objArr.length == 0) {
            return this.c;
        } else {
            if ((ogo.i(name, "selectProtocol") || ogo.i(name, "select")) && ogo.i(String.class, returnType) && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    ogo.c(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list = (List) obj2;
                    int size = list.size();
                    if (size >= 0) {
                        int i = 0;
                        while (true) {
                            Object obj3 = list.get(i);
                            ogo.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            if (this.c.contains(str)) {
                                this.b = str;
                                return str;
                            } else if (i == size) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    String str2 = (String) this.c.get(0);
                    this.b = str2;
                    return str2;
                }
            }
            if ((ogo.i(name, "protocolSelected") || ogo.i(name, "selected")) && objArr.length == 1) {
                Object obj4 = objArr[0];
                ogo.c(obj4, "null cannot be cast to non-null type kotlin.String");
                this.b = (String) obj4;
                return null;
            }
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
    }
}
