package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: ogg  reason: default package */
/* loaded from: classes.dex */
final class ogg implements Serializable {
    public static final ogg a = new ogg();

    private ogg() {
    }

    private Object readResolve() {
        return a;
    }
}
