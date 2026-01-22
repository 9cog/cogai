package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cri  reason: default package */
/* loaded from: classes.dex */
public final class cri extends Exception {
    public final crg a;
    public final crh b;
    public final Optional c;

    public cri(String str, crg crgVar, crh crhVar, Optional optional) {
        super(str);
        this.a = crgVar;
        this.b = crhVar;
        this.c = optional;
    }
}
