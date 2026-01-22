.class public abstract Lh0/w0$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh0/w0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "d"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static h(IILandroid/graphics/Rect;Landroid/util/Size;IZ)Lh0/w0$d;
    .locals 9

    new-instance v8, Lh0/e;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    move-object v0, v8

    move v2, p0

    move v3, p1

    move-object v4, p2

    move-object v5, p3

    move v6, p4

    move v7, p5

    invoke-direct/range {v0 .. v7}, Lh0/e;-><init>(Ljava/util/UUID;IILandroid/graphics/Rect;Landroid/util/Size;IZ)V

    return-object v8
.end method

.method public static i(Lh0/o0;)Lh0/w0$d;
    .locals 6

    invoke-virtual {p0}, Lh0/o0;->u()I

    move-result v0

    invoke-virtual {p0}, Lh0/o0;->p()I

    move-result v1

    invoke-virtual {p0}, Lh0/o0;->n()Landroid/graphics/Rect;

    move-result-object v2

    invoke-virtual {p0}, Lh0/o0;->n()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {p0}, Lh0/o0;->r()I

    move-result v4

    invoke-static {v3, v4}, Landroidx/camera/core/impl/utils/r;->d(Landroid/graphics/Rect;I)Landroid/util/Size;

    move-result-object v3

    invoke-virtual {p0}, Lh0/o0;->r()I

    move-result v4

    invoke-virtual {p0}, Lh0/o0;->q()Z

    move-result v5

    invoke-static/range {v0 .. v5}, Lh0/w0$d;->h(IILandroid/graphics/Rect;Landroid/util/Size;IZ)Lh0/w0$d;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public abstract a()Landroid/graphics/Rect;
.end method

.method public abstract b()I
.end method

.method public abstract c()Z
.end method

.method public abstract d()I
.end method

.method public abstract e()Landroid/util/Size;
.end method

.method public abstract f()I
.end method

.method abstract g()Ljava/util/UUID;
.end method
