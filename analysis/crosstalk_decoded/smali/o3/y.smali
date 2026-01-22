.class final Lo3/y;
.super Lo3/d1;
.source "SourceFile"


# instance fields
.field final synthetic f:Ljava/lang/Object;

.field final synthetic g:Lw3/m;


# direct methods
.method constructor <init>(Ljava/lang/Object;Lw3/m;)V
    .locals 0

    iput-object p1, p0, Lo3/y;->f:Ljava/lang/Object;

    iput-object p2, p0, Lo3/y;->g:Lw3/m;

    invoke-direct {p0}, Lo3/d1;-><init>()V

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    return-void
.end method

.method public final w(Lo3/a1;)V
    .locals 2

    invoke-virtual {p1}, Lo3/a1;->a()Lcom/google/android/gms/common/api/Status;

    move-result-object p1

    iget-object v0, p0, Lo3/y;->f:Ljava/lang/Object;

    iget-object v1, p0, Lo3/y;->g:Lw3/m;

    invoke-static {p1, v0, v1}, La3/k;->a(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lw3/m;)V

    return-void
.end method
