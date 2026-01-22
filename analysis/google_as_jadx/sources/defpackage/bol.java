package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: bol  reason: default package */
/* loaded from: classes.dex */
public abstract class bol {
    public static final bol d = new nqj(null, null, null, null, null).w();

    public static final bol e(String str) {
        nqj nqjVar = new nqj(null, null, null, null, null);
        nqjVar.z(Optional.of(str));
        return nqjVar.w();
    }

    public abstract lgy a();

    public abstract Optional b();

    public lgq c() {
        throw null;
    }

    public boolean d() {
        throw null;
    }

    public final lhz f() {
        return a().keySet();
    }

    public final Optional g(boa boaVar) {
        return Optional.ofNullable((boh) a().get(boaVar));
    }
}
