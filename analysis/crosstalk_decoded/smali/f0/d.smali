.class public Lf0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Le0/e;


# direct methods
.method public constructor <init>(Landroidx/camera/core/impl/b2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-class v0, Le0/e;

    invoke-virtual {p1, v0}, Landroidx/camera/core/impl/b2;->b(Ljava/lang/Class;)Landroidx/camera/core/impl/a2;

    move-result-object p1

    check-cast p1, Le0/e;

    iput-object p1, p0, Lf0/d;->a:Le0/e;

    return-void
.end method


# virtual methods
.method public a(Landroidx/camera/core/o;)[B
    .locals 1

    iget-object v0, p0, Lf0/d;->a:Le0/e;

    if-nez v0, :cond_0

    invoke-interface {p1}, Landroidx/camera/core/o;->e()[Landroidx/camera/core/o$a;

    move-result-object p1

    const/4 v0, 0x0

    aget-object p1, p1, v0

    invoke-interface {p1}, Landroidx/camera/core/o$a;->b()Ljava/nio/ByteBuffer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    move-result v0

    new-array v0, v0, [B

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    return-object v0

    :cond_0
    invoke-virtual {v0, p1}, Le0/e;->d(Landroidx/camera/core/o;)[B

    move-result-object p1

    return-object p1
.end method
