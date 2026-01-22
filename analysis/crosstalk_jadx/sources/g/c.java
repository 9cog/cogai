package g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.provider.MediaStore;
import f.h;
import g.a;
import g.d;
import java.util.List;
import kotlin.jvm.internal.k;
import p7.n;
/* loaded from: classes.dex */
public class c extends g.a<h, List<Uri>> {

    /* renamed from: b  reason: collision with root package name */
    public static final a f8940b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final int f8941a;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public c(int i10) {
        this.f8941a = i10;
        if (!(i10 > 1)) {
            throw new IllegalArgumentException("Max items must be higher than 1".toString());
        }
    }

    @Override // g.a
    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    /* renamed from: d */
    public Intent a(Context context, h input) {
        k.e(context, "context");
        k.e(input, "input");
        d.a aVar = d.f8942a;
        if (aVar.f()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(aVar.c(input.a()));
            if (this.f8941a <= MediaStore.getPickImagesMaxLimit()) {
                intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", this.f8941a);
                return intent;
            }
            throw new IllegalArgumentException("Max items must be less or equals MediaStore.getPickImagesMaxLimit()".toString());
        } else if (aVar.e(context)) {
            ResolveInfo b10 = aVar.b(context);
            if (b10 != null) {
                ActivityInfo activityInfo = b10.activityInfo;
                Intent intent2 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                intent2.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                intent2.setType(aVar.c(input.a()));
                intent2.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", this.f8941a);
                return intent2;
            }
            throw new IllegalStateException("Required value was null.".toString());
        } else if (aVar.d(context)) {
            ResolveInfo a10 = aVar.a(context);
            if (a10 != null) {
                ActivityInfo activityInfo2 = a10.activityInfo;
                Intent intent3 = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
                intent3.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                intent3.putExtra("com.google.android.gms.provider.extra.PICK_IMAGES_MAX", this.f8941a);
                return intent3;
            }
            throw new IllegalStateException("Required value was null.".toString());
        } else {
            Intent intent4 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent4.setType(aVar.c(input.a()));
            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            if (intent4.getType() == null) {
                intent4.setType("*/*");
                intent4.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                return intent4;
            }
            return intent4;
        }
    }

    @Override // g.a
    /* renamed from: e */
    public final a.C0128a<List<Uri>> b(Context context, h input) {
        k.e(context, "context");
        k.e(input, "input");
        return null;
    }

    @Override // g.a
    /* renamed from: f */
    public final List<Uri> c(int i10, Intent intent) {
        List<Uri> d10;
        List<Uri> a10;
        if (!(i10 == -1)) {
            intent = null;
        }
        if (intent == null || (a10 = b.f8939a.a(intent)) == null) {
            d10 = n.d();
            return d10;
        }
        return a10;
    }
}
