.class final Lo3/u;
.super Lo3/d1;
.source "SourceFile"


# instance fields
.field final synthetic f:Lw3/m;

.field final synthetic g:Lt3/z;


# direct methods
.method constructor <init>(Lw3/m;Lt3/z;)V
    .locals 0

    iput-object p1, p0, Lo3/u;->f:Lw3/m;

    iput-object p2, p0, Lo3/u;->g:Lt3/z;

    invoke-direct {p0}, Lo3/d1;-><init>()V

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    iget-object v0, p0, Lo3/u;->g:Lt3/z;

    invoke-interface {v0}, Lt3/z;->e()V

    return-void
.end method

.method public final w(Lo3/a1;)V
    .locals 1

    invoke-virtual {p1}, Lo3/a1;->a()Lcom/google/android/gms/common/api/Status;

    move-result-object p1

    iget-object v0, p0, Lo3/u;->f:Lw3/m;

    invoke-static {p1, v0}, La3/k;->b(Lcom/google/android/gms/common/api/Status;Lw3/m;)V

    return-void
.end method
