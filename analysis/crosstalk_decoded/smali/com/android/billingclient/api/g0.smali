.class public final synthetic Lcom/android/billingclient/api/g0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lcom/android/billingclient/api/h0;->a:Lcom/google/android/gms/internal/play_billing/m;

    return-void
.end method

.method public static a(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/y5;
    .locals 2

    sget-object v0, Lcom/android/billingclient/api/h0;->a:Lcom/google/android/gms/internal/play_billing/m;

    sget-object v1, Lcom/google/android/gms/internal/play_billing/y5;->zza:Lcom/google/android/gms/internal/play_billing/y5;

    invoke-virtual {v0, p0, v1}, Lcom/google/android/gms/internal/play_billing/m;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/google/android/gms/internal/play_billing/y5;

    return-object p0
.end method

.method public static b(IILcom/android/billingclient/api/h;)Lcom/google/android/gms/internal/play_billing/k5;
    .locals 3

    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/k5;->G()Lcom/google/android/gms/internal/play_billing/j5;

    move-result-object v0

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u5;->G()Lcom/google/android/gms/internal/play_billing/q5;

    move-result-object v1

    invoke-virtual {p2}, Lcom/android/billingclient/api/h;->b()I

    move-result v2

    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/q5;->q(I)Lcom/google/android/gms/internal/play_billing/q5;

    invoke-virtual {p2}, Lcom/android/billingclient/api/h;->a()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Lcom/google/android/gms/internal/play_billing/q5;->p(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/q5;

    invoke-virtual {v1, p0}, Lcom/google/android/gms/internal/play_billing/q5;->r(I)Lcom/google/android/gms/internal/play_billing/q5;

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/j5;->n(Lcom/google/android/gms/internal/play_billing/q5;)Lcom/google/android/gms/internal/play_billing/j5;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/j5;->q(I)Lcom/google/android/gms/internal/play_billing/j5;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->i()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object p0

    check-cast p0, Lcom/google/android/gms/internal/play_billing/k5;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    const-string p1, "BillingLogger"

    const-string p2, "Unable to create logging payload"

    invoke-static {p1, p2, p0}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static c(IILcom/android/billingclient/api/h;Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/k5;
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u5;->G()Lcom/google/android/gms/internal/play_billing/q5;

    move-result-object v0

    invoke-virtual {p2}, Lcom/android/billingclient/api/h;->b()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/q5;->q(I)Lcom/google/android/gms/internal/play_billing/q5;

    invoke-virtual {p2}, Lcom/android/billingclient/api/h;->a()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/play_billing/q5;->p(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/q5;

    invoke-virtual {v0, p0}, Lcom/google/android/gms/internal/play_billing/q5;->r(I)Lcom/google/android/gms/internal/play_billing/q5;

    if-eqz p3, :cond_0

    invoke-virtual {v0, p3}, Lcom/google/android/gms/internal/play_billing/q5;->n(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/q5;

    :cond_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/k5;->G()Lcom/google/android/gms/internal/play_billing/j5;

    move-result-object p0

    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/j5;->n(Lcom/google/android/gms/internal/play_billing/q5;)Lcom/google/android/gms/internal/play_billing/j5;

    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/j5;->q(I)Lcom/google/android/gms/internal/play_billing/j5;

    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/c2;->i()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object p0

    check-cast p0, Lcom/google/android/gms/internal/play_billing/k5;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    const-string p1, "BillingLogger"

    const-string p2, "Unable to create logging payload"

    invoke-static {p1, p2, p0}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static d(I)Lcom/google/android/gms/internal/play_billing/o5;
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/o5;->E()Lcom/google/android/gms/internal/play_billing/n5;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/google/android/gms/internal/play_billing/n5;->p(I)Lcom/google/android/gms/internal/play_billing/n5;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->i()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object p0

    check-cast p0, Lcom/google/android/gms/internal/play_billing/o5;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    const-string v0, "BillingLogger"

    const-string v1, "Unable to create logging payload"

    invoke-static {v0, v1, p0}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static e(ILjava/util/List;)Lcom/google/android/gms/internal/play_billing/b6;
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/b6;->J()Lcom/google/android/gms/internal/play_billing/z5;

    move-result-object p0

    const/4 v0, 0x3

    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/z5;->u(I)Lcom/google/android/gms/internal/play_billing/z5;

    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/z5;->n(Ljava/lang/Iterable;)Lcom/google/android/gms/internal/play_billing/z5;

    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/c2;->i()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object p0

    check-cast p0, Lcom/google/android/gms/internal/play_billing/b6;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    const-string p1, "BillingLogger"

    const-string v0, "Unable to create logging payload"

    invoke-static {p1, v0, p0}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p0, 0x0

    return-object p0
.end method
