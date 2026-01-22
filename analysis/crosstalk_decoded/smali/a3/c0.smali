.class public final La3/c0;
.super Lv3/d;
.source "SourceFile"

# interfaces
.implements Lz2/f$a;
.implements Lz2/f$b;


# static fields
.field private static final m:Lz2/a$a;


# instance fields
.field private final f:Landroid/content/Context;

.field private final g:Landroid/os/Handler;

.field private final h:Lz2/a$a;

.field private final i:Ljava/util/Set;

.field private final j:Lb3/e;

.field private k:Lu3/f;

.field private l:La3/b0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lu3/e;->c:Lz2/a$a;

    sput-object v0, La3/c0;->m:Lz2/a$a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;Lb3/e;)V
    .locals 1

    sget-object v0, La3/c0;->m:Lz2/a$a;

    invoke-direct {p0}, Lv3/d;-><init>()V

    iput-object p1, p0, La3/c0;->f:Landroid/content/Context;

    iput-object p2, p0, La3/c0;->g:Landroid/os/Handler;

    const-string p1, "ClientSettings must not be null"

    invoke-static {p3, p1}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lb3/e;

    iput-object p1, p0, La3/c0;->j:Lb3/e;

    invoke-virtual {p3}, Lb3/e;->e()Ljava/util/Set;

    move-result-object p1

    iput-object p1, p0, La3/c0;->i:Ljava/util/Set;

    iput-object v0, p0, La3/c0;->h:Lz2/a$a;

    return-void
.end method

.method static bridge synthetic H1(La3/c0;)La3/b0;
    .locals 0

    iget-object p0, p0, La3/c0;->l:La3/b0;

    return-object p0
.end method

.method static bridge synthetic I1(La3/c0;Lv3/l;)V
    .locals 3

    invoke-virtual {p1}, Lv3/l;->b()Ly2/a;

    move-result-object v0

    invoke-virtual {v0}, Ly2/a;->f()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Lv3/l;->c()Lb3/n0;

    move-result-object p1

    invoke-static {p1}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lb3/n0;

    invoke-virtual {p1}, Lb3/n0;->b()Ly2/a;

    move-result-object v0

    invoke-virtual {v0}, Ly2/a;->f()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Ljava/lang/Exception;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    const-string v2, "Sign-in succeeded with resolve account failure: "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "SignInCoordinator"

    invoke-static {v2, p1, v1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    iget-object p1, p0, La3/c0;->l:La3/b0;

    invoke-interface {p1, v0}, La3/b0;->d(Ly2/a;)V

    :goto_0
    iget-object p0, p0, La3/c0;->k:Lu3/f;

    invoke-interface {p0}, Lz2/a$f;->e()V

    return-void

    :cond_1
    iget-object v0, p0, La3/c0;->l:La3/b0;

    invoke-virtual {p1}, Lb3/n0;->c()Lb3/k;

    move-result-object p1

    iget-object v1, p0, La3/c0;->i:Ljava/util/Set;

    invoke-interface {v0, p1, v1}, La3/b0;->a(Lb3/k;Ljava/util/Set;)V

    goto :goto_0
.end method


# virtual methods
.method public final J1(La3/b0;)V
    .locals 9

    iget-object v0, p0, La3/c0;->k:Lu3/f;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lz2/a$f;->e()V

    :cond_0
    iget-object v0, p0, La3/c0;->j:Lb3/e;

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb3/e;->i(Ljava/lang/Integer;)V

    iget-object v2, p0, La3/c0;->h:Lz2/a$a;

    iget-object v3, p0, La3/c0;->f:Landroid/content/Context;

    iget-object v0, p0, La3/c0;->g:Landroid/os/Handler;

    iget-object v5, p0, La3/c0;->j:Lb3/e;

    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v4

    invoke-virtual {v5}, Lb3/e;->f()Lu3/a;

    move-result-object v6

    move-object v7, p0

    move-object v8, p0

    invoke-virtual/range {v2 .. v8}, Lz2/a$a;->b(Landroid/content/Context;Landroid/os/Looper;Lb3/e;Ljava/lang/Object;Lz2/f$a;Lz2/f$b;)Lz2/a$f;

    move-result-object v0

    iput-object v0, p0, La3/c0;->k:Lu3/f;

    iput-object p1, p0, La3/c0;->l:La3/b0;

    iget-object p1, p0, La3/c0;->i:Ljava/util/Set;

    if-eqz p1, :cond_2

    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    iget-object p1, p0, La3/c0;->k:Lu3/f;

    invoke-interface {p1}, Lu3/f;->p()V

    return-void

    :cond_2
    :goto_0
    iget-object p1, p0, La3/c0;->g:Landroid/os/Handler;

    new-instance v0, La3/z;

    invoke-direct {v0, p0}, La3/z;-><init>(La3/c0;)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final K1()V
    .locals 1

    iget-object v0, p0, La3/c0;->k:Lu3/f;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lz2/a$f;->e()V

    :cond_0
    return-void
.end method

.method public final g(Ly2/a;)V
    .locals 1

    iget-object v0, p0, La3/c0;->l:La3/b0;

    invoke-interface {v0, p1}, La3/b0;->d(Ly2/a;)V

    return-void
.end method

.method public final j(I)V
    .locals 1

    iget-object v0, p0, La3/c0;->l:La3/b0;

    invoke-interface {v0, p1}, La3/b0;->c(I)V

    return-void
.end method

.method public final l(Landroid/os/Bundle;)V
    .locals 0

    iget-object p1, p0, La3/c0;->k:Lu3/f;

    invoke-interface {p1, p0}, Lu3/f;->f(Lv3/f;)V

    return-void
.end method

.method public final p(Lv3/l;)V
    .locals 1

    new-instance v0, La3/a0;

    invoke-direct {v0, p0, p1}, La3/a0;-><init>(La3/c0;Lv3/l;)V

    iget-object p1, p0, La3/c0;->g:Landroid/os/Handler;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
