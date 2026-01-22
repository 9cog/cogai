.class public final Ln6/t;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln6/t$b;
    }
.end annotation


# static fields
.field public static final s:Ln6/t$b;


# instance fields
.field private final a:Landroid/app/Activity;

.field private final b:Lio/flutter/view/TextureRegistry;

.field private final c:Ly7/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/r<",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;[B",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Ljava/lang/String;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Lz5/b;",
            "Lz5/a;",
            ">;"
        }
    .end annotation
.end field

.field private f:Landroidx/camera/lifecycle/e;

.field private g:Lx/i;

.field private h:Landroidx/camera/core/s;

.field private i:Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;

.field private j:Lz5/a;

.field private k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private l:Z

.field private m:Landroid/hardware/display/DisplayManager$DisplayListener;

.field private n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private o:Lo6/b;

.field private p:J

.field private q:Z

.field private final r:Landroidx/camera/core/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ln6/t$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ln6/t$b;-><init>(Lkotlin/jvm/internal/g;)V

    sput-object v0, Ln6/t;->s:Ln6/t$b;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Lio/flutter/view/TextureRegistry;Ly7/r;Ly7/l;Ly7/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lio/flutter/view/TextureRegistry;",
            "Ly7/r<",
            "-",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;-[B-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Lo7/r;",
            ">;",
            "Ly7/l<",
            "-",
            "Ljava/lang/String;",
            "Lo7/r;",
            ">;",
            "Ly7/l<",
            "-",
            "Lz5/b;",
            "+",
            "Lz5/a;",
            ">;)V"
        }
    .end annotation

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "textureRegistry"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mobileScannerCallback"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mobileScannerErrorCallback"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "barcodeScannerFactory"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln6/t;->a:Landroid/app/Activity;

    iput-object p2, p0, Ln6/t;->b:Lio/flutter/view/TextureRegistry;

    iput-object p3, p0, Ln6/t;->c:Ly7/r;

    iput-object p4, p0, Ln6/t;->d:Ly7/l;

    iput-object p5, p0, Ln6/t;->e:Ly7/l;

    sget-object p1, Lo6/b;->NO_DUPLICATES:Lo6/b;

    iput-object p1, p0, Ln6/t;->o:Lo6/b;

    const-wide/16 p1, 0xfa

    iput-wide p1, p0, Ln6/t;->p:J

    new-instance p1, Ln6/k;

    invoke-direct {p1, p0}, Ln6/k;-><init>(Ln6/t;)V

    iput-object p1, p0, Ln6/t;->r:Landroidx/camera/core/f$a;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/app/Activity;Lio/flutter/view/TextureRegistry;Ly7/r;Ly7/l;Ly7/l;ILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    new-instance p5, Ln6/t$a;

    sget-object p6, Ln6/t;->s:Ln6/t$b;

    invoke-direct {p5, p6}, Ln6/t$a;-><init>(Ljava/lang/Object;)V

    :cond_0
    move-object v5, p5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, Ln6/t;-><init>(Landroid/app/Activity;Lio/flutter/view/TextureRegistry;Ly7/r;Ly7/l;Ly7/l;)V

    return-void
.end method

.method private static final A(Ln6/t;Landroidx/camera/core/o;)V
    .locals 5

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "imageProxy"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Landroidx/camera/core/o;->E()Landroid/media/Image;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-interface {p1}, Landroidx/camera/core/o;->x()Lx/k0;

    move-result-object v1

    invoke-interface {v1}, Lx/k0;->d()I

    move-result v1

    invoke-static {v0, v1}, Le6/a;->b(Landroid/media/Image;I)Le6/a;

    move-result-object v1

    const-string v2, "fromMediaImage(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Ln6/t;->o:Lo6/b;

    sget-object v3, Lo6/b;->NORMAL:Lo6/b;

    if-ne v2, v3, :cond_1

    iget-boolean v4, p0, Ln6/t;->l:Z

    if-eqz v4, :cond_1

    invoke-interface {p1}, Landroidx/camera/core/o;->close()V

    return-void

    :cond_1
    if-ne v2, v3, :cond_2

    const/4 v2, 0x1

    iput-boolean v2, p0, Ln6/t;->l:Z

    :cond_2
    iget-object v2, p0, Ln6/t;->j:Lz5/a;

    if-eqz v2, :cond_3

    invoke-interface {v2, v1}, Lz5/a;->o(Le6/a;)Lw3/l;

    move-result-object v1

    new-instance v2, Ln6/t$d;

    invoke-direct {v2, p0, p1, v0}, Ln6/t$d;-><init>(Ln6/t;Landroidx/camera/core/o;Landroid/media/Image;)V

    new-instance v0, Ln6/l;

    invoke-direct {v0, v2}, Ln6/l;-><init>(Ly7/l;)V

    invoke-virtual {v1, v0}, Lw3/l;->g(Lw3/h;)Lw3/l;

    move-result-object v0

    new-instance v1, Ln6/m;

    invoke-direct {v1, p0}, Ln6/m;-><init>(Ln6/t;)V

    invoke-virtual {v0, v1}, Lw3/l;->e(Lw3/g;)Lw3/l;

    move-result-object v0

    new-instance v1, Ln6/n;

    invoke-direct {v1, p1}, Ln6/n;-><init>(Landroidx/camera/core/o;)V

    invoke-virtual {v0, v1}, Lw3/l;->c(Lw3/f;)Lw3/l;

    :cond_3
    iget-object p1, p0, Ln6/t;->o:Lo6/b;

    if-ne p1, v3, :cond_4

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Ln6/o;

    invoke-direct {v0, p0}, Ln6/o;-><init>(Ln6/t;)V

    iget-wide v1, p0, Ln6/t;->p:J

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_4
    return-void
