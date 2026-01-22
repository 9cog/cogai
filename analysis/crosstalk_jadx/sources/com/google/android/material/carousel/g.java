package com.google.android.material.carousel;

import com.google.android.material.carousel.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final f f7362a;

    /* renamed from: b  reason: collision with root package name */
    private final List<f> f7363b;

    /* renamed from: c  reason: collision with root package name */
    private final List<f> f7364c;

    /* renamed from: d  reason: collision with root package name */
    private final float[] f7365d;

    /* renamed from: e  reason: collision with root package name */
    private final float[] f7366e;

    /* renamed from: f  reason: collision with root package name */
    private final float f7367f;

    /* renamed from: g  reason: collision with root package name */
    private final float f7368g;

    private g(f fVar, List<f> list, List<f> list2) {
        this.f7362a = fVar;
        this.f7363b = Collections.unmodifiableList(list);
        this.f7364c = Collections.unmodifiableList(list2);
        float f10 = list.get(list.size() - 1).c().f7356a - fVar.c().f7356a;
        this.f7367f = f10;
        float f11 = fVar.j().f7356a - list2.get(list2.size() - 1).j().f7356a;
        this.f7368g = f11;
        this.f7365d = m(f10, list, true);
        this.f7366e = m(f11, list2, false);
    }

    private f a(List<f> list, float f10, float[] fArr) {
        float[] o10 = o(list, f10, fArr);
        return list.get((int) (o10[0] > 0.5f ? o10[2] : o10[1]));
    }

    private static int b(f fVar, float f10) {
        for (int i10 = fVar.i(); i10 < fVar.g().size(); i10++) {
            if (f10 == fVar.g().get(i10).f7358c) {
                return i10;
            }
        }
        return fVar.g().size() - 1;
    }

    private static int c(f fVar) {
        for (int i10 = 0; i10 < fVar.g().size(); i10++) {
            if (!fVar.g().get(i10).f7360e) {
                return i10;
            }
        }
        return -1;
    }

    private static int d(f fVar, float f10) {
        for (int b10 = fVar.b() - 1; b10 >= 0; b10--) {
            if (f10 == fVar.g().get(b10).f7358c) {
                return b10;
            }
        }
        return 0;
    }

    private static int e(f fVar) {
        for (int size = fVar.g().size() - 1; size >= 0; size--) {
            if (!fVar.g().get(size).f7360e) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g f(b bVar, f fVar) {
        return new g(fVar, p(bVar, fVar), n(bVar, fVar));
    }

    private static float[] m(float f10, List<f> list, boolean z9) {
        int size = list.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            f fVar = list.get(i11);
            f fVar2 = list.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z9 ? fVar2.c().f7356a - fVar.c().f7356a : fVar.j().f7356a - fVar2.j().f7356a) / f10);
            i10++;
        }
        return fArr;
    }

    private static List<f> n(b bVar, f fVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(fVar);
        int e10 = e(fVar);
        if (!r(bVar, fVar) && e10 != -1) {
            int i10 = e10 - fVar.i();
            float a10 = bVar.f() ? bVar.a() : bVar.b();
            float f10 = fVar.c().f7357b - (fVar.c().f7359d / 2.0f);
            float f11 = 0.0f;
            if (i10 <= 0 && fVar.h().f7361f > 0.0f) {
                arrayList.add(u(fVar, f10 - fVar.h().f7361f, a10));
                return arrayList;
            }
            int i11 = 0;
            while (i11 < i10) {
                f fVar2 = (f) arrayList.get(arrayList.size() - 1);
                int i12 = e10 - i11;
                float f12 = f11 + fVar.g().get(i12).f7361f;
                int i13 = i12 + 1;
                arrayList.add(t(fVar2, e10, i13 < fVar.g().size() ? d(fVar2, fVar.g().get(i13).f7358c) + 1 : 0, f10 - f12, fVar.b() + i11 + 1, fVar.i() + i11 + 1, a10));
                i11++;
                f11 = f12;
            }
        }
        return arrayList;
    }

    private static float[] o(List<f> list, float f10, float[] fArr) {
        int size = list.size();
        float f11 = fArr[0];
        int i10 = 1;
        while (i10 < size) {
            float f12 = fArr[i10];
            if (f10 <= f12) {
                return new float[]{y3.a.b(0.0f, 1.0f, f11, f12, f10), (float) (i10 - 1), i10};
            }
            i10++;
            f11 = f12;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    private static List<f> p(b bVar, f fVar) {
        int i10;
        ArrayList arrayList = new ArrayList();
        arrayList.add(fVar);
        int c10 = c(fVar);
        if (!q(fVar) && c10 != -1) {
            int b10 = fVar.b() - c10;
            float a10 = bVar.f() ? bVar.a() : bVar.b();
            float f10 = fVar.c().f7357b - (fVar.c().f7359d / 2.0f);
            float f11 = 0.0f;
            if (b10 <= 0 && fVar.a().f7361f > 0.0f) {
                arrayList.add(u(fVar, f10 + fVar.a().f7361f, a10));
                return arrayList;
            }
            int i11 = 0;
            while (i11 < b10) {
                f fVar2 = (f) arrayList.get(arrayList.size() - 1);
                int i12 = c10 + i11;
                int size = fVar.g().size() - 1;
                float f12 = f11 + fVar.g().get(i12).f7361f;
                arrayList.add(t(fVar2, c10, i12 - 1 >= 0 ? b(fVar2, fVar.g().get(i10).f7358c) - 1 : size, f10 + f12, (fVar.b() - i11) - 1, (fVar.i() - i11) - 1, a10));
                i11++;
                f11 = f12;
            }
        }
        return arrayList;
    }

    private static boolean q(f fVar) {
        return fVar.a().f7357b - (fVar.a().f7359d / 2.0f) >= 0.0f && fVar.a() == fVar.d();
    }

    private static boolean r(b bVar, f fVar) {
        int b10 = bVar.b();
        if (bVar.f()) {
            b10 = bVar.a();
        }
        return fVar.h().f7357b + (fVar.h().f7359d / 2.0f) <= ((float) b10) && fVar.h() == fVar.k();
    }

    private static f s(List<f> list, float f10, float[] fArr) {
        float[] o10 = o(list, f10, fArr);
        return f.l(list.get((int) o10[1]), list.get((int) o10[2]), o10[0]);
    }

    private static f t(f fVar, int i10, int i11, float f10, int i12, int i13, float f11) {
        ArrayList arrayList = new ArrayList(fVar.g());
        arrayList.add(i11, (f.c) arrayList.remove(i10));
        f.b bVar = new f.b(fVar.f(), f11);
        int i14 = 0;
        while (i14 < arrayList.size()) {
            f.c cVar = (f.c) arrayList.get(i14);
            float f12 = cVar.f7359d;
            bVar.e(f10 + (f12 / 2.0f), cVar.f7358c, f12, i14 >= i12 && i14 <= i13, cVar.f7360e, cVar.f7361f);
            f10 += cVar.f7359d;
            i14++;
        }
        return bVar.h();
    }

    private static f u(f fVar, float f10, float f11) {
        return t(fVar, 0, 0, f10, fVar.b(), fVar.i(), f11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f g() {
        return this.f7362a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f h() {
        List<f> list = this.f7364c;
        return list.get(list.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<Integer, f> i(int i10, int i11, int i12, boolean z9) {
        float f10 = this.f7362a.f();
        HashMap hashMap = new HashMap();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i13 >= i10) {
                break;
            }
            int i15 = z9 ? (i10 - i13) - 1 : i13;
            if (i15 * f10 * (z9 ? -1 : 1) > i12 - this.f7368g || i13 >= i10 - this.f7364c.size()) {
                Integer valueOf = Integer.valueOf(i15);
                List<f> list = this.f7364c;
                hashMap.put(valueOf, list.get(u0.a.c(i14, 0, list.size() - 1)));
                i14++;
            }
            i13++;
        }
        int i16 = 0;
        for (int i17 = i10 - 1; i17 >= 0; i17--) {
            int i18 = z9 ? (i10 - i17) - 1 : i17;
            if (i18 * f10 * (z9 ? -1 : 1) < i11 + this.f7367f || i17 < this.f7363b.size()) {
                Integer valueOf2 = Integer.valueOf(i18);
                List<f> list2 = this.f7363b;
                hashMap.put(valueOf2, list2.get(u0.a.c(i16, 0, list2.size() - 1)));
                i16++;
            }
        }
        return hashMap;
    }

    public f j(float f10, float f11, float f12) {
        return k(f10, f11, f12, false);
    }

    f k(float f10, float f11, float f12, boolean z9) {
        float b10;
        List<f> list;
        float[] fArr;
        float f13 = this.f7367f + f11;
        float f14 = f12 - this.f7368g;
        if (f10 < f13) {
            b10 = y3.a.b(1.0f, 0.0f, f11, f13, f10);
            list = this.f7363b;
            fArr = this.f7365d;
        } else if (f10 <= f14) {
            return this.f7362a;
        } else {
            b10 = y3.a.b(0.0f, 1.0f, f14, f12, f10);
            list = this.f7364c;
            fArr = this.f7366e;
        }
        return z9 ? a(list, b10, fArr) : s(list, b10, fArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f l() {
        List<f> list = this.f7363b;
        return list.get(list.size() - 1);
    }
}
