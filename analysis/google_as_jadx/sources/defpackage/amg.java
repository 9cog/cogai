package defpackage;

import java.util.Objects;
/* compiled from: PG */
/* renamed from: amg  reason: default package */
/* loaded from: classes.dex */
public abstract class amg {
    /* JADX INFO: Access modifiers changed from: protected */
    public static final String b(Object obj) {
        Objects.toString(obj);
        return "Ratio must be in range (0.0, 1.0). Use SplitType.expandContainers() instead of 0 or 1. value: ".concat(obj.toString());
    }

    public abstract Object a();
}
