.class public Lx5/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[Ly2/c;

.field public static final b:Ly2/c;

.field public static final c:Ly2/c;

.field public static final d:Ly2/c;

.field public static final e:Ly2/c;

.field public static final f:Ly2/c;

.field public static final g:Ly2/c;

.field public static final h:Ly2/c;

.field public static final i:Ly2/c;

.field public static final j:Ly2/c;

.field public static final k:Ly2/c;

.field public static final l:Ly2/c;

.field public static final m:Ly2/c;

.field public static final n:Ly2/c;

.field public static final o:Ly2/c;

.field public static final p:Ly2/c;

.field public static final q:Ly2/c;

.field public static final r:Ly2/c;

.field public static final s:Ly2/c;

.field public static final t:Ly2/c;

.field public static final u:Ly2/c;

.field public static final v:Ly2/c;

.field private static final w:Lp3/q;

.field private static final x:Lp3/q;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    const/4 v0, 0x0

    new-array v0, v0, [Ly2/c;

    sput-object v0, Lx5/m;->a:[Ly2/c;

    new-instance v0, Ly2/c;

    const-string v1, "vision.barcode"

    const-wide/16 v2, 0x1

    invoke-direct {v0, v1, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v0, Lx5/m;->b:Ly2/c;

    new-instance v1, Ly2/c;

    const-string v4, "vision.custom.ica"

    invoke-direct {v1, v4, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v1, Lx5/m;->c:Ly2/c;

    new-instance v4, Ly2/c;

    const-string v5, "vision.face"

    invoke-direct {v4, v5, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v4, Lx5/m;->d:Ly2/c;

    new-instance v5, Ly2/c;

    const-string v6, "vision.ica"

    invoke-direct {v5, v6, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v5, Lx5/m;->e:Ly2/c;

    new-instance v6, Ly2/c;

    const-string v7, "vision.ocr"

    invoke-direct {v6, v7, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v6, Lx5/m;->f:Ly2/c;

    new-instance v7, Ly2/c;

    const-string v8, "mlkit.ocr.chinese"

    invoke-direct {v7, v8, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v7, Lx5/m;->g:Ly2/c;

    new-instance v7, Ly2/c;

    const-string v8, "mlkit.ocr.common"

    invoke-direct {v7, v8, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v7, Lx5/m;->h:Ly2/c;

    new-instance v7, Ly2/c;

    const-string v8, "mlkit.ocr.devanagari"

    invoke-direct {v7, v8, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v7, Lx5/m;->i:Ly2/c;

    new-instance v7, Ly2/c;

    const-string v8, "mlkit.ocr.japanese"

    invoke-direct {v7, v8, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v7, Lx5/m;->j:Ly2/c;

    new-instance v7, Ly2/c;

    const-string v8, "mlkit.ocr.korean"

    invoke-direct {v7, v8, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v7, Lx5/m;->k:Ly2/c;

    new-instance v7, Ly2/c;

    const-string v8, "mlkit.langid"

    invoke-direct {v7, v8, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v7, Lx5/m;->l:Ly2/c;

    new-instance v8, Ly2/c;

    const-string v9, "mlkit.nlclassifier"

    invoke-direct {v8, v9, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v8, Lx5/m;->m:Ly2/c;

    new-instance v9, Ly2/c;

    const-string v10, "tflite_dynamite"

    invoke-direct {v9, v10, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v9, Lx5/m;->n:Ly2/c;

    new-instance v11, Ly2/c;

    const-string v12, "mlkit.barcode.ui"

    invoke-direct {v11, v12, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v11, Lx5/m;->o:Ly2/c;

    new-instance v12, Ly2/c;

    const-string v13, "mlkit.smartreply"

    invoke-direct {v12, v13, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v12, Lx5/m;->p:Ly2/c;

    new-instance v13, Ly2/c;

    const-string v14, "mlkit.image.caption"

    invoke-direct {v13, v14, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v13, Lx5/m;->q:Ly2/c;

    new-instance v13, Ly2/c;

    const-string v14, "mlkit.docscan.detect"

    invoke-direct {v13, v14, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v13, Lx5/m;->r:Ly2/c;

    new-instance v13, Ly2/c;

    const-string v14, "mlkit.docscan.crop"

    invoke-direct {v13, v14, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v13, Lx5/m;->s:Ly2/c;

    new-instance v13, Ly2/c;

    const-string v14, "mlkit.docscan.enhance"

    invoke-direct {v13, v14, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v13, Lx5/m;->t:Ly2/c;

    new-instance v13, Ly2/c;

    const-string v14, "mlkit.quality.aesthetic"

    invoke-direct {v13, v14, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v13, Lx5/m;->u:Ly2/c;

    new-instance v13, Ly2/c;

    const-string v14, "mlkit.quality.technical"

    invoke-direct {v13, v14, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v13, Lx5/m;->v:Ly2/c;

    new-instance v2, Lp3/p;

    invoke-direct {v2}, Lp3/p;-><init>()V

    const-string v3, "barcode"

    invoke-virtual {v2, v3, v0}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v3, "custom_ica"

    invoke-virtual {v2, v3, v1}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v3, "face"

    invoke-virtual {v2, v3, v4}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v3, "ica"

    invoke-virtual {v2, v3, v5}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v3, "ocr"

    invoke-virtual {v2, v3, v6}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v3, "langid"

    invoke-virtual {v2, v3, v7}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v3, "nlclassifier"

    invoke-virtual {v2, v3, v8}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    invoke-virtual {v2, v10, v9}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v3, "barcode_ui"

    invoke-virtual {v2, v3, v11}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v3, "smart_reply"

    invoke-virtual {v2, v3, v12}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    invoke-virtual {v2}, Lp3/p;->b()Lp3/q;

    move-result-object v2

    sput-object v2, Lx5/m;->w:Lp3/q;

    new-instance v2, Lp3/p;

    invoke-direct {v2}, Lp3/p;-><init>()V

    const-string v3, "com.google.android.gms.vision.barcode"

    invoke-virtual {v2, v3, v0}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v0, "com.google.android.gms.vision.custom.ica"

    invoke-virtual {v2, v0, v1}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v0, "com.google.android.gms.vision.face"

    invoke-virtual {v2, v0, v4}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v0, "com.google.android.gms.vision.ica"

    invoke-virtual {v2, v0, v5}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v0, "com.google.android.gms.vision.ocr"

    invoke-virtual {v2, v0, v6}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v0, "com.google.android.gms.mlkit.langid"

    invoke-virtual {v2, v0, v7}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v0, "com.google.android.gms.mlkit.nlclassifier"

    invoke-virtual {v2, v0, v8}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v0, "com.google.android.gms.tflite_dynamite"

    invoke-virtual {v2, v0, v9}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    const-string v0, "com.google.android.gms.mlkit_smartreply"

    invoke-virtual {v2, v0, v12}, Lp3/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Lp3/p;

    invoke-virtual {v2}, Lp3/p;->b()Lp3/q;

    move-result-object v0

    sput-object v0, Lx5/m;->x:Lp3/q;

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-static {}, Ly2/e;->f()Ly2/e;

    move-result-object v0

    invoke-virtual {v0, p0}, Ly2/e;->a(Landroid/content/Context;)I

    move-result v0

    const v1, 0xd33d260

    if-lt v0, v1, :cond_0

    sget-object v0, Lx5/m;->x:Lp3/q;

    invoke-static {v0, p1}, Lx5/m;->f(Ljava/util/Map;Ljava/util/List;)[Ly2/c;

    move-result-object p1

    invoke-static {p0, p1}, Lx5/m;->b(Landroid/content/Context;[Ly2/c;)Z

    move-result p0

    return p0

    :cond_0
    :try_start_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    sget-object v1, Lcom/google/android/gms/dynamite/DynamiteModule;->b:Lcom/google/android/gms/dynamite/DynamiteModule$b;

    invoke-static {p0, v1, v0}, Lcom/google/android/gms/dynamite/DynamiteModule;->d(Landroid/content/Context;Lcom/google/android/gms/dynamite/DynamiteModule$b;Ljava/lang/String;)Lcom/google/android/gms/dynamite/DynamiteModule;
    :try_end_0
    .catch Lcom/google/android/gms/dynamite/DynamiteModule$a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_1
    const/4 p0, 0x1

    return p0

    :catch_0
    const/4 p0, 0x0

    return p0
.end method

.method public static b(Landroid/content/Context;[Ly2/c;)Z
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    invoke-static {p0}, Le3/c;->a(Landroid/content/Context;)Le3/d;

    move-result-object p0

    const/4 v1, 0x1

    new-array v1, v1, [Lz2/g;

    new-instance v2, Lx5/b0;

    invoke-direct {v2, p1}, Lx5/b0;-><init>([Ly2/c;)V

    aput-object v2, v1, v0

    invoke-interface {p0, v1}, Le3/d;->f([Lz2/g;)Lw3/l;

    move-result-object p0

    sget-object p1, Lx5/c0;->a:Lx5/c0;

    invoke-virtual {p0, p1}, Lw3/l;->e(Lw3/g;)Lw3/l;

    move-result-object p0

    invoke-static {p0}, Lw3/o;->a(Lw3/l;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Le3/b;

    invoke-virtual {p0}, Le3/b;->b()Z

    move-result p0
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    :goto_0
    const-string p1, "OptionalModuleUtils"

    const-string v1, "Failed to complete the task of features availability check"

    invoke-static {p1, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return v0
.end method

.method public static c(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-static {p1}, Lp3/n;->w(Ljava/lang/Object;)Lp3/n;

    move-result-object p1

    invoke-static {p0, p1}, Lx5/m;->d(Landroid/content/Context;Ljava/util/List;)V

    return-void
.end method

.method public static d(Landroid/content/Context;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-static {}, Ly2/e;->f()Ly2/e;

    move-result-object v0

    invoke-virtual {v0, p0}, Ly2/e;->a(Landroid/content/Context;)I

    move-result v0

    const v1, 0xd33d260

    if-lt v0, v1, :cond_0

    sget-object v0, Lx5/m;->w:Lp3/q;

    invoke-static {v0, p1}, Lx5/m;->f(Ljava/util/Map;Ljava/util/List;)[Ly2/c;

    move-result-object p1

    invoke-static {p0, p1}, Lx5/m;->e(Landroid/content/Context;[Ly2/c;)V

    return-void

    :cond_0
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const-string v1, "com.google.android.gms"

    const-string v2, "com.google.android.gms.vision.DependencyBroadcastReceiverProxy"

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "com.google.android.gms.vision.DEPENDENCY"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, ","

    invoke-static {v1, p1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "com.google.android.gms.vision.DEPENDENCIES"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    const-string v1, "requester_app_package"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    return-void
.end method

.method public static e(Landroid/content/Context;[Ly2/c;)V
    .locals 2

    invoke-static {}, Le3/f;->d()Le3/f$a;

    move-result-object v0

    new-instance v1, Lx5/d0;

    invoke-direct {v1, p1}, Lx5/d0;-><init>([Ly2/c;)V

    invoke-virtual {v0, v1}, Le3/f$a;->a(Lz2/g;)Le3/f$a;

    move-result-object p1

    invoke-virtual {p1}, Le3/f$a;->b()Le3/f;

    move-result-object p1

    invoke-static {p0}, Le3/c;->a(Landroid/content/Context;)Le3/d;

    move-result-object p0

    invoke-interface {p0, p1}, Le3/d;->d(Le3/f;)Lw3/l;

    move-result-object p0

    sget-object p1, Lx5/e0;->a:Lx5/e0;

    invoke-virtual {p0, p1}, Lw3/l;->e(Lw3/g;)Lw3/l;

    return-void
.end method

.method private static f(Ljava/util/Map;Ljava/util/List;)[Ly2/c;
    .locals 3

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    new-array v0, v0, [Ly2/c;

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_0

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ly2/c;

    invoke-static {v2}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ly2/c;

    aput-object v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method
