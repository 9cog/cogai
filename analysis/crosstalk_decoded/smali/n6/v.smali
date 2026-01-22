.class public final Ln6/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf7/k$c;


# instance fields
.field private final e:Landroid/app/Activity;

.field private final f:Ln6/d;

.field private final g:Ln6/z;

.field private final h:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Lf7/p;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Ljava/lang/String;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field

.field private final j:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field

.field private k:Lf7/k$d;

.field private final l:Ly7/r;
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

.field private final m:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Ljava/lang/String;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field

.field private n:Lf7/k;

.field private o:Ln6/t;

.field private final p:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Ljava/lang/Integer;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field

.field private final q:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Ljava/lang/Double;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/app/Activity;Ln6/d;Lf7/c;Ln6/z;Ly7/l;Lio/flutter/view/TextureRegistry;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ln6/d;",
            "Lf7/c;",
            "Ln6/z;",
            "Ly7/l<",
            "-",
            "Lf7/p;",
            "Lo7/r;",
            ">;",
            "Lio/flutter/view/TextureRegistry;",
            ")V"
        }
    .end annotation

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "barcodeHandler"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "binaryMessenger"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "permissions"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "addPermissionListener"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "textureRegistry"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln6/v;->e:Landroid/app/Activity;

    iput-object p2, p0, Ln6/v;->f:Ln6/d;

    iput-object p4, p0, Ln6/v;->g:Ln6/z;

    iput-object p5, p0, Ln6/v;->h:Ly7/l;

    new-instance p2, Ln6/v$a;

    invoke-direct {p2, p0}, Ln6/v$a;-><init>(Ln6/v;)V

    iput-object p2, p0, Ln6/v;->i:Ly7/l;

    new-instance p2, Ln6/v$b;

    invoke-direct {p2, p0}, Ln6/v$b;-><init>(Ln6/v;)V

    iput-object p2, p0, Ln6/v;->j:Ly7/l;

    new-instance v3, Ln6/v$c;

    invoke-direct {v3, p0}, Ln6/v$c;-><init>(Ln6/v;)V

    iput-object v3, p0, Ln6/v;->l:Ly7/r;

    new-instance v4, Ln6/v$d;

    invoke-direct {v4, p0}, Ln6/v$d;-><init>(Ln6/v;)V

    iput-object v4, p0, Ln6/v;->m:Ly7/l;

    new-instance p2, Ln6/v$h;

    invoke-direct {p2, p0}, Ln6/v$h;-><init>(Ln6/v;)V

    iput-object p2, p0, Ln6/v;->p:Ly7/l;

    new-instance p2, Ln6/v$i;

    invoke-direct {p2, p0}, Ln6/v$i;-><init>(Ln6/v;)V

    iput-object p2, p0, Ln6/v;->q:Ly7/l;

    new-instance p2, Lf7/k;

    const-string p4, "dev.steenbakker.mobile_scanner/scanner/method"

    invoke-direct {p2, p3, p4}, Lf7/k;-><init>(Lf7/c;Ljava/lang/String;)V

    iput-object p2, p0, Ln6/v;->n:Lf7/k;

    invoke-static {p2}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-virtual {p2, p0}, Lf7/k;->e(Lf7/k$c;)V

    new-instance p2, Ln6/t;

    const/4 v5, 0x0

    const/16 v6, 0x10

    const/4 v7, 0x0

    move-object v0, p2

    move-object v1, p1

    move-object v2, p6

    invoke-direct/range {v0 .. v7}, Ln6/t;-><init>(Landroid/app/Activity;Lio/flutter/view/TextureRegistry;Ly7/r;Ly7/l;Ly7/l;ILkotlin/jvm/internal/g;)V

    iput-object p2, p0, Ln6/v;->o:Ln6/t;

    return-void
.end method

.method public static final synthetic a(Ln6/v;)Lf7/k$d;
    .locals 0

    iget-object p0, p0, Ln6/v;->k:Lf7/k$d;

    return-object p0
.end method

.method public static final synthetic b(Ln6/v;)Ln6/d;
    .locals 0

    iget-object p0, p0, Ln6/v;->f:Ln6/d;

    return-object p0
