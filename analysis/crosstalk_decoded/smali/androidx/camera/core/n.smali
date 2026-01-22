.class public final Landroidx/camera/core/n;
.super Landroidx/camera/core/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/n$c;,
        Landroidx/camera/core/n$b;,
        Landroidx/camera/core/n$e;,
        Landroidx/camera/core/n$f;,
        Landroidx/camera/core/n$g;,
        Landroidx/camera/core/n$d;,
        Landroidx/camera/core/n$h;
    }
.end annotation


# static fields
.field public static final x:Landroidx/camera/core/n$c;

.field static final y:Lf0/b;


# instance fields
.field private final n:Landroidx/camera/core/impl/o1$a;

.field private final o:I

.field private final p:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final q:I

.field private r:I

.field private s:Landroid/util/Rational;

.field t:Landroidx/camera/core/impl/h2$b;

.field private u:Lz/r;

.field private v:Lz/r0;

.field private final w:Lz/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/camera/core/n$c;

    invoke-direct {v0}, Landroidx/camera/core/n$c;-><init>()V

    sput-object v0, Landroidx/camera/core/n;->x:Landroidx/camera/core/n$c;

    new-instance v0, Lf0/b;

    invoke-direct {v0}, Lf0/b;-><init>()V

    sput-object v0, Landroidx/camera/core/n;->y:Lf0/b;

    return-void
.end method

