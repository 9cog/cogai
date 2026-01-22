package defpackage;

import android.graphics.Matrix;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kke  reason: default package */
/* loaded from: classes.dex */
public final class kke extends khi {
    final /* synthetic */ kkl a;

    public kke(kkl kklVar) {
        this.a = kklVar;
    }

    @Override // defpackage.khi
    public final Matrix a(float f, Matrix matrix, Matrix matrix2) {
        this.a.y = f;
        return super.evaluate(f, matrix, matrix2);
    }

    @Override // defpackage.khi, android.animation.TypeEvaluator
    public final /* bridge */ /* synthetic */ Object evaluate(float f, Object obj, Object obj2) {
        return evaluate(f, (Matrix) obj, (Matrix) obj2);
    }
}
