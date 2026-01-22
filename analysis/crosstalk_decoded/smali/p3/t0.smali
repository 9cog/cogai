.class public final Lp3/t0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp3/i0;


# instance fields
.field private a:Lj5/b;

.field private final b:Lj5/b;

.field private final c:Lp3/k0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lp3/k0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lp3/t0;->c:Lp3/k0;

    sget-object p2, Lcom/google/android/datatransport/cct/a;->g:Lcom/google/android/datatransport/cct/a;

    invoke-static {p1}, Lk2/t;->f(Landroid/content/Context;)V

    invoke-static {}, Lk2/t;->c()Lk2/t;

    move-result-object p1

    invoke-virtual {p1, p2}, Lk2/t;->g(Lk2/f;)Li2/g;

    move-result-object p1

    invoke-virtual {p2}, Lcom/google/android/datatransport/cct/a;->a()Ljava/util/Set;

    move-result-object p2

    const-string v0, "json"

    invoke-static {v0}, Li2/b;->b(Ljava/lang/String;)Li2/b;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    new-instance p2, Lc5/u;

    new-instance v0, Lp3/q0;

    invoke-direct {v0, p1}, Lp3/q0;-><init>(Li2/g;)V

    invoke-direct {p2, v0}, Lc5/u;-><init>(Lj5/b;)V

    iput-object p2, p0, Lp3/t0;->a:Lj5/b;

    :cond_0
    new-instance p2, Lc5/u;

    new-instance v0, Lp3/r0;

    invoke-direct {v0, p1}, Lp3/r0;-><init>(Li2/g;)V

    invoke-direct {p2, v0}, Lc5/u;-><init>(Lj5/b;)V

    iput-object p2, p0, Lp3/t0;->b:Lj5/b;

    return-void
.end method
