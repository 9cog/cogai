.class Lx/l1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx/l1;-><init>(Landroid/util/Size;Landroidx/camera/core/impl/h0;Lx/z;Landroid/util/Range;Ljava/lang/Runnable;)V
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
.field final synthetic a:Landroidx/concurrent/futures/c$a;

.field final synthetic b:Lb5/a;

.field final synthetic c:Lx/l1;


# direct methods
.method constructor <init>(Lx/l1;Landroidx/concurrent/futures/c$a;Lb5/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lx/l1$a;->c:Lx/l1;

    iput-object p2, p0, Lx/l1$a;->a:Landroidx/concurrent/futures/c$a;

    iput-object p3, p0, Lx/l1$a;->b:Lb5/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lx/l1$a;->c(Ljava/lang/Void;)V

    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 1

    instance-of p1, p1, Lx/l1$f;

    if-eqz p1, :cond_0

    iget-object p1, p0, Lx/l1$a;->b:Lb5/a;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    move-result p1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lx/l1$a;->a:Landroidx/concurrent/futures/c$a;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/concurrent/futures/c$a;->c(Ljava/lang/Object;)Z

    move-result p1

    :goto_0
    invoke-static {p1}, Lw0/h;->m(Z)V

    return-void
.end method

.method public c(Ljava/lang/Void;)V
    .locals 1

    iget-object p1, p0, Lx/l1$a;->a:Landroidx/concurrent/futures/c$a;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/concurrent/futures/c$a;->c(Ljava/lang/Object;)Z

    move-result p1

    invoke-static {p1}, Lw0/h;->m(Z)V

    return-void
.end method
