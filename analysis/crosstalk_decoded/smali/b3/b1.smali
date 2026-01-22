.class public final Lb3/b1;
.super Lb3/p0;
.source "SourceFile"


# instance fields
.field final synthetic g:Lb3/c;


# direct methods
.method public constructor <init>(Lb3/c;ILandroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Lb3/b1;->g:Lb3/c;

    const/4 p3, 0x0

    invoke-direct {p0, p1, p2, p3}, Lb3/p0;-><init>(Lb3/c;ILandroid/os/Bundle;)V

    return-void
.end method


# virtual methods
.method protected final f(Ly2/a;)V
    .locals 1

    iget-object v0, p0, Lb3/b1;->g:Lb3/c;

    invoke-virtual {v0}, Lb3/c;->s()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lb3/b1;->g:Lb3/c;

    invoke-static {v0}, Lb3/c;->f0(Lb3/c;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p0, Lb3/b1;->g:Lb3/c;

    const/16 v0, 0x10

    invoke-static {p1, v0}, Lb3/c;->b0(Lb3/c;I)V

    return-void

    :cond_0
    iget-object v0, p0, Lb3/b1;->g:Lb3/c;

    iget-object v0, v0, Lb3/c;->p:Lb3/c$c;

    invoke-interface {v0, p1}, Lb3/c$c;->b(Ly2/a;)V

    iget-object v0, p0, Lb3/b1;->g:Lb3/c;

    invoke-virtual {v0, p1}, Lb3/c;->K(Ly2/a;)V

    return-void
.end method

.method protected final g()Z
    .locals 2

    iget-object v0, p0, Lb3/b1;->g:Lb3/c;

    iget-object v0, v0, Lb3/c;->p:Lb3/c$c;

    sget-object v1, Ly2/a;->i:Ly2/a;

    invoke-interface {v0, v1}, Lb3/c$c;->b(Ly2/a;)V

    const/4 v0, 0x1

    return v0
.end method
