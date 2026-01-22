.class final Lcom/android/billingclient/api/k0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Z

.field private b:Li2/f;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    :try_start_0
    invoke-static {p1}, Lk2/t;->f(Landroid/content/Context;)V

    invoke-static {}, Lk2/t;->c()Lk2/t;

    move-result-object p1

    sget-object v0, Lcom/google/android/datatransport/cct/a;->g:Lcom/google/android/datatransport/cct/a;

    invoke-virtual {p1, v0}, Lk2/t;->g(Lk2/f;)Li2/g;

    move-result-object p1

    const-string v0, "PLAY_BILLING_LIBRARY"

    const-class v1, Lcom/google/android/gms/internal/play_billing/p6;

    const-string v2, "proto"

    invoke-static {v2}, Li2/b;->b(Ljava/lang/String;)Li2/b;

    move-result-object v2

    sget-object v3, Lc2/j0;->a:Lc2/j0;

    invoke-interface {p1, v0, v1, v2, v3}, Li2/g;->a(Ljava/lang/String;Ljava/lang/Class;Li2/b;Li2/e;)Li2/f;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/k0;->b:Li2/f;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/android/billingclient/api/k0;->a:Z

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/internal/play_billing/p6;)V
    .locals 2

    iget-boolean v0, p0, Lcom/android/billingclient/api/k0;->a:Z

    const-string v1, "BillingLogger"

    if-eqz v0, :cond_0

    const-string p1, "Skipping logging since initialization failed."

    :goto_0
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/b0;->k(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/k0;->b:Li2/f;

    invoke-static {p1}, Li2/c;->d(Ljava/lang/Object;)Li2/c;

    move-result-object p1

    invoke-interface {v0, p1}, Li2/f;->a(Li2/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    const-string p1, "logging failed."

    goto :goto_0
.end method
