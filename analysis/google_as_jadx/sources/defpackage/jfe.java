package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jfe  reason: default package */
/* loaded from: classes.dex */
public final class jfe implements jeo {
    private final ico a;

    public jfe(ico icoVar) {
        this.a = icoVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    @Override // defpackage.jeo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(oei oeiVar) {
        jfb jfbVar;
        int i;
        jfe jfeVar;
        int i2;
        Iterator it;
        if (oeiVar instanceof jfb) {
            jfbVar = (jfb) oeiVar;
            int i3 = jfbVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jfbVar.e = i3 - Integer.MIN_VALUE;
                Object obj = jfbVar.c;
                i = jfbVar.e;
                if (i == 0) {
                    if (i == 1) {
                        int i4 = jfbVar.b;
                        Object obj2 = jfbVar.a;
                        jfeVar = jfbVar.f;
                        obr.k(obj);
                        i2 = i4 + ((Number) obj).intValue();
                        it = obj2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    jfeVar = this;
                    i2 = 0;
                    it = ((Map) ((ojc) this.a.a).a).values().iterator();
                }
                if (it.hasNext()) {
                    return new Integer(i2);
                }
                jfa jfaVar = (jfa) it.next();
                jfbVar.f = jfeVar;
                jfbVar.a = it;
                jfbVar.b = i2;
                jfbVar.e = 1;
                throw null;
            }
        }
        jfbVar = new jfb(this, oeiVar);
        Object obj3 = jfbVar.c;
        i = jfbVar.e;
        if (i == 0) {
        }
        if (it.hasNext()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    @Override // defpackage.jeo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, long j2, oei oeiVar) {
        jfc jfcVar;
        int i;
        jfe jfeVar;
        int i2;
        Iterator it;
        if (oeiVar instanceof jfc) {
            jfcVar = (jfc) oeiVar;
            int i3 = jfcVar.g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jfcVar.g = i3 - Integer.MIN_VALUE;
                Object obj = jfcVar.e;
                i = jfcVar.g;
                if (i == 0) {
                    if (i == 1) {
                        int i4 = jfcVar.d;
                        j2 = jfcVar.c;
                        j = jfcVar.b;
                        Object obj2 = jfcVar.a;
                        jfeVar = jfcVar.h;
                        obr.k(obj);
                        i2 = i4 + ((Number) obj).intValue();
                        it = obj2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    jfeVar = this;
                    i2 = 0;
                    it = ((Map) ((ojc) this.a.a).a).values().iterator();
                }
                if (it.hasNext()) {
                    return new Integer(i2);
                }
                jfa jfaVar = (jfa) it.next();
                jfcVar.h = jfeVar;
                jfcVar.a = it;
                jfcVar.b = j;
                jfcVar.c = j2;
                jfcVar.d = i2;
                jfcVar.g = 1;
                throw null;
            }
        }
        jfcVar = new jfc(this, oeiVar);
        Object obj3 = jfcVar.e;
        i = jfcVar.g;
        if (i == 0) {
        }
        if (it.hasNext()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.Collection, java.lang.Object] */
    @Override // defpackage.jeo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(long j, Set set, oei oeiVar) {
        jfd jfdVar;
        int i;
        Object arrayList;
        Iterator it;
        if (oeiVar instanceof jfd) {
            jfdVar = (jfd) oeiVar;
            int i2 = jfdVar.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jfdVar.g = i2 - Integer.MIN_VALUE;
                Object obj = jfdVar.e;
                i = jfdVar.g;
                if (i == 0) {
                    if (i == 1) {
                        j = jfdVar.d;
                        ?? r5 = jfdVar.c;
                        Object obj2 = jfdVar.b;
                        arrayList = jfdVar.a;
                        jfe jfeVar = jfdVar.h;
                        obr.k(obj);
                        r5.add(new Integer(((Number) obj).intValue()));
                        this = jfeVar;
                        it = obj2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    Collection values = ((Map) ((ojc) this.a.a).a).values();
                    arrayList = new ArrayList(obr.aC(values));
                    it = values.iterator();
                }
                if (it.hasNext()) {
                    return ocn.a;
                }
                jfa jfaVar = (jfa) it.next();
                jfdVar.h = this;
                jfdVar.a = arrayList;
                jfdVar.b = it;
                jfdVar.c = arrayList;
                jfdVar.d = j;
                jfdVar.g = 1;
                throw null;
            }
        }
        jfdVar = new jfd(this, oeiVar);
        Object obj3 = jfdVar.e;
        i = jfdVar.g;
        if (i == 0) {
        }
        if (it.hasNext()) {
        }
    }

    @Override // defpackage.jeo
    public final Object d(Set set, oei oeiVar) {
        return ocn.a;
    }
}
