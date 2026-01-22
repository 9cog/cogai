.class Lio/flutter/plugins/inapppurchase/i0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static a(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/b;)Lio/flutter/plugins/inapppurchase/e$g;
    .locals 1

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$g$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$g$a;-><init>()V

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$g$a;->b(Lio/flutter/plugins/inapppurchase/e$k;)Lio/flutter/plugins/inapppurchase/e$g$a;

    move-result-object p0

    if-nez p1, :cond_0

    const-string p1, ""

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lcom/android/billingclient/api/b;->a()Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-virtual {p0, p1}, Lio/flutter/plugins/inapppurchase/e$g$a;->c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$g$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$g$a;->a()Lio/flutter/plugins/inapppurchase/e$g;

    move-result-object p0

    return-object p0
.end method

.method static b(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;)Lio/flutter/plugins/inapppurchase/e$i;
    .locals 1

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$i$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$i$a;-><init>()V

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/i0;->c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$i$a;->b(Lio/flutter/plugins/inapppurchase/e$k;)Lio/flutter/plugins/inapppurchase/e$i$a;

    move-result-object p0

    if-nez p1, :cond_0

    const-string p1, ""

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lcom/android/billingclient/api/f;->a()Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-virtual {p0, p1}, Lio/flutter/plugins/inapppurchase/e$i$a;->c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$i$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$i$a;->a()Lio/flutter/plugins/inapppurchase/e$i;

    move-result-object p0

    return-object p0
.end method

