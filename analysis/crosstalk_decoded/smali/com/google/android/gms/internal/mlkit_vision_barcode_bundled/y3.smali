.class public Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final c:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s2;


# instance fields
.field protected volatile a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

.field private volatile b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s2;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s2;

    sput-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->c:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s2;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    check-cast v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b2;

    iget-object v0, v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b2;->i:[B

    array-length v0, v0

    return v0

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    invoke-interface {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;->c()I

    move-result v0

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    monitor-exit p0

    return-object v0

    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    if-nez v0, :cond_2

    sget-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    :goto_0
    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    invoke-interface {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;->e()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    move-result-object v0

    goto :goto_0

    :goto_1
    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final c(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    iput-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    return-object v0
.end method

.method protected final d(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_1

    :try_start_1
    iput-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    sget-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;
    :try_end_1
    .catch Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s3; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    :try_start_2
    iput-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    sget-object p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    iput-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    :goto_0
    monitor-exit p0

    return-void

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    iget-object v1, p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    if-nez v0, :cond_3

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    move-result-object v0

    invoke-virtual {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_3
    :goto_0
    if-eqz v0, :cond_5

    if-nez v1, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_5
    :goto_1
    if-eqz v0, :cond_6

    invoke-interface {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;->j()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->d(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;)V

    iget-object p1, p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_6
    invoke-interface {v1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;->j()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->d(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public hashCode()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
