package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    Object[] f6843a = new Object[8];

    /* renamed from: b  reason: collision with root package name */
    int f6844b = 0;

    /* renamed from: c  reason: collision with root package name */
    k f6845c;

    public final l a(Object obj, Object obj2) {
        int i10 = this.f6844b + 1;
        Object[] objArr = this.f6843a;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            int i12 = length + (length >> 1) + 1;
            if (i12 < i11) {
                int highestOneBit = Integer.highestOneBit(i11 - 1);
                i12 = highestOneBit + highestOneBit;
            }
            if (i12 < 0) {
                i12 = Integer.MAX_VALUE;
            }
            this.f6843a = Arrays.copyOf(objArr, i12);
        }
        e.a(obj, obj2);
        Object[] objArr2 = this.f6843a;
        int i13 = this.f6844b;
        int i14 = i13 + i13;
        objArr2[i14] = obj;
        objArr2[i14 + 1] = obj2;
        this.f6844b = i13 + 1;
        return this;
    }

    public final m b() {
        k kVar = this.f6845c;
        if (kVar == null) {
            v g10 = v.g(this.f6844b, this.f6843a, this);
            k kVar2 = this.f6845c;
            if (kVar2 == null) {
                return g10;
            }
            throw kVar2.a();
        }
        throw kVar.a();
    }
}
