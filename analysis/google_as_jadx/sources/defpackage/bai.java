package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.LocaleList;
/* compiled from: PG */
/* renamed from: bai  reason: default package */
/* loaded from: classes.dex */
public final class bai extends Paint {
    public bai() {
    }

    @Override // android.graphics.Paint
    public final void setAlpha(int i) {
        super.setAlpha(bfs.e(i));
    }

    public bai(int i) {
        super(i);
    }

    public bai(PorterDuff.Mode mode, byte[] bArr) {
        super(1);
        setXfermode(new PorterDuffXfermode(mode));
    }

    public bai(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public final void setTextLocales(LocaleList localeList) {
    }
}
