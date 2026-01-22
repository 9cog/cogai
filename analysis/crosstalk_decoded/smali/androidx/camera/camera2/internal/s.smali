.class public Landroidx/camera/camera2/internal/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/b0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/camera2/internal/s$a;,
        Landroidx/camera/camera2/internal/s$b;,
        Landroidx/camera/camera2/internal/s$c;
    }
.end annotation


# instance fields
.field final b:Landroidx/camera/camera2/internal/s$b;

.field final c:Ljava/util/concurrent/Executor;

.field private final d:Ljava/lang/Object;

.field private final e:Landroidx/camera/camera2/internal/compat/f0;

.field private final f:Landroidx/camera/core/impl/b0$c;

.field private final g:Landroidx/camera/core/impl/h2$b;

.field private final h:Landroidx/camera/camera2/internal/g2;

.field private final i:Landroidx/camera/camera2/internal/t3;

.field private final j:Landroidx/camera/camera2/internal/o3;

.field private final k:Landroidx/camera/camera2/internal/d2;

.field l:Landroidx/camera/camera2/internal/v3;

.field private final m:Lw/g;

.field private final n:Landroidx/camera/camera2/internal/q0;

.field private o:I

.field private volatile p:Z

.field private volatile q:I

.field private final r:Lu/a;

.field private final s:Lu/b;

.field private final t:Ljava/util/concurrent/atomic/AtomicLong;

.field private volatile u:Lb5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private v:I

.field private w:J

.field private final x:Landroidx/camera/camera2/internal/s$a;


