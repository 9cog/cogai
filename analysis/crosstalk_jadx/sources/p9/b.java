package p9;

import android.app.Activity;
import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import android.view.View;
import android.view.ViewGroup;
import f7.j;
import f7.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.g;
import p7.n;
import x6.a;
import y6.c;
/* loaded from: classes.dex */
public final class b implements x6.a, k.c, y6.a {

    /* renamed from: i  reason: collision with root package name */
    public static final a f12702i = new a(null);

    /* renamed from: e  reason: collision with root package name */
    private k f12703e;

    /* renamed from: f  reason: collision with root package name */
    private View f12704f;

    /* renamed from: g  reason: collision with root package name */
    private Activity f12705g;

    /* renamed from: h  reason: collision with root package name */
    private final View.OnDragListener f12706h = new View.OnDragListener() { // from class: p9.a
        @Override // android.view.View.OnDragListener
        public final boolean onDrag(View view, DragEvent dragEvent) {
            boolean b10;
            b10 = b.b(b.this, view, dragEvent);
            return b10;
        }
    };

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(b this$0, View view, DragEvent dragEvent) {
        List f10;
        String str;
        kotlin.jvm.internal.k.e(this$0, "this$0");
        k kVar = this$0.f12703e;
        if (kVar == null) {
            return false;
        }
        int action = dragEvent.getAction();
        if (action != 2) {
            if (action != 3) {
                if (action == 5) {
                    f10 = n.f(Float.valueOf(dragEvent.getX()), Float.valueOf(dragEvent.getY()));
                    str = "entered";
                } else if (action == 6) {
                    f10 = null;
                    str = "exited";
                }
            } else if (Build.VERSION.SDK_INT >= 24) {
                kotlin.jvm.internal.k.b(dragEvent);
                Activity activity = this$0.f12705g;
                kotlin.jvm.internal.k.b(activity);
                this$0.c(dragEvent, kVar, activity);
            }
            return true;
        }
        f10 = n.f(Float.valueOf(dragEvent.getX()), Float.valueOf(dragEvent.getY()));
        str = "updated";
        kVar.c(str, f10);
        return true;
    }

    private final void c(DragEvent dragEvent, k kVar, Activity activity) {
        DragAndDropPermissions requestDragAndDropPermissions;
        Uri uri;
        requestDragAndDropPermissions = activity.requestDragAndDropPermissions(dragEvent);
        if (requestDragAndDropPermissions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int itemCount = dragEvent.getClipData().getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            ClipData.Item itemAt = dragEvent.getClipData().getItemAt(i10);
            if (itemAt != null && (uri = itemAt.getUri()) != null) {
                String uri2 = uri.toString();
                kotlin.jvm.internal.k.d(uri2, "toString(...)");
                arrayList.add(uri2);
            }
        }
        requestDragAndDropPermissions.release();
        kVar.c("performOperation", arrayList);
    }

    @Override // y6.a
    public void onAttachedToActivity(c binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        ViewGroup viewGroup = (ViewGroup) binding.getActivity().findViewById(16908290);
        if (viewGroup == null) {
            Log.e("DesktopDropPlugin", "onAttachedToActivity: can not find android.R.id.content");
            return;
        }
        viewGroup.setOnDragListener(this.f12706h);
        this.f12704f = viewGroup;
        this.f12705g = binding.getActivity();
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b flutterPluginBinding) {
        kotlin.jvm.internal.k.e(flutterPluginBinding, "flutterPluginBinding");
        k kVar = new k(flutterPluginBinding.b(), "desktop_drop");
        this.f12703e = kVar;
        kVar.e(this);
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        View view = this.f12704f;
        if (view != null) {
            view.setOnDragListener(null);
        }
        this.f12705g = null;
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        k kVar = this.f12703e;
        if (kVar != null) {
            kVar.e(null);
        }
    }

    @Override // f7.k.c
    public void onMethodCall(j call, k.d result) {
        kotlin.jvm.internal.k.e(call, "call");
        kotlin.jvm.internal.k.e(result, "result");
        result.notImplemented();
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(c binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
    }
}
