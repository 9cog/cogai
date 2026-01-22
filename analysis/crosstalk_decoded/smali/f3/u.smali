.class final Lf3/u;
.super La3/d$a;
.source "SourceFile"


# instance fields
.field final synthetic f:Lw3/m;


# direct methods
.method constructor <init>(Lf3/v;Lw3/m;)V
    .locals 0

    iput-object p2, p0, Lf3/u;->f:Lw3/m;

    invoke-direct {p0}, La3/d$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final X(Lcom/google/android/gms/common/api/Status;)V
    .locals 2

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v1, p0, Lf3/u;->f:Lw3/m;

    invoke-static {p1, v0, v1}, La3/k;->c(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lw3/m;)Z

    return-void
.end method
