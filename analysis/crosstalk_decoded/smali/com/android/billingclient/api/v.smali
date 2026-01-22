.class final Lcom/android/billingclient/api/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lc2/n;

.field final synthetic c:Lcom/android/billingclient/api/e;


# direct methods
.method constructor <init>(Lcom/android/billingclient/api/e;Ljava/lang/String;Lc2/n;)V
    .locals 0

    iput-object p2, p0, Lcom/android/billingclient/api/v;->a:Ljava/lang/String;

    iput-object p3, p0, Lcom/android/billingclient/api/v;->b:Lc2/n;

    iput-object p1, p0, Lcom/android/billingclient/api/v;->c:Lcom/android/billingclient/api/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic call()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/android/billingclient/api/v;->c:Lcom/android/billingclient/api/e;

    iget-object v1, p0, Lcom/android/billingclient/api/v;->a:Ljava/lang/String;

    const/16 v2, 0x9

    invoke-static {v0, v1, v2}, Lcom/android/billingclient/api/e;->T(Lcom/android/billingclient/api/e;Ljava/lang/String;I)Lc2/p0;

    move-result-object v0

    invoke-virtual {v0}, Lc2/p0;->b()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/android/billingclient/api/v;->b:Lc2/n;

    invoke-virtual {v0}, Lc2/p0;->a()Lcom/android/billingclient/api/h;

    move-result-object v2

    invoke-virtual {v0}, Lc2/p0;->b()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0}, Lc2/n;->a(Lcom/android/billingclient/api/h;Ljava/util/List;)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/android/billingclient/api/v;->b:Lc2/n;

    invoke-virtual {v0}, Lc2/p0;->a()Lcom/android/billingclient/api/h;

    move-result-object v0

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/j;->A()Lcom/google/android/gms/internal/play_billing/j;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Lc2/n;->a(Lcom/android/billingclient/api/h;Ljava/util/List;)V

    :goto_0
    const/4 v0, 0x0

    return-object v0
.end method
