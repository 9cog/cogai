.class final Lo3/v;
.super Lo3/b;
.source "SourceFile"


# instance fields
.field final synthetic f:Lw3/m;


# direct methods
.method constructor <init>(Lw3/m;)V
    .locals 0

    iput-object p1, p0, Lo3/v;->f:Lw3/m;

    invoke-direct {p0}, Lo3/b;-><init>()V

    return-void
.end method


# virtual methods
.method public final N(Lt3/i;)V
    .locals 2

    invoke-virtual {p1}, Lt3/i;->a()Lcom/google/android/gms/common/api/Status;

    move-result-object v0

    new-instance v1, Lt3/h;

    invoke-direct {v1, p1}, Lt3/h;-><init>(Lt3/i;)V

    iget-object p1, p0, Lo3/v;->f:Lw3/m;

    invoke-static {v0, v1, p1}, La3/k;->a(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lw3/m;)V

    return-void
.end method
