package defpackage;

import java.io.Serializable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lnn  reason: default package */
/* loaded from: classes.dex */
public final class lnn extends lnm implements Serializable {
    private static final long serialVersionUID = 0;
    private final Object a;
    private final Object b;
    private final Object c;

    public lnn(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override // defpackage.lnk
    public final Object a() {
        return this.b;
    }

    @Override // defpackage.lnk
    public final Object b() {
        return this.a;
    }

    @Override // defpackage.lnk
    public final Object c() {
        return this.c;
    }
}
