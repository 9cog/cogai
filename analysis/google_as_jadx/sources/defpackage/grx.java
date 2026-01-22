package defpackage;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemProperties;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import j$.util.Collection;
import j$.util.Optional;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.ToIntFunction;
/* compiled from: PG */
/* renamed from: grx  reason: default package */
/* loaded from: classes.dex */
public final class grx {
    private static gvn a;

    public static gvn a() {
        gvn gvnVar;
        if (a == null) {
            String str = SystemProperties.get("ro.build.characteristics", "");
            gvn gvnVar2 = gvn.PHONE;
            String[] split = str.split(",");
            pv pvVar = new pv();
            Collections.addAll(pvVar, split);
            gvn[] values = gvn.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    gvnVar = values[i];
                    if (pvVar.contains(gvnVar.d)) {
                        break;
                    }
                    i++;
                } else {
                    gvnVar = gvn.PHONE;
                    break;
                }
            }
            a = gvnVar;
        }
        return a;
    }

    public static mfm b(Rect rect, Rect rect2) {
        if (rect2.bottom != 0.0d && rect2.right != 0.0d) {
            mns createBuilder = mfm.a.createBuilder();
            float f = rect.top;
            float f2 = rect2.bottom;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            float f3 = f / f2;
            mfm mfmVar = (mfm) createBuilder.b;
            mfmVar.b |= 1;
            mfmVar.c = f3;
            float f4 = rect.left;
            float f5 = rect2.right;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            float f6 = f4 / f5;
            mfm mfmVar2 = (mfm) createBuilder.b;
            mfmVar2.b |= 2;
            mfmVar2.d = f6;
            float f7 = rect.bottom;
            float f8 = rect2.bottom;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            float f9 = f7 / f8;
            mfm mfmVar3 = (mfm) createBuilder.b;
            mfmVar3.b |= 4;
            mfmVar3.e = f9;
            float f10 = rect.right;
            float f11 = rect2.right;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            float f12 = f10 / f11;
            mfm mfmVar4 = (mfm) createBuilder.b;
            mfmVar4.b |= 8;
            mfmVar4.f = f12;
            return (mfm) createBuilder.m();
        }
        return mfm.a;
    }

    public static Optional c(brb brbVar, Function function) {
        return Optional.ofNullable(function.apply(brbVar));
    }

    public static int d(hdg hdgVar) {
        return ((Integer) c(hdgVar.b, new gzi(4)).orElse(0)).intValue();
    }

    public static mfm e(bqq bqqVar, hdg hdgVar) {
        gzb gzbVar = (gzb) bqqVar.f(hdgVar, gzb.a);
        if (gzbVar == null) {
            return mfm.a;
        }
        return gzbVar.b;
    }

    public static Optional f(hdg hdgVar) {
        if (hdgVar == null) {
            return Optional.empty();
        }
        return c(hdgVar.b, new gzi(6));
    }

    public static Optional g(hdg hdgVar) {
        return Optional.ofNullable(hdgVar.d());
    }

    public static /* synthetic */ String h(int i) {
        if (i != 1) {
            if (i != 2) {
                return "null";
            }
            return "ZERO_STATE";
        }
        return "DEFAULT";
    }

    public static void i(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void j(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException((String) obj);
    }

    public static void k(Handler handler) {
        String str;
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            if (myLooper != null) {
                str = myLooper.getThread().getName();
            } else {
                str = "null current looper";
            }
            String name = handler.getLooper().getThread().getName();
            throw new IllegalStateException("Must be called on " + name + " thread, but got " + str + ".");
        }
    }

    public static void l(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalStateException((String) obj);
    }

    public static void m(String str) {
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    public static void n(Object obj) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException("null reference");
    }

    public static final String o(List list, Object obj) {
        StringBuilder sb = new StringBuilder(100);
        sb.append(obj.getClass().getSimpleName());
        sb.append('{');
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append((String) list.get(i));
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public static final void p(String str, Object obj, List list) {
        String valueOf = String.valueOf(obj);
        list.add(str + "=" + valueOf);
    }

    public static hjp q(Status status) {
        if (status.c != null) {
            return new hjx(status);
        }
        return new hjp(status);
    }

    public static void r(Status status, ico icoVar) {
        s(status, null, icoVar);
    }

    public static void s(Status status, Object obj, ico icoVar) {
        if (status.b()) {
            ((hph) icoVar.a).g(obj);
        } else {
            icoVar.d(q(status));
        }
    }

    public static Rect t(bdy bdyVar) {
        return new Rect(0, 0, bdyVar.f(), bdyVar.e());
    }

    public static Rect u(icq icqVar, hdg hdgVar) {
        int d = d(hdgVar);
        int intValue = ((Integer) c(hdgVar.b, new gzi(3)).orElse(0)).intValue();
        List h = icqVar.h(hdgVar);
        int sum = Collection.EL.stream(h).map(new gzi(1)).mapToInt(new ToIntFunction() { // from class: gzj
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                if (r1 != 0) {
                    return ((Integer) obj).intValue();
                }
                return ((Integer) obj).intValue();
            }
        }).sum();
        int sum2 = Collection.EL.stream(h).map(new gzi(0)).mapToInt(new ToIntFunction() { // from class: gzj
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                if (r1 != 0) {
                    return ((Integer) obj).intValue();
                }
                return ((Integer) obj).intValue();
            }
        }).sum();
        return new Rect(sum2, sum, d + sum2, intValue + sum);
    }
}
