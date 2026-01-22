package k5;

import java.lang.reflect.Field;
import java.util.Objects;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Field f11177a;

    public b(Field field) {
        Objects.requireNonNull(field);
        this.f11177a = field;
    }

    public String toString() {
        return this.f11177a.toString();
    }
}
