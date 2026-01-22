package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: llq  reason: default package */
/* loaded from: classes.dex */
final class llq extends llo implements Serializable {
    private static final long serialVersionUID = 0;
    private final Object a;
    private final int b;

    public llq(Object obj, int i) {
        this.a = obj;
        this.b = i;
        hgz.S(i, "count");
    }

    @Override // defpackage.llm
    public final int a() {
        return this.b;
    }

    @Override // defpackage.llm
    public final Object b() {
        return this.a;
    }
}
