package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: rh  reason: default package */
/* loaded from: classes.dex */
public final class rh {
    public int b;
    public boolean c;
    public final ri d;
    public rh e;
    public rd h;
    public final int i;
    public HashSet a = null;
    public int f = 0;
    int g = Integer.MIN_VALUE;

    public rh(ri riVar, int i) {
        this.d = riVar;
        this.i = i;
    }

    public final int a() {
        if (!this.c) {
            return 0;
        }
        return this.b;
    }

    public final int b() {
        rh rhVar;
        if (this.d.ah == 8) {
            return 0;
        }
        int i = this.g;
        if (i != Integer.MIN_VALUE && (rhVar = this.e) != null && rhVar.d.ah == 8) {
            return i;
        }
        return this.f;
    }

    public final void c(int i, ArrayList arrayList, sb sbVar) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                kr.s(((rh) it.next()).d, i, arrayList, sbVar);
            }
        }
    }

    public final void d() {
        HashSet hashSet;
        rh rhVar = this.e;
        if (rhVar != null && (hashSet = rhVar.a) != null) {
            hashSet.remove(this);
            if (this.e.a.size() == 0) {
                this.e.a = null;
            }
        }
        this.a = null;
        this.e = null;
        this.f = 0;
        this.g = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public final void e(int i) {
        this.b = i;
        this.c = true;
    }

    public final boolean f() {
        rh rhVar;
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            rh rhVar2 = (rh) it.next();
            int i = rhVar2.i - 1;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            rhVar = null;
                        } else {
                            rhVar = rhVar2.d.K;
                        }
                    } else {
                        rhVar = rhVar2.d.J;
                    }
                } else {
                    rhVar = rhVar2.d.M;
                }
            } else {
                rhVar = rhVar2.d.L;
            }
            if (rhVar.h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        HashSet hashSet = this.a;
        if (hashSet == null || hashSet.size() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean h() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public final void i() {
        rd rdVar = this.h;
        if (rdVar == null) {
            this.h = new rd(1);
        } else {
            rdVar.c();
        }
    }

    public final void j(rh rhVar, int i, int i2) {
        if (rhVar == null) {
            d();
            return;
        }
        this.e = rhVar;
        if (rhVar.a == null) {
            rhVar.a = new HashSet();
        }
        HashSet hashSet = this.e.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f = i;
        this.g = i2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.ai);
        sb.append(":");
        switch (this.i) {
            case 2:
                str = "LEFT";
                break;
            case 3:
                str = "TOP";
                break;
            case 4:
                str = "RIGHT";
                break;
            case Barcode.PRODUCT /* 5 */:
                str = "BOTTOM";
                break;
            case Barcode.SMS /* 6 */:
                str = "BASELINE";
                break;
            case Barcode.TEXT /* 7 */:
                str = "CENTER";
                break;
            case 8:
                str = "CENTER_X";
                break;
            default:
                str = "CENTER_Y";
                break;
        }
        sb.append(str);
        return sb.toString();
    }
}
