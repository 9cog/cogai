.class public final synthetic Lh0/k0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/a;


# instance fields
.field public final synthetic a:Lh0/o0;

.field public final synthetic b:Lh0/o0$a;

.field public final synthetic c:I

.field public final synthetic d:Landroid/util/Size;

.field public final synthetic e:Landroid/graphics/Rect;

.field public final synthetic f:I

.field public final synthetic g:Z

.field public final synthetic h:Landroidx/camera/core/impl/h0;


# direct methods
.method public synthetic constructor <init>(Lh0/o0;Lh0/o0$a;ILandroid/util/Size;Landroid/graphics/Rect;IZLandroidx/camera/core/impl/h0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/k0;->a:Lh0/o0;

    iput-object p2, p0, Lh0/k0;->b:Lh0/o0$a;

    iput p3, p0, Lh0/k0;->c:I

    iput-object p4, p0, Lh0/k0;->d:Landroid/util/Size;

    iput-object p5, p0, Lh0/k0;->e:Landroid/graphics/Rect;

    iput p6, p0, Lh0/k0;->f:I

    iput-boolean p7, p0, Lh0/k0;->g:Z

    iput-object p8, p0, Lh0/k0;->h:Landroidx/camera/core/impl/h0;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Lb5/a;
    .locals 9

    iget-object v0, p0, Lh0/k0;->a:Lh0/o0;

    iget-object v1, p0, Lh0/k0;->b:Lh0/o0$a;

    iget v2, p0, Lh0/k0;->c:I

    iget-object v3, p0, Lh0/k0;->d:Landroid/util/Size;

    iget-object v4, p0, Lh0/k0;->e:Landroid/graphics/Rect;

    iget v5, p0, Lh0/k0;->f:I

    iget-boolean v6, p0, Lh0/k0;->g:Z

    iget-object v7, p0, Lh0/k0;->h:Landroidx/camera/core/impl/h0;

    move-object v8, p1

    check-cast v8, Landroid/view/Surface;

    invoke-static/range {v0 .. v8}, Lh0/o0;->b(Lh0/o0;Lh0/o0$a;ILandroid/util/Size;Landroid/graphics/Rect;IZLandroidx/camera/core/impl/h0;Landroid/view/Surface;)Lb5/a;

    move-result-object p1

    return-object p1
.end method
