.class final Lcom/android/billingclient/api/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/billingclient/api/h0;


# instance fields
.field private final b:Lcom/google/android/gms/internal/play_billing/f6;

.field private final c:Landroid/content/Context;

.field private final d:Lcom/android/billingclient/api/k0;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/f6;)V
    .locals 1

    new-instance v0, Lcom/android/billingclient/api/k0;

    invoke-direct {v0, p1}, Lcom/android/billingclient/api/k0;-><init>(Landroid/content/Context;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/android/billingclient/api/j0;->d:Lcom/android/billingclient/api/k0;

    iput-object p2, p0, Lcom/android/billingclient/api/j0;->b:Lcom/google/android/gms/internal/play_billing/f6;

    iput-object p1, p0, Lcom/android/billingclient/api/j0;->c:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final a([B)V
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/s1;->a()Lcom/google/android/gms/internal/play_billing/s1;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/b6;->C([BLcom/google/android/gms/internal/play_billing/s1;)Lcom/google/android/gms/internal/play_billing/b6;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j0;->g(Lcom/google/android/gms/internal/play_billing/b6;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    const-string v0, "BillingLogger"

    const-string v1, "Unable to log."

    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final b(ILjava/util/List;Ljava/util/List;Lcom/android/billingclient/api/h;ZZ)V
    .locals 1

    const-string p1, "BillingLogger"

    :try_start_0
    sget p5, Lcom/android/billingclient/api/g0;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/b6;->J()Lcom/google/android/gms/internal/play_billing/z5;

    move-result-object p5

    const/4 v0, 0x4

    invoke-virtual {p5, v0}, Lcom/google/android/gms/internal/play_billing/z5;->u(I)Lcom/google/android/gms/internal/play_billing/z5;

    invoke-virtual {p5, p2}, Lcom/google/android/gms/internal/play_billing/z5;->n(Ljava/lang/Iterable;)Lcom/google/android/gms/internal/play_billing/z5;

    const/4 p2, 0x0

    invoke-virtual {p5, p2}, Lcom/google/android/gms/internal/play_billing/z5;->t(Z)Lcom/google/android/gms/internal/play_billing/z5;

    invoke-virtual {p5, p6}, Lcom/google/android/gms/internal/play_billing/z5;->r(Z)Lcom/google/android/gms/internal/play_billing/z5;

    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/android/billingclient/api/Purchase;

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/s6;->F()Lcom/google/android/gms/internal/play_billing/r6;

    move-result-object p6

    invoke-virtual {p3}, Lcom/android/billingclient/api/Purchase;->f()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p6, v0}, Lcom/google/android/gms/internal/play_billing/r6;->n(Ljava/lang/Iterable;)Lcom/google/android/gms/internal/play_billing/r6;

    invoke-virtual {p3}, Lcom/android/billingclient/api/Purchase;->g()I

    move-result v0

    invoke-virtual {p6, v0}, Lcom/google/android/gms/internal/play_billing/r6;->q(I)Lcom/google/android/gms/internal/play_billing/r6;

    invoke-virtual {p3}, Lcom/android/billingclient/api/Purchase;->e()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p6, p3}, Lcom/google/android/gms/internal/play_billing/r6;->p(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/r6;

    invoke-virtual {p5, p6}, Lcom/google/android/gms/internal/play_billing/z5;->p(Lcom/google/android/gms/internal/play_billing/r6;)Lcom/google/android/gms/internal/play_billing/z5;

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u5;->G()Lcom/google/android/gms/internal/play_billing/q5;

    move-result-object p2

    invoke-virtual {p4}, Lcom/android/billingclient/api/h;->b()I

    move-result p3

    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/q5;->q(I)Lcom/google/android/gms/internal/play_billing/q5;

    invoke-virtual {p4}, Lcom/android/billingclient/api/h;->a()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/q5;->p(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/q5;

    invoke-virtual {p5, p2}, Lcom/google/android/gms/internal/play_billing/z5;->q(Lcom/google/android/gms/internal/play_billing/q5;)Lcom/google/android/gms/internal/play_billing/z5;

    invoke-virtual {p5}, Lcom/google/android/gms/internal/play_billing/c2;->i()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object p2

    check-cast p2, Lcom/google/android/gms/internal/play_billing/b6;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    move-exception p2

    :try_start_2
    const-string p3, "Unable to create logging payload"

    invoke-static {p1, p3, p2}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p2, 0x0

    :goto_1
    invoke-virtual {p0, p2}, Lcom/android/billingclient/api/j0;->g(Lcom/google/android/gms/internal/play_billing/b6;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception p2

    const-string p3, "Unable to log."

    invoke-static {p1, p3, p2}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final c(Lcom/google/android/gms/internal/play_billing/o5;)V
    .locals 2

    if-nez p1, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/p6;->I()Lcom/google/android/gms/internal/play_billing/o6;

    move-result-object v0

    iget-object v1, p0, Lcom/android/billingclient/api/j0;->b:Lcom/google/android/gms/internal/play_billing/f6;

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/o6;->r(Lcom/google/android/gms/internal/play_billing/f6;)Lcom/google/android/gms/internal/play_billing/o6;

    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/o6;->p(Lcom/google/android/gms/internal/play_billing/o5;)Lcom/google/android/gms/internal/play_billing/o6;

    iget-object p1, p0, Lcom/android/billingclient/api/j0;->d:Lcom/android/billingclient/api/k0;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->i()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/play_billing/p6;

    invoke-virtual {p1, v0}, Lcom/android/billingclient/api/k0;->a(Lcom/google/android/gms/internal/play_billing/p6;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    const-string v0, "BillingLogger"

    const-string v1, "Unable to log."

    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final d(ILjava/util/List;ZZ)V
    .locals 1

    const-string p3, "BillingLogger"

    :try_start_0
    sget v0, Lcom/android/billingclient/api/g0;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/b6;->J()Lcom/google/android/gms/internal/play_billing/z5;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/z5;->u(I)Lcom/google/android/gms/internal/play_billing/z5;

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/z5;->t(Z)Lcom/google/android/gms/internal/play_billing/z5;

    invoke-virtual {v0, p4}, Lcom/google/android/gms/internal/play_billing/z5;->r(Z)Lcom/google/android/gms/internal/play_billing/z5;

    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/play_billing/z5;->n(Ljava/lang/Iterable;)Lcom/google/android/gms/internal/play_billing/z5;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->i()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/internal/play_billing/b6;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_2
    const-string p2, "Unable to create logging payload"

    invoke-static {p3, p2, p1}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/j0;->g(Lcom/google/android/gms/internal/play_billing/b6;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    const-string p2, "Unable to log."

    invoke-static {p3, p2, p1}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final e(Lcom/google/android/gms/internal/play_billing/k5;)V
    .locals 2

    if-nez p1, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/p6;->I()Lcom/google/android/gms/internal/play_billing/o6;

    move-result-object v0

    iget-object v1, p0, Lcom/android/billingclient/api/j0;->b:Lcom/google/android/gms/internal/play_billing/f6;

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/o6;->r(Lcom/google/android/gms/internal/play_billing/f6;)Lcom/google/android/gms/internal/play_billing/o6;

    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/o6;->n(Lcom/google/android/gms/internal/play_billing/k5;)Lcom/google/android/gms/internal/play_billing/o6;

    iget-object p1, p0, Lcom/android/billingclient/api/j0;->d:Lcom/android/billingclient/api/k0;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->i()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/play_billing/p6;

    invoke-virtual {p1, v0}, Lcom/android/billingclient/api/k0;->a(Lcom/google/android/gms/internal/play_billing/p6;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    const-string v0, "BillingLogger"

    const-string v1, "Unable to log."

    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final f(Lcom/google/android/gms/internal/play_billing/w6;)V
    .locals 2

    if-nez p1, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/p6;->I()Lcom/google/android/gms/internal/play_billing/o6;

    move-result-object v0

    iget-object v1, p0, Lcom/android/billingclient/api/j0;->b:Lcom/google/android/gms/internal/play_billing/f6;

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/o6;->r(Lcom/google/android/gms/internal/play_billing/f6;)Lcom/google/android/gms/internal/play_billing/o6;

    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/o6;->u(Lcom/google/android/gms/internal/play_billing/w6;)Lcom/google/android/gms/internal/play_billing/o6;

    iget-object p1, p0, Lcom/android/billingclient/api/j0;->d:Lcom/android/billingclient/api/k0;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->i()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/play_billing/p6;

    invoke-virtual {p1, v0}, Lcom/android/billingclient/api/k0;->a(Lcom/google/android/gms/internal/play_billing/p6;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    const-string v0, "BillingLogger"

    const-string v1, "Unable to log."

    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method final g(Lcom/google/android/gms/internal/play_billing/b6;)V
    .locals 8

    if-nez p1, :cond_0

    goto :goto_4

    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/j0;->b:Lcom/google/android/gms/internal/play_billing/f6;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_6

    :try_start_1
    iget-object v0, p0, Lcom/android/billingclient/api/j0;->c:Landroid/content/Context;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    move-object v0, v1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    :goto_0
    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    const-string v1, "android_id"

    invoke-static {v0, v1}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :goto_1
    const/4 v0, 0x0

    if-nez v1, :cond_3

    const/4 v1, 0x0

    goto :goto_2

    :cond_3
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/i0;->a()Lcom/google/android/gms/internal/play_billing/f0;

    move-result-object v2

    invoke-interface {v2, v1}, Lcom/google/android/gms/internal/play_billing/f0;->a(Ljava/lang/CharSequence;)Lcom/google/android/gms/internal/play_billing/e0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/e0;->a()I

    move-result v1

    :goto_2
    rem-int/lit8 v1, v1, 0x64

    int-to-long v1, v1

    sget v3, Lcom/google/android/gms/internal/play_billing/m0;->b:I

    const-wide/16 v3, 0x64

    rem-long/2addr v1, v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-wide/16 v5, 0x0

    cmp-long v7, v1, v5

    if-ltz v7, :cond_4

    goto :goto_3

    :cond_4
    add-long/2addr v1, v3

    :goto_3
    long-to-int v2, v1

    int-to-long v1, v2

    cmp-long v3, v1, v5

    if-gez v3, :cond_6

    :try_start_2
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/p6;->I()Lcom/google/android/gms/internal/play_billing/o6;

    move-result-object v1

    iget-object v2, p0, Lcom/android/billingclient/api/j0;->b:Lcom/google/android/gms/internal/play_billing/f6;

    if-eqz v2, :cond_5

    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/o6;->r(Lcom/google/android/gms/internal/play_billing/f6;)Lcom/google/android/gms/internal/play_billing/o6;

    :cond_5
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/play_billing/o6;->q(Lcom/google/android/gms/internal/play_billing/b6;)Lcom/google/android/gms/internal/play_billing/o6;

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/i6;->D()Lcom/google/android/gms/internal/play_billing/h6;

    move-result-object p1

    iget-object v2, p0, Lcom/android/billingclient/api/j0;->c:Landroid/content/Context;

    invoke-static {v2}, Lcom/android/billingclient/api/y0;->a(Landroid/content/Context;)Z

    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/play_billing/h6;->n(Z)Lcom/google/android/gms/internal/play_billing/h6;

    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/play_billing/o6;->t(Lcom/google/android/gms/internal/play_billing/h6;)Lcom/google/android/gms/internal/play_billing/o6;

    iget-object p1, p0, Lcom/android/billingclient/api/j0;->d:Lcom/android/billingclient/api/k0;

    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/c2;->i()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/play_billing/p6;

    invoke-virtual {p1, v0}, Lcom/android/billingclient/api/k0;->a(Lcom/google/android/gms/internal/play_billing/p6;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catch_0
    :cond_6
    :goto_4
    return-void

    :catchall_0
    move-exception p1

    const-string v0, "BillingLogger"

    const-string v1, "Unable to log."

    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/b0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
