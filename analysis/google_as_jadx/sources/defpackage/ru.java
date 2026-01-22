package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ru  reason: default package */
/* loaded from: classes.dex */
public class ru implements rs {
    public final sc d;
    public int e;
    public int f;
    public rs a = null;
    public boolean b = false;
    public boolean c = false;
    int l = 1;
    int g = 1;
    rv h = null;
    public boolean i = false;
    public final List j = new ArrayList();
    final List k = new ArrayList();

    public ru(sc scVar) {
        this.d = scVar;
    }

    public final void a(rs rsVar) {
        this.j.add(rsVar);
        if (this.i) {
            rsVar.f();
        }
    }

    public final void b() {
        this.k.clear();
        this.j.clear();
        this.i = false;
        this.f = 0;
        this.c = false;
        this.b = false;
    }

    public void c(int i) {
        if (!this.i) {
            this.i = true;
            this.f = i;
            for (rs rsVar : this.j) {
                rsVar.f();
            }
        }
    }

    @Override // defpackage.rs
    public final void f() {
        for (ru ruVar : this.k) {
            if (!ruVar.i) {
                return;
            }
        }
        this.c = true;
        rs rsVar = this.a;
        if (rsVar != null) {
            rsVar.f();
        }
        if (this.b) {
            this.d.f();
            return;
        }
        int i = 0;
        ru ruVar2 = null;
        for (ru ruVar3 : this.k) {
            if (!(ruVar3 instanceof rv)) {
                i++;
                ruVar2 = ruVar3;
            }
        }
        if (ruVar2 != null && i == 1 && ruVar2.i) {
            rv rvVar = this.h;
            if (rvVar != null) {
                if (rvVar.i) {
                    this.e = this.g * rvVar.f;
                } else {
                    return;
                }
            }
            c(ruVar2.f + this.e);
        }
        rs rsVar2 = this.a;
        if (rsVar2 != null) {
            rsVar2.f();
        }
    }

    public final String toString() {
        String str;
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.d.ai);
        sb.append(":");
        switch (this.l) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case Barcode.PRODUCT /* 5 */:
                str = "RIGHT";
                break;
            case Barcode.SMS /* 6 */:
                str = "TOP";
                break;
            case Barcode.TEXT /* 7 */:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append((Object) str);
        sb.append("(");
        if (this.i) {
            obj = Integer.valueOf(this.f);
        } else {
            obj = "unresolved";
        }
        sb.append(obj);
        sb.append(") <t=");
        sb.append(this.k.size());
        sb.append(":d=");
        sb.append(this.j.size());
        sb.append(">");
        return sb.toString();
    }
}
