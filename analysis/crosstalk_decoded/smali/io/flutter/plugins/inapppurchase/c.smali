.class final Lio/flutter/plugins/inapppurchase/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/flutter/plugins/inapppurchase/a;


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic b(Lio/flutter/plugins/inapppurchase/c;Lio/flutter/plugins/inapppurchase/e$d;Lcom/android/billingclient/api/k;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lio/flutter/plugins/inapppurchase/c;->d(Lio/flutter/plugins/inapppurchase/e$d;Lcom/android/billingclient/api/k;)V

    return-void
.end method

.method private synthetic d(Lio/flutter/plugins/inapppurchase/e$d;Lcom/android/billingclient/api/k;)V
    .locals 1

    invoke-static {p2}, Lio/flutter/plugins/inapppurchase/i0;->o(Lcom/android/billingclient/api/k;)Lio/flutter/plugins/inapppurchase/e$y;

    move-result-object p2

    new-instance v0, Lio/flutter/plugins/inapppurchase/c$a;

    invoke-direct {v0, p0}, Lio/flutter/plugins/inapppurchase/c$a;-><init>(Lio/flutter/plugins/inapppurchase/c;)V

    invoke-virtual {p1, p2, v0}, Lio/flutter/plugins/inapppurchase/e$d;->j(Lio/flutter/plugins/inapppurchase/e$y;Lio/flutter/plugins/inapppurchase/e$b0;)V

    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;Lio/flutter/plugins/inapppurchase/e$d;Lio/flutter/plugins/inapppurchase/e$h;)Lcom/android/billingclient/api/d;
    .locals 2

    invoke-static {p1}, Lcom/android/billingclient/api/d;->j(Landroid/content/Context;)Lcom/android/billingclient/api/d$a;

    move-result-object p1

    invoke-virtual {p1}, Lcom/android/billingclient/api/d$a;->c()Lcom/android/billingclient/api/d$a;

    move-result-object p1

    sget-object v0, Lio/flutter/plugins/inapppurchase/c$b;->a:[I

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v1, 0x3

    if-eq v0, v1, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unknown BillingChoiceMode "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, ", Defaulting to PLAY_BILLING_ONLY"

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    const-string v0, "BillingClientFactoryImpl"

    invoke-static {v0, p3}, Lr6/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p2}, Lio/flutter/plugins/inapppurchase/c;->c(Lio/flutter/plugins/inapppurchase/e$d;)Lc2/r;

    move-result-object p3

    invoke-virtual {p1, p3}, Lcom/android/billingclient/api/d$a;->d(Lc2/r;)Lcom/android/billingclient/api/d$a;

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lcom/android/billingclient/api/d$a;->b()Lcom/android/billingclient/api/d$a;

    :cond_2
    :goto_0
    new-instance p3, Lio/flutter/plugins/inapppurchase/h0;

    invoke-direct {p3, p2}, Lio/flutter/plugins/inapppurchase/h0;-><init>(Lio/flutter/plugins/inapppurchase/e$d;)V

    invoke-virtual {p1, p3}, Lcom/android/billingclient/api/d$a;->e(Lc2/o;)Lcom/android/billingclient/api/d$a;

    move-result-object p1

    invoke-virtual {p1}, Lcom/android/billingclient/api/d$a;->a()Lcom/android/billingclient/api/d;

    move-result-object p1

    return-object p1
.end method

.method c(Lio/flutter/plugins/inapppurchase/e$d;)Lc2/r;
    .locals 1

    new-instance v0, Lio/flutter/plugins/inapppurchase/b;

    invoke-direct {v0, p0, p1}, Lio/flutter/plugins/inapppurchase/b;-><init>(Lio/flutter/plugins/inapppurchase/c;Lio/flutter/plugins/inapppurchase/e$d;)V

    return-object v0
.end method