.method constructor <init>(Landroidx/camera/core/impl/j1;)V
    .locals 1

    invoke-direct {p0, p1}, Landroidx/camera/core/w;-><init>(Landroidx/camera/core/impl/u2;)V

    new-instance p1, Lx/h0;

    invoke-direct {p1}, Lx/h0;-><init>()V

    iput-object p1, p0, Landroidx/camera/core/n;->n:Landroidx/camera/core/impl/o1$a;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Landroidx/camera/core/n;->p:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 p1, -0x1

    iput p1, p0, Landroidx/camera/core/n;->r:I

    iput-object v0, p0, Landroidx/camera/core/n;->s:Landroid/util/Rational;

    new-instance p1, Landroidx/camera/core/n$a;

    invoke-direct {p1, p0}, Landroidx/camera/core/n$a;-><init>(Landroidx/camera/core/n;)V

    iput-object p1, p0, Landroidx/camera/core/n;->w:Lz/q;

    invoke-virtual {p0}, Landroidx/camera/core/w;->j()Landroidx/camera/core/impl/u2;

    move-result-object p1

    check-cast p1, Landroidx/camera/core/impl/j1;

    sget-object v0, Landroidx/camera/core/impl/j1;->H:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {p1, v0}, Landroidx/camera/core/impl/j1;->b(Landroidx/camera/core/impl/t0$a;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroidx/camera/core/impl/j1;->S()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    iput v0, p0, Landroidx/camera/core/n;->o:I

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/camera/core/impl/j1;->U(I)I

    move-result p1

    iput p1, p0, Landroidx/camera/core/n;->q:I

    return-void
.end method

.method public static synthetic W(Landroidx/camera/core/n;Ljava/lang/String;Landroidx/camera/core/impl/j1;Landroidx/camera/core/impl/k2;Landroidx/camera/core/impl/h2;Landroidx/camera/core/impl/h2$f;)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Landroidx/camera/core/n;->i0(Ljava/lang/String;Landroidx/camera/core/impl/j1;Landroidx/camera/core/impl/k2;Landroidx/camera/core/impl/h2;Landroidx/camera/core/impl/h2$f;)V

    return-void
.end method

.method public static synthetic X(Ljava/util/List;)Ljava/lang/Void;
    .locals 0

    invoke-static {p0}, Landroidx/camera/core/n;->k0(Ljava/util/List;)Ljava/lang/Void;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic Y(Landroidx/camera/core/impl/o1;)V
    .locals 0

    invoke-static {p0}, Landroidx/camera/core/n;->j0(Landroidx/camera/core/impl/o1;)V

    return-void
.end method

.method private Z()V
    .locals 1

    iget-object v0, p0, Landroidx/camera/core/n;->v:Lz/r0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lz/r0;->e()V

    :cond_0
    return-void
.end method

.method private a0()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Landroidx/camera/core/n;->b0(Z)V

    return-void
.end method

.method private b0(Z)V
    .locals 2

    const-string v0, "ImageCapture"

    const-string v1, "clearPipeline"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Landroidx/camera/core/n;->u:Lz/r;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lz/r;->a()V

    iput-object v1, p0, Landroidx/camera/core/n;->u:Lz/r;

    :cond_0
    if-nez p1, :cond_1

    iget-object p1, p0, Landroidx/camera/core/n;->v:Lz/r0;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lz/r0;->e()V

    iput-object v1, p0, Landroidx/camera/core/n;->v:Lz/r0;

    :cond_1
    return-void
.end method

.method private c0(Ljava/lang/String;Landroidx/camera/core/impl/j1;Landroidx/camera/core/impl/k2;)Landroidx/camera/core/impl/h2$b;
    .locals 5

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    const/4 v0, 0x2

    new-array v1, v0, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    const/4 v3, 0x1

    aput-object p3, v1, v3

    const-string v4, "createPipeline(cameraId: %s, streamSpec: %s)"

    invoke-static {v4, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v4, "ImageCapture"

    invoke-static {v4, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p3}, Landroidx/camera/core/impl/k2;->e()Landroid/util/Size;

    move-result-object v1

    invoke-virtual {p0}, Landroidx/camera/core/w;->g()Landroidx/camera/core/impl/h0;

    move-result-object v4

    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v4, Landroidx/camera/core/impl/h0;

    invoke-interface {v4}, Landroidx/camera/core/impl/h0;->m()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-direct {p0}, Landroidx/camera/core/n;->h0()Z

    move-result v4

    if-eqz v4, :cond_1

    :cond_0
    const/4 v2, 0x1

    :cond_1
    iget-object v3, p0, Landroidx/camera/core/n;->u:Lz/r;

    if-eqz v3, :cond_2

    invoke-static {v2}, Lw0/h;->m(Z)V

    iget-object v3, p0, Landroidx/camera/core/n;->u:Lz/r;

    invoke-virtual {v3}, Lz/r;->a()V

    :cond_2
    new-instance v3, Lz/r;

    invoke-virtual {p0}, Landroidx/camera/core/w;->l()Lx/k;

    move-result-object v4

    invoke-direct {v3, p2, v1, v4, v2}, Lz/r;-><init>(Landroidx/camera/core/impl/j1;Landroid/util/Size;Lx/k;Z)V

    iput-object v3, p0, Landroidx/camera/core/n;->u:Lz/r;

    iget-object v1, p0, Landroidx/camera/core/n;->v:Lz/r0;

    if-nez v1, :cond_3

    new-instance v1, Lz/r0;

    iget-object v2, p0, Landroidx/camera/core/n;->w:Lz/q;

    invoke-direct {v1, v2}, Lz/r0;-><init>(Lz/q;)V

    iput-object v1, p0, Landroidx/camera/core/n;->v:Lz/r0;

    :cond_3
    iget-object v1, p0, Landroidx/camera/core/n;->v:Lz/r0;

    iget-object v2, p0, Landroidx/camera/core/n;->u:Lz/r;

    invoke-virtual {v1, v2}, Lz/r0;->l(Lz/r;)V

    iget-object v1, p0, Landroidx/camera/core/n;->u:Lz/r;

    invoke-virtual {p3}, Landroidx/camera/core/impl/k2;->e()Landroid/util/Size;

    move-result-object v2

    invoke-virtual {v1, v2}, Lz/r;->f(Landroid/util/Size;)Landroidx/camera/core/impl/h2$b;

    move-result-object v1

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x17

    if-lt v2, v3, :cond_4

    invoke-virtual {p0}, Landroidx/camera/core/n;->e0()I

    move-result v2

    if-ne v2, v0, :cond_4

    invoke-virtual {p0}, Landroidx/camera/core/w;->h()Landroidx/camera/core/impl/b0;

    move-result-object v0

    invoke-interface {v0, v1}, Landroidx/camera/core/impl/b0;->a(Landroidx/camera/core/impl/h2$b;)V

    :cond_4
    invoke-virtual {p3}, Landroidx/camera/core/impl/k2;->d()Landroidx/camera/core/impl/t0;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {p3}, Landroidx/camera/core/impl/k2;->d()Landroidx/camera/core/impl/t0;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroidx/camera/core/impl/h2$b;->g(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/h2$b;

    :cond_5
    new-instance v0, Lx/g0;

    invoke-direct {v0, p0, p1, p2, p3}, Lx/g0;-><init>(Landroidx/camera/core/n;Ljava/lang/String;Landroidx/camera/core/impl/j1;Landroidx/camera/core/impl/k2;)V

    invoke-virtual {v1, v0}, Landroidx/camera/core/impl/h2$b;->f(Landroidx/camera/core/impl/h2$c;)Landroidx/camera/core/impl/h2$b;

    return-object v1
.end method

.method private static g0(Ljava/util/List;I)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "[",
            "Landroid/util/Size;",
            ">;>;I)Z"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/util/Pair;

    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_2
    return v0
.end method

.method private h0()Z
    .locals 3

    invoke-virtual {p0}, Landroidx/camera/core/w;->g()Landroidx/camera/core/impl/h0;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0}, Landroidx/camera/core/w;->g()Landroidx/camera/core/impl/h0;

    move-result-object v0

    invoke-interface {v0}, Landroidx/camera/core/impl/h0;->i()Landroidx/camera/core/impl/w;

    move-result-object v0

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Landroidx/camera/core/impl/w;->Q(Landroidx/camera/core/impl/i2;)Landroidx/camera/core/impl/i2;

    move-result-object v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method private synthetic i0(Ljava/lang/String;Landroidx/camera/core/impl/j1;Landroidx/camera/core/impl/k2;Landroidx/camera/core/impl/h2;Landroidx/camera/core/impl/h2$f;)V
    .locals 0

    invoke-virtual {p0, p1}, Landroidx/camera/core/w;->y(Ljava/lang/String;)Z

    move-result p4

    if-eqz p4, :cond_0

    iget-object p4, p0, Landroidx/camera/core/n;->v:Lz/r0;

    invoke-virtual {p4}, Lz/r0;->j()V

    const/4 p4, 0x1

    invoke-direct {p0, p4}, Landroidx/camera/core/n;->b0(Z)V

    invoke-direct {p0, p1, p2, p3}, Landroidx/camera/core/n;->c0(Ljava/lang/String;Landroidx/camera/core/impl/j1;Landroidx/camera/core/impl/k2;)Landroidx/camera/core/impl/h2$b;

    move-result-object p1

    iput-object p1, p0, Landroidx/camera/core/n;->t:Landroidx/camera/core/impl/h2$b;

    invoke-virtual {p1}, Landroidx/camera/core/impl/h2$b;->o()Landroidx/camera/core/impl/h2;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/camera/core/w;->T(Landroidx/camera/core/impl/h2;)V

    invoke-virtual {p0}, Landroidx/camera/core/w;->E()V

    iget-object p1, p0, Landroidx/camera/core/n;->v:Lz/r0;

    invoke-virtual {p1}, Lz/r0;->k()V

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Landroidx/camera/core/n;->a0()V

    :goto_0
    return-void
.end method

.method private static synthetic j0(Landroidx/camera/core/impl/o1;)V
    .locals 3

    const-string v0, "ImageCapture"

    :try_start_0
    invoke-interface {p0}, Landroidx/camera/core/impl/o1;->acquireLatestImage()Landroidx/camera/core/o;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Discarding ImageProxy which was inadvertently acquired: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz p0, :cond_1

    :try_start_2
    invoke-interface {p0}, Landroidx/camera/core/o;->close()V
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_1

    :catchall_0
    move-exception v1

    if-eqz p0, :cond_0

    :try_start_3
    invoke-interface {p0}, Landroidx/camera/core/o;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception p0

    :try_start_4
    invoke-virtual {v1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    throw v1
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    move-exception p0

    const-string v1, "Failed to acquire latest image."

    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_1
    :goto_1
    return-void
.end method

.method private static synthetic k0(Ljava/util/List;)Ljava/lang/Void;
    .locals 0

    const/4 p0, 0x0

    return-object p0
.end method

.method private o0()V
    .locals 3

    iget-object v0, p0, Landroidx/camera/core/n;->p:Ljava/util/concurrent/atomic/AtomicReference;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/n;->p:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    monitor-exit v0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroidx/camera/core/w;->h()Landroidx/camera/core/impl/b0;

    move-result-object v1

    invoke-virtual {p0}, Landroidx/camera/core/n;->f0()I

    move-result v2

    invoke-interface {v1, v2}, Landroidx/camera/core/impl/b0;->g(I)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method


# virtual methods
.method public G()V
    .locals 2

    invoke-virtual {p0}, Landroidx/camera/core/w;->g()Landroidx/camera/core/impl/h0;

    move-result-object v0

    const-string v1, "Attached camera cannot be null"

    invoke-static {v0, v1}, Lw0/h;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public H()V
    .locals 0

    invoke-direct {p0}, Landroidx/camera/core/n;->o0()V

    return-void
.end method

.method protected I(Landroidx/camera/core/impl/f0;Landroidx/camera/core/impl/u2$a;)Landroidx/camera/core/impl/u2;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/f0;",
            "Landroidx/camera/core/impl/u2$a<",
            "***>;)",
            "Landroidx/camera/core/impl/u2<",
            "*>;"
        }
    .end annotation

    invoke-interface {p1}, Landroidx/camera/core/impl/f0;->j()Landroidx/camera/core/impl/b2;

    move-result-object p1

    const-class v0, Le0/i;

    invoke-virtual {p1, v0}, Landroidx/camera/core/impl/b2;->a(Ljava/lang/Class;)Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p2}, Lx/a0;->a()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Landroidx/camera/core/impl/j1;->N:Landroidx/camera/core/impl/t0$a;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, v1, v2}, Landroidx/camera/core/impl/t0;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result p1

    const-string v0, "ImageCapture"

    if-eqz p1, :cond_0

    const-string p1, "Device quirk suggests software JPEG encoder, but it has been explicitly disabled."

    invoke-static {v0, p1}, Lx/r0;->k(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const-string p1, "Requesting software JPEG due to device quirk."

    invoke-static {v0, p1}, Lx/r0;->e(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p2}, Lx/a0;->a()Landroidx/camera/core/impl/t1;

    move-result-object p1

    invoke-interface {p1, v1, v2}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    :cond_1
    :goto_0
    invoke-interface {p2}, Lx/a0;->a()Landroidx/camera/core/impl/t1;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/camera/core/n;->d0(Landroidx/camera/core/impl/t1;)Z

    move-result p1

    invoke-interface {p2}, Lx/a0;->a()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Landroidx/camera/core/impl/j1;->K:Landroidx/camera/core/impl/t0$a;

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroidx/camera/core/impl/t0;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    const/16 v1, 0x100

    const/16 v3, 0x23

    if-eqz v0, :cond_5

    invoke-direct {p0}, Landroidx/camera/core/n;->h0()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    goto :goto_2

    :cond_3
    :goto_1
    const/4 v1, 0x1

    :goto_2
    const-string v2, "Cannot set non-JPEG buffer format with Extensions enabled."

    invoke-static {v1, v2}, Lw0/h;->b(ZLjava/lang/Object;)V

    invoke-interface {p2}, Lx/a0;->a()Landroidx/camera/core/impl/t1;

    move-result-object v1

    sget-object v2, Landroidx/camera/core/impl/l1;->f:Landroidx/camera/core/impl/t0$a;

    if-eqz p1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v3

    :goto_3
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v1, v2, p1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    goto :goto_7

    :cond_5
    if-eqz p1, :cond_6

    :goto_4
    invoke-interface {p2}, Lx/a0;->a()Landroidx/camera/core/impl/t1;

    move-result-object p1

    sget-object v0, Landroidx/camera/core/impl/l1;->f:Landroidx/camera/core/impl/t0$a;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :goto_5
    invoke-interface {p1, v0, v1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    goto :goto_7

    :cond_6
    invoke-interface {p2}, Lx/a0;->a()Landroidx/camera/core/impl/t1;

    move-result-object p1

    sget-object v0, Landroidx/camera/core/impl/n1;->o:Landroidx/camera/core/impl/t0$a;

    invoke-interface {p1, v0, v2}, Landroidx/camera/core/impl/t0;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-nez p1, :cond_7

    :goto_6
    invoke-interface {p2}, Lx/a0;->a()Landroidx/camera/core/impl/t1;

    move-result-object p1

    sget-object v0, Landroidx/camera/core/impl/l1;->f:Landroidx/camera/core/impl/t0$a;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_5

    :cond_7
    invoke-static {p1, v1}, Landroidx/camera/core/n;->g0(Ljava/util/List;I)Z

    move-result v0

    if-eqz v0, :cond_8

    goto :goto_6

    :cond_8
    invoke-static {p1, v3}, Landroidx/camera/core/n;->g0(Ljava/util/List;I)Z

    move-result p1

    if-eqz p1, :cond_9

    goto :goto_4

    :cond_9
    :goto_7
    invoke-interface {p2}, Landroidx/camera/core/impl/u2$a;->b()Landroidx/camera/core/impl/u2;

    move-result-object p1

    return-object p1
.end method

.method public K()V
    .locals 0

    invoke-direct {p0}, Landroidx/camera/core/n;->Z()V

    return-void
.end method

.method protected L(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/k2;
    .locals 1

    iget-object v0, p0, Landroidx/camera/core/n;->t:Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/h2$b;->g(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/h2$b;

    iget-object v0, p0, Landroidx/camera/core/n;->t:Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v0}, Landroidx/camera/core/impl/h2$b;->o()Landroidx/camera/core/impl/h2;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/camera/core/w;->T(Landroidx/camera/core/impl/h2;)V

    invoke-virtual {p0}, Landroidx/camera/core/w;->e()Landroidx/camera/core/impl/k2;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/camera/core/impl/k2;->f()Landroidx/camera/core/impl/k2$a;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/k2$a;->d(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/k2$a;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/camera/core/impl/k2$a;->a()Landroidx/camera/core/impl/k2;

    move-result-object p1

    return-object p1
.end method

.method protected M(Landroidx/camera/core/impl/k2;)Landroidx/camera/core/impl/k2;
    .locals 2

    invoke-virtual {p0}, Landroidx/camera/core/w;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/camera/core/w;->j()Landroidx/camera/core/impl/u2;

    move-result-object v1

    check-cast v1, Landroidx/camera/core/impl/j1;

    invoke-direct {p0, v0, v1, p1}, Landroidx/camera/core/n;->c0(Ljava/lang/String;Landroidx/camera/core/impl/j1;Landroidx/camera/core/impl/k2;)Landroidx/camera/core/impl/h2$b;

    move-result-object v0

    iput-object v0, p0, Landroidx/camera/core/n;->t:Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v0}, Landroidx/camera/core/impl/h2$b;->o()Landroidx/camera/core/impl/h2;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/camera/core/w;->T(Landroidx/camera/core/impl/h2;)V

    invoke-virtual {p0}, Landroidx/camera/core/w;->C()V

    return-object p1
.end method

.method public N()V
    .locals 0

    invoke-direct {p0}, Landroidx/camera/core/n;->Z()V

    invoke-direct {p0}, Landroidx/camera/core/n;->a0()V

    return-void
.end method

.method d0(Landroidx/camera/core/impl/t1;)Z
    .locals 7

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object v1, Landroidx/camera/core/impl/j1;->N:Landroidx/camera/core/impl/t0$a;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p1, v1, v2}, Landroidx/camera/core/impl/t0;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    invoke-direct {p0}, Landroidx/camera/core/n;->h0()Z

    move-result v4

    const-string v5, "ImageCapture"

    if-eqz v4, :cond_0

    const-string v0, "Software JPEG cannot be used with Extensions."

    invoke-static {v5, v0}, Lx/r0;->k(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    sget-object v4, Landroidx/camera/core/impl/j1;->K:Landroidx/camera/core/impl/t0$a;

    const/4 v6, 0x0

    invoke-interface {p1, v4, v6}, Landroidx/camera/core/impl/t0;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    const/16 v6, 0x100

    if-eq v4, v6, :cond_1

    const-string v0, "Software JPEG cannot be used with non-JPEG output buffer format."

    invoke-static {v5, v0}, Lx/r0;->k(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    move v3, v0

    :goto_0
    if-nez v3, :cond_2

    const-string v0, "Unable to support software JPEG. Disabling."

    invoke-static {v5, v0}, Lx/r0;->k(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1, v1, v2}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    :cond_2
    return v3
.end method

.method public e0()I
    .locals 1

    iget v0, p0, Landroidx/camera/core/n;->o:I

    return v0
.end method

.method public f0()I
    .locals 3

    iget-object v0, p0, Landroidx/camera/core/n;->p:Ljava/util/concurrent/atomic/AtomicReference;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Landroidx/camera/core/n;->r:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/camera/core/w;->j()Landroidx/camera/core/impl/u2;

    move-result-object v1

    check-cast v1, Landroidx/camera/core/impl/j1;

    const/4 v2, 0x2

    invoke-virtual {v1, v2}, Landroidx/camera/core/impl/j1;->T(I)I

    move-result v1

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public k(ZLandroidx/camera/core/impl/v2;)Landroidx/camera/core/impl/u2;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/camera/core/impl/v2;",
            ")",
            "Landroidx/camera/core/impl/u2<",
            "*>;"
        }
    .end annotation

    sget-object v0, Landroidx/camera/core/n;->x:Landroidx/camera/core/n$c;

    invoke-virtual {v0}, Landroidx/camera/core/n$c;->a()Landroidx/camera/core/impl/j1;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/camera/core/impl/j1;->D()Landroidx/camera/core/impl/v2$b;

    move-result-object v1

    invoke-virtual {p0}, Landroidx/camera/core/n;->e0()I

    move-result v2

    invoke-interface {p2, v1, v2}, Landroidx/camera/core/impl/v2;->a(Landroidx/camera/core/impl/v2$b;I)Landroidx/camera/core/impl/t0;

    move-result-object p2

    if-eqz p1, :cond_0

    invoke-virtual {v0}, Landroidx/camera/core/n$c;->a()Landroidx/camera/core/impl/j1;

    move-result-object p1

    invoke-static {p2, p1}, Landroidx/camera/core/impl/s0;->b(Landroidx/camera/core/impl/t0;Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/t0;

    move-result-object p2

    :cond_0
    if-nez p2, :cond_1

    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p2}, Landroidx/camera/core/n;->w(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/u2$a;

    move-result-object p1

    invoke-interface {p1}, Landroidx/camera/core/impl/u2$a;->b()Landroidx/camera/core/impl/u2;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method l0()V
    .locals 3

    iget-object v0, p0, Landroidx/camera/core/n;->p:Ljava/util/concurrent/atomic/AtomicReference;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/n;->p:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    monitor-exit v0

    return-void

    :cond_0
    iget-object v1, p0, Landroidx/camera/core/n;->p:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p0}, Landroidx/camera/core/n;->f0()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public m0(Landroid/util/Rational;)V
    .locals 0

    iput-object p1, p0, Landroidx/camera/core/n;->s:Landroid/util/Rational;

    return-void
.end method

.method n0(Ljava/util/List;)Lb5/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/q0;",
            ">;)",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    invoke-virtual {p0}, Landroidx/camera/core/w;->h()Landroidx/camera/core/impl/b0;

    move-result-object v0

    iget v1, p0, Landroidx/camera/core/n;->o:I

    iget v2, p0, Landroidx/camera/core/n;->q:I

    invoke-interface {v0, p1, v1, v2}, Landroidx/camera/core/impl/b0;->c(Ljava/util/List;II)Lb5/a;

    move-result-object p1

    new-instance v0, Lx/i0;

    invoke-direct {v0}, Lx/i0;-><init>()V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object v1

    invoke-static {p1, v0, v1}, Lb0/f;->o(Lb5/a;Ln/a;Ljava/util/concurrent/Executor;)Lb5/a;

    move-result-object p1

    return-object p1
.end method

.method p0()V
    .locals 3

    iget-object v0, p0, Landroidx/camera/core/n;->p:Ljava/util/concurrent/atomic/AtomicReference;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/camera/core/n;->p:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-nez v1, :cond_0

    monitor-exit v0

    return-void

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p0}, Landroidx/camera/core/n;->f0()I

    move-result v2

    if-eq v1, v2, :cond_1

    invoke-direct {p0}, Landroidx/camera/core/n;->o0()V

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "ImageCapture:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroidx/camera/core/w;->o()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    const/4 v1, 0x4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public w(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/u2$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/t0;",
            ")",
            "Landroidx/camera/core/impl/u2$a<",
            "***>;"
        }
    .end annotation

    invoke-static {p1}, Landroidx/camera/core/n$b;->d(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/n$b;

    move-result-object p1

    return-object p1
.end method
