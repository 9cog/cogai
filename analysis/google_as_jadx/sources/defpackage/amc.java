package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
/* compiled from: PG */
/* renamed from: amc  reason: default package */
/* loaded from: classes.dex */
public final class amc implements InvocationHandler {
    private final ohn a;
    private final oft b;

    public amc(ohn ohnVar, oft oftVar) {
        this.a = ohnVar;
        this.b = oftVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        ogo.e(obj, "obj");
        ogo.e(method, "method");
        boolean z = false;
        if (ogo.i(method.getName(), "accept") && objArr != null && objArr.length == 1) {
            ohn ohnVar = this.a;
            Object obj2 = objArr[0];
            if (ohnVar.d(obj2)) {
                ogo.c(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
                ogo.e(obj2, "parameter");
                this.b.a(obj2);
                return ocn.a;
            }
            throw new ClassCastException("Value cannot be cast to ".concat(String.valueOf(ohnVar.b())));
        } else if (ogo.i(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
            if (obj == objArr[0]) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (ogo.i(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
            return Integer.valueOf(this.b.hashCode());
        } else {
            if (ogo.i(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return this.b.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }
}
