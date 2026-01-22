.class final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n5;


# instance fields
.field private final a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

.field private final b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;

.field private final c:Z

.field private final d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;


# direct methods
.method private constructor <init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;

    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;->g(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->c:Z

    iput-object p2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    iput-object p3, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    return-void
.end method

.method static j(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;
    .locals 1

    new-instance v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;

    invoke-direct {v0, p0, p1, p2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;-><init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;)V

    return-object v0
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;->g(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;->e(Ljava/lang/Object;)V

    return-void
.end method

.method public final b()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    instance-of v1, v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->p()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-interface {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;->h()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s4;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s4;->s()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    move-result-object v0

    return-object v0
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;->b(Ljava/lang/Object;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->k()Z

    move-result p1

    return p1
.end method

.method public final d(Ljava/lang/Object;)I
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    iget-boolean v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->c:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;->b(Ljava/lang/Object;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object p1

    mul-int/lit8 v0, v0, 0x35

    iget-object p1, p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a6;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a6;->hashCode()I

    move-result p1

    add-int/2addr v0, p1

    :cond_0
    return v0
.end method

.method public final e(Ljava/lang/Object;)I
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;->b(Ljava/lang/Object;)I

    move-result v0

    iget-boolean v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->c:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;->b(Ljava/lang/Object;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->b()I

    move-result p1

    add-int/2addr v0, p1

    :cond_0
    return v0
.end method

.method public final f(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;

    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p5;->c(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;Ljava/lang/Object;Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->c:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p5;->b(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;

    invoke-virtual {v1, p2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-boolean v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->c:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;->b(Ljava/lang/Object;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object p1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;->b(Ljava/lang/Object;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x1

    return p1
.end method

.method public final h(Ljava/lang/Object;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x6;)V
    .locals 5

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;->b(Ljava/lang/Object;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->f()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w2;

    invoke-interface {v2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w2;->b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w6;

    move-result-object v3

    sget-object v4, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w6;->zzi:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w6;

    if-ne v3, v4, :cond_1

    invoke-interface {v2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w2;->f()Z

    invoke-interface {v2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w2;->e()Z

    instance-of v3, v1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v3;

    invoke-interface {v2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w2;->zza()I

    move-result v2

    if-eqz v3, :cond_0

    check-cast v1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v3;

    invoke-virtual {v1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v3;->a()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x3;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y3;->b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    move-result-object v1

    goto :goto_1

    :cond_0
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    :goto_1
    invoke-interface {p2, v2, v1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x6;->G(ILjava/lang/Object;)V

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Found invalid MessageSet item."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->b:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e6;->i(Ljava/lang/Object;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x6;)V

    return-void
.end method

.method public final i(Ljava/lang/Object;[BIILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;)V
    .locals 10

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    iget-object v1, v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->zzc:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f6;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f6;->c()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f6;

    move-result-object v2

    if-ne v1, v2, :cond_0

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f6;->f()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f6;

    move-result-object v1

    iput-object v1, v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->zzc:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f6;

    :cond_0
    check-cast p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;->I()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object p1

    const/4 v0, 0x0

    move-object v2, v0

    :goto_0
    if-ge p3, p4, :cond_a

    invoke-static {p2, p3, p5}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s1;->j([BILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;)I

    move-result v4

    iget p3, p5, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;->a:I

    const/16 v3, 0xb

    const/4 v5, 0x2

    if-eq p3, v3, :cond_3

    and-int/lit8 v3, p3, 0x7

    if-ne v3, v5, :cond_2

    iget-object v2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    iget-object v3, p5, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s2;

    iget-object v5, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    ushr-int/lit8 v6, p3, 0x3

    invoke-virtual {v2, v3, v5, v6}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;->d(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s2;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;I)Ljava/lang/Object;

    move-result-object v8

    if-eqz v8, :cond_1

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c5;->a()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c5;

    move-result-object p3

    move-object v2, v8

    check-cast v2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

    iget-object v3, v2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;->c:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {p3, v3}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c5;->b(Ljava/lang/Class;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n5;

    move-result-object p3

    invoke-static {p3, p2, v4, p4, p5}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s1;->d(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n5;[BIILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;)I

    move-result p3

    iget-object v2, v2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;

    iget-object v3, p5, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;->c:Ljava/lang/Object;

    invoke-virtual {p1, v2, v3}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->i(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w2;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    move v2, p3

    move-object v3, p2

    move v5, p4

    move-object v6, v1

    move-object v7, p5

    invoke-static/range {v2 .. v7}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s1;->i(I[BIILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f6;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;)I

    move-result p3

    :goto_1
    move-object v2, v8

    goto :goto_0

    :cond_2
    invoke-static {p3, p2, v4, p4, p5}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s1;->p(I[BIILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;)I

    move-result p3

    goto :goto_0

    :cond_3
    const/4 p3, 0x0

    move-object v3, v0

    :goto_2
    if-ge v4, p4, :cond_8

    invoke-static {p2, v4, p5}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s1;->j([BILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;)I

    move-result v4

    iget v6, p5, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;->a:I

    ushr-int/lit8 v7, v6, 0x3

    and-int/lit8 v8, v6, 0x7

    if-eq v7, v5, :cond_6

    const/4 v9, 0x3

    if-eq v7, v9, :cond_4

    goto :goto_3

    :cond_4
    if-eqz v2, :cond_5

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c5;->a()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c5;

    move-result-object v6

    move-object v7, v2

    check-cast v7, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

    iget-object v8, v7, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;->c:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    invoke-virtual {v6, v8}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c5;->b(Ljava/lang/Class;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n5;

    move-result-object v6

    invoke-static {v6, p2, v4, p4, p5}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s1;->d(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n5;[BIILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;)I

    move-result v4

    iget-object v6, v7, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;

    iget-object v7, p5, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;->c:Ljava/lang/Object;

    invoke-virtual {p1, v6, v7}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->i(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w2;Ljava/lang/Object;)V

    goto :goto_2

    :cond_5
    if-ne v8, v5, :cond_7

    invoke-static {p2, v4, p5}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s1;->a([BILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;)I

    move-result v4

    iget-object v3, p5, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;->c:Ljava/lang/Object;

    check-cast v3, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;

    goto :goto_2

    :cond_6
    if-nez v8, :cond_7

    invoke-static {p2, v4, p5}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s1;->j([BILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;)I

    move-result v4

    iget p3, p5, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;->a:I

    iget-object v2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;

    iget-object v6, p5, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s2;

    iget-object v7, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x4;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    invoke-virtual {v2, v6, v7, p3}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t2;->d(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s2;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;I)Ljava/lang/Object;

    move-result-object v2

    goto :goto_2

    :cond_7
    :goto_3
    const/16 v7, 0xc

    if-eq v6, v7, :cond_8

    invoke-static {v6, p2, v4, p4, p5}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s1;->p(I[BIILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r1;)I

    move-result v4

    goto :goto_2

    :cond_8
    if-eqz v3, :cond_9

    shl-int/lit8 p3, p3, 0x3

    or-int/2addr p3, v5

    invoke-virtual {v1, p3, v3}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f6;->j(ILjava/lang/Object;)V

    :cond_9
    move p3, v4

    goto/16 :goto_0

    :cond_a
    if-ne p3, p4, :cond_b

    return-void

    :cond_b
    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s3;->e()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s3;

    move-result-object p1

    throw p1
.end method
