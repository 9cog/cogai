.class Lz/r0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz/r0;->m(Lz/j;)Lb5/a;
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
.field final synthetic a:Lz/j;

.field final synthetic b:Lz/r0;


# direct methods
.method constructor <init>(Lz/r0;Lz/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lz/r0$a;->b:Lz/r0;

    iput-object p2, p0, Lz/r0$a;->a:Lz/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lz/r0$a;->c(Ljava/lang/Void;)V

    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 4

    iget-object v0, p0, Lz/r0$a;->a:Lz/j;

    invoke-virtual {v0}, Lz/j;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    instance-of v0, p1, Lx/j0;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lz/r0$a;->b:Lz/r0;

    iget-object v0, v0, Lz/r0;->c:Lz/r;

    check-cast p1, Lx/j0;

    invoke-virtual {v0, p1}, Lz/r;->j(Lx/j0;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lz/r0$a;->b:Lz/r0;

    iget-object v0, v0, Lz/r0;->c:Lz/r;

    new-instance v1, Lx/j0;

    const/4 v2, 0x2

    const-string v3, "Failed to submit capture request"

    invoke-direct {v1, v2, v3, p1}, Lx/j0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v0, v1}, Lz/r;->j(Lx/j0;)V

    :goto_0
    iget-object p1, p0, Lz/r0$a;->b:Lz/r0;

    iget-object p1, p1, Lz/r0;->b:Lz/q;

    invoke-interface {p1}, Lz/q;->c()V

    return-void
.end method

.method public c(Ljava/lang/Void;)V
    .locals 0

    iget-object p1, p0, Lz/r0$a;->b:Lz/r0;

    iget-object p1, p1, Lz/r0;->b:Lz/q;

    invoke-interface {p1}, Lz/q;->c()V

    return-void
.end method
