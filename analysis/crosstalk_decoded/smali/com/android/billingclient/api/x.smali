.class final Lcom/android/billingclient/api/x;
.super Landroid/os/ResultReceiver;
.source "SourceFile"


# instance fields
.field final synthetic e:Lc2/e;

.field final synthetic f:Lcom/android/billingclient/api/e;


# direct methods
.method constructor <init>(Lcom/android/billingclient/api/e;Landroid/os/Handler;Lc2/e;)V
    .locals 0

    iput-object p3, p0, Lcom/android/billingclient/api/x;->e:Lc2/e;

    iput-object p1, p0, Lcom/android/billingclient/api/x;->f:Lcom/android/billingclient/api/e;

    invoke-direct {p0, p2}, Landroid/os/ResultReceiver;-><init>(Landroid/os/Handler;)V

    return-void
.end method


# virtual methods
.method public final onReceiveResult(ILandroid/os/Bundle;)V
    .locals 5

    invoke-static {}, Lcom/android/billingclient/api/h;->c()Lcom/android/billingclient/api/h$a;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/h$a;->c(I)Lcom/android/billingclient/api/h$a;

    if-eqz p1, :cond_2

    const/16 p1, 0x10

    if-nez p2, :cond_0

    iget-object p2, p0, Lcom/android/billingclient/api/x;->f:Lcom/android/billingclient/api/e;

    invoke-static {p2}, Lcom/android/billingclient/api/e;->i0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/h0;

    move-result-object p2

    const/16 v0, 0x49

    sget-object v1, Lcom/android/billingclient/api/i0;->j:Lcom/android/billingclient/api/h;

    invoke-static {v0, p1, v1}, Lcom/android/billingclient/api/g0;->b(IILcom/android/billingclient/api/h;)Lcom/google/android/gms/internal/play_billing/k5;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/android/billingclient/api/h0;->e(Lcom/google/android/gms/internal/play_billing/k5;)V

    iget-object p1, p0, Lcom/android/billingclient/api/x;->e:Lc2/e;

    invoke-interface {p1, v1}, Lc2/e;->a(Lcom/android/billingclient/api/h;)V

    return-void

    :cond_0
    const-string v1, "BillingClient"

    invoke-static {p2, v1}, Lcom/google/android/gms/internal/play_billing/b0;->g(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/h$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/h$a;

    const-string v1, "INTERNAL_LOG_ERROR_REASON"

    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    iget-object v2, p0, Lcom/android/billingclient/api/x;->f:Lcom/android/billingclient/api/e;

    invoke-static {v2}, Lcom/android/billingclient/api/e;->i0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/h0;

    move-result-object v2

    if-eqz v1, :cond_1

    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/t5;->a(I)I

    move-result v1

    goto :goto_0

    :cond_1
    const/16 v1, 0x17

    :goto_0
    invoke-virtual {v0}, Lcom/android/billingclient/api/h$a;->a()Lcom/android/billingclient/api/h;

    move-result-object v3

    const-string v4, "INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS"

    invoke-virtual {p2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {v1, p1, v3, p2}, Lcom/android/billingclient/api/g0;->c(IILcom/android/billingclient/api/h;Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/k5;

    move-result-object p1

    invoke-interface {v2, p1}, Lcom/android/billingclient/api/h0;->e(Lcom/google/android/gms/internal/play_billing/k5;)V

    :cond_2
    iget-object p1, p0, Lcom/android/billingclient/api/x;->e:Lc2/e;

    invoke-virtual {v0}, Lcom/android/billingclient/api/h$a;->a()Lcom/android/billingclient/api/h;

    move-result-object p2

    invoke-interface {p1, p2}, Lc2/e;->a(Lcom/android/billingclient/api/h;)V

    return-void
.end method
