.class public final Lx/l1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx/l1$h;,
        Lx/l1$i;,
        Lx/l1$g;,
        Lx/l1$f;
    }
.end annotation


# static fields
.field public static final o:Landroid/util/Range;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Landroid/util/Size;

.field private final c:Lx/z;

.field private final d:Landroid/util/Range;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Landroidx/camera/core/impl/h0;

.field final f:Lb5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb5/a<",
            "Landroid/view/Surface;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Landroidx/concurrent/futures/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/c$a<",
            "Landroid/view/Surface;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Lb5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Landroidx/concurrent/futures/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/c$a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private final j:Landroidx/concurrent/futures/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/c$a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private final k:Landroidx/camera/core/impl/x0;

.field private l:Lx/l1$h;

.field private m:Lx/l1$i;

.field private n:Ljava/util/concurrent/Executor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Landroidx/camera/core/impl/k2;->a:Landroid/util/Range;

    sput-object v0, Lx/l1;->o:Landroid/util/Range;

    return-void
.end method

.method public constructor <init>(Landroid/util/Size;Landroidx/camera/core/impl/h0;Lx/z;Landroid/util/Range;Ljava/lang/Runnable;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Size;",
            "Landroidx/camera/core/impl/h0;",
            "Lx/z;",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lx/l1;->a:Ljava/lang/Object;

    iput-object p1, p0, Lx/l1;->b:Landroid/util/Size;

    iput-object p2, p0, Lx/l1;->e:Landroidx/camera/core/impl/h0;

    iput-object p3, p0, Lx/l1;->c:Lx/z;

    iput-object p4, p0, Lx/l1;->d:Landroid/util/Range;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "SurfaceRequest[size: "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, ", id: "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, "]"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    new-instance p3, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 p4, 0x0

    invoke-direct {p3, p4}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    new-instance v0, Lx/c1;

    invoke-direct {v0, p3, p2}, Lx/c1;-><init>(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;)V

    invoke-static {v0}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object v0

    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/concurrent/futures/c$a;

    invoke-static {p3}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/concurrent/futures/c$a;

    iput-object p3, p0, Lx/l1;->j:Landroidx/concurrent/futures/c$a;

    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v1, p4}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    new-instance v2, Lx/d1;

    invoke-direct {v2, v1, p2}, Lx/d1;-><init>(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;)V

    invoke-static {v2}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object v2

    iput-object v2, p0, Lx/l1;->h:Lb5/a;

    new-instance v3, Lx/l1$a;

    invoke-direct {v3, p0, p3, v0}, Lx/l1$a;-><init>(Lx/l1;Landroidx/concurrent/futures/c$a;Lb5/a;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p3

    invoke-static {v2, v3, p3}, Lb0/f;->b(Lb5/a;Lb0/c;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/concurrent/futures/c$a;

    invoke-static {p3}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/concurrent/futures/c$a;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0, p4}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lx/e1;

    invoke-direct {p4, v0, p2}, Lx/e1;-><init>(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;)V

    invoke-static {p4}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object p4

    iput-object p4, p0, Lx/l1;->f:Lb5/a;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/concurrent/futures/c$a;

    invoke-static {v0}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/concurrent/futures/c$a;

    iput-object v0, p0, Lx/l1;->g:Landroidx/concurrent/futures/c$a;

    new-instance v0, Lx/l1$b;

    const/16 v1, 0x22

    invoke-direct {v0, p0, p1, v1}, Lx/l1$b;-><init>(Lx/l1;Landroid/util/Size;I)V

    iput-object v0, p0, Lx/l1;->k:Landroidx/camera/core/impl/x0;

    invoke-virtual {v0}, Landroidx/camera/core/impl/x0;->k()Lb5/a;

    move-result-object p1

    new-instance v0, Lx/l1$c;

    invoke-direct {v0, p0, p1, p3, p2}, Lx/l1$c;-><init>(Lx/l1;Lb5/a;Landroidx/concurrent/futures/c$a;Ljava/lang/String;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p2

    invoke-static {p4, v0, p2}, Lb0/f;->b(Lb5/a;Lb0/c;Ljava/util/concurrent/Executor;)V

    new-instance p2, Lx/f1;

    invoke-direct {p2, p0}, Lx/f1;-><init>(Lx/l1;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p3

    invoke-interface {p1, p2, p3}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p1

    invoke-direct {p0, p1, p5}, Lx/l1;->l(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)Landroidx/concurrent/futures/c$a;

    move-result-object p1

    iput-object p1, p0, Lx/l1;->i:Landroidx/concurrent/futures/c$a;

    return-void
.end method

.method public static synthetic a(Lw0/a;Landroid/view/Surface;)V
    .locals 0

    invoke-static {p0, p1}, Lx/l1;->r(Lw0/a;Landroid/view/Surface;)V

    return-void
.end method

.method public static synthetic b(Lx/l1$i;Lx/l1$h;)V
    .locals 0

    invoke-static {p0, p1}, Lx/l1;->t(Lx/l1$i;Lx/l1$h;)V

    return-void
.end method

.method public static synthetic c(Lx/l1;Ljava/util/concurrent/atomic/AtomicReference;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lx/l1;->m(Ljava/util/concurrent/atomic/AtomicReference;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(Lw0/a;Landroid/view/Surface;)V
    .locals 0

    invoke-static {p0, p1}, Lx/l1;->s(Lw0/a;Landroid/view/Surface;)V

    return-void
.end method

.method public static synthetic e(Lx/l1;)V
    .locals 0

    invoke-direct {p0}, Lx/l1;->q()V

    return-void
.end method

.method public static synthetic f(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1, p2}, Lx/l1;->p(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic g(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1, p2}, Lx/l1;->n(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic h(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1, p2}, Lx/l1;->o(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic i(Lx/l1$i;Lx/l1$h;)V
    .locals 0

    invoke-static {p0, p1}, Lx/l1;->u(Lx/l1$i;Lx/l1$h;)V

    return-void
.end method

.method private l(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)Landroidx/concurrent/futures/c$a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Ljava/lang/Runnable;",
            ")",
            "Landroidx/concurrent/futures/c$a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    new-instance v1, Lx/i1;

    invoke-direct {v1, p0, v0}, Lx/i1;-><init>(Lx/l1;Ljava/util/concurrent/atomic/AtomicReference;)V

    invoke-static {v1}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object v1

    new-instance v2, Lx/l1$e;

    invoke-direct {v2, p0, p2}, Lx/l1$e;-><init>(Lx/l1;Ljava/lang/Runnable;)V

    invoke-static {v1, v2, p1}, Lb0/f;->b(Lb5/a;Lb0/c;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/concurrent/futures/c$a;

    invoke-static {p1}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/concurrent/futures/c$a;

    return-object p1
.end method

.method private synthetic m(Ljava/util/concurrent/atomic/AtomicReference;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "SurfaceRequest-surface-recreation("

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, ")"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private static synthetic n(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "-cancellation"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic o(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "-status"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic p(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "-Surface"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private synthetic q()V
    .locals 2

    iget-object v0, p0, Lx/l1;->f:Lb5/a;

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    return-void
.end method

.method private static synthetic r(Lw0/a;Landroid/view/Surface;)V
    .locals 1

    const/4 v0, 0x3

    invoke-static {v0, p1}, Lx/l1$g;->c(ILandroid/view/Surface;)Lx/l1$g;

    move-result-object p1

    invoke-interface {p0, p1}, Lw0/a;->accept(Ljava/lang/Object;)V

    return-void
.end method

.method private static synthetic s(Lw0/a;Landroid/view/Surface;)V
    .locals 1

    const/4 v0, 0x4

    invoke-static {v0, p1}, Lx/l1$g;->c(ILandroid/view/Surface;)Lx/l1$g;

    move-result-object p1

    invoke-interface {p0, p1}, Lw0/a;->accept(Ljava/lang/Object;)V

    return-void
.end method

.method private static synthetic t(Lx/l1$i;Lx/l1$h;)V
    .locals 0

    invoke-interface {p0, p1}, Lx/l1$i;->a(Lx/l1$h;)V

    return-void
.end method

.method private static synthetic u(Lx/l1$i;Lx/l1$h;)V
    .locals 0

    invoke-interface {p0, p1}, Lx/l1$i;->a(Lx/l1$h;)V

    return-void
.end method


# virtual methods
.method public j()Landroidx/camera/core/impl/x0;
    .locals 1

    iget-object v0, p0, Lx/l1;->k:Landroidx/camera/core/impl/x0;

    return-object v0
.end method

.method public k()Landroid/util/Size;
    .locals 1

    iget-object v0, p0, Lx/l1;->b:Landroid/util/Size;

    return-object v0
.end method

.method public v(Landroid/view/Surface;Ljava/util/concurrent/Executor;Lw0/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/Surface;",
            "Ljava/util/concurrent/Executor;",
            "Lw0/a<",
            "Lx/l1$g;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lx/l1;->g:Landroidx/concurrent/futures/c$a;

    invoke-virtual {v0, p1}, Landroidx/concurrent/futures/c$a;->c(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lx/l1;->f:Lb5/a;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isCancelled()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lx/l1;->f:Lb5/a;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    invoke-static {v0}, Lw0/h;->m(Z)V

    :try_start_0
    iget-object v0, p0, Lx/l1;->f:Lb5/a;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    new-instance v0, Lx/j1;

    invoke-direct {v0, p3, p1}, Lx/j1;-><init>(Lw0/a;Landroid/view/Surface;)V

    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    new-instance v0, Lx/k1;

    invoke-direct {v0, p3, p1}, Lx/k1;-><init>(Lw0/a;Landroid/view/Surface;)V

    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Lx/l1;->h:Lb5/a;

    new-instance v1, Lx/l1$d;

    invoke-direct {v1, p0, p3, p1}, Lx/l1$d;-><init>(Lx/l1;Lw0/a;Landroid/view/Surface;)V

    invoke-static {v0, v1, p2}, Lb0/f;->b(Lb5/a;Lb0/c;Ljava/util/concurrent/Executor;)V

    :goto_1
    return-void
.end method

.method public w(Ljava/util/concurrent/Executor;Lx/l1$i;)V
    .locals 2

    iget-object v0, p0, Lx/l1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p2, p0, Lx/l1;->m:Lx/l1$i;

    iput-object p1, p0, Lx/l1;->n:Ljava/util/concurrent/Executor;

    iget-object v1, p0, Lx/l1;->l:Lx/l1$h;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    new-instance v0, Lx/g1;

    invoke-direct {v0, p2, v1}, Lx/g1;-><init>(Lx/l1$i;Lx/l1$h;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_0
    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public x(Lx/l1$h;)V
    .locals 3

    iget-object v0, p0, Lx/l1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p0, Lx/l1;->l:Lx/l1$h;

    iget-object v1, p0, Lx/l1;->m:Lx/l1$i;

    iget-object v2, p0, Lx/l1;->n:Ljava/util/concurrent/Executor;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    if-eqz v2, :cond_0

    new-instance v0, Lx/h1;

    invoke-direct {v0, v1, p1}, Lx/h1;-><init>(Lx/l1$i;Lx/l1$h;)V

    invoke-interface {v2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_0
    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public y()Z
    .locals 3

    iget-object v0, p0, Lx/l1;->g:Landroidx/concurrent/futures/c$a;

    new-instance v1, Landroidx/camera/core/impl/x0$b;

    const-string v2, "Surface request will not complete."

    invoke-direct {v1, v2}, Landroidx/camera/core/impl/x0$b;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroidx/concurrent/futures/c$a;->f(Ljava/lang/Throwable;)Z

    move-result v0

    return v0
.end method
