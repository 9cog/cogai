package defpackage;

import java.util.Random;
/* compiled from: PG */
/* renamed from: lpa  reason: default package */
/* loaded from: classes.dex */
final class lpa extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Object initialValue() {
        return new Random();
    }
}
