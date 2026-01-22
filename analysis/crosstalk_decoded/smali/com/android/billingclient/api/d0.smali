.class final Lcom/android/billingclient/api/d0;
.super Lcom/google/android/gms/internal/play_billing/x6;
.source "SourceFile"


# instance fields
.field final f:Lc2/h;

.field final g:Lcom/android/billingclient/api/h0;


# direct methods
.method synthetic constructor <init>(Lc2/h;Lcom/android/billingclient/api/h0;Lc2/x;)V
    .locals 0

    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/x6;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/d0;->f:Lc2/h;

    iput-object p2, p0, Lcom/android/billingclient/api/d0;->g:Lcom/android/billingclient/api/h0;

    return-void
.end method


# virtual methods
.method public final d(Landroid/os/Bundle;)V
    .locals 6

    const/4 v0, 0x0

    const/16 v1, 0xd

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/android/billingclient/api/d0;->g:Lcom/android/billingclient/api/h0;

    const/16 v2, 0x3f

    sget-object v3, Lcom/android/billingclient/api/i0;->j:Lcom/android/billingclient/api/h;

    invoke-static {v2, v1, v3}, Lcom/android/billingclient/api/g0;->b(IILcom/android/billingclient/api/h;)Lcom/google/android/gms/internal/play_billing/k5;

    move-result-object v1

    invoke-interface {p1, v1}, Lcom/android/billingclient/api/h0;->e(Lcom/google/android/gms/internal/play_billing/k5;)V

    iget-object p1, p0, Lcom/android/billingclient/api/d0;->f:Lc2/h;

    invoke-interface {p1, v3, v0}, Lc2/h;->a(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;)V

    return-void

    :cond_0
    const-string v2, "BillingClient"

    invoke-static {p1, v2}, Lcom/google/android/gms/internal/play_billing/b0;->b(Landroid/os/Bundle;Ljava/lang/String;)I

    move-result v3

    invoke-static {p1, v2}, Lcom/google/android/gms/internal/play_billing/b0;->g(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {}, Lcom/android/billingclient/api/h;->c()Lcom/android/billingclient/api/h$a;

    move-result-object v5

    invoke-virtual {v5, v3}, Lcom/android/billingclient/api/h$a;->c(I)Lcom/android/billingclient/api/h$a;

    invoke-virtual {v5, v4}, Lcom/android/billingclient/api/h$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/h$a;

    if-eqz v3, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "getBillingConfig() failed. Response code: "

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lcom/google/android/gms/internal/play_billing/b0;->k(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Lcom/android/billingclient/api/h$a;->a()Lcom/android/billingclient/api/h;

    move-result-object p1

    iget-object v2, p0, Lcom/android/billingclient/api/d0;->g:Lcom/android/billingclient/api/h0;

    const/16 v3, 0x17

    invoke-static {v3, v1, p1}, Lcom/android/billingclient/api/g0;->b(IILcom/android/billingclient/api/h;)Lcom/google/android/gms/internal/play_billing/k5;

    move-result-object v1

    invoke-interface {v2, v1}, Lcom/android/billingclient/api/h0;->e(Lcom/google/android/gms/internal/play_billing/k5;)V

    iget-object v1, p0, Lcom/android/billingclient/api/d0;->f:Lc2/h;

    invoke-interface {v1, p1, v0}, Lc2/h;->a(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;)V

    return-void

    :cond_1
    const-string v3, "BILLING_CONFIG"

    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_2

    const-string p1, "getBillingConfig() returned a bundle with neither an error nor a billing config response"

    invoke-static {v2, p1}, Lcom/google/android/gms/internal/play_billing/b0;->k(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x6

    invoke-virtual {v5, p1}, Lcom/android/billingclient/api/h$a;->c(I)Lcom/android/billingclient/api/h$a;

    invoke-virtual {v5}, Lcom/android/billingclient/api/h$a;->a()Lcom/android/billingclient/api/h;

    move-result-object p1

    iget-object v2, p0, Lcom/android/billingclient/api/d0;->g:Lcom/android/billingclient/api/h0;

    const/16 v3, 0x40

    invoke-static {v3, v1, p1}, Lcom/android/billingclient/api/g0;->b(IILcom/android/billingclient/api/h;)Lcom/google/android/gms/internal/play_billing/k5;

    move-result-object v1

    invoke-interface {v2, v1}, Lcom/android/billingclient/api/h0;->e(Lcom/google/android/gms/internal/play_billing/k5;)V

    iget-object v1, p0, Lcom/android/billingclient/api/d0;->f:Lc2/h;

    invoke-interface {v1, p1, v0}, Lc2/h;->a(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;)V

    return-void

    :cond_2
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :try_start_0
    new-instance v3, Lcom/android/billingclient/api/f;

    invoke-direct {v3, p1}, Lcom/android/billingclient/api/f;-><init>(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/android/billingclient/api/d0;->f:Lc2/h;

    invoke-virtual {v5}, Lcom/android/billingclient/api/h$a;->a()Lcom/android/billingclient/api/h;

    move-result-object v4

    invoke-interface {p1, v4, v3}, Lc2/h;->a(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v3, "Got a JSON exception trying to decode BillingConfig. \n Exception: "

    invoke-static {v2, v3, p1}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p1, p0, Lcom/android/billingclient/api/d0;->g:Lcom/android/billingclient/api/h0;

    const/16 v2, 0x41

    sget-object v3, Lcom/android/billingclient/api/i0;->j:Lcom/android/billingclient/api/h;

    invoke-static {v2, v1, v3}, Lcom/android/billingclient/api/g0;->b(IILcom/android/billingclient/api/h;)Lcom/google/android/gms/internal/play_billing/k5;

    move-result-object v1

    invoke-interface {p1, v1}, Lcom/android/billingclient/api/h0;->e(Lcom/google/android/gms/internal/play_billing/k5;)V

    iget-object p1, p0, Lcom/android/billingclient/api/d0;->f:Lc2/h;

    invoke-interface {p1, v3, v0}, Lc2/h;->a(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;)V

    return-void
.end method
