.class final Lf3/r;
.super Lf3/b;
.source "SourceFile"


# instance fields
.field final synthetic f:Lw3/m;


# direct methods
.method constructor <init>(Lf3/v;Lw3/m;)V
    .locals 0

    iput-object p2, p0, Lf3/r;->f:Lw3/m;

    invoke-direct {p0}, Lf3/b;-><init>()V

    return-void
.end method


# virtual methods
.method public final m(Lcom/google/android/gms/common/api/Status;Le3/b;)V
    .locals 1

    iget-object v0, p0, Lf3/r;->f:Lw3/m;

    invoke-static {p1, p2, v0}, La3/k;->c(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lw3/m;)Z

    return-void
.end method
