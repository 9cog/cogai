.class final Lo3/d0;
.super Lt3/y;
.source "SourceFile"


# instance fields
.field private final f:Lo3/z;


# direct methods
.method constructor <init>(Lo3/z;)V
    .locals 0

    invoke-direct {p0}, Lt3/y;-><init>()V

    iput-object p1, p0, Lo3/d0;->f:Lo3/z;

    return-void
.end method


# virtual methods
.method final G1()V
    .locals 1

    iget-object v0, p0, Lo3/d0;->f:Lo3/z;

    invoke-interface {v0}, Lo3/z;->zza()Lcom/google/android/gms/common/api/internal/c;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/gms/common/api/internal/c;->a()V

    return-void
.end method

.method final synthetic H1()Lo3/z;
    .locals 1

    iget-object v0, p0, Lo3/d0;->f:Lo3/z;

    return-object v0
.end method

.method public final d0(Lcom/google/android/gms/location/LocationAvailability;)V
    .locals 2

    iget-object v0, p0, Lo3/d0;->f:Lo3/z;

    invoke-interface {v0}, Lo3/z;->zza()Lcom/google/android/gms/common/api/internal/c;

    move-result-object v0

    new-instance v1, Lo3/b0;

    invoke-direct {v1, p0, p1}, Lo3/b0;-><init>(Lo3/d0;Lcom/google/android/gms/location/LocationAvailability;)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/c;->c(Lcom/google/android/gms/common/api/internal/c$b;)V

    return-void
.end method

.method public final e()V
    .locals 2

    iget-object v0, p0, Lo3/d0;->f:Lo3/z;

    invoke-interface {v0}, Lo3/z;->zza()Lcom/google/android/gms/common/api/internal/c;

    move-result-object v0

    new-instance v1, Lo3/c0;

    invoke-direct {v1, p0}, Lo3/c0;-><init>(Lo3/d0;)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/c;->c(Lcom/google/android/gms/common/api/internal/c$b;)V

    return-void
.end method

.method final l(Lcom/google/android/gms/common/api/internal/c;)Lo3/d0;
    .locals 1

    iget-object v0, p0, Lo3/d0;->f:Lo3/z;

    invoke-interface {v0, p1}, Lo3/z;->b(Lcom/google/android/gms/common/api/internal/c;)V

    return-object p0
.end method

.method public final z(Lcom/google/android/gms/location/LocationResult;)V
    .locals 2

    iget-object v0, p0, Lo3/d0;->f:Lo3/z;

    invoke-interface {v0}, Lo3/z;->zza()Lcom/google/android/gms/common/api/internal/c;

    move-result-object v0

    new-instance v1, Lo3/a0;

    invoke-direct {v1, p0, p1}, Lo3/a0;-><init>(Lo3/d0;Lcom/google/android/gms/location/LocationResult;)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/c;->c(Lcom/google/android/gms/common/api/internal/c$b;)V

    return-void
.end method
