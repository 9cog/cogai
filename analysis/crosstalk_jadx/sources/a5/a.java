package a5;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import y4.d;
/* loaded from: classes.dex */
abstract class a<T> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final Type a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        d.d(genericSuperclass instanceof ParameterizedType, "%s isn't parameterized", genericSuperclass);
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
