package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: ofd  reason: default package */
/* loaded from: classes.dex */
public final class ofd implements Serializable {
    private static final long serialVersionUID = 0;
    private final Class a;

    public ofd(Enum[] enumArr) {
        ogo.e(enumArr, "entries");
        Class<?> componentType = enumArr.getClass().getComponentType();
        ogo.b(componentType);
        this.a = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.a.getEnumConstants();
        ogo.d(enumConstants, "getEnumConstants(...)");
        return ogl.D((Enum[]) enumConstants);
    }
}
