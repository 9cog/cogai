package a9;

import android.content.Context;
import android.graphics.Bitmap;
import j9.g;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import y8.b;
/* loaded from: classes.dex */
public class a extends g<byte[]> {

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<Context> f103b;

    /* renamed from: c  reason: collision with root package name */
    private final String f104c;

    /* renamed from: d  reason: collision with root package name */
    private final b f105d;

    public a(Context context, String str, b bVar) {
        this.f103b = new WeakReference<>(context);
        this.f104c = str;
        this.f105d = bVar;
    }

    byte[] i(Bitmap bitmap, ByteArrayOutputStream byteArrayOutputStream) {
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        bitmap.recycle();
        return byteArray;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: j */
    public byte[] a() {
        Context context = this.f103b.get();
        if (context != null) {
            Bitmap g10 = k9.b.k().g(context, this.f104c);
            if (g10 == null) {
                b9.b e10 = b9.b.e();
                StringBuilder sb = new StringBuilder();
                sb.append("File '");
                String str = this.f104c;
                if (str == null) {
                    str = "null";
                }
                sb.append(str);
                sb.append("' not found or invalid");
                throw e10.c("BitmapResourceDecoder", "BACKGROUND_EXECUTION_EXCEPTION", sb.toString(), "arguments.invalid.bitmap.reference");
            }
            return i(g10, new ByteArrayOutputStream());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: k */
    public byte[] e(byte[] bArr) {
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.g
    /* renamed from: l */
    public void h(byte[] bArr, b9.a aVar) {
        this.f105d.a(bArr, aVar);
    }
}
