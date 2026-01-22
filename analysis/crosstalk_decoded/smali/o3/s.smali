.class public final Lo3/s;
.super Lz2/e;
.source "SourceFile"

# interfaces
.implements Lt3/l;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    sget-object v0, Lo3/i;->l:Lz2/a;

    sget-object v1, Lz2/a$d;->a:Lz2/a$d$c;

    sget-object v2, Lz2/e$a;->c:Lz2/e$a;

    invoke-direct {p0, p1, v0, v1, v2}, Lz2/e;-><init>(Landroid/content/Context;Lz2/a;Lz2/a$d;Lz2/e$a;)V

    return-void
.end method


# virtual methods
.method public final b(Lt3/g;)Lw3/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt3/g;",
            ")",
            "Lw3/l<",
            "Lt3/h;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/google/android/gms/common/api/internal/g;->a()Lcom/google/android/gms/common/api/internal/g$a;

    move-result-object v0

    new-instance v1, Lo3/t;

    invoke-direct {v1, p1}, Lo3/t;-><init>(Lt3/g;)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/g$a;->b(La3/i;)Lcom/google/android/gms/common/api/internal/g$a;

    move-result-object p1

    const/16 v0, 0x97a

    invoke-virtual {p1, v0}, Lcom/google/android/gms/common/api/internal/g$a;->e(I)Lcom/google/android/gms/common/api/internal/g$a;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/internal/g$a;->a()Lcom/google/android/gms/common/api/internal/g;

    move-result-object p1

    invoke-virtual {p0, p1}, Lz2/e;->j(Lcom/google/android/gms/common/api/internal/g;)Lw3/l;

    move-result-object p1

    return-object p1
.end method
