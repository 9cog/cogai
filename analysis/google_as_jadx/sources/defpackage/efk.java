package defpackage;

import java.util.Objects;
/* compiled from: PG */
/* renamed from: efk  reason: default package */
/* loaded from: classes.dex */
public final class efk implements efm {
    private final Object a;

    public efk(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.efm
    public final String a(boolean z) {
        Object obj = this.a;
        Objects.toString(obj);
        return "- ".concat(String.valueOf(obj));
    }
}
