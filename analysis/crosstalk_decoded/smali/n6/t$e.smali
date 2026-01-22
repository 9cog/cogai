.class public final Ln6/t$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/hardware/display/DisplayManager$DisplayListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/t;->O(Lz5/b;ZLx/q;ZLo6/b;Ly7/l;Ly7/l;Ly7/l;Ly7/l;JLandroid/util/Size;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:Landroid/util/Size;

.field final synthetic c:Landroidx/camera/core/f$c;

.field final synthetic d:Ln6/t;


# direct methods
.method constructor <init>(ZLandroid/util/Size;Landroidx/camera/core/f$c;Ln6/t;)V
    .locals 0

    iput-boolean p1, p0, Ln6/t$e;->a:Z

    iput-object p2, p0, Ln6/t$e;->b:Landroid/util/Size;

    iput-object p3, p0, Ln6/t$e;->c:Landroidx/camera/core/f$c;

    iput-object p4, p0, Ln6/t$e;->d:Ln6/t;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDisplayAdded(I)V
    .locals 0

    return-void
.end method

.method public onDisplayChanged(I)V
    .locals 3

    iget-boolean p1, p0, Ln6/t$e;->a:Z

    if-eqz p1, :cond_0

    new-instance p1, Li0/c$a;

    invoke-direct {p1}, Li0/c$a;-><init>()V

    new-instance v0, Li0/d;

    iget-object v1, p0, Ln6/t$e;->b:Landroid/util/Size;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Li0/d;-><init>(Landroid/util/Size;I)V

    invoke-virtual {p1, v0}, Li0/c$a;->f(Li0/d;)Li0/c$a;

    iget-object v0, p0, Ln6/t$e;->c:Landroidx/camera/core/f$c;

    invoke-virtual {p1}, Li0/c$a;->a()Li0/c;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/camera/core/f$c;->j(Li0/c;)Landroidx/camera/core/f$c;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/camera/core/f$c;->c()Landroidx/camera/core/f;

    goto :goto_0

    :cond_0
    iget-object p1, p0, Ln6/t$e;->c:Landroidx/camera/core/f$c;

    iget-object v0, p0, Ln6/t$e;->d:Ln6/t;

    iget-object v1, p0, Ln6/t$e;->b:Landroid/util/Size;

    invoke-static {v0, v1}, Ln6/t;->s(Ln6/t;Landroid/util/Size;)Landroid/util/Size;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/camera/core/f$c;->o(Landroid/util/Size;)Landroidx/camera/core/f$c;

    :goto_0
    return-void
.end method

.method public onDisplayRemoved(I)V
    .locals 0

    return-void
.end method
