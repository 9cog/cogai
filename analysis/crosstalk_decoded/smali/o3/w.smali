.class final Lo3/w;
.super La3/d$a;
.source "SourceFile"


# instance fields
.field final synthetic f:Ljava/lang/Object;

.field final synthetic g:Lw3/m;


# direct methods
.method constructor <init>(Ljava/lang/Object;Lw3/m;)V
    .locals 0

    iput-object p1, p0, Lo3/w;->f:Ljava/lang/Object;

    iput-object p2, p0, Lo3/w;->g:Lw3/m;

    invoke-direct {p0}, La3/d$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final X(Lcom/google/android/gms/common/api/Status;)V
    .locals 2

    iget-object v0, p0, Lo3/w;->f:Ljava/lang/Object;

    iget-object v1, p0, Lo3/w;->g:Lw3/m;

    invoke-static {p1, v0, v1}, La3/k;->a(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lw3/m;)V

    return-void
.end method
