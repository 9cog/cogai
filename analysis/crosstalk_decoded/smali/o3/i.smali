.class public final Lo3/i;
.super Lz2/e;
.source "SourceFile"

# interfaces
.implements Lt3/b;


# static fields
.field static final k:Lz2/a$g;

.field public static final l:Lz2/a;

.field private static final m:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lz2/a$g;

    invoke-direct {v0}, Lz2/a$g;-><init>()V

    sput-object v0, Lo3/i;->k:Lz2/a$g;

    new-instance v1, Lz2/a;

    new-instance v2, Lo3/f;

    invoke-direct {v2}, Lo3/f;-><init>()V

    const-string v3, "LocationServices.API"

    invoke-direct {v1, v3, v2, v0}, Lz2/a;-><init>(Ljava/lang/String;Lz2/a$a;Lz2/a$g;)V

    sput-object v1, Lo3/i;->l:Lz2/a;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lo3/i;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    sget-object v0, Lo3/i;->l:Lz2/a;

    sget-object v1, Lz2/a$d;->a:Lz2/a$d$c;

    sget-object v2, Lz2/e$a;->c:Lz2/e$a;

    invoke-direct {p0, p1, v0, v1, v2}, Lz2/e;-><init>(Landroid/content/Context;Lz2/a;Lz2/a$d;Lz2/e$a;)V

    return-void
.end method

.method private final u(Lcom/google/android/gms/location/LocationRequest;Lcom/google/android/gms/common/api/internal/c;)Lw3/l;
    .locals 2

    new-instance v0, Lo3/h;

    sget-object v1, Lo3/m;->a:Lo3/m;

    invoke-direct {v0, p0, p2, v1}, Lo3/h;-><init>(Lo3/i;Lcom/google/android/gms/common/api/internal/c;Lo3/g;)V

    new-instance v1, Lo3/j;

    invoke-direct {v1, v0, p1}, Lo3/j;-><init>(Lo3/h;Lcom/google/android/gms/location/LocationRequest;)V

    invoke-static {}, Lcom/google/android/gms/common/api/internal/f;->a()Lcom/google/android/gms/common/api/internal/f$a;

    move-result-object p1

    invoke-virtual {p1, v1}, Lcom/google/android/gms/common/api/internal/f$a;->b(La3/i;)Lcom/google/android/gms/common/api/internal/f$a;

    move-result-object p1

    invoke-virtual {p1, v0}, Lcom/google/android/gms/common/api/internal/f$a;->f(La3/i;)Lcom/google/android/gms/common/api/internal/f$a;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/google/android/gms/common/api/internal/f$a;->g(Lcom/google/android/gms/common/api/internal/c;)Lcom/google/android/gms/common/api/internal/f$a;

    move-result-object p1

    const/16 p2, 0x984

    invoke-virtual {p1, p2}, Lcom/google/android/gms/common/api/internal/f$a;->e(I)Lcom/google/android/gms/common/api/internal/f$a;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/internal/f$a;->a()Lcom/google/android/gms/common/api/internal/f;

    move-result-object p1

    invoke-virtual {p0, p1}, Lz2/e;->k(Lcom/google/android/gms/common/api/internal/f;)Lw3/l;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public final c(Lt3/e;)Lw3/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt3/e;",
            ")",
            "Lw3/l<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    const-class v0, Lt3/e;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/google/android/gms/common/api/internal/d;->c(Ljava/lang/Object;Ljava/lang/String;)Lcom/google/android/gms/common/api/internal/c$a;

    move-result-object p1

    const/16 v0, 0x972

    invoke-virtual {p0, p1, v0}, Lz2/e;->l(Lcom/google/android/gms/common/api/internal/c$a;I)Lw3/l;

    move-result-object p1

    sget-object v0, Lo3/o;->e:Lo3/o;

    sget-object v1, Lo3/k;->a:Lo3/k;

    invoke-virtual {p1, v0, v1}, Lw3/l;->h(Ljava/util/concurrent/Executor;Lw3/c;)Lw3/l;

    move-result-object p1

    return-object p1
.end method

.method public final e(Lcom/google/android/gms/location/LocationRequest;Lt3/e;Landroid/os/Looper;)Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/location/LocationRequest;",
            "Lt3/e;",
            "Landroid/os/Looper;",
            ")",
            "Lw3/l<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    if-nez p3, :cond_0

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p3

    const-string v0, "invalid null looper"

    invoke-static {p3, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    const-class v0, Lt3/e;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, p3, v0}, Lcom/google/android/gms/common/api/internal/d;->a(Ljava/lang/Object;Landroid/os/Looper;Ljava/lang/String;)Lcom/google/android/gms/common/api/internal/c;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lo3/i;->u(Lcom/google/android/gms/location/LocationRequest;Lcom/google/android/gms/common/api/internal/c;)Lw3/l;

    move-result-object p1

    return-object p1
.end method

.method public final g()Lw3/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lw3/l<",
            "Landroid/location/Location;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/google/android/gms/common/api/internal/g;->a()Lcom/google/android/gms/common/api/internal/g$a;

    move-result-object v0

    sget-object v1, Lo3/l;->a:Lo3/l;

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/g$a;->b(La3/i;)Lcom/google/android/gms/common/api/internal/g$a;

    move-result-object v0

    const/16 v1, 0x96e

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/g$a;->e(I)Lcom/google/android/gms/common/api/internal/g$a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/gms/common/api/internal/g$a;->a()Lcom/google/android/gms/common/api/internal/g;

    move-result-object v0

    invoke-virtual {p0, v0}, Lz2/e;->j(Lcom/google/android/gms/common/api/internal/g;)Lw3/l;

    move-result-object v0

    return-object v0
.end method

.method protected final m(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method
