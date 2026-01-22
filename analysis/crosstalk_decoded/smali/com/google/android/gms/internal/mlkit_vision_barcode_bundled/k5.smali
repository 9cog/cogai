.class final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field private final e:Ljava/util/ArrayDeque;

.field private f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;


# direct methods
.method synthetic constructor <init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/j5;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    instance-of p2, p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;

    if-eqz p2, :cond_0

    check-cast p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;

    new-instance p2, Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;->v()I

    move-result v0

    invoke-direct {p2, v0}, Ljava/util/ArrayDeque;-><init>(I)V

    iput-object p2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->e:Ljava/util/ArrayDeque;

    invoke-virtual {p2, p1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    invoke-static {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;->P(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->c(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;

    return-void

    :cond_0
    const/4 p2, 0x0

    iput-object p2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->e:Ljava/util/ArrayDeque;

    check-cast p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;

    goto :goto_0
.end method

.method private final c(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;
    .locals 1

    :goto_0
    instance-of v0, p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->e:Ljava/util/ArrayDeque;

    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    invoke-static {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;->P(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    move-result-object p1

    goto :goto_0

    :cond_0
    check-cast p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;

    return-object p1
.end method


# virtual methods
.method public final b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;
    .locals 3

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;

    if-eqz v0, :cond_3

    :cond_0
    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->e:Ljava/util/ArrayDeque;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->e:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;

    invoke-static {v1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;->Q(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->c(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;

    move-result-object v2

    invoke-virtual {v2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;->s()I

    move-result v1

    if-eqz v1, :cond_0

    :cond_2
    :goto_0
    iput-object v2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;

    return-object v0

    :cond_3
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final hasNext()Z
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final bridge synthetic next()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;

    move-result-object v0

    return-object v0
.end method

.method public final remove()V
    .locals 1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method
