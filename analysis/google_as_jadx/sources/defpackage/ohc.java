package defpackage;

import java.util.Random;
/* compiled from: PG */
/* renamed from: ohc  reason: default package */
/* loaded from: classes.dex */
public final class ohc extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Object initialValue() {
        return new Random();
    }
}
