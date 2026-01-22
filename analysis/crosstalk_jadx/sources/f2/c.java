package f2;

import f7.k;
/* loaded from: classes.dex */
public class c implements u {

    /* renamed from: a  reason: collision with root package name */
    private k.d f8754a;

    public c(k.d dVar) {
        this.f8754a = dVar;
    }

    @Override // f2.u
    public void a(e2.b bVar) {
        this.f8754a.error(bVar.toString(), bVar.i(), null);
    }

    @Override // f2.u
    public void b(boolean z9) {
        this.f8754a.success(Boolean.valueOf(z9));
    }
}
