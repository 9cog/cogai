.class Lf2/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf2/p;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lt3/e;

.field private final c:Lt3/b;

.field private final d:Lf2/b0;

.field private final e:I

.field private final f:Lf2/t;

.field private g:Le2/a;

.field private h:Lf2/c0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lf2/t;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/j;->a:Landroid/content/Context;

    invoke-static {p1}, Lt3/f;->a(Landroid/content/Context;)Lt3/b;

    move-result-object v0

    iput-object v0, p0, Lf2/j;->c:Lt3/b;

    iput-object p2, p0, Lf2/j;->f:Lf2/t;

    new-instance v0, Lf2/b0;

    invoke-direct {v0, p1, p2}, Lf2/b0;-><init>(Landroid/content/Context;Lf2/t;)V

    iput-object v0, p0, Lf2/j;->d:Lf2/b0;

    invoke-direct {p0}, Lf2/j;->s()I

    move-result v0

    iput v0, p0, Lf2/j;->e:I

    new-instance v0, Lf2/j$a;

    invoke-direct {v0, p0, p2, p1}, Lf2/j$a;-><init>(Lf2/j;Lf2/t;Landroid/content/Context;)V

    iput-object v0, p0, Lf2/j;->b:Lt3/e;

    return-void
.end method

.method public static synthetic f(Lf2/j;Lt3/h;)V
    .locals 0

    invoke-direct {p0, p1}, Lf2/j;->v(Lt3/h;)V

    return-void
.end method

