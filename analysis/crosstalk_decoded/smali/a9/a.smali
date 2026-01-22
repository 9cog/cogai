.class public La9/a;
.super Lj9/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj9/g<",
        "[B>;"
    }
.end annotation


# instance fields
.field private final b:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/lang/String;

.field private final d:Ly8/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ly8/b;)V
    .locals 1

    invoke-direct {p0}, Lj9/g;-><init>()V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, La9/a;->b:Ljava/lang/ref/WeakReference;

    iput-object p2, p0, La9/a;->c:Ljava/lang/String;

    iput-object p3, p0, La9/a;->d:Ly8/b;

    return-void
.end method


# virtual methods
.method protected bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, La9/a;->j()[B

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, [B

    invoke-virtual {p0, p1}, La9/a;->k([B)[B

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic h(Ljava/lang/Object;Lb9/a;)V
    .locals 0

    check-cast p1, [B

    invoke-virtual {p0, p1, p2}, La9/a;->l([BLb9/a;)V

    return-void
.end method

.method i(Landroid/graphics/Bitmap;Ljava/io/ByteArrayOutputStream;)[B
    .locals 2

    sget-object v0, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v1, 0x64

    invoke-virtual {p1, v0, v1, p2}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {p2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p2

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    return-object p2
.end method

.method protected j()[B
    .locals 5

    iget-object v0, p0, La9/a;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    if-eqz v0, :cond_2

    invoke-static {}, Lk9/b;->k()Lk9/b;

    move-result-object v1

    iget-object v2, p0, La9/a;->c:Ljava/lang/String;

    invoke-virtual {v1, v0, v2}, Lk9/b;->g(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "File \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, La9/a;->c:Ljava/lang/String;

    if-nez v2, :cond_0

    const-string v2, "null"

    :cond_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\' not found or invalid"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "BitmapResourceDecoder"

    const-string v3, "BACKGROUND_EXECUTION_EXCEPTION"

    const-string v4, "arguments.invalid.bitmap.reference"

    invoke-virtual {v0, v2, v3, v1, v4}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object v0

    throw v0

    :cond_1
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    invoke-virtual {p0, v0, v1}, La9/a;->i(Landroid/graphics/Bitmap;Ljava/io/ByteArrayOutputStream;)[B

    move-result-object v0

    return-object v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method protected k([B)[B
    .locals 0

    return-object p1
.end method

.method protected l([BLb9/a;)V
    .locals 1

    iget-object v0, p0, La9/a;->d:Ly8/b;

    invoke-interface {v0, p1, p2}, Ly8/b;->a([BLb9/a;)V

    return-void
.end method
