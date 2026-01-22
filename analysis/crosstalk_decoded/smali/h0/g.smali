.class public final synthetic Lh0/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw0/a;


# instance fields
.field public final synthetic a:Lh0/u;

.field public final synthetic b:Landroid/graphics/SurfaceTexture;

.field public final synthetic c:Landroid/view/Surface;


# direct methods
.method public synthetic constructor <init>(Lh0/u;Landroid/graphics/SurfaceTexture;Landroid/view/Surface;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/g;->a:Lh0/u;

    iput-object p2, p0, Lh0/g;->b:Landroid/graphics/SurfaceTexture;

    iput-object p3, p0, Lh0/g;->c:Landroid/view/Surface;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, Lh0/g;->a:Lh0/u;

    iget-object v1, p0, Lh0/g;->b:Landroid/graphics/SurfaceTexture;

    iget-object v2, p0, Lh0/g;->c:Landroid/view/Surface;

    check-cast p1, Lx/l1$g;

    invoke-static {v0, v1, v2, p1}, Lh0/u;->j(Lh0/u;Landroid/graphics/SurfaceTexture;Landroid/view/Surface;Lx/l1$g;)V

    return-void
.end method
