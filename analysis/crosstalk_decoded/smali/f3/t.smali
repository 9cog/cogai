.class final Lf3/t;
.super Lf3/b;
.source "SourceFile"


# instance fields
.field final synthetic f:Ljava/util/concurrent/atomic/AtomicReference;

.field final synthetic g:Lw3/m;

.field final synthetic h:Le3/a;

.field final synthetic i:Lf3/v;


# direct methods
.method constructor <init>(Lf3/v;Ljava/util/concurrent/atomic/AtomicReference;Lw3/m;Le3/a;)V
    .locals 0

    iput-object p1, p0, Lf3/t;->i:Lf3/v;

    iput-object p2, p0, Lf3/t;->f:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p3, p0, Lf3/t;->g:Lw3/m;

    iput-object p4, p0, Lf3/t;->h:Le3/a;

    invoke-direct {p0}, Lf3/b;-><init>()V

    return-void
.end method


# virtual methods
.method public final S(Lcom/google/android/gms/common/api/Status;Le3/g;)V
    .locals 2

    if-eqz p2, :cond_0

    iget-object v0, p0, Lf3/t;->f:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :cond_0
    const/4 v0, 0x0

    iget-object v1, p0, Lf3/t;->g:Lw3/m;

    invoke-static {p1, v0, v1}, La3/k;->c(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lw3/m;)Z

    invoke-virtual {p1}, Lcom/google/android/gms/common/api/Status;->f()Z

    move-result p1

    if-eqz p1, :cond_2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Le3/g;->c()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    return-void

    :cond_2
    :goto_0
    iget-object p1, p0, Lf3/t;->i:Lf3/v;

    iget-object p2, p0, Lf3/t;->h:Le3/a;

    const-class v0, Le3/a;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lcom/google/android/gms/common/api/internal/d;->c(Ljava/lang/Object;Ljava/lang/String;)Lcom/google/android/gms/common/api/internal/c$a;

    move-result-object p2

    const/16 v0, 0x6aaa

    invoke-virtual {p1, p2, v0}, Lz2/e;->l(Lcom/google/android/gms/common/api/internal/c$a;I)Lw3/l;

    return-void
.end method
