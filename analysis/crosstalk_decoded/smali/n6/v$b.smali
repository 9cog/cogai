.class final Ln6/v$b;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/v;-><init>(Landroid/app/Activity;Ln6/d;Lf7/c;Ln6/z;Ly7/l;Lio/flutter/view/TextureRegistry;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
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


# instance fields
.field final synthetic e:Ln6/v;


# direct methods
.method constructor <init>(Ln6/v;)V
    .locals 0

    iput-object p1, p0, Ln6/v$b;->e:Ln6/v;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method

.method public static synthetic a(Ln6/v;Ljava/util/List;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/v$b;->e(Ln6/v;Ljava/util/List;)V

    return-void
.end method

.method private static final e(Ln6/v;Ljava/util/List;)V
    .locals 5

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Ln6/v;->a(Ln6/v;)Lf7/k$d;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v1, 0x2

    new-array v1, v1, [Lo7/j;

    const/4 v2, 0x0

    const-string v3, "name"

    const-string v4, "barcode"

    invoke-static {v3, v4}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v3

    aput-object v3, v1, v2

    const/4 v2, 0x1

    const-string v3, "data"

    invoke-static {v3, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v1, v2

    invoke-static {v1}, Lp7/b0;->f([Lo7/j;)Ljava/util/Map;

    move-result-object p1

    invoke-interface {v0, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    :cond_0
    const/4 p1, 0x0

    invoke-static {p0, p1}, Ln6/v;->c(Ln6/v;Lf7/k$d;)V

    return-void
.end method


# virtual methods
.method public final d(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iget-object v1, p0, Ln6/v$b;->e:Ln6/v;

    new-instance v2, Ln6/w;

    invoke-direct {v2, v1, p1}, Ln6/w;-><init>(Ln6/v;Ljava/util/List;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Ln6/v$b;->d(Ljava/util/List;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
