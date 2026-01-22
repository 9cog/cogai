.class public abstract Lz2/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz2/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<O::",
        "Lz2/a$d;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Ljava/lang/String;

.field private final c:Lz2/a;

.field private final d:Lz2/a$d;

.field private final e:La3/b;

.field private final f:Landroid/os/Looper;

.field private final g:I

.field private final h:Lz2/f;

.field private final i:La3/j;

.field protected final j:Lcom/google/android/gms/common/api/internal/b;


# direct methods
.method private constructor <init>(Landroid/content/Context;Landroid/app/Activity;Lz2/a;Lz2/a$d;Lz2/e$a;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Null context is not permitted."

    invoke-static {p1, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "Api must not be null."

    invoke-static {p3, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead."

    invoke-static {p5, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "The provided context did not have an application context."

    invoke-static {v0, v1}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iput-object v0, p0, Lz2/e;->a:Landroid/content/Context;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_0

    invoke-static {p1}, Landroidx/camera/core/impl/utils/e;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Lz2/e;->m(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lz2/e;->b:Ljava/lang/String;

    iput-object p3, p0, Lz2/e;->c:Lz2/a;

    iput-object p4, p0, Lz2/e;->d:Lz2/a$d;

    iget-object v1, p5, Lz2/e$a;->b:Landroid/os/Looper;

    iput-object v1, p0, Lz2/e;->f:Landroid/os/Looper;

    invoke-static {p3, p4, p1}, La3/b;->a(Lz2/a;Lz2/a$d;Ljava/lang/String;)La3/b;

    move-result-object p1

    iput-object p1, p0, Lz2/e;->e:La3/b;

    new-instance p3, La3/o;

    invoke-direct {p3, p0}, La3/o;-><init>(Lz2/e;)V

    iput-object p3, p0, Lz2/e;->h:Lz2/f;

    invoke-static {v0}, Lcom/google/android/gms/common/api/internal/b;->t(Landroid/content/Context;)Lcom/google/android/gms/common/api/internal/b;

    move-result-object p3

    iput-object p3, p0, Lz2/e;->j:Lcom/google/android/gms/common/api/internal/b;

    invoke-virtual {p3}, Lcom/google/android/gms/common/api/internal/b;->k()I

    move-result p4

    iput p4, p0, Lz2/e;->g:I

    iget-object p4, p5, Lz2/e$a;->a:La3/j;

    iput-object p4, p0, Lz2/e;->i:La3/j;

    if-eqz p2, :cond_1

    instance-of p4, p2, Lcom/google/android/gms/common/api/GoogleApiActivity;

    if-nez p4, :cond_1

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p4

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p5

    if-ne p4, p5, :cond_1

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/common/api/internal/k;->u(Landroid/app/Activity;Lcom/google/android/gms/common/api/internal/b;La3/b;)V

    :cond_1
    invoke-virtual {p3, p0}, Lcom/google/android/gms/common/api/internal/b;->F(Lz2/e;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lz2/a;Lz2/a$d;Lz2/e$a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lz2/a<",
            "TO;>;TO;",
            "Lz2/e$a;",
            ")V"
        }
    .end annotation

    const/4 v2, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lz2/e;-><init>(Landroid/content/Context;Landroid/app/Activity;Lz2/a;Lz2/a$d;Lz2/e$a;)V

    return-void
.end method

.method private final t(ILcom/google/android/gms/common/api/internal/g;)Lw3/l;
    .locals 7

    new-instance v6, Lw3/m;

    invoke-direct {v6}, Lw3/m;-><init>()V

    iget-object v5, p0, Lz2/e;->i:La3/j;

    iget-object v0, p0, Lz2/e;->j:Lcom/google/android/gms/common/api/internal/b;

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    move-object v4, v6

    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/common/api/internal/b;->B(Lz2/e;ILcom/google/android/gms/common/api/internal/g;Lw3/m;La3/j;)V

    invoke-virtual {v6}, Lw3/m;->a()Lw3/l;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method protected h()Lb3/e$a;
    .locals 3

    new-instance v0, Lb3/e$a;

    invoke-direct {v0}, Lb3/e$a;-><init>()V

    iget-object v1, p0, Lz2/e;->d:Lz2/a$d;

    instance-of v2, v1, Lz2/a$d$b;

    if-eqz v2, :cond_0

    check-cast v1, Lz2/a$d$b;

    invoke-interface {v1}, Lz2/a$d$b;->a()Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;->b()Landroid/accounts/Account;

    move-result-object v1

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lz2/e;->d:Lz2/a$d;

    instance-of v2, v1, Lz2/a$d$a;

    if-eqz v2, :cond_1

    check-cast v1, Lz2/a$d$a;

    invoke-interface {v1}, Lz2/a$d$a;->b()Landroid/accounts/Account;

    move-result-object v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0, v1}, Lb3/e$a;->d(Landroid/accounts/Account;)Lb3/e$a;

    iget-object v1, p0, Lz2/e;->d:Lz2/a$d;

    instance-of v2, v1, Lz2/a$d$b;

    if-eqz v2, :cond_3

    check-cast v1, Lz2/a$d$b;

    invoke-interface {v1}, Lz2/a$d$b;->a()Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    move-result-object v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;->s()Ljava/util/Set;

    move-result-object v1

    goto :goto_2

    :cond_3
    :goto_1
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    move-result-object v1

    :goto_2
    invoke-virtual {v0, v1}, Lb3/e$a;->c(Ljava/util/Collection;)Lb3/e$a;

    iget-object v1, p0, Lz2/e;->a:Landroid/content/Context;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb3/e$a;->e(Ljava/lang/String;)Lb3/e$a;

    iget-object v1, p0, Lz2/e;->a:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb3/e$a;->b(Ljava/lang/String;)Lb3/e$a;

    return-object v0
.end method

.method public i(Lcom/google/android/gms/common/api/internal/g;)Lw3/l;
    .locals 1
    .annotation runtime Lcom/google/errorprone/annotations/ResultIgnorabilityUnspecified;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TResult:",
            "Ljava/lang/Object;",
            "A::",
            "Lz2/a$b;",
            ">(",
            "Lcom/google/android/gms/common/api/internal/g<",
            "TA;TTResult;>;)",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    const/4 v0, 0x2

    invoke-direct {p0, v0, p1}, Lz2/e;->t(ILcom/google/android/gms/common/api/internal/g;)Lw3/l;

    move-result-object p1

    return-object p1
.end method

.method public j(Lcom/google/android/gms/common/api/internal/g;)Lw3/l;
    .locals 1
    .annotation runtime Lcom/google/errorprone/annotations/ResultIgnorabilityUnspecified;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TResult:",
            "Ljava/lang/Object;",
            "A::",
            "Lz2/a$b;",
            ">(",
            "Lcom/google/android/gms/common/api/internal/g<",
            "TA;TTResult;>;)",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    const/4 v0, 0x0

    invoke-direct {p0, v0, p1}, Lz2/e;->t(ILcom/google/android/gms/common/api/internal/g;)Lw3/l;

    move-result-object p1

    return-object p1
.end method

.method public k(Lcom/google/android/gms/common/api/internal/f;)Lw3/l;
    .locals 3
    .annotation runtime Lcom/google/errorprone/annotations/ResultIgnorabilityUnspecified;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Lz2/a$b;",
            ">(",
            "Lcom/google/android/gms/common/api/internal/f<",
            "TA;*>;)",
            "Lw3/l<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    invoke-static {p1}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Lcom/google/android/gms/common/api/internal/f;->a:Lcom/google/android/gms/common/api/internal/e;

    invoke-virtual {v0}, Lcom/google/android/gms/common/api/internal/e;->b()Lcom/google/android/gms/common/api/internal/c$a;

    move-result-object v0

    const-string v1, "Listener has already been released."

    invoke-static {v0, v1}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Lcom/google/android/gms/common/api/internal/f;->b:Lcom/google/android/gms/common/api/internal/h;

    invoke-virtual {v0}, Lcom/google/android/gms/common/api/internal/h;->a()Lcom/google/android/gms/common/api/internal/c$a;

    move-result-object v0

    invoke-static {v0, v1}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Lcom/google/android/gms/common/api/internal/f;->a:Lcom/google/android/gms/common/api/internal/e;

    iget-object v1, p1, Lcom/google/android/gms/common/api/internal/f;->b:Lcom/google/android/gms/common/api/internal/h;

    iget-object p1, p1, Lcom/google/android/gms/common/api/internal/f;->c:Ljava/lang/Runnable;

    iget-object v2, p0, Lz2/e;->j:Lcom/google/android/gms/common/api/internal/b;

    invoke-virtual {v2, p0, v0, v1, p1}, Lcom/google/android/gms/common/api/internal/b;->v(Lz2/e;Lcom/google/android/gms/common/api/internal/e;Lcom/google/android/gms/common/api/internal/h;Ljava/lang/Runnable;)Lw3/l;

    move-result-object p1

    return-object p1
.end method

.method public l(Lcom/google/android/gms/common/api/internal/c$a;I)Lw3/l;
    .locals 1
    .annotation runtime Lcom/google/errorprone/annotations/ResultIgnorabilityUnspecified;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/common/api/internal/c$a<",
            "*>;I)",
            "Lw3/l<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    const-string v0, "Listener key cannot be null."

    invoke-static {p1, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lz2/e;->j:Lcom/google/android/gms/common/api/internal/b;

    invoke-virtual {v0, p0, p1, p2}, Lcom/google/android/gms/common/api/internal/b;->w(Lz2/e;Lcom/google/android/gms/common/api/internal/c$a;I)Lw3/l;

    move-result-object p1

    return-object p1
.end method

.method protected m(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public final n()La3/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "La3/b<",
            "TO;>;"
        }
    .end annotation

    iget-object v0, p0, Lz2/e;->e:La3/b;

    return-object v0
.end method

.method protected o()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lz2/e;->b:Ljava/lang/String;

    return-object v0
.end method

.method public p(Ljava/lang/Object;Ljava/lang/String;)Lcom/google/android/gms/common/api/internal/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<",
            "L:Ljava/lang/Object;",
            ">(T",
            "L;",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/gms/common/api/internal/c<",
            "T",
            "L;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lz2/e;->f:Landroid/os/Looper;

    invoke-static {p1, v0, p2}, Lcom/google/android/gms/common/api/internal/d;->a(Ljava/lang/Object;Landroid/os/Looper;Ljava/lang/String;)Lcom/google/android/gms/common/api/internal/c;

    move-result-object p1

    return-object p1
.end method

.method public final q()I
    .locals 1

    iget v0, p0, Lz2/e;->g:I

    return v0
.end method

.method public final r(Landroid/os/Looper;Lcom/google/android/gms/common/api/internal/r;)Lz2/a$f;
    .locals 8

    invoke-virtual {p0}, Lz2/e;->h()Lb3/e$a;

    move-result-object v0

    invoke-virtual {v0}, Lb3/e$a;->a()Lb3/e;

    move-result-object v4

    iget-object v0, p0, Lz2/e;->c:Lz2/a;

    invoke-virtual {v0}, Lz2/a;->a()Lz2/a$a;

    move-result-object v0

    invoke-static {v0}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lz2/a$a;

    iget-object v5, p0, Lz2/e;->d:Lz2/a$d;

    iget-object v2, p0, Lz2/e;->a:Landroid/content/Context;

    move-object v3, p1

    move-object v6, p2

    move-object v7, p2

    invoke-virtual/range {v1 .. v7}, Lz2/a$a;->b(Landroid/content/Context;Landroid/os/Looper;Lb3/e;Ljava/lang/Object;Lz2/f$a;Lz2/f$b;)Lz2/a$f;

    move-result-object p1

    invoke-virtual {p0}, Lz2/e;->o()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_0

    instance-of v0, p1, Lb3/c;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lb3/c;

    invoke-virtual {v0, p2}, Lb3/c;->O(Ljava/lang/String;)V

    :cond_0
    if-eqz p2, :cond_1

    instance-of v0, p1, La3/g;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, La3/g;

    invoke-virtual {v0, p2}, La3/g;->r(Ljava/lang/String;)V

    :cond_1
    return-object p1
.end method

.method public final s(Landroid/content/Context;Landroid/os/Handler;)La3/c0;
    .locals 2

    new-instance v0, La3/c0;

    invoke-virtual {p0}, Lz2/e;->h()Lb3/e$a;

    move-result-object v1

    invoke-virtual {v1}, Lb3/e$a;->a()Lb3/e;

    move-result-object v1

    invoke-direct {v0, p1, p2, v1}, La3/c0;-><init>(Landroid/content/Context;Landroid/os/Handler;Lb3/e;)V

    return-object v0
.end method
