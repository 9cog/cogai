.class final Lcom/android/billingclient/api/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lc2/m;

.field final synthetic c:Lcom/android/billingclient/api/e;


# direct methods
.method constructor <init>(Lcom/android/billingclient/api/e;Ljava/lang/String;Lc2/m;)V
    .locals 0

    iput-object p2, p0, Lcom/android/billingclient/api/w;->a:Ljava/lang/String;

    iput-object p3, p0, Lcom/android/billingclient/api/w;->b:Lc2/m;

    iput-object p1, p0, Lcom/android/billingclient/api/w;->c:Lcom/android/billingclient/api/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic call()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/android/billingclient/api/w;->c:Lcom/android/billingclient/api/e;

    iget-object v1, p0, Lcom/android/billingclient/api/w;->a:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/android/billingclient/api/e;->h0(Lcom/android/billingclient/api/e;Ljava/lang/String;)Lcom/android/billingclient/api/f0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/android/billingclient/api/f0;->a()Lcom/android/billingclient/api/h;

    move-result-object v1

    invoke-virtual {v0}, Lcom/android/billingclient/api/f0;->b()Ljava/util/List;

    move-result-object v0

    iget-object v2, p0, Lcom/android/billingclient/api/w;->b:Lc2/m;

    invoke-interface {v2, v1, v0}, Lc2/m;->a(Lcom/android/billingclient/api/h;Ljava/util/List;)V

    const/4 v0, 0x0

    return-object v0
.end method
