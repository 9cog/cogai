.class final Lcom/android/billingclient/api/e0;
.super Lcom/google/android/gms/internal/play_billing/z6;
.source "SourceFile"


# instance fields
.field final f:Lc2/d;

.field final g:Lcom/android/billingclient/api/h0;


# direct methods
.method synthetic constructor <init>(Lc2/d;Lcom/android/billingclient/api/h0;Lc2/y;)V
    .locals 0

    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/z6;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/e0;->f:Lc2/d;

    iput-object p2, p0, Lcom/android/billingclient/api/e0;->g:Lcom/android/billingclient/api/h0;

    return-void
.end method


# virtual methods
.method public final d(Landroid/os/Bundle;)V
    .locals 5

    const/16 v0, 0xe

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/android/billingclient/api/e0;->g:Lcom/android/billingclient/api/h0;

    const/16 v1, 0x43

    sget-object v2, Lcom/android/billingclient/api/i0;->j:Lcom/android/billingclient/api/h;

    invoke-static {v1, v0, v2}, Lcom/android/billingclient/api/g0;->b(IILcom/android/billingclient/api/h;)Lcom/google/android/gms/internal/play_billing/k5;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/android/billingclient/api/h0;->e(Lcom/google/android/gms/internal/play_billing/k5;)V

    iget-object p1, p0, Lcom/android/billingclient/api/e0;->f:Lc2/d;

    invoke-interface {p1, v2}, Lc2/d;->a(Lcom/android/billingclient/api/h;)V

    return-void

    :cond_0
    const-string v1, "BillingClient"

    invoke-static {p1, v1}, Lcom/google/android/gms/internal/play_billing/b0;->b(Landroid/os/Bundle;Ljava/lang/String;)I

    move-result v2

    invoke-static {p1, v1}, Lcom/google/android/gms/internal/play_billing/b0;->g(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lcom/android/billingclient/api/i0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/h;

    move-result-object p1

    if-eqz v2, :cond_1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "isAlternativeBillingOnlyAvailableAsync() failed. Response code: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b0;->k(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/android/billingclient/api/e0;->g:Lcom/android/billingclient/api/h0;

    const/16 v2, 0x17

    invoke-static {v2, v0, p1}, Lcom/android/billingclient/api/g0;->b(IILcom/android/billingclient/api/h;)Lcom/google/android/gms/internal/play_billing/k5;

    move-result-object v0

    invoke-interface {v1, v0}, Lcom/android/billingclient/api/h0;->e(Lcom/google/android/gms/internal/play_billing/k5;)V

    :cond_1
    iget-object v0, p0, Lcom/android/billingclient/api/e0;->f:Lc2/d;

    invoke-interface {v0, p1}, Lc2/d;->a(Lcom/android/billingclient/api/h;)V

    return-void
.end method
