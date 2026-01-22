.class final Ln6/v$g;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/v;->h(Lf7/j;Lf7/k$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/l<",
        "Ljava/lang/Exception;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Lf7/k$d;


# direct methods
.method constructor <init>(Lf7/k$d;)V
    .locals 0

    iput-object p1, p0, Ln6/v$g;->e:Lf7/k$d;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method

.method public static synthetic a(Ljava/lang/Exception;Lf7/k$d;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/v$g;->e(Ljava/lang/Exception;Lf7/k$d;)V

    return-void
.end method

.method private static final e(Ljava/lang/Exception;Lf7/k$d;)V
    .locals 3

    const-string v0, "$it"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$result"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Ln6/a;

    const/4 v1, 0x0

    const-string v2, "MobileScanner"

    if-eqz v0, :cond_0

    const-string p0, "Called start() while already started"

    :goto_0
    invoke-interface {p1, v2, p0, v1}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    instance-of v0, p0, Ln6/e;

    if-eqz v0, :cond_1

    const-string p0, "Error occurred when setting up camera!"

    goto :goto_0

    :cond_1
    instance-of p0, p0, Ln6/d0;

    if-eqz p0, :cond_2

    const-string p0, "No camera found or failed to open camera!"

    goto :goto_0

    :cond_2
    const-string p0, "Unknown error occurred."

    goto :goto_0

    :goto_1
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Exception;)V
    .locals 3

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iget-object v1, p0, Ln6/v$g;->e:Lf7/k$d;

    new-instance v2, Ln6/y;

    invoke-direct {v2, p1, v1}, Ln6/y;-><init>(Ljava/lang/Exception;Lf7/k$d;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Exception;

    invoke-virtual {p0, p1}, Ln6/v$g;->d(Ljava/lang/Exception;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