.end method

.method public static final synthetic c(Ln6/v;Lf7/k$d;)V
    .locals 0

    iput-object p1, p0, Ln6/v;->k:Lf7/k$d;

    return-void
.end method

.method private final d(Lf7/j;Lf7/k$d;)V
    .locals 3

    iput-object p2, p0, Ln6/v;->k:Lf7/k$d;

    new-instance p2, Ljava/io/File;

    iget-object p1, p1, Lf7/j;->b:Ljava/lang/Object;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {p2}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object p1

    iget-object p2, p0, Ln6/v;->o:Ln6/t;

    invoke-static {p2}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-static {p1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    iget-object v0, p0, Ln6/v;->j:Ly7/l;

    iget-object v1, p0, Ln6/v;->i:Ly7/l;

    const/4 v2, 0x0

    invoke-virtual {p2, p1, v2, v0, v1}, Ln6/t;->w(Landroid/net/Uri;Lz5/b;Ly7/l;Ly7/l;)V

    return-void
.end method

.method private final f(Lf7/k$d;)V
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Ln6/v;->o:Ln6/t;

    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ln6/t;->K()V

    invoke-interface {p1, v0}, Lf7/k$d;->success(Ljava/lang/Object;)V
    :try_end_0
    .catch Ln6/f0; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string v1, "MobileScanner"

    const-string v2, "Called resetScale() while stopped!"

    invoke-interface {p1, v1, v2, v0}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method private final g(Lf7/j;Lf7/k$d;)V
    .locals 5

    const-string v0, "MobileScanner"

    const/4 v1, 0x0

    :try_start_0
    iget-object v2, p0, Ln6/v;->o:Ln6/t;

    invoke-static {v2}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    iget-object p1, p1, Lf7/j;->b:Ljava/lang/Object;

    const-string v3, "null cannot be cast to non-null type kotlin.Double"

    invoke-static {p1, v3}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Double;

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Ln6/t;->M(D)V

    invoke-interface {p2, v1}, Lf7/k$d;->success(Ljava/lang/Object;)V
    :try_end_0
    .catch Ln6/f0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ln6/e0; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    const-string p1, "Scale should be within 0 and 1"

    goto :goto_0

    :catch_1
    const-string p1, "Called setScale() while stopped!"

    :goto_0
    invoke-interface {p2, v0, p1, v1}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_1
    return-void
.end method

.method private final h(Lf7/j;Lf7/k$d;)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "torch"

    invoke-virtual {v1, v3}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    const/4 v4, 0x0

    if-nez v3, :cond_0

    const/4 v9, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    move v9, v3

    :goto_0
    const-string v3, "facing"

    invoke-virtual {v1, v3}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-nez v3, :cond_1

    const/4 v3, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    :goto_1
    const-string v5, "formats"

    invoke-virtual {v1, v5}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    const-string v6, "returnImage"

    invoke-virtual {v1, v6}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    if-nez v6, :cond_2

    const/4 v7, 0x0

    goto :goto_2

    :cond_2
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    move v7, v6

    :goto_2
    const-string v6, "speed"

    invoke-virtual {v1, v6}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    const/4 v8, 0x1

    if-nez v6, :cond_3

    const/4 v6, 0x1

    goto :goto_3

    :cond_3
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    :goto_3
    const-string v10, "timeout"

    invoke-virtual {v1, v10}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    if-nez v10, :cond_4

    const/16 v10, 0xfa

    goto :goto_4

    :cond_4
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    :goto_4
    const-string v11, "cameraResolution"

    invoke-virtual {v1, v11}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/List;

    const-string v12, "useNewCameraSelector"

    invoke-virtual {v1, v12}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    if-nez v1, :cond_5

    const/16 v18, 0x0

    goto :goto_5

    :cond_5
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    move/from16 v18, v1

    :goto_5
    const/4 v1, 0x0

    if-eqz v11, :cond_6

    new-instance v12, Landroid/util/Size;

    invoke-interface {v11, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Number;

    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    move-result v13

    invoke-interface {v11, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v11

    invoke-direct {v12, v13, v11}, Landroid/util/Size;-><init>(II)V

    move-object/from16 v17, v12

    goto :goto_6

    :cond_6
    move-object/from16 v17, v1

    :goto_6
    if-eqz v5, :cond_9

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v11

    sget-object v12, Lo6/a;->Companion:Lo6/a$a;

    invoke-virtual {v12, v11}, Lo6/a$a;->a(I)Lo6/a;

    move-result-object v11

    invoke-virtual {v11}, Lo6/a;->i()I

    move-result v11

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-interface {v1, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_7
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    if-ne v5, v8, :cond_8

    new-instance v5, Lz5/b$a;

    invoke-direct {v5}, Lz5/b$a;-><init>()V

    invoke-static {v1}, Lp7/l;->p(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    new-array v4, v4, [I

    invoke-virtual {v5, v1, v4}, Lz5/b$a;->b(I[I)Lz5/b$a;

    move-result-object v1

    goto :goto_8

    :cond_8
    new-instance v4, Lz5/b$a;

    invoke-direct {v4}, Lz5/b$a;-><init>()V

    invoke-static {v1}, Lp7/l;->p(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v11

    invoke-interface {v1, v8, v11}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Lp7/l;->E(Ljava/util/Collection;)[I

    move-result-object v1

    array-length v11, v1

    invoke-static {v1, v11}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v1

    invoke-virtual {v4, v5, v1}, Lz5/b$a;->b(I[I)Lz5/b$a;

    move-result-object v1

    :goto_8
    invoke-virtual {v1}, Lz5/b$a;->a()Lz5/b;

    move-result-object v1

    :cond_9
    if-nez v3, :cond_a

    sget-object v3, Lx/q;->b:Lx/q;

    goto :goto_9

    :cond_a
    sget-object v3, Lx/q;->c:Lx/q;

    :goto_9
    invoke-static {v3}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    if-eqz v6, :cond_c

    if-eq v6, v8, :cond_b

    sget-object v4, Lo6/b;->UNRESTRICTED:Lo6/b;

    goto :goto_a

    :cond_b
    sget-object v4, Lo6/b;->NORMAL:Lo6/b;

    goto :goto_a

    :cond_c
    sget-object v4, Lo6/b;->NO_DUPLICATES:Lo6/b;

    :goto_a
    iget-object v5, v0, Ln6/v;->o:Ln6/t;

    invoke-static {v5}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    iget-object v11, v0, Ln6/v;->p:Ly7/l;

    iget-object v12, v0, Ln6/v;->q:Ly7/l;

    new-instance v13, Ln6/v$f;

    invoke-direct {v13, v2}, Ln6/v$f;-><init>(Lf7/k$d;)V

    new-instance v14, Ln6/v$g;

    invoke-direct {v14, v2}, Ln6/v$g;-><init>(Lf7/k$d;)V

    move-object/from16 p1, v14

    int-to-long v14, v10

    move-object v6, v1

    move-object v8, v3

    move-object v10, v4

    move-wide v1, v14

    move-object/from16 v14, p1

    move-wide v15, v1

    invoke-virtual/range {v5 .. v18}, Ln6/t;->O(Lz5/b;ZLx/q;ZLo6/b;Ly7/l;Ly7/l;Ly7/l;Ly7/l;JLandroid/util/Size;Z)V

    return-void
.end method

.method private final i(Lf7/k$d;)V
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Ln6/v;->o:Ln6/t;

    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ln6/t;->U()V

    invoke-interface {p1, v0}, Lf7/k$d;->success(Ljava/lang/Object;)V
    :try_end_0
    .catch Ln6/b; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-interface {p1, v0}, Lf7/k$d;->success(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method private final j(Lf7/k$d;)V
    .locals 1

    iget-object v0, p0, Ln6/v;->o:Ln6/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ln6/t;->V()V

    :cond_0
    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private final k(Lf7/j;Lf7/k$d;)V
    .locals 2

    iget-object v0, p0, Ln6/v;->o:Ln6/t;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "rect"

    invoke-virtual {p1, v1}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-virtual {v0, p1}, Ln6/t;->N(Ljava/util/List;)V

    :goto_0
    const/4 p1, 0x0

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final e(Ly6/c;)V
    .locals 2

    const-string v0, "activityPluginBinding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Ln6/v;->n:Lf7/k;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Lf7/k;->e(Lf7/k$c;)V

    :cond_0
    iput-object v1, p0, Ln6/v;->n:Lf7/k;

    iget-object v0, p0, Ln6/v;->o:Ln6/t;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ln6/t;->F()V

    :cond_1
    iput-object v1, p0, Ln6/v;->o:Ln6/t;

    iget-object v0, p0, Ln6/v;->g:Ln6/z;

    invoke-virtual {v0}, Ln6/z;->c()Lf7/p;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-interface {p1, v0}, Ly6/c;->c(Lf7/p;)V

    :cond_2
    return-void
.end method

.method public onMethodCall(Lf7/j;Lf7/k$d;)V
    .locals 3

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Ln6/v;->o:Ln6/t;

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Called "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lf7/j;->a:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " before initializing."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    const-string v1, "MobileScanner"

    invoke-interface {p2, v1, p1, v0}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_0
    iget-object v0, p1, Lf7/j;->a:Ljava/lang/String;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "updateScanWindow"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_0

    :cond_1
    invoke-direct {p0, p1, p2}, Ln6/v;->k(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_1
    const-string v1, "setScale"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_0

    :cond_2
    invoke-direct {p0, p1, p2}, Ln6/v;->g(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_2
    const-string p1, "request"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto/16 :goto_0

    :cond_3
    iget-object p1, p0, Ln6/v;->g:Ln6/z;

    iget-object v0, p0, Ln6/v;->e:Landroid/app/Activity;

    iget-object v1, p0, Ln6/v;->h:Ly7/l;

    new-instance v2, Ln6/v$e;

    invoke-direct {v2, p2}, Ln6/v$e;-><init>(Lf7/k$d;)V

    invoke-virtual {p1, v0, v1, v2}, Ln6/z;->e(Landroid/app/Activity;Ly7/l;Ln6/z$b;)V

    goto :goto_1

    :sswitch_3
    const-string p1, "state"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    iget-object p1, p0, Ln6/v;->g:Ln6/z;

    iget-object v0, p0, Ln6/v;->e:Landroid/app/Activity;

    invoke-virtual {p1, v0}, Ln6/z;->d(Landroid/app/Activity;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    goto :goto_1

    :sswitch_4
    const-string v1, "start"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    invoke-direct {p0, p1, p2}, Ln6/v;->h(Lf7/j;Lf7/k$d;)V

    goto :goto_1

    :sswitch_5
    const-string v1, "analyzeImage"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_0

    :cond_5
    invoke-direct {p0, p1, p2}, Ln6/v;->d(Lf7/j;Lf7/k$d;)V

    goto :goto_1

    :sswitch_6
    const-string p1, "stop"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_0

    :cond_6
    invoke-direct {p0, p2}, Ln6/v;->i(Lf7/k$d;)V

    goto :goto_1

    :sswitch_7
    const-string p1, "toggleTorch"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_0

    :cond_7
    invoke-direct {p0, p2}, Ln6/v;->j(Lf7/k$d;)V

    goto :goto_1

    :sswitch_8
    const-string p1, "resetScale"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    goto :goto_0

    :cond_8
    invoke-direct {p0, p2}, Ln6/v;->f(Lf7/k$d;)V

    goto :goto_1

    :cond_9
    :goto_0
    invoke-interface {p2}, Lf7/k$d;->notImplemented()V

    :goto_1
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x649d0ac5 -> :sswitch_8
        -0x2716e2f8 -> :sswitch_7
        0x360802 -> :sswitch_6
        0xfecb6f -> :sswitch_5
        0x68ac462 -> :sswitch_4
        0x68ac491 -> :sswitch_3
        0x414ef28f -> :sswitch_2
        0x53aeca08 -> :sswitch_1
        0x78a16a76 -> :sswitch_0
    .end sparse-switch
.end method
