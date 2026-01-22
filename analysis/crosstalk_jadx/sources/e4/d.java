package e4;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
/* loaded from: classes.dex */
public interface d {

    /* loaded from: classes.dex */
    public static class b implements TypeEvaluator<e> {

        /* renamed from: b  reason: collision with root package name */
        public static final TypeEvaluator<e> f8380b = new b();

        /* renamed from: a  reason: collision with root package name */
        private final e f8381a = new e();

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public e evaluate(float f10, e eVar, e eVar2) {
            this.f8381a.a(l4.a.c(eVar.f8384a, eVar2.f8384a, f10), l4.a.c(eVar.f8385b, eVar2.f8385b, f10), l4.a.c(eVar.f8386c, eVar2.f8386c, f10));
            return this.f8381a;
        }
    }

    /* loaded from: classes.dex */
    public static class c extends Property<d, e> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<d, e> f8382a = new c("circularReveal");

        private c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public e get(d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(d dVar, e eVar) {
            dVar.setRevealInfo(eVar);
        }
    }

    /* renamed from: e4.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0111d extends Property<d, Integer> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<d, Integer> f8383a = new C0111d("circularRevealScrimColor");

        private C0111d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Integer get(d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(d dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public float f8384a;

        /* renamed from: b  reason: collision with root package name */
        public float f8385b;

        /* renamed from: c  reason: collision with root package name */
        public float f8386c;

        private e() {
        }

        public e(float f10, float f11, float f12) {
            this.f8384a = f10;
            this.f8385b = f11;
            this.f8386c = f12;
        }

        public void a(float f10, float f11, float f12) {
            this.f8384a = f10;
            this.f8385b = f11;
            this.f8386c = f12;
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(e eVar);
}