.method static c(Lcom/android/billingclient/api/h;)Lio/flutter/plugins/inapppurchase/e$k;
    .locals 3

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$k$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$k$a;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/h;->b()I

    move-result v1

    int-to-long v1, v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$k$a;->c(Ljava/lang/Long;)Lio/flutter/plugins/inapppurchase/e$k$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/h;->a()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$k$a;->b(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$k$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$k$a;->a()Lio/flutter/plugins/inapppurchase/e$k;

    move-result-object p0

    return-object p0
.end method

.method static d(Lcom/android/billingclient/api/i$a;)Lio/flutter/plugins/inapppurchase/e$l;
    .locals 3

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v0, Lio/flutter/plugins/inapppurchase/e$l$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$l$a;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$a;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$l$a;->c(Ljava/lang/Long;)Lio/flutter/plugins/inapppurchase/e$l$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$a;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$l$a;->d(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$l$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$a;->a()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$l$a;->b(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$l$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$l$a;->a()Lio/flutter/plugins/inapppurchase/e$l;

    move-result-object p0

    return-object p0
.end method

.method static e(Lcom/android/billingclient/api/i$b;)Lio/flutter/plugins/inapppurchase/e$m;
    .locals 3

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$m$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$m$a;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$b;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$m$a;->d(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$m$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$b;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$m$a;->f(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$m$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$b;->d()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$m$a;->e(Ljava/lang/Long;)Lio/flutter/plugins/inapppurchase/e$m$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$b;->a()I

    move-result v1

    int-to-long v1, v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$m$a;->b(Ljava/lang/Long;)Lio/flutter/plugins/inapppurchase/e$m$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$b;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$m$a;->c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$m$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$b;->f()I

    move-result p0

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/i0;->t(I)Lio/flutter/plugins/inapppurchase/e$w;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$m$a;->g(Lio/flutter/plugins/inapppurchase/e$w;)Lio/flutter/plugins/inapppurchase/e$m$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$m$a;->a()Lio/flutter/plugins/inapppurchase/e$m;

    move-result-object p0

    return-object p0
.end method

.method static f(Lcom/android/billingclient/api/i$c;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/i$c;",
            ")",
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$m;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$c;->a()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/android/billingclient/api/i$b;

    invoke-static {v1}, Lio/flutter/plugins/inapppurchase/i0;->e(Lcom/android/billingclient/api/i$b;)Lio/flutter/plugins/inapppurchase/e$m;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method static g(Lcom/android/billingclient/api/i;)Lio/flutter/plugins/inapppurchase/e$n;
    .locals 2

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$n$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$n$a;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/i;->g()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$n$a;->h(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$n$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$n$a;->b(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$n$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$n$a;->e(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$n$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lio/flutter/plugins/inapppurchase/i0;->r(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$p;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$n$a;->f(Lio/flutter/plugins/inapppurchase/e$p;)Lio/flutter/plugins/inapppurchase/e$n$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$n$a;->c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$n$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i;->c()Lcom/android/billingclient/api/i$a;

    move-result-object v1

    invoke-static {v1}, Lio/flutter/plugins/inapppurchase/i0;->d(Lcom/android/billingclient/api/i$a;)Lio/flutter/plugins/inapppurchase/e$l;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$n$a;->d(Lio/flutter/plugins/inapppurchase/e$l;)Lio/flutter/plugins/inapppurchase/e$n$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i;->f()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/i0;->n(Ljava/util/List;)Ljava/util/List;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$n$a;->g(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$n$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$n$a;->a()Lio/flutter/plugins/inapppurchase/e$n;

    move-result-object p0

    return-object p0
.end method

.method static h(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/i;",
            ">;)",
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$n;",
            ">;"
        }
    .end annotation

    if-nez p0, :cond_0

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/android/billingclient/api/i;

    invoke-static {v1}, Lio/flutter/plugins/inapppurchase/i0;->g(Lcom/android/billingclient/api/i;)Lio/flutter/plugins/inapppurchase/e$n;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method static i(Lcom/android/billingclient/api/Purchase;)Lio/flutter/plugins/inapppurchase/e$q;
    .locals 3

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$q$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$q$a;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->f(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->h(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->h()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->k(Ljava/lang/Long;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->i()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->l(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->k()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->n(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->f()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->i(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->m()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->e(Ljava/lang/Boolean;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->g(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->l()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->d(Ljava/lang/Boolean;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->g()I

    move-result v1

    invoke-static {v1}, Lio/flutter/plugins/inapppurchase/i0;->s(I)Lio/flutter/plugins/inapppurchase/e$t;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->j(Lio/flutter/plugins/inapppurchase/e$t;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->j()I

    move-result v1

    int-to-long v1, v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$q$a;->m(Ljava/lang/Long;)Lio/flutter/plugins/inapppurchase/e$q$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/Purchase;->a()Lcom/android/billingclient/api/a;

    move-result-object p0

    if-eqz p0, :cond_0

    new-instance v1, Lio/flutter/plugins/inapppurchase/e$f$a;

    invoke-direct {v1}, Lio/flutter/plugins/inapppurchase/e$f$a;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/a;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lio/flutter/plugins/inapppurchase/e$f$a;->b(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$f$a;

    move-result-object v1

    invoke-virtual {p0}, Lcom/android/billingclient/api/a;->b()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Lio/flutter/plugins/inapppurchase/e$f$a;->c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$f$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$f$a;->a()Lio/flutter/plugins/inapppurchase/e$f;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$q$a;->b(Lio/flutter/plugins/inapppurchase/e$f;)Lio/flutter/plugins/inapppurchase/e$q$a;

    :cond_0
    invoke-virtual {v0}, Lio/flutter/plugins/inapppurchase/e$q$a;->a()Lio/flutter/plugins/inapppurchase/e$q;

    move-result-object p0

    return-object p0
.end method

.method static j(Lcom/android/billingclient/api/PurchaseHistoryRecord;)Lio/flutter/plugins/inapppurchase/e$r;
    .locals 3

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$r$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$r$a;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/PurchaseHistoryRecord;->d()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$r$a;->e(Ljava/lang/Long;)Lio/flutter/plugins/inapppurchase/e$r$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/PurchaseHistoryRecord;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$r$a;->f(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$r$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/PurchaseHistoryRecord;->g()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$r$a;->h(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$r$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/PurchaseHistoryRecord;->c()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$r$a;->d(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$r$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/PurchaseHistoryRecord;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$r$a;->b(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$r$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/PurchaseHistoryRecord;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$r$a;->c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$r$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/PurchaseHistoryRecord;->f()I

    move-result p0

    int-to-long v1, p0

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$r$a;->g(Ljava/lang/Long;)Lio/flutter/plugins/inapppurchase/e$r$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$r$a;->a()Lio/flutter/plugins/inapppurchase/e$r;

    move-result-object p0

    return-object p0
.end method

.method static k(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/PurchaseHistoryRecord;",
            ">;)",
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$r;",
            ">;"
        }
    .end annotation

    if-nez p0, :cond_0

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/android/billingclient/api/PurchaseHistoryRecord;

    invoke-static {v1}, Lio/flutter/plugins/inapppurchase/i0;->j(Lcom/android/billingclient/api/PurchaseHistoryRecord;)Lio/flutter/plugins/inapppurchase/e$r;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method static l(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/Purchase;",
            ">;)",
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$q;",
            ">;"
        }
    .end annotation

    if-nez p0, :cond_0

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/android/billingclient/api/Purchase;

    invoke-static {v1}, Lio/flutter/plugins/inapppurchase/i0;->i(Lcom/android/billingclient/api/Purchase;)Lio/flutter/plugins/inapppurchase/e$q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method static m(Lcom/android/billingclient/api/i$d;)Lio/flutter/plugins/inapppurchase/e$x;
    .locals 2

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$x$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$x$a;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$d;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$x$a;->c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$x$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$d;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$x$a;->b(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$x$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$d;->c()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$x$a;->d(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$x$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$d;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$x$a;->e(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$x$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/i$d;->e()Lcom/android/billingclient/api/i$c;

    move-result-object p0

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/i0;->f(Lcom/android/billingclient/api/i$c;)Ljava/util/List;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$x$a;->f(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$x$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$x$a;->a()Lio/flutter/plugins/inapppurchase/e$x;

    move-result-object p0

    return-object p0
.end method

.method static n(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/i$d;",
            ">;)",
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$x;",
            ">;"
        }
    .end annotation

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/android/billingclient/api/i$d;

    invoke-static {v1}, Lio/flutter/plugins/inapppurchase/i0;->m(Lcom/android/billingclient/api/i$d;)Lio/flutter/plugins/inapppurchase/e$x;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method static o(Lcom/android/billingclient/api/k;)Lio/flutter/plugins/inapppurchase/e$y;
    .locals 2

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$y$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$y$a;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/k;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$y$a;->b(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$y$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/k;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$y$a;->c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$y$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/k;->c()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/i0;->q(Ljava/util/List;)Ljava/util/List;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$y$a;->d(Ljava/util/List;)Lio/flutter/plugins/inapppurchase/e$y$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$y$a;->a()Lio/flutter/plugins/inapppurchase/e$y;

    move-result-object p0

    return-object p0
.end method

.method static p(Lcom/android/billingclient/api/k$a;)Lio/flutter/plugins/inapppurchase/e$z;
    .locals 2

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$z$a;

    invoke-direct {v0}, Lio/flutter/plugins/inapppurchase/e$z$a;-><init>()V

    invoke-virtual {p0}, Lcom/android/billingclient/api/k$a;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$z$a;->b(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$z$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/k$a;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugins/inapppurchase/e$z$a;->c(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$z$a;

    move-result-object v0

    invoke-virtual {p0}, Lcom/android/billingclient/api/k$a;->c()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/i0;->r(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$p;

    move-result-object p0

    invoke-virtual {v0, p0}, Lio/flutter/plugins/inapppurchase/e$z$a;->d(Lio/flutter/plugins/inapppurchase/e$p;)Lio/flutter/plugins/inapppurchase/e$z$a;

    move-result-object p0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$z$a;->a()Lio/flutter/plugins/inapppurchase/e$z;

    move-result-object p0

    return-object p0
.end method

.method static q(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/k$a;",
            ">;)",
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$z;",
            ">;"
        }
    .end annotation

    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/android/billingclient/api/k$a;

    invoke-static {v1}, Lio/flutter/plugins/inapppurchase/i0;->p(Lcom/android/billingclient/api/k$a;)Lio/flutter/plugins/inapppurchase/e$z;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method static r(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$p;
    .locals 3

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, 0x360a33

    const/4 v2, 0x2

    if-eq v0, v1, :cond_1

    const v1, 0x5fb1edc

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "inapp"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    const-string v0, "subs"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    const/4 p0, 0x2

    goto :goto_1

    :cond_2
    :goto_0
    const/4 p0, -0x1

    :goto_1
    if-eq p0, v2, :cond_3

    sget-object p0, Lio/flutter/plugins/inapppurchase/e$p;->INAPP:Lio/flutter/plugins/inapppurchase/e$p;

    return-object p0

    :cond_3
    sget-object p0, Lio/flutter/plugins/inapppurchase/e$p;->SUBS:Lio/flutter/plugins/inapppurchase/e$p;

    return-object p0
.end method

.method static s(I)Lio/flutter/plugins/inapppurchase/e$t;
    .locals 1

    if-eqz p0, :cond_2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    sget-object p0, Lio/flutter/plugins/inapppurchase/e$t;->UNSPECIFIED:Lio/flutter/plugins/inapppurchase/e$t;

    return-object p0

    :cond_0
    sget-object p0, Lio/flutter/plugins/inapppurchase/e$t;->PENDING:Lio/flutter/plugins/inapppurchase/e$t;

    return-object p0

    :cond_1
    sget-object p0, Lio/flutter/plugins/inapppurchase/e$t;->PURCHASED:Lio/flutter/plugins/inapppurchase/e$t;

    return-object p0

    :cond_2
    sget-object p0, Lio/flutter/plugins/inapppurchase/e$t;->UNSPECIFIED:Lio/flutter/plugins/inapppurchase/e$t;

    return-object p0
.end method

.method static t(I)Lio/flutter/plugins/inapppurchase/e$w;
    .locals 1

    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v0, 0x2

    if-eq p0, v0, :cond_1

    const/4 v0, 0x3

    if-eq p0, v0, :cond_0

    sget-object p0, Lio/flutter/plugins/inapppurchase/e$w;->NON_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

    return-object p0

    :cond_0
    sget-object p0, Lio/flutter/plugins/inapppurchase/e$w;->NON_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

    return-object p0

    :cond_1
    sget-object p0, Lio/flutter/plugins/inapppurchase/e$w;->FINITE_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

    return-object p0

    :cond_2
    sget-object p0, Lio/flutter/plugins/inapppurchase/e$w;->INFINITE_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

    return-object p0
.end method

.method static u(Lio/flutter/plugins/inapppurchase/e$v;)Lcom/android/billingclient/api/j$b;
    .locals 2

    invoke-static {}, Lcom/android/billingclient/api/j$b;->a()Lcom/android/billingclient/api/j$b$a;

    move-result-object v0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$v;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/j$b$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/j$b$a;

    move-result-object v0

    invoke-virtual {p0}, Lio/flutter/plugins/inapppurchase/e$v;->c()Lio/flutter/plugins/inapppurchase/e$p;

    move-result-object p0

    invoke-static {p0}, Lio/flutter/plugins/inapppurchase/i0;->w(Lio/flutter/plugins/inapppurchase/e$p;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/android/billingclient/api/j$b$a;->c(Ljava/lang/String;)Lcom/android/billingclient/api/j$b$a;

    move-result-object p0

    invoke-virtual {p0}, Lcom/android/billingclient/api/j$b$a;->a()Lcom/android/billingclient/api/j$b;

    move-result-object p0

    return-object p0
.end method

.method static v(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lio/flutter/plugins/inapppurchase/e$v;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/j$b;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/flutter/plugins/inapppurchase/e$v;

    invoke-static {v1}, Lio/flutter/plugins/inapppurchase/i0;->u(Lio/flutter/plugins/inapppurchase/e$v;)Lcom/android/billingclient/api/j$b;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method static w(Lio/flutter/plugins/inapppurchase/e$p;)Ljava/lang/String;
    .locals 3

    sget-object v0, Lio/flutter/plugins/inapppurchase/i0$a;->a:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    const-string p0, "subs"

    return-object p0

    :cond_0
    new-instance v0, Lio/flutter/plugins/inapppurchase/e$a;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unknown product type: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x0

    const-string v2, "UNKNOWN_TYPE"

    invoke-direct {v0, v2, p0, v1}, Lio/flutter/plugins/inapppurchase/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    throw v0

    :cond_1
    const-string p0, "inapp"

    return-object p0
.end method
