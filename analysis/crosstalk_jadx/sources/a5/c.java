package a5;

import java.lang.reflect.Type;
/* loaded from: classes.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final y4.b f102a = y4.b.a(", ").b("null");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
