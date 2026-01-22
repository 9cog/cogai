.class public Lh0/z0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh0/s0;


# instance fields
.field private final a:Lx/b1;

.field private final b:Ljava/util/concurrent/Executor;

.field private final c:Lw0/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw0/a<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lx/k;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Lx/k;->e()Lx/b1;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Lx/b1;

    iput-object v0, p0, Lh0/z0;->a:Lx/b1;

    invoke-virtual {p1}, Lx/k;->c()Ljava/util/concurrent/Executor;

    move-result-object v0

    iput-object v0, p0, Lh0/z0;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1}, Lx/k;->b()Lw0/a;

    move-result-object p1

    iput-object p1, p0, Lh0/z0;->c:Lw0/a;

    return-void
.end method

.method public static synthetic d(Lh0/z0;Lx/l1;)V
    .locals 0

    invoke-direct {p0, p1}, Lh0/z0;->f(Lx/l1;)V

    return-void
.end method

.method public static synthetic e(Lh0/z0;Lx/a1;)V
    .locals 0

    invoke-direct {p0, p1}, Lh0/z0;->g(Lx/a1;)V

    return-void
.end method

.method private synthetic f(Lx/l1;)V
    .locals 1

    iget-object v0, p0, Lh0/z0;->a:Lx/b1;

    invoke-interface {v0, p1}, Lx/b1;->b(Lx/l1;)V

    return-void
.end method

.method private synthetic g(Lx/a1;)V
    .locals 1

    iget-object v0, p0, Lh0/z0;->a:Lx/b1;

    invoke-interface {v0, p1}, Lx/b1;->a(Lx/a1;)V

    return-void
.end method


# virtual methods
.method public a(Lx/a1;)V
    .locals 2

    iget-object v0, p0, Lh0/z0;->b:Ljava/util/concurrent/Executor;

    new-instance v1, Lh0/y0;

    invoke-direct {v1, p0, p1}, Lh0/y0;-><init>(Lh0/z0;Lx/a1;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public b(Lx/l1;)V
    .locals 2

    iget-object v0, p0, Lh0/z0;->b:Ljava/util/concurrent/Executor;

    new-instance v1, Lh0/x0;

    invoke-direct {v1, p0, p1}, Lh0/x0;-><init>(Lh0/z0;Lx/l1;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public c(II)Lb5/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Snapshot not supported by external SurfaceProcessor"

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lb0/f;->f(Ljava/lang/Throwable;)Lb5/a;

    move-result-object p1

    return-object p1
.end method

.method public release()V
    .locals 0

    return-void
.end method
