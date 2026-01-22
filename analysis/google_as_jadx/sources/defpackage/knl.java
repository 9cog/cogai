package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: knl  reason: default package */
/* loaded from: classes.dex */
public final class knl extends zj {
    private final int a;

    public knl(int i) {
        this.a = i;
    }

    @Override // defpackage.zj
    public final /* bridge */ /* synthetic */ float a(Object obj) {
        float[] fArr = ((knm) obj).h;
        if (fArr != null) {
            return fArr[this.a];
        }
        return 0.0f;
    }

    @Override // defpackage.zj
    public final /* bridge */ /* synthetic */ void b(Object obj, float f) {
        knm knmVar = (knm) obj;
        float[] fArr = knmVar.h;
        if (fArr != null) {
            fArr[this.a] = f;
            knmVar.invalidateSelf();
        }
    }
}
