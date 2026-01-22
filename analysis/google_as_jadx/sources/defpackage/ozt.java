package defpackage;

import j$.util.Objects;
/* compiled from: PG */
/* renamed from: ozt  reason: default package */
/* loaded from: classes.dex */
public enum ozt {
    CR("\r"),
    CRLF("\r\n"),
    LF("\n");
    
    public final String d;

    ozt(String str) {
        this.d = (String) Objects.requireNonNull(str, "lineSeparator");
    }
}
