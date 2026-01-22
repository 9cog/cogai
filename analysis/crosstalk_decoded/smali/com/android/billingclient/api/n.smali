.class public final synthetic Lcom/android/billingclient/api/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lcom/android/billingclient/api/e;

.field public final synthetic f:Lc2/d;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/e;Lc2/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/n;->e:Lcom/android/billingclient/api/e;

    iput-object p2, p0, Lcom/android/billingclient/api/n;->f:Lc2/d;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lcom/android/billingclient/api/n;->e:Lcom/android/billingclient/api/e;

    iget-object v1, p0, Lcom/android/billingclient/api/n;->f:Lc2/d;

    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/e;->M(Lc2/d;)V

    return-void
.end method
