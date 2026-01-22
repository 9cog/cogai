.class public final Lf3/v;
.super Lz2/e;
.source "SourceFile"

# interfaces
.implements Le3/d;


# static fields
.field private static final k:Lz2/a$g;

.field private static final l:Lz2/a$a;

.field private static final m:Lz2/a;

.field public static final synthetic n:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lz2/a$g;

    invoke-direct {v0}, Lz2/a$g;-><init>()V

    sput-object v0, Lf3/v;->k:Lz2/a$g;

    new-instance v1, Lf3/q;

    invoke-direct {v1}, Lf3/q;-><init>()V

    sput-object v1, Lf3/v;->l:Lz2/a$a;

    new-instance v2, Lz2/a;

    const-string v3, "ModuleInstall.API"

    invoke-direct {v2, v3, v1, v0}, Lz2/a;-><init>(Ljava/lang/String;Lz2/a$a;Lz2/a$g;)V

    sput-object v2, Lf3/v;->m:Lz2/a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    sget-object v0, Lf3/v;->m:Lz2/a;

    sget-object v1, Lz2/a$d;->a:Lz2/a$d$c;

    sget-object v2, Lz2/e$a;->c:Lz2/e$a;

    invoke-direct {p0, p1, v0, v1, v2}, Lz2/e;-><init>(Landroid/content/Context;Lz2/a;Lz2/a$d;Lz2/e$a;)V

    return-void
.end method