# direct methods
.method constructor <init>(Landroidx/camera/camera2/internal/compat/f0;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/Executor;Landroidx/camera/core/impl/b0$c;Landroidx/camera/core/impl/b2;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/camera/camera2/internal/s;->d:Ljava/lang/Object;

    new-instance v0, Landroidx/camera/core/impl/h2$b;

    invoke-direct {v0}, Landroidx/camera/core/impl/h2$b;-><init>()V

    iput-object v0, p0, Landroidx/camera/camera2/internal/s;->g:Landroidx/camera/core/impl/h2$b;

    const/4 v1, 0x0

    iput v1, p0, Landroidx/camera/camera2/internal/s;->o:I

    iput-boolean v1, p0, Landroidx/camera/camera2/internal/s;->p:Z

    const/4 v1, 0x2

    iput v1, p0, Landroidx/camera/camera2/internal/s;->q:I

    new-instance v1, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v2, 0x0

    invoke-direct {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object v1, p0, Landroidx/camera/camera2/internal/s;->t:Ljava/util/concurrent/atomic/AtomicLong;

    const/4 v1, 0x0

    invoke-static {v1}, Lb0/f;->h(Ljava/lang/Object;)Lb5/a;

    move-result-object v1

    iput-object v1, p0, Landroidx/camera/camera2/internal/s;->u:Lb5/a;

    const/4 v1, 0x1

    iput v1, p0, Landroidx/camera/camera2/internal/s;->v:I

    iput-wide v2, p0, Landroidx/camera/camera2/internal/s;->w:J

    new-instance v1, Landroidx/camera/camera2/internal/s$a;

    invoke-direct {v1}, Landroidx/camera/camera2/internal/s$a;-><init>()V

    iput-object v1, p0, Landroidx/camera/camera2/internal/s;->x:Landroidx/camera/camera2/internal/s$a;

    iput-object p1, p0, Landroidx/camera/camera2/internal/s;->e:Landroidx/camera/camera2/internal/compat/f0;

    iput-object p4, p0, Landroidx/camera/camera2/internal/s;->f:Landroidx/camera/core/impl/b0$c;

    iput-object p3, p0, Landroidx/camera/camera2/internal/s;->c:Ljava/util/concurrent/Executor;

    new-instance p4, Landroidx/camera/camera2/internal/s$b;

    invoke-direct {p4, p3}, Landroidx/camera/camera2/internal/s$b;-><init>(Ljava/util/concurrent/Executor;)V

    iput-object p4, p0, Landroidx/camera/camera2/internal/s;->b:Landroidx/camera/camera2/internal/s$b;

    iget v2, p0, Landroidx/camera/camera2/internal/s;->v:I

    invoke-virtual {v0, v2}, Landroidx/camera/core/impl/h2$b;->t(I)Landroidx/camera/core/impl/h2$b;

    invoke-static {p4}, Landroidx/camera/camera2/internal/r1;->d(Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;)Landroidx/camera/camera2/internal/r1;

    move-result-object p4

    invoke-virtual {v0, p4}, Landroidx/camera/core/impl/h2$b;->j(Landroidx/camera/core/impl/k;)Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/h2$b;->j(Landroidx/camera/core/impl/k;)Landroidx/camera/core/impl/h2$b;

    new-instance p4, Landroidx/camera/camera2/internal/d2;

    invoke-direct {p4, p0, p1, p3}, Landroidx/camera/camera2/internal/d2;-><init>(Landroidx/camera/camera2/internal/s;Landroidx/camera/camera2/internal/compat/f0;Ljava/util/concurrent/Executor;)V

    iput-object p4, p0, Landroidx/camera/camera2/internal/s;->k:Landroidx/camera/camera2/internal/d2;

    new-instance p4, Landroidx/camera/camera2/internal/g2;

    invoke-direct {p4, p0, p2, p3, p5}, Landroidx/camera/camera2/internal/g2;-><init>(Landroidx/camera/camera2/internal/s;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/Executor;Landroidx/camera/core/impl/b2;)V

    iput-object p4, p0, Landroidx/camera/camera2/internal/s;->h:Landroidx/camera/camera2/internal/g2;

    new-instance p2, Landroidx/camera/camera2/internal/t3;

    invoke-direct {p2, p0, p1, p3}, Landroidx/camera/camera2/internal/t3;-><init>(Landroidx/camera/camera2/internal/s;Landroidx/camera/camera2/internal/compat/f0;Ljava/util/concurrent/Executor;)V

    iput-object p2, p0, Landroidx/camera/camera2/internal/s;->i:Landroidx/camera/camera2/internal/t3;

    new-instance p2, Landroidx/camera/camera2/internal/o3;

    invoke-direct {p2, p0, p1, p3}, Landroidx/camera/camera2/internal/o3;-><init>(Landroidx/camera/camera2/internal/s;Landroidx/camera/camera2/internal/compat/f0;Ljava/util/concurrent/Executor;)V

    iput-object p2, p0, Landroidx/camera/camera2/internal/s;->j:Landroidx/camera/camera2/internal/o3;

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p4, 0x17

    if-lt p2, p4, :cond_0

    new-instance p2, Landroidx/camera/camera2/internal/d4;

    invoke-direct {p2, p1}, Landroidx/camera/camera2/internal/d4;-><init>(Landroidx/camera/camera2/internal/compat/f0;)V

    goto :goto_0

    :cond_0
    new-instance p2, Landroidx/camera/camera2/internal/e4;

    invoke-direct {p2}, Landroidx/camera/camera2/internal/e4;-><init>()V

    :goto_0
    iput-object p2, p0, Landroidx/camera/camera2/internal/s;->l:Landroidx/camera/camera2/internal/v3;

    new-instance p2, Lu/a;

    invoke-direct {p2, p5}, Lu/a;-><init>(Landroidx/camera/core/impl/b2;)V

    iput-object p2, p0, Landroidx/camera/camera2/internal/s;->r:Lu/a;

    new-instance p2, Lu/b;

    invoke-direct {p2, p5}, Lu/b;-><init>(Landroidx/camera/core/impl/b2;)V

    iput-object p2, p0, Landroidx/camera/camera2/internal/s;->s:Lu/b;

    new-instance p2, Lw/g;

    invoke-direct {p2, p0, p3}, Lw/g;-><init>(Landroidx/camera/camera2/internal/s;Ljava/util/concurrent/Executor;)V

    iput-object p2, p0, Landroidx/camera/camera2/internal/s;->m:Lw/g;

    new-instance p2, Landroidx/camera/camera2/internal/q0;

    invoke-direct {p2, p0, p1, p5, p3}, Landroidx/camera/camera2/internal/q0;-><init>(Landroidx/camera/camera2/internal/s;Landroidx/camera/camera2/internal/compat/f0;Landroidx/camera/core/impl/b2;Ljava/util/concurrent/Executor;)V

    iput-object p2, p0, Landroidx/camera/camera2/internal/s;->n:Landroidx/camera/camera2/internal/q0;

    new-instance p1, Landroidx/camera/camera2/internal/m;

    invoke-direct {p1, p0}, Landroidx/camera/camera2/internal/m;-><init>(Landroidx/camera/camera2/internal/s;)V

    invoke-interface {p3, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private D(I)I
    .locals 3

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->e:Landroidx/camera/camera2/internal/compat/f0;

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->CONTROL_AWB_AVAILABLE_MODES:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/compat/f0;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [I

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-direct {p0, p1, v0}, Landroidx/camera/camera2/internal/s;->K(I[I)Z

    move-result v2

    if-eqz v2, :cond_1

    return p1

    :cond_1
    const/4 p1, 0x1

    invoke-direct {p0, p1, v0}, Landroidx/camera/camera2/internal/s;->K(I[I)Z

    move-result v0

    if-eqz v0, :cond_2

    return p1

    :cond_2
    return v1
.end method

.method private J()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/camera/camera2/internal/s;->F()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private K(I[I)Z
    .locals 4

    array-length v0, p2

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    aget v3, p2, v2

    if-ne p1, v3, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v1
.end method

.method static L(Landroid/hardware/camera2/TotalCaptureResult;J)Z
    .locals 4

    invoke-virtual {p0}, Landroid/hardware/camera2/CaptureResult;->getRequest()Landroid/hardware/camera2/CaptureRequest;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0}, Landroid/hardware/camera2/CaptureResult;->getRequest()Landroid/hardware/camera2/CaptureRequest;

    move-result-object p0

    invoke-virtual {p0}, Landroid/hardware/camera2/CaptureRequest;->getTag()Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Landroidx/camera/core/impl/o2;

    if-eqz v0, :cond_2

    check-cast p0, Landroidx/camera/core/impl/o2;

    const-string v0, "CameraControlSessionUpdateId"

    invoke-virtual {p0, v0}, Landroidx/camera/core/impl/o2;->d(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Long;

    if-nez p0, :cond_1

    return v1

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    cmp-long p0, v2, p1

    if-ltz p0, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_2
    return v1
.end method

.method private static synthetic N()V
    .locals 0

    return-void
.end method

.method private synthetic O(Ljava/util/concurrent/Executor;Landroidx/camera/core/impl/k;)V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->x:Landroidx/camera/camera2/internal/s$a;

    invoke-virtual {v0, p1, p2}, Landroidx/camera/camera2/internal/s$a;->g(Ljava/util/concurrent/Executor;Landroidx/camera/core/impl/k;)V

    return-void
.end method

.method private static synthetic P()V
    .locals 0

    return-void
.end method

.method private synthetic Q()V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->m:Lw/g;

    invoke-virtual {v0}, Lw/g;->l()Landroidx/camera/camera2/internal/s$c;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/s;->t(Landroidx/camera/camera2/internal/s$c;)V

    return-void
.end method

.method private synthetic R(Ljava/util/List;IIILjava/lang/Void;)Lb5/a;
    .locals 0

    iget-object p5, p0, Landroidx/camera/camera2/internal/s;->n:Landroidx/camera/camera2/internal/q0;

    invoke-virtual {p5, p1, p2, p3, p4}, Landroidx/camera/camera2/internal/q0;->e(Ljava/util/List;III)Lb5/a;

    move-result-object p1

    return-object p1
.end method

.method private synthetic S(Landroidx/concurrent/futures/c$a;)V
    .locals 2

    invoke-virtual {p0}, Landroidx/camera/camera2/internal/s;->f0()J

    move-result-wide v0

    invoke-direct {p0, v0, v1}, Landroidx/camera/camera2/internal/s;->g0(J)Lb5/a;

    move-result-object v0

    invoke-static {v0, p1}, Lb0/f;->k(Lb5/a;Landroidx/concurrent/futures/c$a;)V

    return-void
.end method

.method private synthetic T(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/camera/camera2/internal/o;

    invoke-direct {v1, p0, p1}, Landroidx/camera/camera2/internal/o;-><init>(Landroidx/camera/camera2/internal/s;Landroidx/concurrent/futures/c$a;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    const-string p1, "updateSessionConfigAsync"

    return-object p1
.end method

.method private static synthetic U(JLandroidx/concurrent/futures/c$a;Landroid/hardware/camera2/TotalCaptureResult;)Z
    .locals 0

    invoke-static {p3, p0, p1}, Landroidx/camera/camera2/internal/s;->L(Landroid/hardware/camera2/TotalCaptureResult;J)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x0

    invoke-virtual {p2, p0}, Landroidx/concurrent/futures/c$a;->c(Ljava/lang/Object;)Z

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private synthetic V(JLandroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 1

    new-instance v0, Landroidx/camera/camera2/internal/h;

    invoke-direct {v0, p1, p2, p3}, Landroidx/camera/camera2/internal/h;-><init>(JLandroidx/concurrent/futures/c$a;)V

    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/s;->t(Landroidx/camera/camera2/internal/s$c;)V

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "waitForSessionUpdateId:"

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private g0(J)Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    new-instance v0, Landroidx/camera/camera2/internal/g;

    invoke-direct {v0, p0, p1, p2}, Landroidx/camera/camera2/internal/g;-><init>(Landroidx/camera/camera2/internal/s;J)V

    invoke-static {v0}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic k(Landroidx/camera/camera2/internal/s;Landroidx/concurrent/futures/c$a;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/camera/camera2/internal/s;->S(Landroidx/concurrent/futures/c$a;)V

    return-void
.end method

.method public static synthetic l(Landroidx/camera/camera2/internal/s;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Landroidx/camera/camera2/internal/s;->T(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic m(JLandroidx/concurrent/futures/c$a;Landroid/hardware/camera2/TotalCaptureResult;)Z
    .locals 0

    invoke-static {p0, p1, p2, p3}, Landroidx/camera/camera2/internal/s;->U(JLandroidx/concurrent/futures/c$a;Landroid/hardware/camera2/TotalCaptureResult;)Z

    move-result p0

    return p0
.end method

.method public static synthetic n(Landroidx/camera/camera2/internal/s;)V
    .locals 0

    invoke-direct {p0}, Landroidx/camera/camera2/internal/s;->Q()V

    return-void
.end method

.method public static synthetic o(Landroidx/camera/camera2/internal/s;Ljava/util/concurrent/Executor;Landroidx/camera/core/impl/k;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/camera/camera2/internal/s;->O(Ljava/util/concurrent/Executor;Landroidx/camera/core/impl/k;)V

    return-void
.end method

.method public static synthetic p(Landroidx/camera/camera2/internal/s;Ljava/util/List;IIILjava/lang/Void;)Lb5/a;
    .locals 0

    invoke-direct/range {p0 .. p5}, Landroidx/camera/camera2/internal/s;->R(Ljava/util/List;IIILjava/lang/Void;)Lb5/a;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic q(Landroidx/camera/camera2/internal/s;JLandroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/camera/camera2/internal/s;->V(JLandroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic r()V
    .locals 0

    invoke-static {}, Landroidx/camera/camera2/internal/s;->P()V

    return-void
.end method

.method public static synthetic s()V
    .locals 0

    invoke-static {}, Landroidx/camera/camera2/internal/s;->N()V

    return-void
.end method


# virtual methods
.method A()Landroidx/camera/core/impl/t0;
    .locals 7

    new-instance v0, Lr/a$a;

    invoke-direct {v0}, Lr/a$a;-><init>()V

    sget-object v1, Landroid/hardware/camera2/CaptureRequest;->CONTROL_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lr/a$a;->e(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Lr/a$a;

    iget-object v1, p0, Landroidx/camera/camera2/internal/s;->h:Landroidx/camera/camera2/internal/g2;

    invoke-virtual {v1, v0}, Landroidx/camera/camera2/internal/g2;->b(Lr/a$a;)V

    iget-object v1, p0, Landroidx/camera/camera2/internal/s;->r:Lu/a;

    invoke-virtual {v1, v0}, Lu/a;->a(Lr/a$a;)V

    iget-object v1, p0, Landroidx/camera/camera2/internal/s;->i:Landroidx/camera/camera2/internal/t3;

    invoke-virtual {v1, v0}, Landroidx/camera/camera2/internal/t3;->e(Lr/a$a;)V

    iget-boolean v1, p0, Landroidx/camera/camera2/internal/s;->p:Z

    const/4 v3, 0x2

    if-eqz v1, :cond_0

    sget-object v1, Landroid/hardware/camera2/CaptureRequest;->FLASH_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lr/a$a;->e(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Lr/a$a;

    goto :goto_0

    :cond_0
    iget v1, p0, Landroidx/camera/camera2/internal/s;->q:I

    if-eqz v1, :cond_2

    if-eq v1, v2, :cond_1

    :goto_0
    const/4 v1, 0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x3

    goto :goto_1

    :cond_2
    iget-object v1, p0, Landroidx/camera/camera2/internal/s;->s:Lu/b;

    invoke-virtual {v1, v3}, Lu/b;->a(I)I

    move-result v1

    :goto_1
    sget-object v3, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AE_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    invoke-virtual {p0, v1}, Landroidx/camera/camera2/internal/s;->B(I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v3, v1}, Lr/a$a;->e(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Lr/a$a;

    sget-object v1, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AWB_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    invoke-direct {p0, v2}, Landroidx/camera/camera2/internal/s;->D(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lr/a$a;->e(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Lr/a$a;

    iget-object v1, p0, Landroidx/camera/camera2/internal/s;->k:Landroidx/camera/camera2/internal/d2;

    invoke-virtual {v1, v0}, Landroidx/camera/camera2/internal/d2;->c(Lr/a$a;)V

    iget-object v1, p0, Landroidx/camera/camera2/internal/s;->m:Lw/g;

    invoke-virtual {v1}, Lw/g;->k()Lr/a;

    move-result-object v1

    invoke-interface {v1}, Landroidx/camera/core/impl/t0;->c()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/camera/core/impl/t0$a;

    invoke-virtual {v0}, Lr/a$a;->a()Landroidx/camera/core/impl/t1;

    move-result-object v4

    sget-object v5, Landroidx/camera/core/impl/t0$c;->ALWAYS_OVERRIDE:Landroidx/camera/core/impl/t0$c;

    invoke-interface {v1, v3}, Landroidx/camera/core/impl/t0;->a(Landroidx/camera/core/impl/t0$a;)Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v4, v3, v5, v6}, Landroidx/camera/core/impl/t1;->o(Landroidx/camera/core/impl/t0$a;Landroidx/camera/core/impl/t0$c;Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, Lr/a$a;->c()Lr/a;

    move-result-object v0

    return-object v0
.end method

.method B(I)I
    .locals 3

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->e:Landroidx/camera/camera2/internal/compat/f0;

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->CONTROL_AE_AVAILABLE_MODES:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/compat/f0;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [I

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-direct {p0, p1, v0}, Landroidx/camera/camera2/internal/s;->K(I[I)Z

    move-result v2

    if-eqz v2, :cond_1

    return p1

    :cond_1
    const/4 p1, 0x1

    invoke-direct {p0, p1, v0}, Landroidx/camera/camera2/internal/s;->K(I[I)Z

    move-result v0

    if-eqz v0, :cond_2

    return p1

    :cond_2
    return v1
.end method

.method C(I)I
    .locals 3

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->e:Landroidx/camera/camera2/internal/compat/f0;

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->CONTROL_AF_AVAILABLE_MODES:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/compat/f0;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [I

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-direct {p0, p1, v0}, Landroidx/camera/camera2/internal/s;->K(I[I)Z

    move-result v2

    if-eqz v2, :cond_1

    return p1

    :cond_1
    const/4 p1, 0x4

    invoke-direct {p0, p1, v0}, Landroidx/camera/camera2/internal/s;->K(I[I)Z

    move-result v2

    if-eqz v2, :cond_2

    return p1

    :cond_2
    const/4 p1, 0x1

    invoke-direct {p0, p1, v0}, Landroidx/camera/camera2/internal/s;->K(I[I)Z

    move-result v0

    if-eqz v0, :cond_3

    return p1

    :cond_3
    return v1
.end method

.method public E()Landroidx/camera/camera2/internal/o3;
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->j:Landroidx/camera/camera2/internal/o3;

    return-object v0
.end method

.method F()I
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Landroidx/camera/camera2/internal/s;->o:I

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public G()Landroidx/camera/camera2/internal/t3;
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->i:Landroidx/camera/camera2/internal/t3;

    return-object v0
.end method

.method public H()Landroidx/camera/camera2/internal/v3;
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->l:Landroidx/camera/camera2/internal/v3;

    return-object v0
.end method

.method I()V
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Landroidx/camera/camera2/internal/s;->o:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Landroidx/camera/camera2/internal/s;->o:I

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method M()Z
    .locals 1

    iget-boolean v0, p0, Landroidx/camera/camera2/internal/s;->p:Z

    return v0
.end method

.method W(Landroidx/camera/camera2/internal/s$c;)V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->b:Landroidx/camera/camera2/internal/s$b;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/s$b;->d(Landroidx/camera/camera2/internal/s$c;)V

    return-void
.end method

.method X()V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/s;->a0(I)V

    return-void
.end method

.method Y(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->h:Landroidx/camera/camera2/internal/g2;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/g2;->m(Z)V

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->i:Landroidx/camera/camera2/internal/t3;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/t3;->o(Z)V

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->j:Landroidx/camera/camera2/internal/o3;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/o3;->j(Z)V

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->k:Landroidx/camera/camera2/internal/d2;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/d2;->b(Z)V

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->m:Lw/g;

    invoke-virtual {v0, p1}, Lw/g;->s(Z)V

    return-void
.end method

.method public Z(Landroid/util/Rational;)V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->h:Landroidx/camera/camera2/internal/g2;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/g2;->n(Landroid/util/Rational;)V

    return-void
.end method

.method public a(Landroidx/camera/core/impl/h2$b;)V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->l:Landroidx/camera/camera2/internal/v3;

    invoke-interface {v0, p1}, Landroidx/camera/camera2/internal/v3;->a(Landroidx/camera/core/impl/h2$b;)V

    return-void
.end method

.method a0(I)V
    .locals 1

    iput p1, p0, Landroidx/camera/camera2/internal/s;->v:I

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->h:Landroidx/camera/camera2/internal/g2;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/g2;->o(I)V

    iget-object p1, p0, Landroidx/camera/camera2/internal/s;->n:Landroidx/camera/camera2/internal/q0;

    iget v0, p0, Landroidx/camera/camera2/internal/s;->v:I

    invoke-virtual {p1, v0}, Landroidx/camera/camera2/internal/q0;->d(I)V

    return-void
.end method

.method public b(F)Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/camera/camera2/internal/s;->J()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance p1, Lx/j$a;

    const-string v0, "Camera is not active."

    invoke-direct {p1, v0}, Lx/j$a;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lb0/f;->f(Ljava/lang/Throwable;)Lb5/a;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->i:Landroidx/camera/camera2/internal/t3;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/t3;->p(F)Lb5/a;

    move-result-object p1

    invoke-static {p1}, Lb0/f;->j(Lb5/a;)Lb5/a;

    move-result-object p1

    return-object p1
.end method

.method public b0(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->l:Landroidx/camera/camera2/internal/v3;

    invoke-interface {v0, p1}, Landroidx/camera/camera2/internal/v3;->e(Z)V

    return-void
.end method

.method public c(Ljava/util/List;II)Lb5/a;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/q0;",
            ">;II)",
            "Lb5/a<",
            "Ljava/util/List<",
            "Ljava/lang/Void;",
            ">;>;"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/camera/camera2/internal/s;->J()Z

    move-result v0

    if-nez v0, :cond_0

    const-string p1, "Camera2CameraControlImp"

    const-string p2, "Camera is not active."

    invoke-static {p1, p2}, Lx/r0;->k(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p1, Lx/j$a;

    invoke-direct {p1, p2}, Lx/j$a;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lb0/f;->f(Ljava/lang/Throwable;)Lb5/a;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/s;->x()I

    move-result v4

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->u:Lb5/a;

    invoke-static {v0}, Lb0/f;->j(Lb5/a;)Lb5/a;

    move-result-object v0

    invoke-static {v0}, Lb0/d;->a(Lb5/a;)Lb0/d;

    move-result-object v6

    new-instance v7, Landroidx/camera/camera2/internal/l;

    move-object v0, v7

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move v5, p3

    invoke-direct/range {v0 .. v5}, Landroidx/camera/camera2/internal/l;-><init>(Landroidx/camera/camera2/internal/s;Ljava/util/List;III)V

    iget-object p1, p0, Landroidx/camera/camera2/internal/s;->c:Ljava/util/concurrent/Executor;

    invoke-virtual {v6, v7, p1}, Lb0/d;->e(Lb0/a;Ljava/util/concurrent/Executor;)Lb0/d;

    move-result-object p1

    return-object p1
.end method

.method c0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/q0;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->f:Landroidx/camera/core/impl/b0$c;

    invoke-interface {v0, p1}, Landroidx/camera/core/impl/b0$c;->b(Ljava/util/List;)V

    return-void
.end method

.method public d(Landroidx/camera/core/impl/t0;)V
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->m:Lw/g;

    invoke-static {p1}, Lw/j$a;->e(Landroidx/camera/core/impl/t0;)Lw/j$a;

    move-result-object p1

    invoke-virtual {p1}, Lw/j$a;->d()Lw/j;

    move-result-object p1

    invoke-virtual {v0, p1}, Lw/g;->g(Lw/j;)Lb5/a;

    move-result-object p1

    new-instance v0, Landroidx/camera/camera2/internal/n;

    invoke-direct {v0}, Landroidx/camera/camera2/internal/n;-><init>()V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public d0()V
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/camera/camera2/internal/f;

    invoke-direct {v1, p0}, Landroidx/camera/camera2/internal/f;-><init>(Landroidx/camera/camera2/internal/s;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public e(F)Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/camera/camera2/internal/s;->J()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance p1, Lx/j$a;

    const-string v0, "Camera is not active."

    invoke-direct {p1, v0}, Lx/j$a;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lb0/f;->f(Ljava/lang/Throwable;)Lb5/a;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->i:Landroidx/camera/camera2/internal/t3;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/t3;->q(F)Lb5/a;

    move-result-object p1

    invoke-static {p1}, Lb0/f;->j(Lb5/a;)Lb5/a;

    move-result-object p1

    return-object p1
.end method

.method e0()Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    new-instance v0, Landroidx/camera/camera2/internal/i;

    invoke-direct {v0, p0}, Landroidx/camera/camera2/internal/i;-><init>(Landroidx/camera/camera2/internal/s;)V

    invoke-static {v0}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object v0

    invoke-static {v0}, Lb0/f;->j(Lb5/a;)Lb5/a;

    move-result-object v0

    return-object v0
.end method

.method public f()Landroid/graphics/Rect;
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->e:Landroidx/camera/camera2/internal/compat/f0;

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->SENSOR_INFO_ACTIVE_ARRAY_SIZE:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/compat/f0;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Rect;

    invoke-static {v0}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Rect;

    return-object v0
.end method

.method f0()J
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->t:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/camera/camera2/internal/s;->w:J

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->f:Landroidx/camera/core/impl/b0$c;

    invoke-interface {v0}, Landroidx/camera/core/impl/b0$c;->a()V

    iget-wide v0, p0, Landroidx/camera/camera2/internal/s;->w:J

    return-wide v0
.end method

.method public g(I)V
    .locals 2

    invoke-direct {p0}, Landroidx/camera/camera2/internal/s;->J()Z

    move-result v0

    if-nez v0, :cond_0

    const-string p1, "Camera2CameraControlImp"

    const-string v0, "Camera is not active."

    invoke-static {p1, v0}, Lx/r0;->k(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    iput p1, p0, Landroidx/camera/camera2/internal/s;->q:I

    iget-object p1, p0, Landroidx/camera/camera2/internal/s;->l:Landroidx/camera/camera2/internal/v3;

    iget v0, p0, Landroidx/camera/camera2/internal/s;->q:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    iget v0, p0, Landroidx/camera/camera2/internal/s;->q:I

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :cond_2
    :goto_0
    invoke-interface {p1, v1}, Landroidx/camera/camera2/internal/v3;->d(Z)V

    invoke-virtual {p0}, Landroidx/camera/camera2/internal/s;->e0()Lb5/a;

    move-result-object p1

    iput-object p1, p0, Landroidx/camera/camera2/internal/s;->u:Lb5/a;

    return-void
.end method

.method public h(Z)Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/camera/camera2/internal/s;->J()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance p1, Lx/j$a;

    const-string v0, "Camera is not active."

    invoke-direct {p1, v0}, Lx/j$a;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lb0/f;->f(Ljava/lang/Throwable;)Lb5/a;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->j:Landroidx/camera/camera2/internal/o3;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/o3;->d(Z)Lb5/a;

    move-result-object p1

    invoke-static {p1}, Lb0/f;->j(Lb5/a;)Lb5/a;

    move-result-object p1

    return-object p1
.end method

.method public i()Landroidx/camera/core/impl/t0;
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->m:Lw/g;

    invoke-virtual {v0}, Lw/g;->k()Lr/a;

    move-result-object v0

    return-object v0
.end method

.method public j()V
    .locals 3

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->m:Lw/g;

    invoke-virtual {v0}, Lw/g;->i()Lb5/a;

    move-result-object v0

    new-instance v1, Landroidx/camera/camera2/internal/j;

    invoke-direct {v1}, Landroidx/camera/camera2/internal/j;-><init>()V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method t(Landroidx/camera/camera2/internal/s$c;)V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->b:Landroidx/camera/camera2/internal/s$b;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/s$b;->b(Landroidx/camera/camera2/internal/s$c;)V

    return-void
.end method

.method u(Ljava/util/concurrent/Executor;Landroidx/camera/core/impl/k;)V
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/camera/camera2/internal/k;

    invoke-direct {v1, p0, p1, p2}, Landroidx/camera/camera2/internal/k;-><init>(Landroidx/camera/camera2/internal/s;Ljava/util/concurrent/Executor;Landroidx/camera/core/impl/k;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method v()V
    .locals 3

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Landroidx/camera/camera2/internal/s;->o:I

    if-eqz v1, :cond_0

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Landroidx/camera/camera2/internal/s;->o:I

    monitor-exit v0

    return-void

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Decrementing use count occurs more times than incrementing"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method w(Z)V
    .locals 3

    iput-boolean p1, p0, Landroidx/camera/camera2/internal/s;->p:Z

    if-nez p1, :cond_0

    new-instance p1, Landroidx/camera/core/impl/q0$a;

    invoke-direct {p1}, Landroidx/camera/core/impl/q0$a;-><init>()V

    iget v0, p0, Landroidx/camera/camera2/internal/s;->v:I

    invoke-virtual {p1, v0}, Landroidx/camera/core/impl/q0$a;->r(I)V

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroidx/camera/core/impl/q0$a;->s(Z)V

    new-instance v1, Lr/a$a;

    invoke-direct {v1}, Lr/a$a;-><init>()V

    sget-object v2, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AE_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/s;->B(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lr/a$a;->e(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Lr/a$a;

    sget-object v0, Landroid/hardware/camera2/CaptureRequest;->FLASH_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Lr/a$a;->e(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Lr/a$a;

    invoke-virtual {v1}, Lr/a$a;->c()Lr/a;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/camera/core/impl/q0$a;->e(Landroidx/camera/core/impl/t0;)V

    invoke-virtual {p1}, Landroidx/camera/core/impl/q0$a;->h()Landroidx/camera/core/impl/q0;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/camera/camera2/internal/s;->c0(Ljava/util/List;)V

    :cond_0
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/s;->f0()J

    return-void
.end method

.method public x()I
    .locals 1

    iget v0, p0, Landroidx/camera/camera2/internal/s;->q:I

    return v0
.end method

.method public y()Landroidx/camera/camera2/internal/g2;
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->h:Landroidx/camera/camera2/internal/g2;

    return-object v0
.end method

.method public z()Landroidx/camera/core/impl/h2;
    .locals 3

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->g:Landroidx/camera/core/impl/h2$b;

    iget v1, p0, Landroidx/camera/camera2/internal/s;->v:I

    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/h2$b;->t(I)Landroidx/camera/core/impl/h2$b;

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->g:Landroidx/camera/core/impl/h2$b;

    invoke-virtual {p0}, Landroidx/camera/camera2/internal/s;->A()Landroidx/camera/core/impl/t0;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/h2$b;->r(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/h2$b;

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->m:Lw/g;

    invoke-virtual {v0}, Lw/g;->k()Lr/a;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lr/a;->U(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    instance-of v1, v0, Ljava/lang/Integer;

    if-eqz v1, :cond_0

    iget-object v1, p0, Landroidx/camera/camera2/internal/s;->g:Landroidx/camera/core/impl/h2$b;

    const-string v2, "Camera2CameraControl"

    invoke-virtual {v1, v2, v0}, Landroidx/camera/core/impl/h2$b;->n(Ljava/lang/String;Ljava/lang/Object;)Landroidx/camera/core/impl/h2$b;

    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->g:Landroidx/camera/core/impl/h2$b;

    iget-wide v1, p0, Landroidx/camera/camera2/internal/s;->w:J

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v2, "CameraControlSessionUpdateId"

    invoke-virtual {v0, v2, v1}, Landroidx/camera/core/impl/h2$b;->n(Ljava/lang/String;Ljava/lang/Object;)Landroidx/camera/core/impl/h2$b;

    iget-object v0, p0, Landroidx/camera/camera2/internal/s;->g:Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v0}, Landroidx/camera/core/impl/h2$b;->o()Landroidx/camera/core/impl/h2;

    move-result-object v0

    return-object v0
.end method
