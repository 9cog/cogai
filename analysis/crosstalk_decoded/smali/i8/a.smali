.class public abstract Li8/a;
.super Li8/x1;
.source "SourceFile"

# interfaces
.implements Lq7/d;
.implements Li8/j0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Li8/x1;",
        "Lq7/d<",
        "TT;>;",
        "Li8/j0;"
    }
.end annotation


# instance fields
.field private final g:Lq7/g;


# direct methods
.method public constructor <init>(Lq7/g;ZZ)V
    .locals 0

    invoke-direct {p0, p3}, Li8/x1;-><init>(Z)V

    if-eqz p2, :cond_0

    sget-object p2, Li8/q1;->b:Li8/q1$b;

    invoke-interface {p1, p2}, Lq7/g;->b(Lq7/g$c;)Lq7/g$b;

    move-result-object p2

    check-cast p2, Li8/q1;

    invoke-virtual {p0, p2}, Li8/x1;->d0(Li8/q1;)V

    :cond_0
    invoke-interface {p1, p0}, Lq7/g;->l(Lq7/g;)Lq7/g;

    move-result-object p1

    iput-object p1, p0, Li8/a;->g:Lq7/g;

    return-void
.end method


# virtual methods
.method protected F0(Ljava/lang/Object;)V
    .locals 0

    invoke-virtual {p0, p1}, Li8/x1;->s(Ljava/lang/Object;)V

    return-void
.end method

.method protected G0(Ljava/lang/Throwable;Z)V
    .locals 0

    return-void
.end method

.method protected H0(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    return-void
.end method

.method public final I0(Li8/l0;Ljava/lang/Object;Ly7/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Li8/l0;",
            "TR;",
            "Ly7/p<",
            "-TR;-",
            "Lq7/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p1, p3, p2, p0}, Li8/l0;->i(Ly7/p;Ljava/lang/Object;Lq7/d;)V

    return-void
.end method

.method protected L()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Li8/n0;->a(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " was cancelled"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public a()Z
    .locals 1

    invoke-super {p0}, Li8/x1;->a()Z

    move-result v0

    return v0
.end method

.method public final c0(Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, Li8/a;->g:Lq7/g;

    invoke-static {v0, p1}, Li8/i0;->a(Lq7/g;Ljava/lang/Throwable;)V

    return-void
.end method

.method public e()Lq7/g;
    .locals 1

    iget-object v0, p0, Li8/a;->g:Lq7/g;

    return-object v0
.end method

.method public final getContext()Lq7/g;
    .locals 1

    iget-object v0, p0, Li8/a;->g:Lq7/g;

    return-object v0
.end method

.method public k0()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Li8/a;->g:Lq7/g;

    invoke-static {v0}, Li8/f0;->b(Lq7/g;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-super {p0}, Li8/x1;->k0()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v2, 0x22

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\":"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-super {p0}, Li8/x1;->k0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method protected final p0(Ljava/lang/Object;)V
    .locals 1

    instance-of v0, p1, Li8/z;

    if-eqz v0, :cond_0

    check-cast p1, Li8/z;

    iget-object v0, p1, Li8/z;->a:Ljava/lang/Throwable;

    invoke-virtual {p1}, Li8/z;->a()Z

    move-result p1

    invoke-virtual {p0, v0, p1}, Li8/a;->G0(Ljava/lang/Throwable;Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Li8/a;->H0(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {p1, v0, v1, v0}, Li8/d0;->d(Ljava/lang/Object;Ly7/l;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, Li8/x1;->i0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Li8/y1;->b:Ln8/h0;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Li8/a;->F0(Ljava/lang/Object;)V

    return-void
.end method
