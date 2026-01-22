package v;

import androidx.camera.camera2.internal.compat.j;
import androidx.camera.camera2.internal.compat.x0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import w.h;
import x.p;
import x.r0;
import y.a;
/* loaded from: classes.dex */
public class a implements y.a {

    /* renamed from: a  reason: collision with root package name */
    private final x0 f15678a;

    /* renamed from: f  reason: collision with root package name */
    private int f15683f = 0;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, List<String>> f15680c = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private Set<Set<String>> f15682e = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final List<a.InterfaceC0228a> f15679b = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private List<p> f15681d = new ArrayList();

    public a(x0 x0Var) {
        this.f15678a = x0Var;
        e();
    }

    private void e() {
        try {
            this.f15682e = this.f15678a.e();
        } catch (j unused) {
            r0.c("Camera2CameraCoordinator", "Failed to get concurrent camera ids");
        }
        for (Set<String> set : this.f15682e) {
            ArrayList arrayList = new ArrayList(set);
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                if (!this.f15680c.containsKey(str)) {
                    this.f15680c.put(str, new ArrayList());
                }
                if (!this.f15680c.containsKey(str2)) {
                    this.f15680c.put(str2, new ArrayList());
                }
                this.f15680c.get(str).add((String) arrayList.get(1));
                this.f15680c.get(str2).add((String) arrayList.get(0));
            }
        }
    }

    @Override // y.a
    public int a() {
        return this.f15683f;
    }

    @Override // y.a
    public void b(a.InterfaceC0228a interfaceC0228a) {
        this.f15679b.add(interfaceC0228a);
    }

    @Override // y.a
    public String c(String str) {
        if (this.f15680c.containsKey(str)) {
            for (String str2 : this.f15680c.get(str)) {
                for (p pVar : this.f15681d) {
                    if (str2.equals(h.a(pVar).b())) {
                        return str2;
                    }
                }
            }
            return null;
        }
        return null;
    }

    @Override // y.a
    public void d(int i10) {
        if (i10 != this.f15683f) {
            for (a.InterfaceC0228a interfaceC0228a : this.f15679b) {
                interfaceC0228a.a(this.f15683f, i10);
            }
        }
        if (this.f15683f == 2 && i10 != 2) {
            this.f15681d.clear();
        }
        this.f15683f = i10;
    }
}
