package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: erc  reason: default package */
/* loaded from: classes.dex */
public final class erc {
    public final String a;
    public final int b;
    public final int c;
    public final Object d;
    public Object e;

    public erc(int i, int i2, String str, String str2) {
        this.b = i;
        this.c = i2;
        this.d = str;
        this.a = str2;
    }

    public erc(String str, int i, int i2) {
        this.d = new ArrayList();
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public erc(String str, bpy bpyVar) {
        this.d = new ArrayList();
        this.a = str;
        this.e = bpyVar;
        this.b = -1;
        this.c = -1;
    }
}
