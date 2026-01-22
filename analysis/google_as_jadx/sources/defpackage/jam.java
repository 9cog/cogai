package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: jam  reason: default package */
/* loaded from: classes.dex */
public final class jam extends jaj {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jam(String str, Set set) {
        super("Connection name/type " + str + " supported more than once by connectionProviders(s): " + set);
        ogo.e(str, "connectionAsString");
    }
}
