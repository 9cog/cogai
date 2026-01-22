.class public final synthetic Lf3/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/k;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf3/n;->a:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lw3/l;
    .locals 1

    check-cast p1, Ljava/lang/Void;

    sget p1, Lf3/v;->n:I

    iget-object p1, p0, Lf3/n;->a:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Le3/g;

    invoke-static {p1}, Lw3/o;->d(Ljava/lang/Object;)Lw3/l;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Lz2/b;

    sget-object v0, Lcom/google/android/gms/common/api/Status;->l:Lcom/google/android/gms/common/api/Status;

    invoke-direct {p1, v0}, Lz2/b;-><init>(Lcom/google/android/gms/common/api/Status;)V

    invoke-static {p1}, Lw3/o;->c(Ljava/lang/Exception;)Lw3/l;

    move-result-object p1

    :goto_0
    return-object p1
.end method
