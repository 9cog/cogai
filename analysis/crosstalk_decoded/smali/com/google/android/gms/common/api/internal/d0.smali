.class public final Lcom/google/android/gms/common/api/internal/d0;
.super Lcom/google/android/gms/common/api/internal/b0;
.source "SourceFile"


# instance fields
.field public final c:La3/v;


# direct methods
.method public constructor <init>(La3/v;Lw3/m;)V
    .locals 1

    const/4 v0, 0x3

    invoke-direct {p0, v0, p2}, Lcom/google/android/gms/common/api/internal/b0;-><init>(ILw3/m;)V

    iput-object p1, p0, Lcom/google/android/gms/common/api/internal/d0;->c:La3/v;

    return-void
.end method


# virtual methods
.method public final bridge synthetic d(Lcom/google/android/gms/common/api/internal/j;Z)V
    .locals 0

    return-void
.end method

.method public final f(Lcom/google/android/gms/common/api/internal/r;)Z
    .locals 0

    iget-object p1, p0, Lcom/google/android/gms/common/api/internal/d0;->c:La3/v;

    iget-object p1, p1, La3/v;->a:Lcom/google/android/gms/common/api/internal/e;

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/internal/e;->f()Z

    move-result p1

    return p1
.end method

.method public final g(Lcom/google/android/gms/common/api/internal/r;)[Ly2/c;
    .locals 0

    iget-object p1, p0, Lcom/google/android/gms/common/api/internal/d0;->c:La3/v;

    iget-object p1, p1, La3/v;->a:Lcom/google/android/gms/common/api/internal/e;

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/internal/e;->c()[Ly2/c;

    move-result-object p1

    return-object p1
.end method

.method public final h(Lcom/google/android/gms/common/api/internal/r;)V
    .locals 3

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/d0;->c:La3/v;

    iget-object v0, v0, La3/v;->a:Lcom/google/android/gms/common/api/internal/e;

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/internal/r;->w()Lz2/a$f;

    move-result-object v1

    iget-object v2, p0, Lcom/google/android/gms/common/api/internal/b0;->b:Lw3/m;

    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/common/api/internal/e;->d(Lz2/a$b;Lw3/m;)V

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/d0;->c:La3/v;

    iget-object v0, v0, La3/v;->a:Lcom/google/android/gms/common/api/internal/e;

    invoke-virtual {v0}, Lcom/google/android/gms/common/api/internal/e;->b()Lcom/google/android/gms/common/api/internal/c$a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/internal/r;->y()Ljava/util/Map;

    move-result-object p1

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/d0;->c:La3/v;

    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
