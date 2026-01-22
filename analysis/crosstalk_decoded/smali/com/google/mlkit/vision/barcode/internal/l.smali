.class final Lcom/google/mlkit/vision/barcode/internal/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/mlkit/vision/barcode/internal/j;


# instance fields
.field private a:Z

.field private final b:Landroid/content/Context;

.field private final c:Lq3/i;

.field private final d:Lq3/rh;

.field private e:Lq3/k;


# direct methods
.method constructor <init>(Landroid/content/Context;Lz5/b;Lq3/rh;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lq3/i;

    invoke-direct {v0}, Lq3/i;-><init>()V

    iput-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/l;->c:Lq3/i;

    iput-object p1, p0, Lcom/google/mlkit/vision/barcode/internal/l;->b:Landroid/content/Context;

    invoke-virtual {p2}, Lz5/b;->a()I

    move-result p1

    iput p1, v0, Lq3/i;->e:I

    iput-object p3, p0, Lcom/google/mlkit/vision/barcode/internal/l;->d:Lq3/rh;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 5

    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/l;->e:Lq3/k;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const/16 v0, 0xd

    :try_start_0
    iget-object v2, p0, Lcom/google/mlkit/vision/barcode/internal/l;->b:Landroid/content/Context;

    sget-object v3, Lcom/google/android/gms/dynamite/DynamiteModule;->b:Lcom/google/android/gms/dynamite/DynamiteModule$b;

    const-string v4, "com.google.android.gms.vision.dynamite"

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/dynamite/DynamiteModule;->d(Landroid/content/Context;Lcom/google/android/gms/dynamite/DynamiteModule$b;Ljava/lang/String;)Lcom/google/android/gms/dynamite/DynamiteModule;

    move-result-object v2

    const-string v3, "com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator"

    invoke-virtual {v2, v3}, Lcom/google/android/gms/dynamite/DynamiteModule;->c(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lq3/m;->g(Landroid/os/IBinder;)Lq3/n;

    move-result-object v2

    iget-object v3, p0, Lcom/google/mlkit/vision/barcode/internal/l;->b:Landroid/content/Context;

    invoke-static {v3}, Lk3/b;->G1(Ljava/lang/Object;)Lk3/a;

    move-result-object v3

    iget-object v4, p0, Lcom/google/mlkit/vision/barcode/internal/l;->c:Lq3/i;

    invoke-interface {v2, v3, v4}, Lq3/n;->a1(Lk3/a;Lq3/i;)Lq3/k;

    move-result-object v2

    iput-object v2, p0, Lcom/google/mlkit/vision/barcode/internal/l;->e:Lq3/k;

    if-nez v2, :cond_2

    iget-boolean v2, p0, Lcom/google/mlkit/vision/barcode/internal/l;->a:Z

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    const-string v1, "LegacyBarcodeScanner"

    const-string v2, "Request optional module download."

    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, p0, Lcom/google/mlkit/vision/barcode/internal/l;->b:Landroid/content/Context;

    const-string v2, "barcode"

    invoke-static {v1, v2}, Lx5/m;->c(Landroid/content/Context;Ljava/lang/String;)V

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/google/mlkit/vision/barcode/internal/l;->a:Z

    iget-object v1, p0, Lcom/google/mlkit/vision/barcode/internal/l;->d:Lq3/rh;

    sget-object v2, Lq3/dd;->zzB:Lq3/dd;

    invoke-static {v1, v2}, Lcom/google/mlkit/vision/barcode/internal/b;->e(Lq3/rh;Lq3/dd;)V

    new-instance v1, Lt5/a;

    const-string v2, "Waiting for the barcode module to be downloaded. Please wait."

    const/16 v3, 0xe

    invoke-direct {v1, v2, v3}, Lt5/a;-><init>(Ljava/lang/String;I)V

    throw v1

    :cond_2
    :goto_0
    iget-object v2, p0, Lcom/google/mlkit/vision/barcode/internal/l;->d:Lq3/rh;

    sget-object v3, Lq3/dd;->zza:Lq3/dd;

    invoke-static {v2, v3}, Lcom/google/mlkit/vision/barcode/internal/b;->e(Lq3/rh;Lq3/dd;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/google/android/gms/dynamite/DynamiteModule$a; {:try_start_0 .. :try_end_0} :catch_0

    return v1

    :catch_0
    move-exception v1

    new-instance v2, Lt5/a;

    const-string v3, "Failed to load deprecated vision dynamite module."

    invoke-direct {v2, v3, v0, v1}, Lt5/a;-><init>(Ljava/lang/String;ILjava/lang/Throwable;)V

    throw v2

    :catch_1
    move-exception v1

    new-instance v2, Lt5/a;

    const-string v3, "Failed to create legacy barcode detector."

    invoke-direct {v2, v3, v0, v1}, Lt5/a;-><init>(Ljava/lang/String;ILjava/lang/Throwable;)V

    throw v2
.end method

.method public final b(Le6/a;)Ljava/util/List;
    .locals 9

    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/l;->e:Lq3/k;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/google/mlkit/vision/barcode/internal/l;->a()Z

    :cond_0
    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/l;->e:Lq3/k;

    if-eqz v0, :cond_6

    invoke-static {v0}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq3/k;

    new-instance v8, Lq3/o;

    invoke-virtual {p1}, Le6/a;->k()I

    move-result v2

    invoke-virtual {p1}, Le6/a;->g()I

    move-result v3

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    invoke-virtual {p1}, Le6/a;->j()I

    move-result v1

    invoke-static {v1}, Lf6/b;->a(I)I

    move-result v7

    move-object v1, v8

    invoke-direct/range {v1 .. v7}, Lq3/o;-><init>(IIIJI)V

    :try_start_0
    invoke-virtual {p1}, Le6/a;->f()I

    move-result v1

    const/4 v2, -0x1

    const/4 v3, 0x0

    if-eq v1, v2, :cond_4

    const/16 v2, 0x11

    if-eq v1, v2, :cond_3

    const/16 v2, 0x23

    if-eq v1, v2, :cond_2

    const v2, 0x32315659

    if-ne v1, v2, :cond_1

    invoke-static {}, Lf6/c;->d()Lf6/c;

    move-result-object v1

    invoke-virtual {v1, p1, v3}, Lf6/c;->c(Le6/a;Z)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-static {v1}, Lk3/b;->G1(Ljava/lang/Object;)Lk3/a;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, v1, v8}, Lq3/k;->G1(Lk3/a;Lq3/o;)[Lq3/uh;

    move-result-object v0

    goto :goto_1

    :cond_1
    new-instance v0, Lt5/a;

    invoke-virtual {p1}, Le6/a;->f()I

    move-result p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unsupported image format: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x3

    invoke-direct {v0, p1, v1}, Lt5/a;-><init>(Ljava/lang/String;I)V

    throw v0

    :cond_2
    invoke-virtual {p1}, Le6/a;->i()[Landroid/media/Image$Plane;

    move-result-object v1

    invoke-static {v1}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Landroid/media/Image$Plane;

    aget-object v2, v1, v3

    invoke-virtual {v2}, Landroid/media/Image$Plane;->getRowStride()I

    move-result v2

    iput v2, v8, Lq3/o;->e:I

    aget-object v1, v1, v3

    invoke-virtual {v1}, Landroid/media/Image$Plane;->getBuffer()Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-static {v1}, Lk3/b;->G1(Ljava/lang/Object;)Lk3/a;

    move-result-object v1

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, Le6/a;->d()Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-static {v1}, Lk3/b;->G1(Ljava/lang/Object;)Lk3/a;

    move-result-object v1

    goto :goto_0

    :cond_4
    invoke-virtual {p1}, Le6/a;->c()Landroid/graphics/Bitmap;

    move-result-object v1

    invoke-static {v1}, Lk3/b;->G1(Ljava/lang/Object;)Lk3/a;

    move-result-object v1

    invoke-virtual {v0, v1, v8}, Lq3/k;->H1(Lk3/a;Lq3/o;)[Lq3/uh;

    move-result-object v0

    :goto_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    array-length v2, v0

    :goto_2
    if-ge v3, v2, :cond_5

    aget-object v4, v0, v3

    new-instance v5, Lb6/a;

    new-instance v6, Ld6/c;

    invoke-direct {v6, v4}, Ld6/c;-><init>(Lq3/uh;)V

    invoke-virtual {p1}, Le6/a;->e()Landroid/graphics/Matrix;

    move-result-object v4

    invoke-direct {v5, v6, v4}, Lb6/a;-><init>(Lc6/a;Landroid/graphics/Matrix;)V

    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_5
    return-object v1

    :catch_0
    move-exception p1

    new-instance v0, Lt5/a;

    const/16 v1, 0xd

    const-string v2, "Failed to detect with legacy barcode detector"

    invoke-direct {v0, v2, v1, p1}, Lt5/a;-><init>(Ljava/lang/String;ILjava/lang/Throwable;)V

    throw v0

    :cond_6
    new-instance p1, Lt5/a;

    const/16 v0, 0xe

    const-string v1, "Error initializing the legacy barcode scanner."

    invoke-direct {p1, v1, v0}, Lt5/a;-><init>(Ljava/lang/String;I)V

    throw p1
.end method

.method public final zzb()V
    .locals 3

    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/l;->e:Lq3/k;

    if-eqz v0, :cond_0

    :try_start_0
    invoke-virtual {v0}, Lq3/k;->c()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "LegacyBarcodeScanner"

    const-string v2, "Failed to release legacy barcode detector."

    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/l;->e:Lq3/k;

    :cond_0
    return-void
.end method
