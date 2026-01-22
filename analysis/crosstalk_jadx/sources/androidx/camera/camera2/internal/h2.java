package androidx.camera.camera2.internal;

import androidx.camera.core.impl.m2;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class h2 {
    public static List<androidx.camera.core.impl.l2> a(int i10, boolean z9, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f());
        if (i10 == 0 || i10 == 1 || i10 == 3) {
            arrayList.addAll(h());
        }
        if (i10 == 1 || i10 == 3) {
            arrayList.addAll(e());
        }
        if (z9) {
            arrayList.addAll(i());
        }
        if (z10 && i10 == 0) {
            arrayList.addAll(c());
        }
        if (i10 == 3) {
            arrayList.addAll(g());
        }
        return arrayList;
    }

    public static List<androidx.camera.core.impl.l2> b() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.l2 l2Var = new androidx.camera.core.impl.l2();
        m2.b bVar = m2.b.PRIV;
        m2.a aVar = m2.a.MAXIMUM;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var);
        androidx.camera.core.impl.l2 l2Var2 = new androidx.camera.core.impl.l2();
        m2.b bVar2 = m2.b.YUV;
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        arrayList.add(l2Var2);
        androidx.camera.core.impl.l2 l2Var3 = new androidx.camera.core.impl.l2();
        m2.a aVar2 = m2.a.PREVIEW;
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        m2.b bVar3 = m2.b.JPEG;
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar3, aVar));
        arrayList.add(l2Var3);
        androidx.camera.core.impl.l2 l2Var4 = new androidx.camera.core.impl.l2();
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        arrayList.add(l2Var4);
        androidx.camera.core.impl.l2 l2Var5 = new androidx.camera.core.impl.l2();
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        arrayList.add(l2Var5);
        androidx.camera.core.impl.l2 l2Var6 = new androidx.camera.core.impl.l2();
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        m2.a aVar3 = m2.a.RECORD;
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar, aVar3));
        arrayList.add(l2Var6);
        androidx.camera.core.impl.l2 l2Var7 = new androidx.camera.core.impl.l2();
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar, aVar3));
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar2, aVar3));
        arrayList.add(l2Var7);
        androidx.camera.core.impl.l2 l2Var8 = new androidx.camera.core.impl.l2();
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar, aVar3));
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar3, aVar3));
        arrayList.add(l2Var8);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.l2> c() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.l2 l2Var = new androidx.camera.core.impl.l2();
        m2.b bVar = m2.b.PRIV;
        m2.a aVar = m2.a.PREVIEW;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        m2.a aVar2 = m2.a.MAXIMUM;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        arrayList.add(l2Var);
        androidx.camera.core.impl.l2 l2Var2 = new androidx.camera.core.impl.l2();
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        m2.b bVar2 = m2.b.YUV;
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        arrayList.add(l2Var2);
        androidx.camera.core.impl.l2 l2Var3 = new androidx.camera.core.impl.l2();
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        arrayList.add(l2Var3);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.l2> d() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.l2 l2Var = new androidx.camera.core.impl.l2();
        m2.b bVar = m2.b.YUV;
        m2.a aVar = m2.a.s1440p;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var);
        androidx.camera.core.impl.l2 l2Var2 = new androidx.camera.core.impl.l2();
        m2.b bVar2 = m2.b.PRIV;
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        arrayList.add(l2Var2);
        androidx.camera.core.impl.l2 l2Var3 = new androidx.camera.core.impl.l2();
        m2.b bVar3 = m2.b.JPEG;
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar3, aVar));
        arrayList.add(l2Var3);
        androidx.camera.core.impl.l2 l2Var4 = new androidx.camera.core.impl.l2();
        m2.a aVar2 = m2.a.s720p;
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar3, aVar));
        arrayList.add(l2Var4);
        androidx.camera.core.impl.l2 l2Var5 = new androidx.camera.core.impl.l2();
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar3, aVar));
        arrayList.add(l2Var5);
        androidx.camera.core.impl.l2 l2Var6 = new androidx.camera.core.impl.l2();
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var6);
        androidx.camera.core.impl.l2 l2Var7 = new androidx.camera.core.impl.l2();
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        arrayList.add(l2Var7);
        androidx.camera.core.impl.l2 l2Var8 = new androidx.camera.core.impl.l2();
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var8);
        androidx.camera.core.impl.l2 l2Var9 = new androidx.camera.core.impl.l2();
        l2Var9.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var9.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        arrayList.add(l2Var9);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.l2> e() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.l2 l2Var = new androidx.camera.core.impl.l2();
        m2.b bVar = m2.b.PRIV;
        m2.a aVar = m2.a.PREVIEW;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        m2.a aVar2 = m2.a.MAXIMUM;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        arrayList.add(l2Var);
        androidx.camera.core.impl.l2 l2Var2 = new androidx.camera.core.impl.l2();
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        m2.b bVar2 = m2.b.YUV;
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        arrayList.add(l2Var2);
        androidx.camera.core.impl.l2 l2Var3 = new androidx.camera.core.impl.l2();
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        arrayList.add(l2Var3);
        androidx.camera.core.impl.l2 l2Var4 = new androidx.camera.core.impl.l2();
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        l2Var4.a(androidx.camera.core.impl.m2.a(m2.b.JPEG, aVar2));
        arrayList.add(l2Var4);
        androidx.camera.core.impl.l2 l2Var5 = new androidx.camera.core.impl.l2();
        m2.a aVar3 = m2.a.VGA;
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar2, aVar3));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        arrayList.add(l2Var5);
        androidx.camera.core.impl.l2 l2Var6 = new androidx.camera.core.impl.l2();
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar2, aVar3));
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        arrayList.add(l2Var6);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.l2> f() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.l2 l2Var = new androidx.camera.core.impl.l2();
        m2.b bVar = m2.b.PRIV;
        m2.a aVar = m2.a.MAXIMUM;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var);
        androidx.camera.core.impl.l2 l2Var2 = new androidx.camera.core.impl.l2();
        m2.b bVar2 = m2.b.JPEG;
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        arrayList.add(l2Var2);
        androidx.camera.core.impl.l2 l2Var3 = new androidx.camera.core.impl.l2();
        m2.b bVar3 = m2.b.YUV;
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar3, aVar));
        arrayList.add(l2Var3);
        androidx.camera.core.impl.l2 l2Var4 = new androidx.camera.core.impl.l2();
        m2.a aVar2 = m2.a.PREVIEW;
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        arrayList.add(l2Var4);
        androidx.camera.core.impl.l2 l2Var5 = new androidx.camera.core.impl.l2();
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar3, aVar2));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        arrayList.add(l2Var5);
        androidx.camera.core.impl.l2 l2Var6 = new androidx.camera.core.impl.l2();
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        arrayList.add(l2Var6);
        androidx.camera.core.impl.l2 l2Var7 = new androidx.camera.core.impl.l2();
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar3, aVar2));
        arrayList.add(l2Var7);
        androidx.camera.core.impl.l2 l2Var8 = new androidx.camera.core.impl.l2();
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar3, aVar2));
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        arrayList.add(l2Var8);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.l2> g() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.l2 l2Var = new androidx.camera.core.impl.l2();
        m2.b bVar = m2.b.PRIV;
        m2.a aVar = m2.a.PREVIEW;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        m2.a aVar2 = m2.a.VGA;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        m2.b bVar2 = m2.b.YUV;
        m2.a aVar3 = m2.a.MAXIMUM;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar2, aVar3));
        m2.b bVar3 = m2.b.RAW;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar3, aVar3));
        arrayList.add(l2Var);
        androidx.camera.core.impl.l2 l2Var2 = new androidx.camera.core.impl.l2();
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        l2Var2.a(androidx.camera.core.impl.m2.a(m2.b.JPEG, aVar3));
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar3, aVar3));
        arrayList.add(l2Var2);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.l2> h() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.l2 l2Var = new androidx.camera.core.impl.l2();
        m2.b bVar = m2.b.PRIV;
        m2.a aVar = m2.a.PREVIEW;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        m2.a aVar2 = m2.a.RECORD;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        arrayList.add(l2Var);
        androidx.camera.core.impl.l2 l2Var2 = new androidx.camera.core.impl.l2();
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        m2.b bVar2 = m2.b.YUV;
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        arrayList.add(l2Var2);
        androidx.camera.core.impl.l2 l2Var3 = new androidx.camera.core.impl.l2();
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        arrayList.add(l2Var3);
        androidx.camera.core.impl.l2 l2Var4 = new androidx.camera.core.impl.l2();
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar, aVar2));
        m2.b bVar3 = m2.b.JPEG;
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar3, aVar2));
        arrayList.add(l2Var4);
        androidx.camera.core.impl.l2 l2Var5 = new androidx.camera.core.impl.l2();
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar3, aVar2));
        arrayList.add(l2Var5);
        androidx.camera.core.impl.l2 l2Var6 = new androidx.camera.core.impl.l2();
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar2, aVar));
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar3, m2.a.MAXIMUM));
        arrayList.add(l2Var6);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.l2> i() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.l2 l2Var = new androidx.camera.core.impl.l2();
        m2.b bVar = m2.b.RAW;
        m2.a aVar = m2.a.MAXIMUM;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var);
        androidx.camera.core.impl.l2 l2Var2 = new androidx.camera.core.impl.l2();
        m2.b bVar2 = m2.b.PRIV;
        m2.a aVar2 = m2.a.PREVIEW;
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var2);
        androidx.camera.core.impl.l2 l2Var3 = new androidx.camera.core.impl.l2();
        m2.b bVar3 = m2.b.YUV;
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar3, aVar2));
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var3);
        androidx.camera.core.impl.l2 l2Var4 = new androidx.camera.core.impl.l2();
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var4);
        androidx.camera.core.impl.l2 l2Var5 = new androidx.camera.core.impl.l2();
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar3, aVar2));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var5);
        androidx.camera.core.impl.l2 l2Var6 = new androidx.camera.core.impl.l2();
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar3, aVar2));
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar3, aVar2));
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var6);
        androidx.camera.core.impl.l2 l2Var7 = new androidx.camera.core.impl.l2();
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        m2.b bVar4 = m2.b.JPEG;
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar4, aVar));
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var7);
        androidx.camera.core.impl.l2 l2Var8 = new androidx.camera.core.impl.l2();
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar3, aVar2));
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar4, aVar));
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        arrayList.add(l2Var8);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.l2> j() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.l2 l2Var = new androidx.camera.core.impl.l2();
        m2.b bVar = m2.b.PRIV;
        m2.a aVar = m2.a.s1440p;
        l2Var.a(androidx.camera.core.impl.m2.b(bVar, aVar, 4L));
        arrayList.add(l2Var);
        androidx.camera.core.impl.l2 l2Var2 = new androidx.camera.core.impl.l2();
        m2.b bVar2 = m2.b.YUV;
        l2Var2.a(androidx.camera.core.impl.m2.b(bVar2, aVar, 4L));
        arrayList.add(l2Var2);
        androidx.camera.core.impl.l2 l2Var3 = new androidx.camera.core.impl.l2();
        m2.a aVar2 = m2.a.RECORD;
        l2Var3.a(androidx.camera.core.impl.m2.b(bVar, aVar2, 3L));
        arrayList.add(l2Var3);
        androidx.camera.core.impl.l2 l2Var4 = new androidx.camera.core.impl.l2();
        l2Var4.a(androidx.camera.core.impl.m2.b(bVar2, aVar2, 3L));
        arrayList.add(l2Var4);
        androidx.camera.core.impl.l2 l2Var5 = new androidx.camera.core.impl.l2();
        m2.b bVar3 = m2.b.JPEG;
        m2.a aVar3 = m2.a.MAXIMUM;
        l2Var5.a(androidx.camera.core.impl.m2.b(bVar3, aVar3, 2L));
        arrayList.add(l2Var5);
        androidx.camera.core.impl.l2 l2Var6 = new androidx.camera.core.impl.l2();
        l2Var6.a(androidx.camera.core.impl.m2.b(bVar2, aVar3, 2L));
        arrayList.add(l2Var6);
        androidx.camera.core.impl.l2 l2Var7 = new androidx.camera.core.impl.l2();
        m2.a aVar4 = m2.a.PREVIEW;
        l2Var7.a(androidx.camera.core.impl.m2.b(bVar, aVar4, 1L));
        l2Var7.a(androidx.camera.core.impl.m2.b(bVar3, aVar3, 2L));
        arrayList.add(l2Var7);
        androidx.camera.core.impl.l2 l2Var8 = new androidx.camera.core.impl.l2();
        l2Var8.a(androidx.camera.core.impl.m2.b(bVar, aVar4, 1L));
        l2Var8.a(androidx.camera.core.impl.m2.b(bVar2, aVar3, 2L));
        arrayList.add(l2Var8);
        androidx.camera.core.impl.l2 l2Var9 = new androidx.camera.core.impl.l2();
        l2Var9.a(androidx.camera.core.impl.m2.b(bVar, aVar4, 1L));
        l2Var9.a(androidx.camera.core.impl.m2.b(bVar, aVar2, 3L));
        arrayList.add(l2Var9);
        androidx.camera.core.impl.l2 l2Var10 = new androidx.camera.core.impl.l2();
        l2Var10.a(androidx.camera.core.impl.m2.b(bVar, aVar4, 1L));
        l2Var10.a(androidx.camera.core.impl.m2.b(bVar2, aVar2, 3L));
        arrayList.add(l2Var10);
        androidx.camera.core.impl.l2 l2Var11 = new androidx.camera.core.impl.l2();
        l2Var11.a(androidx.camera.core.impl.m2.b(bVar, aVar4, 1L));
        l2Var11.a(androidx.camera.core.impl.m2.b(bVar2, aVar4, 1L));
        arrayList.add(l2Var11);
        androidx.camera.core.impl.l2 l2Var12 = new androidx.camera.core.impl.l2();
        l2Var12.a(androidx.camera.core.impl.m2.b(bVar, aVar4, 1L));
        l2Var12.a(androidx.camera.core.impl.m2.b(bVar, aVar2, 3L));
        l2Var12.a(androidx.camera.core.impl.m2.b(bVar3, aVar2, 2L));
        arrayList.add(l2Var12);
        androidx.camera.core.impl.l2 l2Var13 = new androidx.camera.core.impl.l2();
        l2Var13.a(androidx.camera.core.impl.m2.b(bVar, aVar4, 1L));
        l2Var13.a(androidx.camera.core.impl.m2.b(bVar2, aVar2, 3L));
        l2Var13.a(androidx.camera.core.impl.m2.b(bVar3, aVar2, 2L));
        arrayList.add(l2Var13);
        androidx.camera.core.impl.l2 l2Var14 = new androidx.camera.core.impl.l2();
        l2Var14.a(androidx.camera.core.impl.m2.b(bVar, aVar4, 1L));
        l2Var14.a(androidx.camera.core.impl.m2.b(bVar2, aVar4, 1L));
        l2Var14.a(androidx.camera.core.impl.m2.b(bVar3, aVar3, 2L));
        arrayList.add(l2Var14);
        return arrayList;
    }

    public static List<androidx.camera.core.impl.l2> k() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.l2 l2Var = new androidx.camera.core.impl.l2();
        m2.b bVar = m2.b.YUV;
        m2.a aVar = m2.a.ULTRA_MAXIMUM;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        m2.b bVar2 = m2.b.PRIV;
        m2.a aVar2 = m2.a.PREVIEW;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        m2.a aVar3 = m2.a.RECORD;
        l2Var.a(androidx.camera.core.impl.m2.a(bVar2, aVar3));
        arrayList.add(l2Var);
        androidx.camera.core.impl.l2 l2Var2 = new androidx.camera.core.impl.l2();
        m2.b bVar3 = m2.b.JPEG;
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar3, aVar));
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var2.a(androidx.camera.core.impl.m2.a(bVar2, aVar3));
        arrayList.add(l2Var2);
        androidx.camera.core.impl.l2 l2Var3 = new androidx.camera.core.impl.l2();
        m2.b bVar4 = m2.b.RAW;
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar4, aVar));
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var3.a(androidx.camera.core.impl.m2.a(bVar2, aVar3));
        arrayList.add(l2Var3);
        androidx.camera.core.impl.l2 l2Var4 = new androidx.camera.core.impl.l2();
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        m2.a aVar4 = m2.a.MAXIMUM;
        l2Var4.a(androidx.camera.core.impl.m2.a(bVar3, aVar4));
        arrayList.add(l2Var4);
        androidx.camera.core.impl.l2 l2Var5 = new androidx.camera.core.impl.l2();
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar3, aVar));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var5.a(androidx.camera.core.impl.m2.a(bVar3, aVar4));
        arrayList.add(l2Var5);
        androidx.camera.core.impl.l2 l2Var6 = new androidx.camera.core.impl.l2();
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar4, aVar));
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var6.a(androidx.camera.core.impl.m2.a(bVar3, aVar4));
        arrayList.add(l2Var6);
        androidx.camera.core.impl.l2 l2Var7 = new androidx.camera.core.impl.l2();
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var7.a(androidx.camera.core.impl.m2.a(bVar, aVar4));
        arrayList.add(l2Var7);
        androidx.camera.core.impl.l2 l2Var8 = new androidx.camera.core.impl.l2();
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar3, aVar));
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var8.a(androidx.camera.core.impl.m2.a(bVar, aVar4));
        arrayList.add(l2Var8);
        androidx.camera.core.impl.l2 l2Var9 = new androidx.camera.core.impl.l2();
        l2Var9.a(androidx.camera.core.impl.m2.a(bVar4, aVar));
        l2Var9.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var9.a(androidx.camera.core.impl.m2.a(bVar, aVar4));
        arrayList.add(l2Var9);
        androidx.camera.core.impl.l2 l2Var10 = new androidx.camera.core.impl.l2();
        l2Var10.a(androidx.camera.core.impl.m2.a(bVar, aVar));
        l2Var10.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var10.a(androidx.camera.core.impl.m2.a(bVar4, aVar4));
        arrayList.add(l2Var10);
        androidx.camera.core.impl.l2 l2Var11 = new androidx.camera.core.impl.l2();
        l2Var11.a(androidx.camera.core.impl.m2.a(bVar3, aVar));
        l2Var11.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var11.a(androidx.camera.core.impl.m2.a(bVar4, aVar4));
        arrayList.add(l2Var11);
        androidx.camera.core.impl.l2 l2Var12 = new androidx.camera.core.impl.l2();
        l2Var12.a(androidx.camera.core.impl.m2.a(bVar4, aVar));
        l2Var12.a(androidx.camera.core.impl.m2.a(bVar2, aVar2));
        l2Var12.a(androidx.camera.core.impl.m2.a(bVar4, aVar4));
        arrayList.add(l2Var12);
        return arrayList;
    }
}
