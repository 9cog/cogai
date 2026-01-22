.class Lx/l1$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx/l1;->v(Landroid/view/Surface;Ljava/util/concurrent/Executor;Lw0/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lb0/c<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lw0/a;

.field final synthetic b:Landroid/view/Surface;

.field final synthetic c:Lx/l1;


# direct methods
.method constructor <init>(Lx/l1;Lw0/a;Landroid/view/Surface;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lx/l1$d;->c:Lx/l1;

    iput-object p2, p0, Lx/l1$d;->a:Lw0/a;

    iput-object p3, p0, Lx/l1$d;->b:Landroid/view/Surface;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lx/l1$d;->c(Ljava/lang/Void;)V

    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 3

    instance-of v0, p1, Lx/l1$f;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Camera surface session should only fail with request cancellation. Instead failed due to:\n"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lw0/h;->n(ZLjava/lang/String;)V

    iget-object p1, p0, Lx/l1$d;->a:Lw0/a;

    iget-object v0, p0, Lx/l1$d;->b:Landroid/view/Surface;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lx/l1$g;->c(ILandroid/view/Surface;)Lx/l1$g;

    move-result-object v0

    invoke-interface {p1, v0}, Lw0/a;->accept(Ljava/lang/Object;)V

    return-void
.end method

.method public c(Ljava/lang/Void;)V
    .locals 2

    iget-object p1, p0, Lx/l1$d;->a:Lw0/a;

    iget-object v0, p0, Lx/l1$d;->b:Landroid/view/Surface;

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lx/l1$g;->c(ILandroid/view/Surface;)Lx/l1$g;

    move-result-object v0

    invoke-interface {p1, v0}, Lw0/a;->accept(Ljava/lang/Object;)V

    return-void
.end method