.method public static synthetic g(Lf2/j;Landroid/app/Activity;Le2/a;Ljava/lang/Exception;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lf2/j;->w(Landroid/app/Activity;Le2/a;Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic h(Le2/a;Ljava/lang/Exception;)V
    .locals 0

    invoke-static {p0, p1}, Lf2/j;->t(Le2/a;Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic i(Lf2/u;Lw3/l;)V
    .locals 0

    invoke-static {p0, p1}, Lf2/j;->u(Lf2/u;Lw3/l;)V

    return-void
.end method

.method static synthetic j(Lf2/j;)Lf2/c0;
    .locals 0

    iget-object p0, p0, Lf2/j;->h:Lf2/c0;

    return-object p0
.end method

.method static synthetic k(Lf2/j;)Lt3/e;
    .locals 0

    iget-object p0, p0, Lf2/j;->b:Lt3/e;

    return-object p0
.end method

.method static synthetic l(Lf2/j;)Lt3/b;
    .locals 0

    iget-object p0, p0, Lf2/j;->c:Lt3/b;

    return-object p0
.end method

.method static synthetic m(Lf2/j;)Le2/a;
    .locals 0

    iget-object p0, p0, Lf2/j;->g:Le2/a;

    return-object p0
.end method

.method static synthetic n(Lf2/j;)Lf2/b0;
    .locals 0

    iget-object p0, p0, Lf2/j;->d:Lf2/b0;

    return-object p0
.end method

.method private static o(Lf2/t;)Lcom/google/android/gms/location/LocationRequest;
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-ge v0, v1, :cond_0

    invoke-static {p0}, Lf2/j;->p(Lf2/t;)Lcom/google/android/gms/location/LocationRequest;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance v0, Lcom/google/android/gms/location/LocationRequest$a;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lcom/google/android/gms/location/LocationRequest$a;-><init>(J)V

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lf2/t;->a()Lf2/l;

    move-result-object v1

    invoke-static {v1}, Lf2/j;->y(Lf2/l;)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/location/LocationRequest$a;->j(I)Lcom/google/android/gms/location/LocationRequest$a;

    invoke-virtual {p0}, Lf2/t;->c()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/location/LocationRequest$a;->d(J)Lcom/google/android/gms/location/LocationRequest$a;

    invoke-virtual {p0}, Lf2/t;->c()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/location/LocationRequest$a;->i(J)Lcom/google/android/gms/location/LocationRequest$a;

    invoke-virtual {p0}, Lf2/t;->b()J

    move-result-wide v1

    long-to-float p0, v1

    invoke-virtual {v0, p0}, Lcom/google/android/gms/location/LocationRequest$a;->h(F)Lcom/google/android/gms/location/LocationRequest$a;

    :cond_1
    invoke-virtual {v0}, Lcom/google/android/gms/location/LocationRequest$a;->a()Lcom/google/android/gms/location/LocationRequest;

    move-result-object p0

    return-object p0
.end method

.method private static p(Lf2/t;)Lcom/google/android/gms/location/LocationRequest;
    .locals 5

    invoke-static {}, Lcom/google/android/gms/location/LocationRequest;->b()Lcom/google/android/gms/location/LocationRequest;

    move-result-object v0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lf2/t;->a()Lf2/l;

    move-result-object v1

    invoke-static {v1}, Lf2/j;->y(Lf2/l;)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/location/LocationRequest;->A(I)Lcom/google/android/gms/location/LocationRequest;

    invoke-virtual {p0}, Lf2/t;->c()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/location/LocationRequest;->z(J)Lcom/google/android/gms/location/LocationRequest;

    invoke-virtual {p0}, Lf2/t;->c()J

    move-result-wide v1

    const-wide/16 v3, 0x2

    div-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/location/LocationRequest;->y(J)Lcom/google/android/gms/location/LocationRequest;

    invoke-virtual {p0}, Lf2/t;->b()J

    move-result-wide v1

    long-to-float p0, v1

    invoke-virtual {v0, p0}, Lcom/google/android/gms/location/LocationRequest;->B(F)Lcom/google/android/gms/location/LocationRequest;

    :cond_0
    return-object v0
.end method

.method private static q(Lcom/google/android/gms/location/LocationRequest;)Lt3/g;
    .locals 1

    new-instance v0, Lt3/g$a;

    invoke-direct {v0}, Lt3/g$a;-><init>()V

    invoke-virtual {v0, p0}, Lt3/g$a;->a(Lcom/google/android/gms/location/LocationRequest;)Lt3/g$a;

    invoke-virtual {v0}, Lt3/g$a;->b()Lt3/g;

    move-result-object p0

    return-object p0
.end method

.method private declared-synchronized s()I
    .locals 2

    monitor-enter p0

    :try_start_0
    new-instance v0, Ljava/security/SecureRandom;

    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    const/high16 v1, 0x10000

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private static synthetic t(Le2/a;Ljava/lang/Exception;)V
    .locals 1

    const-string p1, "Geolocator"

    const-string v0, "Error trying to get last the last known GPS location"

    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    if-eqz p0, :cond_0

    sget-object p1, Le2/b;->errorWhileAcquiringPosition:Le2/b;

    invoke-interface {p0, p1}, Le2/a;->a(Le2/b;)V

    :cond_0
    return-void
.end method

.method private static synthetic u(Lf2/u;Lw3/l;)V
    .locals 3

    invoke-virtual {p1}, Lw3/l;->m()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Le2/b;->locationServicesDisabled:Le2/b;

    invoke-interface {p0, v0}, Lf2/u;->a(Le2/b;)V

    :cond_0
    invoke-virtual {p1}, Lw3/l;->j()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lt3/h;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lt3/h;->b()Lt3/j;

    move-result-object p1

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lt3/j;->e()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lt3/j;->h()Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    :goto_1
    if-nez v2, :cond_4

    if-eqz p1, :cond_3

    goto :goto_2

    :cond_3
    const/4 v0, 0x0

    :cond_4
    :goto_2
    invoke-interface {p0, v0}, Lf2/u;->b(Z)V

    goto :goto_3

    :cond_5
    sget-object p1, Le2/b;->locationServicesDisabled:Le2/b;

    invoke-interface {p0, p1}, Lf2/u;->a(Le2/b;)V

    :goto_3
    return-void
.end method

.method private synthetic v(Lt3/h;)V
    .locals 0

    iget-object p1, p0, Lf2/j;->f:Lf2/t;

    invoke-direct {p0, p1}, Lf2/j;->x(Lf2/t;)V

    return-void
.end method

.method private synthetic w(Landroid/app/Activity;Le2/a;Ljava/lang/Exception;)V
    .locals 2

    instance-of v0, p3, Lz2/j;

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    sget-object p1, Le2/b;->locationServicesDisabled:Le2/b;

    invoke-interface {p2, p1}, Le2/a;->a(Le2/b;)V

    return-void

    :cond_0
    check-cast p3, Lz2/j;

    invoke-virtual {p3}, Lz2/b;->b()I

    move-result v0

    const/4 v1, 0x6

    if-ne v0, v1, :cond_2

    :try_start_0
    iget v0, p0, Lf2/j;->e:I

    invoke-virtual {p3, p1, v0}, Lz2/j;->c(Landroid/app/Activity;I)V
    :try_end_0
    .catch Landroid/content/IntentSender$SendIntentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_1
    check-cast p3, Lz2/b;

    invoke-virtual {p3}, Lz2/b;->b()I

    move-result p1

    const/16 p3, 0x2136

    if-ne p1, p3, :cond_2

    iget-object p1, p0, Lf2/j;->f:Lf2/t;

    invoke-direct {p0, p1}, Lf2/j;->x(Lf2/t;)V

    goto :goto_0

    :catch_0
    :cond_2
    sget-object p1, Le2/b;->locationServicesDisabled:Le2/b;

    invoke-interface {p2, p1}, Le2/a;->a(Le2/b;)V

    :goto_0
    return-void
.end method

.method private x(Lf2/t;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    invoke-static {p1}, Lf2/j;->o(Lf2/t;)Lcom/google/android/gms/location/LocationRequest;

    move-result-object p1

    iget-object v0, p0, Lf2/j;->d:Lf2/b0;

    invoke-virtual {v0}, Lf2/b0;->h()V

    iget-object v0, p0, Lf2/j;->c:Lt3/b;

    iget-object v1, p0, Lf2/j;->b:Lt3/e;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-interface {v0, p1, v1, v2}, Lt3/b;->e(Lcom/google/android/gms/location/LocationRequest;Lt3/e;Landroid/os/Looper;)Lw3/l;

    return-void
.end method

.method private static y(Lf2/l;)I
    .locals 1

    sget-object v0, Lf2/j$b;->a:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v0, 0x2

    if-eq p0, v0, :cond_1

    const/4 v0, 0x3

    if-eq p0, v0, :cond_0

    const/16 p0, 0x64

    return p0

    :cond_0
    const/16 p0, 0x66

    return p0

    :cond_1
    const/16 p0, 0x68

    return p0

    :cond_2
    const/16 p0, 0x69

    return p0
.end method


# virtual methods
.method public a(Landroid/app/Activity;Lf2/c0;Le2/a;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    iput-object p2, p0, Lf2/j;->h:Lf2/c0;

    iput-object p3, p0, Lf2/j;->g:Le2/a;

    iget-object p2, p0, Lf2/j;->f:Lf2/t;

    invoke-static {p2}, Lf2/j;->o(Lf2/t;)Lcom/google/android/gms/location/LocationRequest;

    move-result-object p2

    invoke-static {p2}, Lf2/j;->q(Lcom/google/android/gms/location/LocationRequest;)Lt3/g;

    move-result-object p2

    iget-object v0, p0, Lf2/j;->a:Landroid/content/Context;

    invoke-static {v0}, Lt3/f;->b(Landroid/content/Context;)Lt3/l;

    move-result-object v0

    invoke-interface {v0, p2}, Lt3/l;->b(Lt3/g;)Lw3/l;

    move-result-object p2

    new-instance v0, Lf2/h;

    invoke-direct {v0, p0}, Lf2/h;-><init>(Lf2/j;)V

    invoke-virtual {p2, v0}, Lw3/l;->g(Lw3/h;)Lw3/l;

    move-result-object p2

    new-instance v0, Lf2/i;

    invoke-direct {v0, p0, p1, p3}, Lf2/i;-><init>(Lf2/j;Landroid/app/Activity;Le2/a;)V

    invoke-virtual {p2, v0}, Lw3/l;->e(Lw3/g;)Lw3/l;

    return-void
.end method

.method public b(II)Z
    .locals 2

    iget v0, p0, Lf2/j;->e:I

    const/4 v1, 0x0

    if-ne p1, v0, :cond_3

    const/4 p1, -0x1

    if-ne p2, p1, :cond_2

    iget-object p1, p0, Lf2/j;->f:Lf2/t;

    if-eqz p1, :cond_1

    iget-object p2, p0, Lf2/j;->h:Lf2/c0;

    if-eqz p2, :cond_1

    iget-object p2, p0, Lf2/j;->g:Le2/a;

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0, p1}, Lf2/j;->x(Lf2/t;)V

    const/4 p1, 0x1

    return p1

    :cond_1
    :goto_0
    return v1

    :cond_2
    iget-object p1, p0, Lf2/j;->g:Le2/a;

    if-eqz p1, :cond_3

    sget-object p2, Le2/b;->locationServicesDisabled:Le2/b;

    invoke-interface {p1, p2}, Le2/a;->a(Le2/b;)V

    :cond_3
    return v1
.end method

.method public c(Lf2/u;)V
    .locals 2

    iget-object v0, p0, Lf2/j;->a:Landroid/content/Context;

    invoke-static {v0}, Lt3/f;->b(Landroid/content/Context;)Lt3/l;

    move-result-object v0

    new-instance v1, Lt3/g$a;

    invoke-direct {v1}, Lt3/g$a;-><init>()V

    invoke-virtual {v1}, Lt3/g$a;->b()Lt3/g;

    move-result-object v1

    invoke-interface {v0, v1}, Lt3/l;->b(Lt3/g;)Lw3/l;

    move-result-object v0

    new-instance v1, Lf2/e;

    invoke-direct {v1, p1}, Lf2/e;-><init>(Lf2/u;)V

    invoke-virtual {v0, v1}, Lw3/l;->c(Lw3/f;)Lw3/l;

    return-void
.end method

.method public d(Lf2/c0;Le2/a;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    iget-object v0, p0, Lf2/j;->c:Lt3/b;

    invoke-interface {v0}, Lt3/b;->g()Lw3/l;

    move-result-object v0

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lf2/f;

    invoke-direct {v1, p1}, Lf2/f;-><init>(Lf2/c0;)V

    invoke-virtual {v0, v1}, Lw3/l;->g(Lw3/h;)Lw3/l;

    move-result-object p1

    new-instance v0, Lf2/g;

    invoke-direct {v0, p2}, Lf2/g;-><init>(Le2/a;)V

    invoke-virtual {p1, v0}, Lw3/l;->e(Lw3/g;)Lw3/l;

    return-void
.end method

.method public e()V
    .locals 2

    iget-object v0, p0, Lf2/j;->d:Lf2/b0;

    invoke-virtual {v0}, Lf2/b0;->i()V

    iget-object v0, p0, Lf2/j;->c:Lt3/b;

    iget-object v1, p0, Lf2/j;->b:Lt3/e;

    invoke-interface {v0, v1}, Lt3/b;->c(Lt3/e;)Lw3/l;

    return-void
.end method

.method public synthetic r(Landroid/content/Context;)Z
    .locals 0

    invoke-static {p0, p1}, Lf2/o;->a(Lf2/p;Landroid/content/Context;)Z

    move-result p1

    return p1
.end method