.method static final varargs u(Z[Lz2/g;)Lf3/a;
    .locals 4

    const-string v0, "Requested APIs must not be null."

    invoke-static {p1, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    array-length v0, p1

    const/4 v1, 0x0

    if-lez v0, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v3, "Please provide at least one OptionalModuleApi."

    invoke-static {v2, v3}, Lb3/r;->b(ZLjava/lang/Object;)V

    :goto_1
    if-ge v1, v0, :cond_1

    aget-object v2, p1, v1

    const-string v3, "Requested API must not be null."

    invoke-static {v2, v3}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-static {p1, p0}, Lf3/a;->d(Ljava/util/List;Z)Lf3/a;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final d(Le3/f;)Lw3/l;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le3/f;",
            ")",
            "Lw3/l<",
            "Le3/g;",
            ">;"
        }
    .end annotation

    const-class v0, Le3/a;

    invoke-static {p1}, Lf3/a;->b(Le3/f;)Lf3/a;

    move-result-object v5

    invoke-virtual {p1}, Le3/f;->b()Le3/a;

    move-result-object v4

    invoke-virtual {p1}, Le3/f;->c()Ljava/util/concurrent/Executor;

    move-result-object p1

    invoke-virtual {v5}, Lf3/a;->c()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v7, 0x0

    if-eqz v1, :cond_0

    new-instance p1, Le3/g;

    invoke-direct {p1, v7}, Le3/g;-><init>(I)V

    invoke-static {p1}, Lw3/o;->d(Ljava/lang/Object;)Lw3/l;

    move-result-object p1

    goto/16 :goto_1

    :cond_0
    const/4 v8, 0x1

    if-nez v4, :cond_1

    invoke-static {}, Lcom/google/android/gms/common/api/internal/g;->a()Lcom/google/android/gms/common/api/internal/g$a;

    move-result-object p1

    new-array v0, v8, [Ly2/c;

    sget-object v1, Lm3/k;->a:Ly2/c;

    aput-object v1, v0, v7

    invoke-virtual {p1, v0}, Lcom/google/android/gms/common/api/internal/g$a;->d([Ly2/c;)Lcom/google/android/gms/common/api/internal/g$a;

    invoke-virtual {p1, v8}, Lcom/google/android/gms/common/api/internal/g$a;->c(Z)Lcom/google/android/gms/common/api/internal/g$a;

    const/16 v0, 0x6aa8

    invoke-virtual {p1, v0}, Lcom/google/android/gms/common/api/internal/g$a;->e(I)Lcom/google/android/gms/common/api/internal/g$a;

    new-instance v0, Lf3/p;

    invoke-direct {v0, p0, v5}, Lf3/p;-><init>(Lf3/v;Lf3/a;)V

    invoke-virtual {p1, v0}, Lcom/google/android/gms/common/api/internal/g$a;->b(La3/i;)Lcom/google/android/gms/common/api/internal/g$a;

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/internal/g$a;->a()Lcom/google/android/gms/common/api/internal/g;

    move-result-object p1

    invoke-virtual {p0, p1}, Lz2/e;->j(Lcom/google/android/gms/common/api/internal/g;)Lw3/l;

    move-result-object p1

    goto :goto_1

    :cond_1
    invoke-static {v4}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    if-nez p1, :cond_2

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v4, p1}, Lz2/e;->p(Ljava/lang/Object;Ljava/lang/String;)Lcom/google/android/gms/common/api/internal/c;

    move-result-object p1

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, p1, v0}, Lcom/google/android/gms/common/api/internal/d;->b(Ljava/lang/Object;Ljava/util/concurrent/Executor;Ljava/lang/String;)Lcom/google/android/gms/common/api/internal/c;

    move-result-object p1

    :goto_0
    new-instance v0, Lf3/d;

    invoke-direct {v0, p1}, Lf3/d;-><init>(Lcom/google/android/gms/common/api/internal/c;)V

    new-instance v9, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v9}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    new-instance v10, Lf3/l;

    move-object v1, v10

    move-object v2, p0

    move-object v3, v9

    move-object v6, v0

    invoke-direct/range {v1 .. v6}, Lf3/l;-><init>(Lf3/v;Ljava/util/concurrent/atomic/AtomicReference;Le3/a;Lf3/a;Lf3/d;)V

    new-instance v1, Lf3/m;

    invoke-direct {v1, p0, v0}, Lf3/m;-><init>(Lf3/v;Lf3/d;)V

    invoke-static {}, Lcom/google/android/gms/common/api/internal/f;->a()Lcom/google/android/gms/common/api/internal/f$a;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/google/android/gms/common/api/internal/f$a;->g(Lcom/google/android/gms/common/api/internal/c;)Lcom/google/android/gms/common/api/internal/f$a;

    new-array p1, v8, [Ly2/c;

    sget-object v2, Lm3/k;->a:Ly2/c;

    aput-object v2, p1, v7

    invoke-virtual {v0, p1}, Lcom/google/android/gms/common/api/internal/f$a;->d([Ly2/c;)Lcom/google/android/gms/common/api/internal/f$a;

    invoke-virtual {v0, v8}, Lcom/google/android/gms/common/api/internal/f$a;->c(Z)Lcom/google/android/gms/common/api/internal/f$a;

    invoke-virtual {v0, v10}, Lcom/google/android/gms/common/api/internal/f$a;->b(La3/i;)Lcom/google/android/gms/common/api/internal/f$a;

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/f$a;->f(La3/i;)Lcom/google/android/gms/common/api/internal/f$a;

    const/16 p1, 0x6aa9

    invoke-virtual {v0, p1}, Lcom/google/android/gms/common/api/internal/f$a;->e(I)Lcom/google/android/gms/common/api/internal/f$a;

    invoke-virtual {v0}, Lcom/google/android/gms/common/api/internal/f$a;->a()Lcom/google/android/gms/common/api/internal/f;

    move-result-object p1

    invoke-virtual {p0, p1}, Lz2/e;->k(Lcom/google/android/gms/common/api/internal/f;)Lw3/l;

    move-result-object p1

    new-instance v0, Lf3/n;

    invoke-direct {v0, v9}, Lf3/n;-><init>(Ljava/util/concurrent/atomic/AtomicReference;)V

    invoke-virtual {p1, v0}, Lw3/l;->n(Lw3/k;)Lw3/l;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method public final varargs f([Lz2/g;)Lw3/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lz2/g;",
            ")",
            "Lw3/l<",
            "Le3/b;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    invoke-static {v0, p1}, Lf3/v;->u(Z[Lz2/g;)Lf3/a;

    move-result-object p1

    invoke-virtual {p1}, Lf3/a;->c()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    new-instance p1, Le3/b;

    invoke-direct {p1, v2, v0}, Le3/b;-><init>(ZI)V

    invoke-static {p1}, Lw3/o;->d(Ljava/lang/Object;)Lw3/l;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-static {}, Lcom/google/android/gms/common/api/internal/g;->a()Lcom/google/android/gms/common/api/internal/g$a;

    move-result-object v1

    new-array v2, v2, [Ly2/c;

    sget-object v3, Lm3/k;->a:Ly2/c;

    aput-object v3, v2, v0

    invoke-virtual {v1, v2}, Lcom/google/android/gms/common/api/internal/g$a;->d([Ly2/c;)Lcom/google/android/gms/common/api/internal/g$a;

    const/16 v2, 0x6aa5

    invoke-virtual {v1, v2}, Lcom/google/android/gms/common/api/internal/g$a;->e(I)Lcom/google/android/gms/common/api/internal/g$a;

    invoke-virtual {v1, v0}, Lcom/google/android/gms/common/api/internal/g$a;->c(Z)Lcom/google/android/gms/common/api/internal/g$a;

    new-instance v0, Lf3/o;

    invoke-direct {v0, p0, p1}, Lf3/o;-><init>(Lf3/v;Lf3/a;)V

    invoke-virtual {v1, v0}, Lcom/google/android/gms/common/api/internal/g$a;->b(La3/i;)Lcom/google/android/gms/common/api/internal/g$a;

    invoke-virtual {v1}, Lcom/google/android/gms/common/api/internal/g$a;->a()Lcom/google/android/gms/common/api/internal/g;

    move-result-object p1

    invoke-virtual {p0, p1}, Lz2/e;->j(Lcom/google/android/gms/common/api/internal/g;)Lw3/l;

    move-result-object p1

    return-object p1
.end method
