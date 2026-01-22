package defpackage;

import android.accounts.Account;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: hlq  reason: default package */
/* loaded from: classes.dex */
public final class hlq {
    public final Account a;
    public final Set b;
    public final Set c;
    public final String d;
    public final String e;
    public final hok f;
    public Integer g;
    private final Map h;

    public hlq(Account account, Set set, String str, String str2, hok hokVar) {
        Set unmodifiableSet;
        this.a = account;
        if (set == null) {
            unmodifiableSet = Collections.emptySet();
        } else {
            unmodifiableSet = DesugarCollections.unmodifiableSet(set);
        }
        this.b = unmodifiableSet;
        Map emptyMap = Collections.emptyMap();
        this.h = emptyMap;
        this.d = str;
        this.e = str2;
        this.f = hokVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        for (ico icoVar : emptyMap.values()) {
            Object obj = icoVar.a;
            hashSet.addAll(null);
        }
        this.c = DesugarCollections.unmodifiableSet(hashSet);
    }
}