.end method

.method private static final B(Ly7/l;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "$tmp0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static final C(Ln6/t;Ljava/lang/Exception;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Ln6/t;->d:Ly7/l;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-interface {p0, v0}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static final D(Landroidx/camera/core/o;Lw3/l;)V
    .locals 1

    const-string v0, "$imageProxy"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Landroidx/camera/core/o;->close()V

    return-void
.end method

.method private static final E(Ln6/t;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Ln6/t;->l:Z

    return-void
.end method

.method private final G(Landroid/util/Size;)Landroid/util/Size;
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Ln6/t;->a:Landroid/app/Activity;

    invoke-static {v0}, Ln6/f;->a(Landroid/app/Activity;)Landroid/view/Display;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Ln6/t;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "window"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.view.WindowManager"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/WindowManager;

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    :goto_0
    invoke-virtual {v0}, Landroid/view/Display;->getRotation()I

    move-result v0

    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    move-result v1

    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    move-result p1

    if-eqz v0, :cond_1

    const/4 v2, 0x2

    if-eq v0, v2, :cond_1

    new-instance v0, Landroid/util/Size;

    invoke-direct {v0, p1, v1}, Landroid/util/Size;-><init>(II)V

    goto :goto_1

    :cond_1
    new-instance v0, Landroid/util/Size;

    invoke-direct {v0, v1, p1}, Landroid/util/Size;-><init>(II)V

    :goto_1
    return-object v0
.end method

.method private final J()Z
    .locals 1

    iget-object v0, p0, Ln6/t;->g:Lx/i;

    if-nez v0, :cond_0

    iget-object v0, p0, Ln6/t;->h:Landroidx/camera/core/s;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private final L(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;
    .locals 7

    new-instance v5, Landroid/graphics/Matrix;

    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    invoke-virtual {v5, p2}, Landroid/graphics/Matrix;->postRotate(F)Z

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v6, 0x1

    move-object v0, p1

    invoke-static/range {v0 .. v6}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    move-result-object p1

    const-string p2, "createBitmap(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method private static final P(Ln6/t;Lb5/a;Ly7/l;Landroid/util/Size;ZLx/q;Ly7/l;Ljava/util/concurrent/Executor;ZLy7/l;Ly7/l;)V
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p9

    move-object/from16 v8, p10

    const-string v9, "this$0"

    invoke-static {v0, v9}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "$cameraProviderFuture"

    move-object/from16 v10, p1

    invoke-static {v10, v9}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "$mobileScannerErrorCallback"

    invoke-static {v1, v9}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "$cameraPosition"

    invoke-static {v4, v9}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "$mobileScannerStartedCallback"

    invoke-static {v5, v9}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "$torchStateCallback"

    invoke-static {v7, v9}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "$zoomScaleStateCallback"

    invoke-static {v8, v9}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface/range {p1 .. p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroidx/camera/lifecycle/e;

    iput-object v9, v0, Ln6/t;->f:Landroidx/camera/lifecycle/e;

    const/4 v10, 0x0

    if-eqz v9, :cond_0

    invoke-virtual {v9}, Landroidx/camera/lifecycle/e;->f()Ljava/util/List;

    move-result-object v9

    if-eqz v9, :cond_0

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    goto :goto_0

    :cond_0
    move-object v9, v10

    :goto_0
    iget-object v11, v0, Ln6/t;->f:Landroidx/camera/lifecycle/e;

    if-nez v11, :cond_1

    new-instance v0, Ln6/e;

    invoke-direct {v0}, Ln6/e;-><init>()V

    invoke-interface {v1, v0}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_1
    if-eqz v11, :cond_2

    invoke-virtual {v11}, Landroidx/camera/lifecycle/e;->p()V

    :cond_2
    iget-object v11, v0, Ln6/t;->b:Lio/flutter/view/TextureRegistry;

    invoke-interface {v11}, Lio/flutter/view/TextureRegistry;->k()Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;

    move-result-object v11

    iput-object v11, v0, Ln6/t;->i:Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;

    new-instance v11, Ln6/g;

    invoke-direct {v11, v0, v6}, Ln6/g;-><init>(Ln6/t;Ljava/util/concurrent/Executor;)V

    new-instance v12, Landroidx/camera/core/s$a;

    invoke-direct {v12}, Landroidx/camera/core/s$a;-><init>()V

    invoke-virtual {v12}, Landroidx/camera/core/s$a;->c()Landroidx/camera/core/s;

    move-result-object v12

    invoke-virtual {v12, v11}, Landroidx/camera/core/s;->k0(Landroidx/camera/core/s$c;)V

    iput-object v12, v0, Ln6/t;->h:Landroidx/camera/core/s;

    new-instance v11, Landroidx/camera/core/f$c;

    invoke-direct {v11}, Landroidx/camera/core/f$c;-><init>()V

    const/4 v12, 0x0

    invoke-virtual {v11, v12}, Landroidx/camera/core/f$c;->f(I)Landroidx/camera/core/f$c;

    move-result-object v11

    const-string v13, "setBackpressureStrategy(...)"

    invoke-static {v11, v13}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v13, v0, Ln6/t;->a:Landroid/app/Activity;

    invoke-virtual {v13}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v13

    const-string v14, "display"

    invoke-virtual {v13, v14}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v13

    const-string v14, "null cannot be cast to non-null type android.hardware.display.DisplayManager"

    invoke-static {v13, v14}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v13, Landroid/hardware/display/DisplayManager;

    const/4 v14, 0x1

    if-eqz v2, :cond_4

    if-eqz v3, :cond_3

    new-instance v15, Li0/c$a;

    invoke-direct {v15}, Li0/c$a;-><init>()V

    new-instance v12, Li0/d;

    invoke-direct {v12, v2, v14}, Li0/d;-><init>(Landroid/util/Size;I)V

    invoke-virtual {v15, v12}, Li0/c$a;->f(Li0/d;)Li0/c$a;

    invoke-virtual {v15}, Li0/c$a;->a()Li0/c;

    move-result-object v12

    invoke-virtual {v11, v12}, Landroidx/camera/core/f$c;->j(Li0/c;)Landroidx/camera/core/f$c;

    move-result-object v12

    invoke-virtual {v12}, Landroidx/camera/core/f$c;->c()Landroidx/camera/core/f;

    goto :goto_1

    :cond_3
    invoke-direct {v0, v2}, Ln6/t;->G(Landroid/util/Size;)Landroid/util/Size;

    move-result-object v12

    invoke-virtual {v11, v12}, Landroidx/camera/core/f$c;->o(Landroid/util/Size;)Landroidx/camera/core/f$c;

    :goto_1
    iget-object v12, v0, Ln6/t;->m:Landroid/hardware/display/DisplayManager$DisplayListener;

    if-nez v12, :cond_4

    new-instance v12, Ln6/t$e;

    invoke-direct {v12, v3, v2, v11, v0}, Ln6/t$e;-><init>(ZLandroid/util/Size;Landroidx/camera/core/f$c;Ln6/t;)V

    iput-object v12, v0, Ln6/t;->m:Landroid/hardware/display/DisplayManager$DisplayListener;

    invoke-virtual {v13, v12, v10}, Landroid/hardware/display/DisplayManager;->registerDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;Landroid/os/Handler;)V

    :cond_4
    invoke-virtual {v11}, Landroidx/camera/core/f$c;->c()Landroidx/camera/core/f;

    move-result-object v2

    iget-object v3, v0, Ln6/t;->r:Landroidx/camera/core/f$a;

    invoke-virtual {v2, v6, v3}, Landroidx/camera/core/f;->n0(Ljava/util/concurrent/Executor;Landroidx/camera/core/f$a;)V

    const-string v3, "apply(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v3, v0, Ln6/t;->f:Landroidx/camera/lifecycle/e;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v6, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner"

    if-eqz v3, :cond_5

    :try_start_1
    iget-object v10, v0, Ln6/t;->a:Landroid/app/Activity;

    invoke-static {v10, v6}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v10, Landroidx/lifecycle/l;

    const/4 v11, 0x2

    new-array v11, v11, [Landroidx/camera/core/w;

    iget-object v12, v0, Ln6/t;->h:Landroidx/camera/core/s;

    const/4 v13, 0x0

    aput-object v12, v11, v13

    aput-object v2, v11, v14

    invoke-virtual {v3, v10, v4, v11}, Landroidx/camera/lifecycle/e;->e(Landroidx/lifecycle/l;Lx/q;[Landroidx/camera/core/w;)Lx/i;

    move-result-object v10

    goto :goto_2

    :cond_5
    const/4 v13, 0x0

    :goto_2
    iput-object v10, v0, Ln6/t;->g:Lx/i;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-eqz v10, :cond_6

    invoke-interface {v10}, Lx/i;->a()Lx/p;

    move-result-object v1

    invoke-interface {v1}, Lx/p;->c()Landroidx/lifecycle/LiveData;

    move-result-object v1

    iget-object v3, v0, Ln6/t;->a:Landroid/app/Activity;

    invoke-static {v3, v6}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Landroidx/lifecycle/l;

    new-instance v4, Ln6/t$f;

    invoke-direct {v4, v7}, Ln6/t$f;-><init>(Ly7/l;)V

    new-instance v6, Ln6/h;

    invoke-direct {v6, v4}, Ln6/h;-><init>(Ly7/l;)V

    invoke-virtual {v1, v3, v6}, Landroidx/lifecycle/LiveData;->h(Landroidx/lifecycle/l;Landroidx/lifecycle/s;)V

    invoke-interface {v10}, Lx/i;->a()Lx/p;

    move-result-object v1

    invoke-interface {v1}, Lx/p;->l()Landroidx/lifecycle/LiveData;

    move-result-object v1

    iget-object v3, v0, Ln6/t;->a:Landroid/app/Activity;

    check-cast v3, Landroidx/lifecycle/l;

    new-instance v4, Ln6/t$g;

    invoke-direct {v4, v8}, Ln6/t$g;-><init>(Ly7/l;)V

    new-instance v6, Ln6/i;

    invoke-direct {v6, v4}, Ln6/i;-><init>(Ly7/l;)V

    invoke-virtual {v1, v3, v6}, Landroidx/lifecycle/LiveData;->h(Landroidx/lifecycle/l;Landroidx/lifecycle/s;)V

    invoke-interface {v10}, Lx/i;->a()Lx/p;

    move-result-object v1

    invoke-interface {v1}, Lx/p;->i()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v10}, Lx/i;->c()Lx/j;

    move-result-object v1

    move/from16 v3, p8

    invoke-interface {v1, v3}, Lx/j;->h(Z)Lb5/a;

    :cond_6
    invoke-virtual {v2}, Landroidx/camera/core/f;->g0()Lx/x0;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lx/x0;->a()Landroid/util/Size;

    move-result-object v1

    const-string v2, "getResolution(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Landroid/util/Size;->getWidth()I

    move-result v2

    int-to-double v2, v2

    invoke-virtual {v1}, Landroid/util/Size;->getHeight()I

    move-result v1

    int-to-double v6, v1

    iget-object v1, v0, Ln6/t;->g:Lx/i;

    if-eqz v1, :cond_7

    invoke-interface {v1}, Lx/i;->a()Lx/p;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-interface {v1}, Lx/p;->a()I

    move-result v1

    goto :goto_3

    :cond_7
    const/4 v1, 0x0

    :goto_3
    rem-int/lit16 v1, v1, 0xb4

    if-nez v1, :cond_8

    goto :goto_4

    :cond_8
    const/4 v14, 0x0

    :goto_4
    iget-object v1, v0, Ln6/t;->g:Lx/i;

    const/4 v4, -0x1

    if-eqz v1, :cond_b

    invoke-interface {v1}, Lx/i;->a()Lx/p;

    move-result-object v1

    if-eqz v1, :cond_b

    invoke-interface {v1}, Lx/p;->i()Z

    move-result v8

    if-nez v8, :cond_9

    goto :goto_5

    :cond_9
    invoke-interface {v1}, Lx/p;->c()Landroidx/lifecycle/LiveData;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/lifecycle/LiveData;->e()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-nez v1, :cond_a

    goto :goto_5

    :cond_a
    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    move v4, v1

    :goto_5
    move/from16 v20, v4

    goto :goto_6

    :cond_b
    const/16 v20, -0x1

    :goto_6
    new-instance v1, Lo6/c;

    if-eqz v14, :cond_c

    move-wide/from16 v16, v2

    goto :goto_7

    :cond_c
    move-wide/from16 v16, v6

    :goto_7
    if-eqz v14, :cond_d

    move-wide/from16 v18, v6

    goto :goto_8

    :cond_d
    move-wide/from16 v18, v2

    :goto_8
    iget-object v0, v0, Ln6/t;->i:Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-interface {v0}, Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;->id()J

    move-result-wide v21

    if-eqz v9, :cond_e

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v12

    move/from16 v23, v12

    goto :goto_9

    :cond_e
    const/16 v23, 0x0

    :goto_9
    move-object v15, v1

    invoke-direct/range {v15 .. v23}, Lo6/c;-><init>(DDIJI)V

    invoke-interface {v5, v1}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :catch_0
    new-instance v0, Ln6/d0;

    invoke-direct {v0}, Ln6/d0;-><init>()V

    invoke-interface {v1, v0}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static final Q(Ly7/l;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "$tmp0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static final R(Ly7/l;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "$tmp0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static final S(Ln6/t;Ljava/util/concurrent/Executor;Lx/l1;)V
    .locals 2

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "request"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ln6/t;->J()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object p0, p0, Ln6/t;->i:Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;

    invoke-static {p0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-interface {p0}, Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;->surfaceTexture()Landroid/graphics/SurfaceTexture;

    move-result-object p0

    const-string v0, "surfaceTexture(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Lx/l1;->k()Landroid/util/Size;

    move-result-object v0

    invoke-virtual {v0}, Landroid/util/Size;->getWidth()I

    move-result v0

    invoke-virtual {p2}, Lx/l1;->k()Landroid/util/Size;

    move-result-object v1

    invoke-virtual {v1}, Landroid/util/Size;->getHeight()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Landroid/graphics/SurfaceTexture;->setDefaultBufferSize(II)V

    new-instance v0, Landroid/view/Surface;

    invoke-direct {v0, p0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    new-instance p0, Ln6/j;

    invoke-direct {p0}, Ln6/j;-><init>()V

    invoke-virtual {p2, v0, p1, p0}, Lx/l1;->v(Landroid/view/Surface;Ljava/util/concurrent/Executor;Lw0/a;)V

    return-void
.end method

.method private static final T(Lx/l1$g;)V
    .locals 0

    return-void
.end method

.method public static synthetic a(Ly7/l;Ljava/lang/Object;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/t;->B(Ly7/l;Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic b(Lz5/a;Lw3/l;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/t;->z(Lz5/a;Lw3/l;)V

    return-void
.end method

.method public static synthetic c(Ln6/t;Lb5/a;Ly7/l;Landroid/util/Size;ZLx/q;Ly7/l;Ljava/util/concurrent/Executor;ZLy7/l;Ly7/l;)V
    .locals 0

    invoke-static/range {p0 .. p10}, Ln6/t;->P(Ln6/t;Lb5/a;Ly7/l;Landroid/util/Size;ZLx/q;Ly7/l;Ljava/util/concurrent/Executor;ZLy7/l;Ly7/l;)V

    return-void
.end method

.method public static synthetic d(Ln6/t;)V
    .locals 0

    invoke-static {p0}, Ln6/t;->E(Ln6/t;)V

    return-void
.end method

.method public static synthetic e(Ln6/t;Ljava/util/concurrent/Executor;Lx/l1;)V
    .locals 0

    invoke-static {p0, p1, p2}, Ln6/t;->S(Ln6/t;Ljava/util/concurrent/Executor;Lx/l1;)V

    return-void
.end method

.method public static synthetic f(Ly7/l;Ljava/lang/Exception;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/t;->y(Ly7/l;Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic g(Ly7/l;Ljava/lang/Object;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/t;->x(Ly7/l;Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic h(Ln6/t;Landroidx/camera/core/o;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/t;->A(Ln6/t;Landroidx/camera/core/o;)V

    return-void
.end method

.method public static synthetic i(Ly7/l;Ljava/lang/Object;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/t;->Q(Ly7/l;Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic j(Ln6/t;Ljava/lang/Exception;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/t;->C(Ln6/t;Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic k(Ly7/l;Ljava/lang/Object;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/t;->R(Ly7/l;Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic l(Landroidx/camera/core/o;Lw3/l;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/t;->D(Landroidx/camera/core/o;Lw3/l;)V

    return-void
.end method

.method public static synthetic m(Lx/l1$g;)V
    .locals 0

    invoke-static {p0}, Ln6/t;->T(Lx/l1$g;)V

    return-void
.end method

.method public static final synthetic n(Ln6/t;)Landroid/app/Activity;
    .locals 0

    iget-object p0, p0, Ln6/t;->a:Landroid/app/Activity;

    return-object p0
.end method

.method public static final synthetic o(Ln6/t;)Lx/i;
    .locals 0

    iget-object p0, p0, Ln6/t;->g:Lx/i;

    return-object p0
.end method

.method public static final synthetic p(Ln6/t;)Lo6/b;
    .locals 0

    iget-object p0, p0, Ln6/t;->o:Lo6/b;

    return-object p0
.end method

.method public static final synthetic q(Ln6/t;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, Ln6/t;->k:Ljava/util/List;

    return-object p0
.end method

.method public static final synthetic r(Ln6/t;)Ly7/r;
    .locals 0

    iget-object p0, p0, Ln6/t;->c:Ly7/r;

    return-object p0
.end method

.method public static final synthetic s(Ln6/t;Landroid/util/Size;)Landroid/util/Size;
    .locals 0

    invoke-direct {p0, p1}, Ln6/t;->G(Landroid/util/Size;)Landroid/util/Size;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic t(Ln6/t;)Z
    .locals 0

    iget-boolean p0, p0, Ln6/t;->q:Z

    return p0
.end method

.method public static final synthetic u(Ln6/t;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;
    .locals 0

    invoke-direct {p0, p1, p2}, Ln6/t;->L(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic v(Ln6/t;Ljava/util/List;)V
    .locals 0

    iput-object p1, p0, Ln6/t;->k:Ljava/util/List;

    return-void
.end method

.method private static final x(Ly7/l;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "$tmp0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static final y(Ly7/l;Ljava/lang/Exception;)V
    .locals 1

    const-string v0, "$onError"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-interface {p0, v0}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static final z(Lz5/a;Lw3/l;)V
    .locals 1

    const-string v0, "$barcodeScanner"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Lz5/a;->close()V

    return-void
.end method


# virtual methods
.method public final F()V
    .locals 1

    invoke-direct {p0}, Ln6/t;->J()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Ln6/t;->U()V

    return-void
.end method

.method public final H()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Ln6/t;->n:Ljava/util/List;

    return-object v0
.end method

.method public final I(Ljava/util/List;Lb6/a;Landroidx/camera/core/o;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "Lb6/a;",
            "Landroidx/camera/core/o;",
            ")Z"
        }
    .end annotation

    const-string v0, "scanWindow"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "barcode"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "inputImage"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Lb6/a;->a()Landroid/graphics/Rect;

    move-result-object p2

    const/4 v0, 0x0

    if-nez p2, :cond_0

    return v0

    :cond_0
    :try_start_0
    invoke-interface {p3}, Landroidx/camera/core/o;->getHeight()I

    move-result v1

    invoke-interface {p3}, Landroidx/camera/core/o;->getWidth()I

    move-result p3

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    int-to-float v1, v1

    mul-float v2, v2, v1

    invoke-static {v2}, La8/a;->a(F)I

    move-result v2

    const/4 v3, 0x1

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    int-to-float p3, p3

    mul-float v3, v3, p3

    invoke-static {v3}, La8/a;->a(F)I

    move-result v3

    const/4 v4, 0x2

    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    mul-float v4, v4, v1

    invoke-static {v4}, La8/a;->a(F)I

    move-result v1

    const/4 v4, 0x3

    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    mul-float p1, p1, p3

    invoke-static {p1}, La8/a;->a(F)I

    move-result p1

    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3, v2, v3, v1, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-virtual {p3, p2}, Landroid/graphics/Rect;->contains(Landroid/graphics/Rect;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    return v0
.end method

.method public final K()V
    .locals 2

    iget-object v0, p0, Ln6/t;->g:Lx/i;

    if-eqz v0, :cond_1

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lx/i;->c()Lx/j;

    move-result-object v0

    if-eqz v0, :cond_0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-interface {v0, v1}, Lx/j;->e(F)Lb5/a;

    :cond_0
    return-void

    :cond_1
    new-instance v0, Ln6/f0;

    invoke-direct {v0}, Ln6/f0;-><init>()V

    throw v0
.end method

.method public final M(D)V
    .locals 3

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    cmpl-double v2, p1, v0

    if-gtz v2, :cond_2

    const-wide/16 v0, 0x0

    cmpg-double v2, p1, v0

    if-ltz v2, :cond_2

    iget-object v0, p0, Ln6/t;->g:Lx/i;

    if-eqz v0, :cond_1

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lx/i;->c()Lx/j;

    move-result-object v0

    if-eqz v0, :cond_0

    double-to-float p1, p1

    invoke-interface {v0, p1}, Lx/j;->b(F)Lb5/a;

    :cond_0
    return-void

    :cond_1
    new-instance p1, Ln6/f0;

    invoke-direct {p1}, Ln6/f0;-><init>()V

    throw p1

    :cond_2
    new-instance p1, Ln6/e0;

    invoke-direct {p1}, Ln6/e0;-><init>()V

    throw p1
.end method

.method public final N(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Ln6/t;->n:Ljava/util/List;

    return-void
.end method

.method public final O(Lz5/b;ZLx/q;ZLo6/b;Ly7/l;Ly7/l;Ly7/l;Ly7/l;JLandroid/util/Size;Z)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz5/b;",
            "Z",
            "Lx/q;",
            "Z",
            "Lo6/b;",
            "Ly7/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lo7/r;",
            ">;",
            "Ly7/l<",
            "-",
            "Ljava/lang/Double;",
            "Lo7/r;",
            ">;",
            "Ly7/l<",
            "-",
            "Lo6/c;",
            "Lo7/r;",
            ">;",
            "Ly7/l<",
            "-",
            "Ljava/lang/Exception;",
            "Lo7/r;",
            ">;J",
            "Landroid/util/Size;",
            "Z)V"
        }
    .end annotation

    move-object/from16 v12, p0

    move-object/from16 v0, p5

    move-object/from16 v3, p9

    const-string v1, "cameraPosition"

    move-object/from16 v6, p3

    invoke-static {v6, v1}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "detectionSpeed"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "torchStateCallback"

    move-object/from16 v10, p6

    invoke-static {v10, v1}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "zoomScaleStateCallback"

    move-object/from16 v11, p7

    invoke-static {v11, v1}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "mobileScannerStartedCallback"

    move-object/from16 v7, p8

    invoke-static {v7, v1}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "mobileScannerErrorCallback"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, v12, Ln6/t;->o:Lo6/b;

    move-wide/from16 v0, p10

    iput-wide v0, v12, Ln6/t;->p:J

    move/from16 v0, p2

    iput-boolean v0, v12, Ln6/t;->q:Z

    iget-object v0, v12, Ln6/t;->g:Lx/i;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lx/i;->a()Lx/p;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v12, Ln6/t;->h:Landroidx/camera/core/s;

    if-eqz v0, :cond_1

    iget-object v0, v12, Ln6/t;->i:Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;

    if-eqz v0, :cond_1

    new-instance v0, Ln6/a;

    invoke-direct {v0}, Ln6/a;-><init>()V

    invoke-interface {v3, v0}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_1
    iput-object v1, v12, Ln6/t;->k:Ljava/util/List;

    iget-object v0, v12, Ln6/t;->e:Ly7/l;

    move-object/from16 v1, p1

    invoke-interface {v0, v1}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz5/a;

    iput-object v0, v12, Ln6/t;->j:Lz5/a;

    iget-object v0, v12, Ln6/t;->a:Landroid/app/Activity;

    invoke-static {v0}, Landroidx/camera/lifecycle/e;->h(Landroid/content/Context;)Lb5/a;

    move-result-object v13

    const-string v0, "getInstance(...)"

    invoke-static {v13, v0}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v12, Ln6/t;->a:Landroid/app/Activity;

    invoke-static {v0}, Landroidx/core/content/a;->g(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object v14

    new-instance v15, Ln6/p;

    move-object v0, v15

    move-object/from16 v1, p0

    move-object v2, v13

    move-object/from16 v3, p9

    move-object/from16 v4, p12

    move/from16 v5, p13

    move-object/from16 v6, p3

    move-object/from16 v7, p8

    move-object v8, v14

    move/from16 v9, p4

    move-object/from16 v10, p6

    move-object/from16 v11, p7

    invoke-direct/range {v0 .. v11}, Ln6/p;-><init>(Ln6/t;Lb5/a;Ly7/l;Landroid/util/Size;ZLx/q;Ly7/l;Ljava/util/concurrent/Executor;ZLy7/l;Ly7/l;)V

    invoke-interface {v13, v15, v14}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public final U()V
    .locals 4

    invoke-direct {p0}, Ln6/t;->J()Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, Ln6/t;->m:Landroid/hardware/display/DisplayManager$DisplayListener;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ln6/t;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v2, "display"

    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type android.hardware.display.DisplayManager"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/hardware/display/DisplayManager;

    iget-object v2, p0, Ln6/t;->m:Landroid/hardware/display/DisplayManager$DisplayListener;

    invoke-virtual {v0, v2}, Landroid/hardware/display/DisplayManager;->unregisterDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;)V

    iput-object v1, p0, Ln6/t;->m:Landroid/hardware/display/DisplayManager$DisplayListener;

    :cond_0
    iget-object v0, p0, Ln6/t;->a:Landroid/app/Activity;

    const-string v2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroidx/lifecycle/l;

    iget-object v2, p0, Ln6/t;->g:Lx/i;

    if-eqz v2, :cond_1

    invoke-interface {v2}, Lx/i;->a()Lx/p;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {v2}, Lx/p;->c()Landroidx/lifecycle/LiveData;

    move-result-object v3

    invoke-virtual {v3, v0}, Landroidx/lifecycle/LiveData;->n(Landroidx/lifecycle/l;)V

    invoke-interface {v2}, Lx/p;->l()Landroidx/lifecycle/LiveData;

    move-result-object v3

    invoke-virtual {v3, v0}, Landroidx/lifecycle/LiveData;->n(Landroidx/lifecycle/l;)V

    invoke-interface {v2}, Lx/p;->e()Landroidx/lifecycle/LiveData;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroidx/lifecycle/LiveData;->n(Landroidx/lifecycle/l;)V

    :cond_1
    iget-object v0, p0, Ln6/t;->f:Landroidx/camera/lifecycle/e;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroidx/camera/lifecycle/e;->p()V

    :cond_2
    iput-object v1, p0, Ln6/t;->f:Landroidx/camera/lifecycle/e;

    iput-object v1, p0, Ln6/t;->g:Lx/i;

    iput-object v1, p0, Ln6/t;->h:Landroidx/camera/core/s;

    iget-object v0, p0, Ln6/t;->i:Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;->release()V

    :cond_3
    iput-object v1, p0, Ln6/t;->i:Lio/flutter/view/TextureRegistry$SurfaceTextureEntry;

    iget-object v0, p0, Ln6/t;->j:Lz5/a;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lz5/a;->close()V

    :cond_4
    iput-object v1, p0, Ln6/t;->j:Lz5/a;

    iput-object v1, p0, Ln6/t;->k:Ljava/util/List;

    return-void

    :cond_5
    new-instance v0, Ln6/b;

    invoke-direct {v0}, Ln6/b;-><init>()V

    throw v0
.end method

.method public final V()V
    .locals 4

    iget-object v0, p0, Ln6/t;->g:Lx/i;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lx/i;->a()Lx/p;

    move-result-object v1

    invoke-interface {v1}, Lx/p;->i()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {v0}, Lx/i;->a()Lx/p;

    move-result-object v1

    invoke-interface {v1}, Lx/p;->c()Landroidx/lifecycle/LiveData;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/lifecycle/LiveData;->e()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    const/4 v2, 0x1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-nez v3, :cond_2

    invoke-interface {v0}, Lx/i;->c()Lx/j;

    move-result-object v0

    invoke-interface {v0, v2}, Lx/j;->h(Z)Lb5/a;

    goto :goto_1

    :cond_2
    :goto_0
    if-nez v1, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v1, v2, :cond_4

    invoke-interface {v0}, Lx/i;->c()Lx/j;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Lx/j;->h(Z)Lb5/a;

    :cond_4
    :goto_1
    return-void
.end method

.method public final w(Landroid/net/Uri;Lz5/b;Ly7/l;Ly7/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Lz5/b;",
            "Ly7/l<",
            "-",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;",
            "Lo7/r;",
            ">;",
            "Ly7/l<",
            "-",
            "Ljava/lang/String;",
            "Lo7/r;",
            ">;)V"
        }
    .end annotation

    const-string v0, "image"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onSuccess"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onError"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Ln6/t;->a:Landroid/app/Activity;

    invoke-static {v0, p1}, Le6/a;->a(Landroid/content/Context;Landroid/net/Uri;)Le6/a;

    move-result-object p1

    const-string v0, "fromFilePath(...)"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Ln6/t;->e:Ly7/l;

    invoke-interface {v0, p2}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lz5/a;

    invoke-interface {p2, p1}, Lz5/a;->o(Le6/a;)Lw3/l;

    move-result-object p1

    new-instance v0, Ln6/t$c;

    invoke-direct {v0, p3}, Ln6/t$c;-><init>(Ly7/l;)V

    new-instance p3, Ln6/q;

    invoke-direct {p3, v0}, Ln6/q;-><init>(Ly7/l;)V

    invoke-virtual {p1, p3}, Lw3/l;->g(Lw3/h;)Lw3/l;

    move-result-object p1

    new-instance p3, Ln6/r;

    invoke-direct {p3, p4}, Ln6/r;-><init>(Ly7/l;)V

    invoke-virtual {p1, p3}, Lw3/l;->e(Lw3/g;)Lw3/l;

    move-result-object p1

    new-instance p3, Ln6/s;

    invoke-direct {p3, p2}, Ln6/s;-><init>(Lz5/a;)V

    invoke-virtual {p1, p3}, Lw3/l;->c(Lw3/f;)Lw3/l;

    return-void
.end method
