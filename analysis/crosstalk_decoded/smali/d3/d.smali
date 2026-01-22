.class public final Ld3/d;
.super Lz2/e;
.source "SourceFile"

# interfaces
.implements Lb3/w;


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

    sput-object v0, Ld3/d;->k:Lz2/a$g;

    new-instance v1, Ld3/c;

    invoke-direct {v1}, Ld3/c;-><init>()V

    sput-object v1, Ld3/d;->l:Lz2/a$a;

    new-instance v2, Lz2/a;

    const-string v3, "ClientTelemetry.API"

    invoke-direct {v2, v3, v1, v0}, Lz2/a;-><init>(Ljava/lang/String;Lz2/a$a;Lz2/a$g;)V

    sput-object v2, Ld3/d;->m:Lz2/a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb3/x;)V
    .locals 2

    sget-object v0, Ld3/d;->m:Lz2/a;

    sget-object v1, Lz2/e$a;->c:Lz2/e$a;

    invoke-direct {p0, p1, v0, p2, v1}, Lz2/e;-><init>(Landroid/content/Context;Lz2/a;Lz2/a$d;Lz2/e$a;)V

    return-void
.end method


# virtual methods
.method public final a(Lb3/u;)Lw3/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb3/u;",
            ")",
            "Lw3/l<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/google/android/gms/common/api/internal/g;->a()Lcom/google/android/gms/common/api/internal/g$a;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [Ly2/c;

    sget-object v2, Lm3/f;->a:Ly2/c;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/g$a;->d([Ly2/c;)Lcom/google/android/gms/common/api/internal/g$a;

    invoke-virtual {v0, v3}, Lcom/google/android/gms/common/api/internal/g$a;->c(Z)Lcom/google/android/gms/common/api/internal/g$a;

    new-instance v1, Ld3/b;

    invoke-direct {v1, p1}, Ld3/b;-><init>(Lb3/u;)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/g$a;->b(La3/i;)Lcom/google/android/gms/common/api/internal/g$a;

    invoke-virtual {v0}, Lcom/google/android/gms/common/api/internal/g$a;->a()Lcom/google/android/gms/common/api/internal/g;

    move-result-object p1

    invoke-virtual {p0, p1}, Lz2/e;->i(Lcom/google/android/gms/common/api/internal/g;)Lw3/l;

    move-result-object p1

    return-object p1
.end method
